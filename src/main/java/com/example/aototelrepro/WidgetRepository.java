package com.example.aototelrepro;

import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * A Spring Data repository. Its mere presence causes Spring Data's AOT repository processor to run
 * during {@code process-aot}, which drives a full AOT context refresh and the contribution of the
 * OpenTelemetry/OTLP bean definitions.
 */
public interface WidgetRepository extends MongoRepository<Widget, String> {

  Widget findByName(String name);
}

