package io.sentry.config;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

// $FF: synthetic class
public final class PropertiesProvider$-CC {
   public static Boolean $default$getBooleanProperty(PropertiesProvider var0, String var1) {
      String var2 = var0.getProperty(var1);
      Boolean var3;
      if (var2 != null) {
         var3 = Boolean.valueOf(var2);
      } else {
         var3 = null;
      }

      return var3;
   }

   public static Double $default$getDoubleProperty(PropertiesProvider var0, String var1) {
      String var3 = var0.getProperty(var1);
      Double var4;
      if (var3 != null) {
         try {
            var4 = Double.valueOf(var3);
            return var4;
         } catch (NumberFormatException var2) {
         }
      }

      var4 = null;
      return var4;
   }

   public static List $default$getList(PropertiesProvider var0, String var1) {
      String var2 = var0.getProperty(var1);
      List var3;
      if (var2 != null) {
         var3 = Arrays.asList(var2.split(","));
      } else {
         var3 = Collections.emptyList();
      }

      return var3;
   }

   public static Long $default$getLongProperty(PropertiesProvider var0, String var1) {
      String var3 = var0.getProperty(var1);
      Long var4;
      if (var3 != null) {
         try {
            var4 = Long.valueOf(var3);
            return var4;
         } catch (NumberFormatException var2) {
         }
      }

      var4 = null;
      return var4;
   }

   public static String $default$getProperty(PropertiesProvider var0, String var1, String var2) {
      String var3 = var0.getProperty(var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }
}
