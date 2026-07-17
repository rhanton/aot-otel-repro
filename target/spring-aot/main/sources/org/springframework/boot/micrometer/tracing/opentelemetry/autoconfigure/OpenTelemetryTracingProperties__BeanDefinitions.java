package org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link OpenTelemetryTracingProperties}.
 */
@Generated
public class OpenTelemetryTracingProperties__BeanDefinitions {
  /**
   * Get the bean definition for 'openTelemetryTracingProperties'.
   */
  public static BeanDefinition getOpenTelemetryTracingPropertiesBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OpenTelemetryTracingProperties.class);
    beanDefinition.setInstanceSupplier(OpenTelemetryTracingProperties::new);
    return beanDefinition;
  }
}
