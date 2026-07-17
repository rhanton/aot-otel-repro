package org.springframework.boot.opentelemetry.autoconfigure.logging.otlp;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link OtlpLoggingAutoConfiguration}.
 */
@Generated
public class OtlpLoggingAutoConfiguration__BeanDefinitions {
  /**
   * Get the bean definition for 'otlpLoggingAutoConfiguration'.
   */
  public static BeanDefinition getOtlpLoggingAutoConfigurationBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OtlpLoggingAutoConfiguration.class);
    beanDefinition.setInstanceSupplier(OtlpLoggingAutoConfiguration::new);
    return beanDefinition;
  }
}
