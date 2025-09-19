package org.mockito.internal.configuration;

import java.io.Serializable;
import org.mockito.configuration.DefaultMockitoConfiguration;
import org.mockito.configuration.IMockitoConfiguration;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.plugins.AnnotationEngine;
import org.mockito.stubbing.Answer;

public class GlobalConfiguration implements IMockitoConfiguration, Serializable {
   private static final ThreadLocal<IMockitoConfiguration> GLOBAL_CONFIGURATION = new ThreadLocal();
   private static final long serialVersionUID = -2860353062105505938L;

   public GlobalConfiguration() {
      ThreadLocal var1 = GLOBAL_CONFIGURATION;
      if (var1.get() == null) {
         var1.set(this.createConfig());
      }

   }

   private IMockitoConfiguration createConfig() {
      DefaultMockitoConfiguration var1 = new DefaultMockitoConfiguration();
      IMockitoConfiguration var2 = (new ClassPathLoader()).loadConfiguration();
      return (IMockitoConfiguration)(var2 != null ? var2 : var1);
   }

   public static void validate() {
      new GlobalConfiguration();
   }

   public boolean cleansStackTrace() {
      return ((IMockitoConfiguration)GLOBAL_CONFIGURATION.get()).cleansStackTrace();
   }

   public boolean enableClassCache() {
      return ((IMockitoConfiguration)GLOBAL_CONFIGURATION.get()).enableClassCache();
   }

   public Answer<Object> getDefaultAnswer() {
      return ((IMockitoConfiguration)GLOBAL_CONFIGURATION.get()).getDefaultAnswer();
   }

   IMockitoConfiguration getIt() {
      return (IMockitoConfiguration)GLOBAL_CONFIGURATION.get();
   }

   public AnnotationEngine tryGetPluginAnnotationEngine() {
      return Plugins.getAnnotationEngine();
   }
}
