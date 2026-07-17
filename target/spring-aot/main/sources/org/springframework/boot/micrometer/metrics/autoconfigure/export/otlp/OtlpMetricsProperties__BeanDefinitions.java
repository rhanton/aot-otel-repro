package org.springframework.boot.micrometer.metrics.autoconfigure.export.otlp;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link OtlpMetricsProperties}.
 */
@Generated
public class OtlpMetricsProperties__BeanDefinitions {
  /**
   * Get the bean definition for 'otlpMetricsProperties'.
   */
  public static BeanDefinition getOtlpMetricsPropertiesBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OtlpMetricsProperties.class);
    beanDefinition.setInstanceSupplier(OtlpMetricsProperties::new);
    return beanDefinition;
  }
}
