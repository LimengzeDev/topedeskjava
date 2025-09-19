package org.mockito.internal.configuration;

import org.mockito.configuration.IMockitoConfiguration;
import org.mockito.exceptions.misusing.MockitoConfigurationException;

public class ClassPathLoader {
   public static final String MOCKITO_CONFIGURATION_CLASS_NAME = "org.mockito.configuration.MockitoConfiguration";

   public IMockitoConfiguration loadConfiguration() {
      Class var1;
      try {
         var1 = Class.forName("org.mockito.configuration.MockitoConfiguration");
      } catch (ClassNotFoundException var6) {
         return null;
      }

      try {
         IMockitoConfiguration var7 = (IMockitoConfiguration)var1.getDeclaredConstructor().newInstance();
         return var7;
      } catch (ClassCastException var4) {
         String var2 = IMockitoConfiguration.class.getName();
         StringBuilder var3 = new StringBuilder();
         var3.append("MockitoConfiguration class must implement ");
         var3.append(var2);
         var3.append(" interface.");
         throw new MockitoConfigurationException(var3.toString(), var4);
      } catch (Exception var5) {
         throw new MockitoConfigurationException("Unable to instantiate org.mockito.configuration.MockitoConfiguration class. Does it have a safe, no-arg constructor?", var5);
      }
   }
}
