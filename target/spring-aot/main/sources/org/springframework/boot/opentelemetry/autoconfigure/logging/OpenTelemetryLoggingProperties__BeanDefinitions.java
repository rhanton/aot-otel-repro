package org.springframework.boot.opentelemetry.autoconfigure.logging;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link OpenTelemetryLoggingProperties}.
 */
@Generated
public class OpenTelemetryLoggingProperties__BeanDefinitions {
  /**
   * Get the bean definition for 'openTelemetryLoggingProperties'.
   */
  public static BeanDefinition getOpenTelemetryLoggingPropertiesBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OpenTelemetryLoggingProperties.class);
    beanDefinition.setInstanceSupplier(OpenTelemetryLoggingProperties::new);
    return beanDefinition;
  }
}
