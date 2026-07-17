package com.example.aototelrepro;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link AotOtelReproApplication}.
 */
@Generated
public class AotOtelReproApplication__BeanDefinitions {
  /**
   * Get the bean definition for 'aotOtelReproApplication'.
   */
  public static BeanDefinition getAotOtelReproApplicationBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(AotOtelReproApplication.class);
    beanDefinition.setInstanceSupplier(AotOtelReproApplication::new);
    return beanDefinition;
  }
}
