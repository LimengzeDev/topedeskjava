package io.sentry.config;

import io.sentry.util.Objects;
import io.sentry.util.StringUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;

abstract class AbstractPropertiesProvider implements PropertiesProvider {
   private final String prefix;
   private final Properties properties;

   protected AbstractPropertiesProvider(String var1, Properties var2) {
      this.prefix = (String)Objects.requireNonNull(var1, "prefix is required");
      this.properties = (Properties)Objects.requireNonNull(var2, "properties are required");
   }

   protected AbstractPropertiesProvider(Properties var1) {
      this("", var1);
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
      var2.append(this.prefix);
      var2.append(var1);
      var2.append(".");
      var1 = var2.toString();
      HashMap var6 = new HashMap();
      Iterator var3 = this.properties.entrySet().iterator();

      while(var3.hasNext()) {
         Map.Entry var5 = (Map.Entry)var3.next();
         if (var5.getKey() instanceof String && var5.getValue() instanceof String) {
            String var4 = (String)var5.getKey();
            if (var4.startsWith(var1)) {
               String var7 = StringUtils.removeSurrounding((String)var5.getValue(), "\"");
               var6.put(var4.substring(var1.length()), var7);
            }
         }
      }

      return var6;
   }

   public String getProperty(String var1) {
      Properties var3 = this.properties;
      StringBuilder var2 = new StringBuilder();
      var2.append(this.prefix);
      var2.append(var1);
      return StringUtils.removeSurrounding(var3.getProperty(var2.toString()), "\"");
   }

   // $FF: synthetic method
   public String getProperty(String var1, String var2) {
      return PropertiesProvider$-CC.$default$getProperty(this, var1, var2);
   }
}
