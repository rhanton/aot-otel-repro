package com.example.aototelrepro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Minimal Spring Boot application.
 *
 * <p>The class body is intentionally empty. No OpenTelemetry code is written by hand — merely having
 * {@code spring-boot-starter-opentelemetry} on the classpath causes Spring Boot's OTLP
 * auto-configuration to be contributed to the context. When the {@code process-aot} goal runs, it
 * generates bean-definition sources (e.g. {@code OtlpLoggingConfigurations__BeanDefinitions.java} and
 * {@code OpenTelemetryPropagationConfigurations__BeanDefinitions.java}) that reference the OTLP
 * exporter and Micrometer OTel bridge types directly, reproducing the compile failure.
 */
@SpringBootApplication
public class AotOtelReproApplication {

  public static void main(String[] args) {
    SpringApplication.run(AotOtelReproApplication.class, args);
  }
}

