package org.springframework.boot.opentelemetry.autoconfigure;

import io.opentelemetry.sdk.OpenTelemetrySdk;
import io.opentelemetry.sdk.resources.Resource;
import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.aot.BeanInstanceSupplier;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.core.env.Environment;

/**
 * Bean definitions for {@link OpenTelemetrySdkAutoConfiguration}.
 */
@Generated
public class OpenTelemetrySdkAutoConfiguration__BeanDefinitions {
  /**
   * Get the bean definition for 'openTelemetrySdkAutoConfiguration'.
   */
  public static BeanDefinition getOpenTelemetrySdkAutoConfigurationBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OpenTelemetrySdkAutoConfiguration.class);
    beanDefinition.setInstanceSupplier(OpenTelemetrySdkAutoConfiguration::new);
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'openTelemetrySdk'.
   */
  private static BeanInstanceSupplier<OpenTelemetrySdk> getOpenTelemetrySdkInstanceSupplier() {
    return BeanInstanceSupplier.<OpenTelemetrySdk>forFactoryMethod(OpenTelemetrySdkAutoConfiguration.class, "openTelemetrySdk", ObjectProvider.class, ObjectProvider.class, ObjectProvider.class, ObjectProvider.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.opentelemetry.autoconfigure.OpenTelemetrySdkAutoConfiguration", OpenTelemetrySdkAutoConfiguration.class).openTelemetrySdk(args.get(0), args.get(1), args.get(2), args.get(3)));
  }

  /**
   * Get the bean definition for 'openTelemetrySdk'.
   */
  public static BeanDefinition getOpenTelemetrySdkBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OpenTelemetrySdk.class);
    beanDefinition.setDestroyMethodNames("close");
    beanDefinition.setFactoryBeanName("org.springframework.boot.opentelemetry.autoconfigure.OpenTelemetrySdkAutoConfiguration");
    beanDefinition.setInstanceSupplier(getOpenTelemetrySdkInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'openTelemetryResource'.
   */
  private static BeanInstanceSupplier<Resource> getOpenTelemetryResourceInstanceSupplier() {
    return BeanInstanceSupplier.<Resource>forFactoryMethod(OpenTelemetrySdkAutoConfiguration.class, "openTelemetryResource", Environment.class, OpenTelemetryProperties.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.opentelemetry.autoconfigure.OpenTelemetrySdkAutoConfiguration", OpenTelemetrySdkAutoConfiguration.class).openTelemetryResource(args.get(0), args.get(1)));
  }

  /**
   * Get the bean definition for 'openTelemetryResource'.
   */
  public static BeanDefinition getOpenTelemetryResourceBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(Resource.class);
    beanDefinition.setFactoryBeanName("org.springframework.boot.opentelemetry.autoconfigure.OpenTelemetrySdkAutoConfiguration");
    beanDefinition.setInstanceSupplier(getOpenTelemetryResourceInstanceSupplier());
    return beanDefinition;
  }
}
