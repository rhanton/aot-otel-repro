package org.springframework.boot.micrometer.tracing.autoconfigure;

import io.micrometer.tracing.Tracer;
import io.micrometer.tracing.handler.DefaultTracingObservationHandler;
import io.micrometer.tracing.handler.PropagatingReceiverTracingObservationHandler;
import io.micrometer.tracing.handler.PropagatingSenderTracingObservationHandler;
import io.micrometer.tracing.propagation.Propagator;
import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.aot.BeanInstanceSupplier;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.boot.micrometer.observation.autoconfigure.ObservationHandlerGroup;
import org.springframework.core.ResolvableType;

/**
 * Bean definitions for {@link MicrometerTracingAutoConfiguration}.
 */
@Generated
public class MicrometerTracingAutoConfiguration__BeanDefinitions {
  /**
   * Get the bean definition for 'micrometerTracingAutoConfiguration'.
   */
  public static BeanDefinition getMicrometerTracingAutoConfigurationBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(MicrometerTracingAutoConfiguration.class);
    beanDefinition.setInstanceSupplier(MicrometerTracingAutoConfiguration::new);
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'tracingObservationHandlerGroup'.
   */
  private static BeanInstanceSupplier<ObservationHandlerGroup> getTracingObservationHandlerGroupInstanceSupplier(
      ) {
    return BeanInstanceSupplier.<ObservationHandlerGroup>forFactoryMethod(MicrometerTracingAutoConfiguration.class, "tracingObservationHandlerGroup", Tracer.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.tracing.autoconfigure.MicrometerTracingAutoConfiguration", MicrometerTracingAutoConfiguration.class).tracingObservationHandlerGroup(args.get(0)));
  }

  /**
   * Get the bean definition for 'tracingObservationHandlerGroup'.
   */
  public static BeanDefinition getTracingObservationHandlerGroupBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(ObservationHandlerGroup.class);
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.tracing.autoconfigure.MicrometerTracingAutoConfiguration");
    beanDefinition.setInstanceSupplier(getTracingObservationHandlerGroupInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'defaultTracingObservationHandler'.
   */
  private static BeanInstanceSupplier<DefaultTracingObservationHandler> getDefaultTracingObservationHandlerInstanceSupplier(
      ) {
    return BeanInstanceSupplier.<DefaultTracingObservationHandler>forFactoryMethod(MicrometerTracingAutoConfiguration.class, "defaultTracingObservationHandler", Tracer.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.tracing.autoconfigure.MicrometerTracingAutoConfiguration", MicrometerTracingAutoConfiguration.class).defaultTracingObservationHandler(args.get(0)));
  }

  /**
   * Get the bean definition for 'defaultTracingObservationHandler'.
   */
  public static BeanDefinition getDefaultTracingObservationHandlerBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(DefaultTracingObservationHandler.class);
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.tracing.autoconfigure.MicrometerTracingAutoConfiguration");
    beanDefinition.setInstanceSupplier(getDefaultTracingObservationHandlerInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'propagatingSenderTracingObservationHandler'.
   */
  private static BeanInstanceSupplier<PropagatingSenderTracingObservationHandler> getPropagatingSenderTracingObservationHandlerInstanceSupplier(
      ) {
    return BeanInstanceSupplier.<PropagatingSenderTracingObservationHandler>forFactoryMethod(MicrometerTracingAutoConfiguration.class, "propagatingSenderTracingObservationHandler", Tracer.class, Propagator.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.tracing.autoconfigure.MicrometerTracingAutoConfiguration", MicrometerTracingAutoConfiguration.class).propagatingSenderTracingObservationHandler(args.get(0), args.get(1)));
  }

  /**
   * Get the bean definition for 'propagatingSenderTracingObservationHandler'.
   */
  public static BeanDefinition getPropagatingSenderTracingObservationHandlerBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(PropagatingSenderTracingObservationHandler.class);
    beanDefinition.setTargetType(ResolvableType.forClass(PropagatingSenderTracingObservationHandler.class));
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.tracing.autoconfigure.MicrometerTracingAutoConfiguration");
    beanDefinition.setInstanceSupplier(getPropagatingSenderTracingObservationHandlerInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'propagatingReceiverTracingObservationHandler'.
   */
  private static BeanInstanceSupplier<PropagatingReceiverTracingObservationHandler> getPropagatingReceiverTracingObservationHandlerInstanceSupplier(
      ) {
    return BeanInstanceSupplier.<PropagatingReceiverTracingObservationHandler>forFactoryMethod(MicrometerTracingAutoConfiguration.class, "propagatingReceiverTracingObservationHandler", Tracer.class, Propagator.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.tracing.autoconfigure.MicrometerTracingAutoConfiguration", MicrometerTracingAutoConfiguration.class).propagatingReceiverTracingObservationHandler(args.get(0), args.get(1)));
  }

  /**
   * Get the bean definition for 'propagatingReceiverTracingObservationHandler'.
   */
  public static BeanDefinition getPropagatingReceiverTracingObservationHandlerBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(PropagatingReceiverTracingObservationHandler.class);
    beanDefinition.setTargetType(ResolvableType.forClass(PropagatingReceiverTracingObservationHandler.class));
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.tracing.autoconfigure.MicrometerTracingAutoConfiguration");
    beanDefinition.setInstanceSupplier(getPropagatingReceiverTracingObservationHandlerInstanceSupplier());
    return beanDefinition;
  }
}
