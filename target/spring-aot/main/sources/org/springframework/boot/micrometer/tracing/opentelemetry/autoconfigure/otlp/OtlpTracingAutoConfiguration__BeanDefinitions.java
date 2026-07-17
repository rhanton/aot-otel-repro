package org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.otlp;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link OtlpTracingAutoConfiguration}.
 */
@Generated
public class OtlpTracingAutoConfiguration__BeanDefinitions {
  /**
   * Get the bean definition for 'otlpTracingAutoConfiguration'.
   */
  public static BeanDefinition getOtlpTracingAutoConfigurationBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OtlpTracingAutoConfiguration.class);
    beanDefinition.setInstanceSupplier(OtlpTracingAutoConfiguration::new);
    return beanDefinition;
  }
}
