package org.springframework.boot.micrometer.metrics.autoconfigure.export.otlp;

import io.micrometer.core.instrument.Clock;
import io.micrometer.registry.otlp.OtlpConfig;
import io.micrometer.registry.otlp.OtlpHttpMetricsSender;
import io.micrometer.registry.otlp.OtlpMeterRegistry;
import io.micrometer.registry.otlp.OtlpMetricsSender;
import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.aot.BeanInstanceSupplier;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.boot.opentelemetry.autoconfigure.OpenTelemetryProperties;
import org.springframework.core.env.Environment;

/**
 * Bean definitions for {@link OtlpMetricsExportAutoConfiguration}.
 */
@Generated
public class OtlpMetricsExportAutoConfiguration__BeanDefinitions {
  /**
   * Get the bean instance supplier for 'org.springframework.boot.micrometer.metrics.autoconfigure.export.otlp.OtlpMetricsExportAutoConfiguration'.
   */
  private static BeanInstanceSupplier<OtlpMetricsExportAutoConfiguration> getOtlpMetricsExportAutoConfigurationInstanceSupplier(
      ) {
    return BeanInstanceSupplier.<OtlpMetricsExportAutoConfiguration>forConstructor(OtlpMetricsProperties.class)
            .withGenerator((registeredBean, args) -> new OtlpMetricsExportAutoConfiguration(args.get(0)));
  }

  /**
   * Get the bean definition for 'otlpMetricsExportAutoConfiguration'.
   */
  public static BeanDefinition getOtlpMetricsExportAutoConfigurationBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OtlpMetricsExportAutoConfiguration.class);
    beanDefinition.setInstanceSupplier(getOtlpMetricsExportAutoConfigurationInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'otlpMetricsConnectionDetails'.
   */
  private static BeanInstanceSupplier<OtlpMetricsConnectionDetails> getOtlpMetricsConnectionDetailsInstanceSupplier(
      ) {
    return BeanInstanceSupplier.<OtlpMetricsConnectionDetails>forFactoryMethod(OtlpMetricsExportAutoConfiguration.class, "otlpMetricsConnectionDetails", ObjectProvider.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.metrics.autoconfigure.export.otlp.OtlpMetricsExportAutoConfiguration", OtlpMetricsExportAutoConfiguration.class).otlpMetricsConnectionDetails(args.get(0)));
  }

  /**
   * Get the bean definition for 'otlpMetricsConnectionDetails'.
   */
  public static BeanDefinition getOtlpMetricsConnectionDetailsBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OtlpMetricsConnectionDetails.class);
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.metrics.autoconfigure.export.otlp.OtlpMetricsExportAutoConfiguration");
    beanDefinition.setInstanceSupplier(getOtlpMetricsConnectionDetailsInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'otlpConfig'.
   */
  private static BeanInstanceSupplier<OtlpConfig> getOtlpConfigInstanceSupplier() {
    return BeanInstanceSupplier.<OtlpConfig>forFactoryMethod(OtlpMetricsExportAutoConfiguration.class, "otlpConfig", OpenTelemetryProperties.class, OtlpMetricsConnectionDetails.class, Environment.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.metrics.autoconfigure.export.otlp.OtlpMetricsExportAutoConfiguration", OtlpMetricsExportAutoConfiguration.class).otlpConfig(args.get(0), args.get(1), args.get(2)));
  }

  /**
   * Get the bean definition for 'otlpConfig'.
   */
  public static BeanDefinition getOtlpConfigBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OtlpConfig.class);
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.metrics.autoconfigure.export.otlp.OtlpMetricsExportAutoConfiguration");
    beanDefinition.setInstanceSupplier(getOtlpConfigInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'otlpMetricsSender'.
   */
  private static BeanInstanceSupplier<OtlpHttpMetricsSender> getOtlpMetricsSenderInstanceSupplier(
      ) {
    return BeanInstanceSupplier.<OtlpHttpMetricsSender>forFactoryMethod(OtlpMetricsExportAutoConfiguration.class, "otlpMetricsSender", OtlpMetricsConnectionDetails.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.metrics.autoconfigure.export.otlp.OtlpMetricsExportAutoConfiguration", OtlpMetricsExportAutoConfiguration.class).otlpMetricsSender(args.get(0)));
  }

  /**
   * Get the bean definition for 'otlpMetricsSender'.
   */
  public static BeanDefinition getOtlpMetricsSenderBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OtlpHttpMetricsSender.class);
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.metrics.autoconfigure.export.otlp.OtlpMetricsExportAutoConfiguration");
    beanDefinition.setInstanceSupplier(getOtlpMetricsSenderInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'otlpMeterRegistry'.
   */
  private static BeanInstanceSupplier<OtlpMeterRegistry> getOtlpMeterRegistryInstanceSupplier() {
    return BeanInstanceSupplier.<OtlpMeterRegistry>forFactoryMethod(OtlpMetricsExportAutoConfiguration.class, "otlpMeterRegistry", OtlpConfig.class, Clock.class, OtlpMetricsSender.class, ObjectProvider.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.metrics.autoconfigure.export.otlp.OtlpMetricsExportAutoConfiguration", OtlpMetricsExportAutoConfiguration.class).otlpMeterRegistry(args.get(0), args.get(1), args.get(2), args.get(3)));
  }

  /**
   * Get the bean definition for 'otlpMeterRegistry'.
   */
  public static BeanDefinition getOtlpMeterRegistryBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OtlpMeterRegistry.class);
    beanDefinition.setDestroyMethodNames("close");
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.metrics.autoconfigure.export.otlp.OtlpMetricsExportAutoConfiguration");
    beanDefinition.setInstanceSupplier(getOtlpMeterRegistryInstanceSupplier());
    return beanDefinition;
  }
}
