package org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure;

import io.micrometer.tracing.otel.bridge.OtelCurrentTraceContext;
import io.micrometer.tracing.otel.bridge.OtelPropagator;
import io.micrometer.tracing.otel.bridge.OtelSpanCustomizer;
import io.micrometer.tracing.otel.bridge.OtelTracer;
import io.micrometer.tracing.otel.bridge.Slf4JEventListener;
import io.opentelemetry.api.OpenTelemetry;
import io.opentelemetry.api.trace.Tracer;
import io.opentelemetry.context.propagation.ContextPropagators;
import io.opentelemetry.sdk.resources.Resource;
import io.opentelemetry.sdk.trace.SdkTracerProvider;
import io.opentelemetry.sdk.trace.SpanLimits;
import io.opentelemetry.sdk.trace.export.BatchSpanProcessor;
import io.opentelemetry.sdk.trace.samplers.Sampler;
import java.util.List;
import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.aot.BeanInstanceSupplier;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.boot.micrometer.tracing.autoconfigure.TracingProperties;

/**
 * Bean definitions for {@link OpenTelemetryTracingAutoConfiguration}.
 */
@Generated
public class OpenTelemetryTracingAutoConfiguration__BeanDefinitions {
  /**
   * Get the bean instance supplier for 'org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration'.
   */
  private static BeanInstanceSupplier<OpenTelemetryTracingAutoConfiguration> getOpenTelemetryTracingAutoConfigurationInstanceSupplier(
      ) {
    return BeanInstanceSupplier.<OpenTelemetryTracingAutoConfiguration>forConstructor(TracingProperties.class, OpenTelemetryTracingProperties.class)
            .withGenerator((registeredBean, args) -> new OpenTelemetryTracingAutoConfiguration(args.get(0), args.get(1)));
  }

  /**
   * Get the bean definition for 'openTelemetryTracingAutoConfiguration'.
   */
  public static BeanDefinition getOpenTelemetryTracingAutoConfigurationBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OpenTelemetryTracingAutoConfiguration.class);
    beanDefinition.setInstanceSupplier(getOpenTelemetryTracingAutoConfigurationInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'otelSdkTracerProvider'.
   */
  private static BeanInstanceSupplier<SdkTracerProvider> getOtelSdkTracerProviderInstanceSupplier(
      ) {
    return BeanInstanceSupplier.<SdkTracerProvider>forFactoryMethod(OpenTelemetryTracingAutoConfiguration.class, "otelSdkTracerProvider", Resource.class, SpanProcessors.class, Sampler.class, ObjectProvider.class, SpanLimits.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration", OpenTelemetryTracingAutoConfiguration.class).otelSdkTracerProvider(args.get(0), args.get(1), args.get(2), args.get(3), args.get(4)));
  }

  /**
   * Get the bean definition for 'otelSdkTracerProvider'.
   */
  public static BeanDefinition getOtelSdkTracerProviderBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(SdkTracerProvider.class);
    beanDefinition.setDestroyMethodNames("close");
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration");
    beanDefinition.setInstanceSupplier(getOtelSdkTracerProviderInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'otelSpanLimits'.
   */
  private static BeanInstanceSupplier<SpanLimits> getOtelSpanLimitsInstanceSupplier() {
    return BeanInstanceSupplier.<SpanLimits>forFactoryMethod(OpenTelemetryTracingAutoConfiguration.class, "otelSpanLimits")
            .withGenerator((registeredBean) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration", OpenTelemetryTracingAutoConfiguration.class).otelSpanLimits());
  }

  /**
   * Get the bean definition for 'otelSpanLimits'.
   */
  public static BeanDefinition getOtelSpanLimitsBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(SpanLimits.class);
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration");
    beanDefinition.setInstanceSupplier(getOtelSpanLimitsInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'otelContextPropagators'.
   */
  private static BeanInstanceSupplier<ContextPropagators> getOtelContextPropagatorsInstanceSupplier(
      ) {
    return BeanInstanceSupplier.<ContextPropagators>forFactoryMethod(OpenTelemetryTracingAutoConfiguration.class, "otelContextPropagators", ObjectProvider.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration", OpenTelemetryTracingAutoConfiguration.class).otelContextPropagators(args.get(0)));
  }

  /**
   * Get the bean definition for 'otelContextPropagators'.
   */
  public static BeanDefinition getOtelContextPropagatorsBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(ContextPropagators.class);
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration");
    beanDefinition.setInstanceSupplier(getOtelContextPropagatorsInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'otelSampler'.
   */
  private static BeanInstanceSupplier<Sampler> getOtelSamplerInstanceSupplier() {
    return BeanInstanceSupplier.<Sampler>forFactoryMethod(OpenTelemetryTracingAutoConfiguration.class, "otelSampler")
            .withGenerator((registeredBean) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration", OpenTelemetryTracingAutoConfiguration.class).otelSampler());
  }

  /**
   * Get the bean definition for 'otelSampler'.
   */
  public static BeanDefinition getOtelSamplerBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(Sampler.class);
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration");
    beanDefinition.setInstanceSupplier(getOtelSamplerInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'spanProcessors'.
   */
  private static BeanInstanceSupplier<SpanProcessors> getSpanProcessorsInstanceSupplier() {
    return BeanInstanceSupplier.<SpanProcessors>forFactoryMethod(OpenTelemetryTracingAutoConfiguration.class, "spanProcessors", ObjectProvider.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration", OpenTelemetryTracingAutoConfiguration.class).spanProcessors(args.get(0)));
  }

  /**
   * Get the bean definition for 'spanProcessors'.
   */
  public static BeanDefinition getSpanProcessorsBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(SpanProcessors.class);
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration");
    beanDefinition.setInstanceSupplier(getSpanProcessorsInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'otelSpanProcessor'.
   */
  private static BeanInstanceSupplier<BatchSpanProcessor> getOtelSpanProcessorInstanceSupplier() {
    return BeanInstanceSupplier.<BatchSpanProcessor>forFactoryMethod(OpenTelemetryTracingAutoConfiguration.class, "otelSpanProcessor", SpanExporters.class, ObjectProvider.class, ObjectProvider.class, ObjectProvider.class, ObjectProvider.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration", OpenTelemetryTracingAutoConfiguration.class).otelSpanProcessor(args.get(0), args.get(1), args.get(2), args.get(3), args.get(4)));
  }

  /**
   * Get the bean definition for 'otelSpanProcessor'.
   */
  public static BeanDefinition getOtelSpanProcessorBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(BatchSpanProcessor.class);
    beanDefinition.setDestroyMethodNames("close");
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration");
    beanDefinition.setInstanceSupplier(getOtelSpanProcessorInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'spanExporters'.
   */
  private static BeanInstanceSupplier<SpanExporters> getSpanExportersInstanceSupplier() {
    return BeanInstanceSupplier.<SpanExporters>forFactoryMethod(OpenTelemetryTracingAutoConfiguration.class, "spanExporters", ObjectProvider.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration", OpenTelemetryTracingAutoConfiguration.class).spanExporters(args.get(0)));
  }

  /**
   * Get the bean definition for 'spanExporters'.
   */
  public static BeanDefinition getSpanExportersBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(SpanExporters.class);
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration");
    beanDefinition.setInstanceSupplier(getSpanExportersInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'otelTracer'.
   */
  private static BeanInstanceSupplier<Tracer> getOtelTracerInstanceSupplier() {
    return BeanInstanceSupplier.<Tracer>forFactoryMethod(OpenTelemetryTracingAutoConfiguration.class, "otelTracer", OpenTelemetry.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration", OpenTelemetryTracingAutoConfiguration.class).otelTracer(args.get(0)));
  }

  /**
   * Get the bean definition for 'otelTracer'.
   */
  public static BeanDefinition getOtelTracerBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(Tracer.class);
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration");
    beanDefinition.setInstanceSupplier(getOtelTracerInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'micrometerOtelTracer'.
   */
  private static BeanInstanceSupplier<OtelTracer> getMicrometerOtelTracerInstanceSupplier() {
    return BeanInstanceSupplier.<OtelTracer>forFactoryMethod(OpenTelemetryTracingAutoConfiguration.class, "micrometerOtelTracer", Tracer.class, OtelTracer.EventPublisher.class, OtelCurrentTraceContext.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration", OpenTelemetryTracingAutoConfiguration.class).micrometerOtelTracer(args.get(0), args.get(1), args.get(2)));
  }

  /**
   * Get the bean definition for 'micrometerOtelTracer'.
   */
  public static BeanDefinition getMicrometerOtelTracerBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OtelTracer.class);
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration");
    beanDefinition.setInstanceSupplier(getMicrometerOtelTracerInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'otelPropagator'.
   */
  private static BeanInstanceSupplier<OtelPropagator> getOtelPropagatorInstanceSupplier() {
    return BeanInstanceSupplier.<OtelPropagator>forFactoryMethod(OpenTelemetryTracingAutoConfiguration.class, "otelPropagator", ContextPropagators.class, Tracer.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration", OpenTelemetryTracingAutoConfiguration.class).otelPropagator(args.get(0), args.get(1)));
  }

  /**
   * Get the bean definition for 'otelPropagator'.
   */
  public static BeanDefinition getOtelPropagatorBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OtelPropagator.class);
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration");
    beanDefinition.setInstanceSupplier(getOtelPropagatorInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'otelTracerEventPublisher'.
   */
  private static BeanInstanceSupplier<OtelTracer.EventPublisher> getOtelTracerEventPublisherInstanceSupplier(
      ) {
    return BeanInstanceSupplier.<OtelTracer.EventPublisher>forFactoryMethod(OpenTelemetryTracingAutoConfiguration.class, "otelTracerEventPublisher", List.class)
            .withGenerator((registeredBean, args) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration", OpenTelemetryTracingAutoConfiguration.class).otelTracerEventPublisher(args.get(0)));
  }

  /**
   * Get the bean definition for 'otelTracerEventPublisher'.
   */
  public static BeanDefinition getOtelTracerEventPublisherBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OtelTracer.EventPublisher.class);
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration");
    beanDefinition.setInstanceSupplier(getOtelTracerEventPublisherInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'otelCurrentTraceContext'.
   */
  private static BeanInstanceSupplier<OtelCurrentTraceContext> getOtelCurrentTraceContextInstanceSupplier(
      ) {
    return BeanInstanceSupplier.<OtelCurrentTraceContext>forFactoryMethod(OpenTelemetryTracingAutoConfiguration.class, "otelCurrentTraceContext")
            .withGenerator((registeredBean) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration", OpenTelemetryTracingAutoConfiguration.class).otelCurrentTraceContext());
  }

  /**
   * Get the bean definition for 'otelCurrentTraceContext'.
   */
  public static BeanDefinition getOtelCurrentTraceContextBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OtelCurrentTraceContext.class);
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration");
    beanDefinition.setInstanceSupplier(getOtelCurrentTraceContextInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'otelSlf4JEventListener'.
   */
  private static BeanInstanceSupplier<Slf4JEventListener> getOtelSlfJEventListenerInstanceSupplier(
      ) {
    return BeanInstanceSupplier.<Slf4JEventListener>forFactoryMethod(OpenTelemetryTracingAutoConfiguration.class, "otelSlf4JEventListener")
            .withGenerator((registeredBean) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration", OpenTelemetryTracingAutoConfiguration.class).otelSlf4JEventListener());
  }

  /**
   * Get the bean definition for 'otelSlf4JEventListener'.
   */
  public static BeanDefinition getOtelSlfJEventListenerBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(Slf4JEventListener.class);
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration");
    beanDefinition.setInstanceSupplier(getOtelSlfJEventListenerInstanceSupplier());
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'otelSpanCustomizer'.
   */
  private static BeanInstanceSupplier<OtelSpanCustomizer> getOtelSpanCustomizerInstanceSupplier() {
    return BeanInstanceSupplier.<OtelSpanCustomizer>forFactoryMethod(OpenTelemetryTracingAutoConfiguration.class, "otelSpanCustomizer")
            .withGenerator((registeredBean) -> registeredBean.getBeanFactory().getBean("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration", OpenTelemetryTracingAutoConfiguration.class).otelSpanCustomizer());
  }

  /**
   * Get the bean definition for 'otelSpanCustomizer'.
   */
  public static BeanDefinition getOtelSpanCustomizerBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(OtelSpanCustomizer.class);
    beanDefinition.setFactoryBeanName("org.springframework.boot.micrometer.tracing.opentelemetry.autoconfigure.OpenTelemetryTracingAutoConfiguration");
    beanDefinition.setInstanceSupplier(getOtelSpanCustomizerInstanceSupplier());
    return beanDefinition;
  }
}
