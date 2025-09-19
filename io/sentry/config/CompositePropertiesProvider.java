package io.sentry.config;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

final class CompositePropertiesProvider implements PropertiesProvider {
   private final List<PropertiesProvider> providers;

   public CompositePropertiesProvider(List<PropertiesProvider> var1) {
      this.providers = var1;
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
      ConcurrentHashMap var2 = new ConcurrentHashMap();
      Iterator var3 = this.providers.iterator();

      while(var3.hasNext()) {
         var2.putAll(((PropertiesProvider)var3.next()).getMap(var1));
      }

      return var2;
   }

   public String getProperty(String var1) {
      Iterator var2 = this.providers.iterator();

      String var3;
      do {
         if (!var2.hasNext()) {
            return null;
         }

         var3 = ((PropertiesProvider)var2.next()).getProperty(var1);
      } while(var3 == null);

      return var3;
   }

   // $FF: synthetic method
   public String getProperty(String var1, String var2) {
      return PropertiesProvider$-CC.$default$getProperty(this, var1, var2);
   }
}
