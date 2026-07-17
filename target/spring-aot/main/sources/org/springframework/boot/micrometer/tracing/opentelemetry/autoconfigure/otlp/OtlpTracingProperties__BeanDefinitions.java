package org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.otlp;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link OtlpTracingProperties}.
 */
@Generated
public class OtlpTracingProperties__BeanDefinitions {
  /**
   * Get the bean definition for 'otlpTracingProperties'.
   */
  public static BeanDefinition getOtlpTracingPropertiesBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OtlpTracingProperties.class);
    beanDefinition.setInstanceSupplier(OtlpTracingProperties::new);
    return beanDefinition;
  }
}
