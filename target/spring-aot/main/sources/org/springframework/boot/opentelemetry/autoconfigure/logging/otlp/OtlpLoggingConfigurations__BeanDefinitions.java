package org.springframework.boot.opentelemetry.autoconfigure.logging.otlp;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link OtlpLoggingConfigurations}.
 */
@Generated
public class OtlpLoggingConfigurations__BeanDefinitions {
  /**
   * Bean definitions for {@link OtlpLoggingConfigurations.ConnectionDetails}.
   */
  @Generated
  public static class ConnectionDetails {
    /**
     * Get the bean definition for 'connectionDetails'.
     */
    public static BeanDefinition getConnectionDetailsBeanDefinition() {
      RootBeanDefinition beanDefinition = new RootBeanDefinition(OtlpLoggingConfigurations.ConnectionDetails.class);
      beanDefinition.setInstanceSupplier(OtlpLoggingConfigurations.ConnectionDetails::new);
      return beanDefinition;
    }
  }
}
