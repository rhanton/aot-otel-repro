package org.springframework.boot.opentelemetry.autoconfigure;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link OpenTelemetryProperties}.
 */
@Generated
public class OpenTelemetryProperties__BeanDefinitions {
  /**
   * Get the bean definition for 'openTelemetryProperties'.
   */
  public static BeanDefinition getOpenTelemetryPropertiesBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OpenTelemetryProperties.class);
    beanDefinition.setInstanceSupplier(OpenTelemetryProperties::new);
    return beanDefinition;
  }
}
