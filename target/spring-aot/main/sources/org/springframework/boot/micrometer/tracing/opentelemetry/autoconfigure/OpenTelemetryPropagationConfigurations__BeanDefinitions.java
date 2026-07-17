package org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure;

import io.micrometer.tracing.otel.bridge.OtelCurrentTraceContext;
import io.micrometer.tracing.otel.bridge.Slf4JBaggageEventListener;
import io.opentelemetry.context.propagation.TextMapPropagator;
import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.aot.BeanInstanceSupplier;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.boot.micrometer.tracing.autoconfigure.TracingProperties;

/**
 * Bean definitions for {@link OpenTelemetryPropagationConfigurations}.
 */
@Generated
public class OpenTelemetryPropagationConfigurations__BeanDefinitions {
  /**
   * Bean definitions for {@link OpenTelemetryPropagationConfigurations.NoPropagation}.
   */
  @Generated
  public static class NoPropagation {
    /**
     * Get the bean definition for 'noPropagation'.
     */
    public static BeanDefinition getNoPropagationBeanDefinition() {
      RootBeanDefinition beanDefinition = new RootBeanDefinition(OpenTelemetryPropagationConfigurations.NoPropagation.class);
      beanDefinition.setInstanceSupplier(OpenTelemetryPropagationConfigurations.NoPropagation::new);
      return beanDefinition;
    }
  }

  /**
   * Bean definitions for {@link OpenTelemetryPropagationConfigurations.PropagationWithBaggage}.
   */
  @Generated
  public static class PropagationWithBaggage {
    /**
     * Get the bean instance supplier for 'org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryPropagationConfigurations$PropagationWithBaggage'.
     */
    private static BeanInstanceSupplier<OpenTelemetryPropagationConfigurations.PropagationWithBaggage> getPropagationWithBaggageInstanceSupplier(
        ) {
      return BeanInstanceSupplier.<OpenTelemetryPropagationConfigurations.PropagationWithBaggage>forConstructor(TracingProperties.class)
              .withGenerator((registeredBean, args) -> new OpenTelemetryPropagationConfigurations.PropagationWithBaggage(args.get(0)));
    }

    /**
     * Get the bean definition for 'propagationWithBaggage'.
     */
    public static BeanDefinition getPropagationWithBaggageBeanDefinition() {
      RootBeanDefinition beanDefinition = new RootBeanDefinition(OpenTelemetryPropagationConfigurations.PropagationWithBaggage.class);
      beanDefinition.setInstanceSupplier(getPropagationWithBaggageInstanceSupplier());
      return beanDefinition;
    }

    /**
     * Get the bean instance supplier for 'textMapPropagatorWithBaggage'.
     */
    private static BeanInstanceSupplier<TextMapPropagator> getTextMapPropagatorWithBaggageInstanceSupplier(
        ) {
      return BeanInstanceSupplier.<TextMapPropagator>forFactoryMethod(OpenTelemetryPropagationConfigurations.PropagationWithBaggage.class, "textMapPropagatorWithBaggage", OtelCurrentTraceContext.class)
              .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryPropagationConfigurations$PropagationWithBaggage", OpenTelemetryPropagationConfigurations.PropagationWithBaggage.class).textMapPropagatorWithBaggage(args.get(0)));
    }

    /**
     * Get the bean definition for 'textMapPropagatorWithBaggage'.
     */
    public static BeanDefinition getTextMapPropagatorWithBaggageBeanDefinition() {
      RootBeanDefinition beanDefinition = new RootBeanDefinition(TextMapPropagator.class);
      beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryPropagationConfigurations$PropagationWithBaggage");
      beanDefinition.setInstanceSupplier(getTextMapPropagatorWithBaggageInstanceSupplier());
      return beanDefinition;
    }

    /**
     * Get the bean instance supplier for 'otelSlf4JBaggageEventListener'.
     */
    private static BeanInstanceSupplier<Slf4JBaggageEventListener> getOtelSlfJBaggageEventListenerInstanceSupplier(
        ) {
      return BeanInstanceSupplier.<Slf4JBaggageEventListener>forFactoryMethod(OpenTelemetryPropagationConfigurations.PropagationWithBaggage.class, "otelSlf4JBaggageEventListener")
              .withGenerator((registeredBean) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryPropagationConfigurations$PropagationWithBaggage", OpenTelemetryPropagationConfigurations.PropagationWithBaggage.class).otelSlf4JBaggageEventListener());
    }

    /**
     * Get the bean definition for 'otelSlf4JBaggageEventListener'.
     */
    public static BeanDefinition getOtelSlfJBaggageEventListenerBeanDefinition() {
      RootBeanDefinition beanDefinition = new RootBeanDefinition(Slf4JBaggageEventListener.class);
      beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryPropagationConfigurations$PropagationWithBaggage");
      beanDefinition.setInstanceSupplier(getOtelSlfJBaggageEventListenerInstanceSupplier());
      return beanDefinition;
    }
  }
}
