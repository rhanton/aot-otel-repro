package org.springframework.boot.micrometer.tracing.autoconfigure;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link TracingProperties}.
 */
@Generated
public class TracingProperties__BeanDefinitions {
  /**
   * Get the bean definition for 'tracingProperties'.
   */
  public static BeanDefinition getTracingPropertiesBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(TracingProperties.class);
    beanDefinition.setInstanceSupplier(TracingProperties::new);
    return beanDefinition;
  }
}
