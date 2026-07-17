# aot-otel-repro

Minimal reproducer for a Spring Boot **4.1.0** AOT issue: the `process-aot` goal generates
production Java sources that `import` types from **runtime-scoped** dependencies. The Maven build
succeeds (AOT sources are compiled against the runtime classpath), but IDEs and any tooling that
compiles the generated production sources against the **compile-scope** classpath fail with
`package ... does not exist`.

## TL;DR

- AOT is **not** on by default in Spring Boot 4 — it is enabled here by an explicit `process-aot`
  execution in the `spring-boot-maven-plugin`.
- `spring-boot-starter-opentelemetry` brings `micrometer-tracing-bridge-otel` and
  `opentelemetry-exporter-otlp` in at **`runtime`** scope.
- A single Spring Data `MongoRepository` triggers a fuller AOT context refresh that contributes the
  OpenTelemetry/OTLP bean definitions.
- The generated `*__BeanDefinitions.java` sources `import` the runtime-scoped OTel types.
- `mvn package` passes; compiling those same sources with only the compile-scope classpath fails —
  which is exactly what an IDE editor does.

## Requirements

- JDK 21+
- Maven 3.9+ (or use your own `mvn`)
- No MongoDB instance is required — AOT processing does not open a connection.

## Project ingredients

| Ingredient | Why it matters |
|---|---|
| `spring-boot-starter-parent` **4.1.0** | The affected Spring Boot version. |
| `spring-boot-maven-plugin` with a `process-aot` execution | Turns AOT on. Without this execution nothing is generated. |
| `spring-boot-starter-opentelemetry` | Pulls `micrometer-tracing-bridge-otel` + `opentelemetry-exporter-otlp` at **runtime** scope. |
| `spring-boot-starter-data-mongodb` + `WidgetRepository` | The Spring Data repository triggers the AOT context refresh that actually contributes the OTel bean definitions. Remove it and the OTel sources are **not** generated. |

## Step 1 — Run the AOT build (this SUCCEEDS)

```bash
mvn -B -DskipTests package
```

Expected: `BUILD SUCCESS`. The `process-aot` goal runs, generates AOT sources, and compiles them
against the **runtime** classpath, so Maven is happy. This is why the problem is invisible from a
plain command-line build.

## Step 2 — Confirm the offending generated sources exist

```bash
find target/spring-aot -name "*.java" | grep -iE "otlp|propagation"
```

You should see, among others:

```
target/spring-aot/main/sources/org/springframework/boot/micrometer/tracing/opentelemetry/autoconfigure/OpenTelemetryPropagationConfigurations__BeanDefinitions.java
target/spring-aot/main/sources/org/springframework/boot/opentelemetry/autoconfigure/logging/otlp/OtlpLoggingConfigurations__BeanDefinitions.java
```

## Step 3 — Show the generated source imports runtime-scoped types

```bash
grep -nE "^import io\.(micrometer|opentelemetry)" \
  target/spring-aot/main/sources/org/springframework/boot/micrometer/tracing/opentelemetry/autoconfigure/OpenTelemetryPropagationConfigurations__BeanDefinitions.java
```

Output:

```
3:import io.micrometer.tracing.otel.bridge.OtelCurrentTraceContext;
4:import io.micrometer.tracing.otel.bridge.Slf4JBaggageEventListener;
```

These types come from `micrometer-tracing-bridge-otel`, which is declared at `runtime` scope.

## Step 4 — Reproduce the failure (compile against the COMPILE-scope classpath only)

This is what an IDE editor does when it indexes/compiles the generated production sources.

```bash
# Build a classpath containing ONLY compile-scope dependencies
mvn -q -B dependency:build-classpath \
  -Dmdep.outputFile=cp-compile.txt -DincludeScope=compile

# Verify the runtime-only OTel bridge is NOT on the compile classpath (prints 0)
grep -c "micrometer-tracing-bridge-otel" cp-compile.txt

# Compile the generated AOT source with the compile-scope classpath only
javac -cp "target/classes:$(cat cp-compile.txt)" -d /tmp/aot-out \
  target/spring-aot/main/sources/org/springframework/boot/micrometer/tracing/opentelemetry/autoconfigure/OpenTelemetryPropagationConfigurations__BeanDefinitions.java
```

Expected failure:

```
error: package io.micrometer.tracing.otel.bridge does not exist
import io.micrometer.tracing.otel.bridge.OtelCurrentTraceContext;
                                        ^
error: package io.micrometer.tracing.otel.bridge does not exist
import io.micrometer.tracing.otel.bridge.Slf4JBaggageEventListener;
                                        ^
```

## Why `mvn package` passes but the IDE fails

| Context | Classpath used for the generated AOT sources | Result |
|---|---|---|
| `mvn package` (`process-aot` goal) | runtime (compile + runtime) | ✅ compiles |
| IDE editor / compile-scope tooling | compile only | ❌ `package ... does not exist` |

The generated sources are *production* sources, yet they depend on artifacts that Spring Boot's
`spring-boot-starter-opentelemetry` declares at `runtime` scope.

## Suggested fix (Spring Boot side)

Promote the OTel exporter and micrometer OTel bridge to `compile` scope in
`spring-boot-starter-opentelemetry` (or avoid emitting compile-time references to them from AOT).

## Workaround (consumer side)

Add explicit `compile`-scope dependencies in the consuming project:

```xml
<dependency>
  <groupId>io.opentelemetry</groupId>
  <artifactId>opentelemetry-exporter-otlp</artifactId>
</dependency>
<dependency>
  <groupId>io.micrometer</groupId>
  <artifactId>micrometer-tracing-bridge-otel</artifactId>
</dependency>
```

## Clean up

```bash
mvn clean
rm -f cp-compile.txt
rm -rf /tmp/aot-out
```

