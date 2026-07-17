package org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.otlp;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link OtlpTracingConfigurations}.
 */
@Generated
public class OtlpTracingConfigurations__BeanDefinitions {
  /**
   * Bean definitions for {@link OtlpTracingConfigurations.ConnectionDetails}.
   */
  @Generated
  public static class ConnectionDetails {
    /**
     * Get the bean definition for 'connectionDetails'.
     */
    public static BeanDefinition getConnectionDetailsBeanDefinition() {
      RootBeanDefinition beanDefinition = new RootBeanDefinition(OtlpTracingConfigurations.ConnectionDetails.class);
      beanDefinition.setInstanceSupplier(OtlpTracingConfigurations.ConnectionDetails::new);
      return beanDefinition;
    }
  }
}
