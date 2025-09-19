package io.netty.handler.ssl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

final class ApplicationProtocolUtil {
   private static final int DEFAULT_LIST_SIZE = 2;

   private ApplicationProtocolUtil() {
   }

   static List<String> toList(int var0, Iterable<String> var1) {
      if (var1 == null) {
         return null;
      } else {
         ArrayList var2 = new ArrayList(var0);
         Iterator var4 = var1.iterator();

         while(var4.hasNext()) {
            String var3 = (String)var4.next();
            if (var3 == null || var3.isEmpty()) {
               throw new IllegalArgumentException("protocol cannot be null or empty");
            }

            var2.add(var3);
         }

         if (!var2.isEmpty()) {
            return var2;
         } else {
            throw new IllegalArgumentException("protocols cannot empty");
         }
      }
   }

   static List<String> toList(int var0, String... var1) {
      if (var1 == null) {
         return null;
      } else {
         ArrayList var3 = new ArrayList(var0);
         int var2 = var1.length;

         for(var0 = 0; var0 < var2; ++var0) {
            String var4 = var1[var0];
            if (var4 == null || var4.isEmpty()) {
               throw new IllegalArgumentException("protocol cannot be null or empty");
            }

            var3.add(var4);
         }

         if (!var3.isEmpty()) {
            return var3;
         } else {
            throw new IllegalArgumentException("protocols cannot empty");
         }
      }
   }

   static List<String> toList(Iterable<String> var0) {
      return toList(2, (Iterable)var0);
   }

   static List<String> toList(String... var0) {
      return toList(2, (String[])var0);
   }
}
