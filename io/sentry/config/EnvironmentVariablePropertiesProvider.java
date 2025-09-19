package io.sentry.config;

import io.sentry.util.StringUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

final class EnvironmentVariablePropertiesProvider implements PropertiesProvider {
   private static final String PREFIX = "SENTRY";

   private String propertyToEnvironmentVariableName(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("SENTRY_");
      var2.append(var1.replace(".", "_").replace("-", "_").toUpperCase(Locale.ROOT));
      return var2.toString();
   }

   // $FF: synthetic method
   public Boolean getBooleanProperty(String var1) {
      return PropertiesProvider$-CC.$default$getBooleanProperty(this, var1);
   }

   // $FF: synthetic method
   public Double getDoubleProperty(String var1) {
      return PropertiesProvider$-CC.$default$getDoubleProperty(this, var1);
   }

   // $FF: synthetic method
   public List getList(String var1) {
      return PropertiesProvider$-CC.$default$getList(this, var1);
   }

   // $FF: synthetic method
   public Long getLongProperty(String var1) {
      return PropertiesProvider$-CC.$default$getLongProperty(this, var1);
   }

   public Map<String, String> getMap(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.propertyToEnvironmentVariableName(var1));
      var2.append("_");
      String var4 = var2.toString();
      ConcurrentHashMap var7 = new ConcurrentHashMap();
      Iterator var3 = System.getenv().entrySet().iterator();

      while(var3.hasNext()) {
         Map.Entry var5 = (Map.Entry)var3.next();
         var1 = (String)var5.getKey();
         if (var1.startsWith(var4)) {
            String var6 = StringUtils.removeSurrounding((String)var5.getValue(), "\"");
            if (var6 != null) {
               var7.put(var1.substring(var4.length()).toLowerCase(Locale.ROOT), var6);
            }
         }
      }

      return var7;
   }

   public String getProperty(String var1) {
      return StringUtils.removeSurrounding(System.getenv(this.propertyToEnvironmentVariableName(var1)), "\"");
   }

   // $FF: synthetic method
   public String getProperty(String var1, String var2) {
      return PropertiesProvider$-CC.$default$getProperty(this, var1, var2);
   }
}
