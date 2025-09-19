package io.sentry.config;

import io.sentry.SystemOutLogger;
import java.util.ArrayList;
import java.util.Properties;

public final class PropertiesProviderFactory {
   public static PropertiesProvider create() {
      SystemOutLogger var1 = new SystemOutLogger();
      ArrayList var0 = new ArrayList();
      var0.add(new SystemPropertyPropertiesProvider());
      var0.add(new EnvironmentVariablePropertiesProvider());
      String var2 = System.getProperty("sentry.properties.file");
      Properties var4;
      if (var2 != null) {
         var4 = (new FilesystemPropertiesLoader(var2, var1)).load();
         if (var4 != null) {
            var0.add(new SimplePropertiesProvider(var4));
         }
      }

      var2 = System.getenv("SENTRY_PROPERTIES_FILE");
      if (var2 != null) {
         var4 = (new FilesystemPropertiesLoader(var2, var1)).load();
         if (var4 != null) {
            var0.add(new SimplePropertiesProvider(var4));
         }
      }

      var4 = (new ClasspathPropertiesLoader(var1)).load();
      if (var4 != null) {
         var0.add(new SimplePropertiesProvider(var4));
      }

      Properties var3 = (new FilesystemPropertiesLoader("sentry.properties", var1)).load();
      if (var3 != null) {
         var0.add(new SimplePropertiesProvider(var3));
      }

      return new CompositePropertiesProvider(var0);
   }
}
