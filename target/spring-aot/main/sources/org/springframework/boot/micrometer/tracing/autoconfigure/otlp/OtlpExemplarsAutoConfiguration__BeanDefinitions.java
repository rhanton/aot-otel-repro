package org.springframework.boot.micrometer.tracing.autoconfigure.otlp;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.aot.BeanInstanceSupplier;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.boot.micrometer.tracing.autoconfigure.TracingProperties;

/**
 * Bean definitions for {@link OtlpExemplarsAutoConfiguration}.
 */
@Generated
public class OtlpExemplarsAutoConfiguration__BeanDefinitions {
  /**
   * Get the bean definition for 'otlpExemplarsAutoConfiguration'.
   */
  public static BeanDefinition getOtlpExemplarsAutoConfigurationBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OtlpExemplarsAutoConfiguration.class);
    beanDefinition.setInstanceSupplier(OtlpExemplarsAutoConfiguration::new);
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'exemplarContextProvider'.
   */
  private static BeanInstanceSupplier<OtlpExemplarsAutoConfiguration.LazyTracingExemplarContextProvider> getExemplarContextProviderInstanceSupplier(
      ) {
    return BeanInstanceSupplier.<OtlpExemplarsAutoConfiguration.LazyTracingExemplarContextProvider>forFactoryMethod(OtlpExemplarsAutoConfiguration.class, "exemplarContextProvider", ObjectProvider.class, TracingProperties.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.tracing.autoconfigure.otlp.OtlpExemplarsAutoConfiguration", OtlpExemplarsAutoConfiguration.class).exemplarContextProvider(args.get(0), args.get(1)));
  }

  /**
   * Get the bean definition for 'exemplarContextProvider'.
   */
  public static BeanDefinition getExemplarContextProviderBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OtlpExemplarsAutoConfiguration.LazyTracingExemplarContextProvider.class);
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.tracing.autoconfigure.otlp.OtlpExemplarsAutoConfiguration");
    beanDefinition.setInstanceSupplier(getExemplarContextProviderInstanceSupplier());
    return beanDefinition;
  }
}
