package org.springframework.boot.opentelemetry.autoconfigure.logging.otlp;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link OtlpLoggingProperties}.
 */
@Generated
public class OtlpLoggingProperties__BeanDefinitions {
  /**
   * Get the bean definition for 'otlpLoggingProperties'.
   */
  public static BeanDefinition getOtlpLoggingPropertiesBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OtlpLoggingProperties.class);
    beanDefinition.setInstanceSupplier(OtlpLoggingProperties::new);
    return beanDefinition;
  }
}
