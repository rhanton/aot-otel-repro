package org.springframework.boot.opentelemetry.autoconfigure.logging;

import io.opentelemetry.sdk.logs.LogLimits;
import io.opentelemetry.sdk.logs.SdkLoggerProvider;
import io.opentelemetry.sdk.logs.export.BatchLogRecordProcessor;
import io.opentelemetry.sdk.resources.Resource;
import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.aot.BeanInstanceSupplier;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link OpenTelemetryLoggingAutoConfiguration}.
 */
@Generated
public class OpenTelemetryLoggingAutoConfiguration__BeanDefinitions {
  /**
   * Get the bean instance supplier for 'org.springframework.boot.opentelemetry.autoconfigure.logging.OpenTelemetryLoggingAutoConfiguration'.
   */
  private static BeanInstanceSupplier<OpenTelemetryLoggingAutoConfiguration> getOpenTelemetryLoggingAutoConfigurationInstanceSupplier(
      ) {
    return BeanInstanceSupplier.<OpenTelemetryLoggingAutoConfiguration>forConstructor(OpenTelemetryLoggingProperties.class)
            .withGenerator((registeredBean, args) -> new OpenTelemetryLoggingAutoConfiguration(args.get(0)));
  }

  /**
   * Get the bean definition for 'openTelemetryLoggingAutoConfiguration'.
   */
  public static BeanDefinition getOpenTelemetryLoggingAutoConfigurationBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OpenTelemetryLoggingAutoConfiguration.class);
    beanDefinition.setInstanceSupplier(getOpenTelemetryLoggingAutoConfigurationInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'openTelemetryBatchLogRecordProcessor'.
   */
  private static BeanInstanceSupplier<BatchLogRecordProcessor> getOpenTelemetryBatchLogRecordProcessorInstanceSupplier(
      ) {
    return BeanInstanceSupplier.<BatchLogRecordProcessor>forFactoryMethod(OpenTelemetryLoggingAutoConfiguration.class, "openTelemetryBatchLogRecordProcessor", ObjectProvider.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.opentelemetry.autoconfigure.logging.OpenTelemetryLoggingAutoConfiguration", OpenTelemetryLoggingAutoConfiguration.class).openTelemetryBatchLogRecordProcessor(args.get(0)));
  }

  /**
   * Get the bean definition for 'openTelemetryBatchLogRecordProcessor'.
   */
  public static BeanDefinition getOpenTelemetryBatchLogRecordProcessorBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(BatchLogRecordProcessor.class);
    beanDefinition.setDestroyMethodNames("close");
    beanDefinition.setFactoryBeanName("org.springframework.boot.opentelemetry.autoconfigure.logging.OpenTelemetryLoggingAutoConfiguration");
    beanDefinition.setInstanceSupplier(getOpenTelemetryBatchLogRecordProcessorInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'openTelemetrySdkLoggerProvider'.
   */
  private static BeanInstanceSupplier<SdkLoggerProvider> getOpenTelemetrySdkLoggerProviderInstanceSupplier(
      ) {
    return BeanInstanceSupplier.<SdkLoggerProvider>forFactoryMethod(OpenTelemetryLoggingAutoConfiguration.class, "openTelemetrySdkLoggerProvider", Resource.class, ObjectProvider.class, ObjectProvider.class, LogLimits.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.opentelemetry.autoconfigure.logging.OpenTelemetryLoggingAutoConfiguration", OpenTelemetryLoggingAutoConfiguration.class).openTelemetrySdkLoggerProvider(args.get(0), args.get(1), args.get(2), args.get(3)));
  }

  /**
   * Get the bean definition for 'openTelemetrySdkLoggerProvider'.
   */
  public static BeanDefinition getOpenTelemetrySdkLoggerProviderBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(SdkLoggerProvider.class);
    beanDefinition.setDestroyMethodNames("close");
    beanDefinition.setFactoryBeanName("org.springframework.boot.opentelemetry.autoconfigure.logging.OpenTelemetryLoggingAutoConfiguration");
    beanDefinition.setInstanceSupplier(getOpenTelemetrySdkLoggerProviderInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'openTelemetryLogLimits'.
   */
  private static BeanInstanceSupplier<LogLimits> getOpenTelemetryLogLimitsInstanceSupplier() {
    return BeanInstanceSupplier.<LogLimits>forFactoryMethod(OpenTelemetryLoggingAutoConfiguration.class, "openTelemetryLogLimits")
            .withGenerator((registeredBean) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.opentelemetry.autoconfigure.logging.OpenTelemetryLoggingAutoConfiguration", OpenTelemetryLoggingAutoConfiguration.class).openTelemetryLogLimits());
  }

  /**
   * Get the bean definition for 'openTelemetryLogLimits'.
   */
  public static BeanDefinition getOpenTelemetryLogLimitsBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(LogLimits.class);
    beanDefinition.setFactoryBeanName("org.springframework.boot.opentelemetry.autoconfigure.logging.OpenTelemetryLoggingAutoConfiguration");
    beanDefinition.setInstanceSupplier(getOpenTelemetryLogLimitsInstanceSupplier());
    return beanDefinition;
  }
}
