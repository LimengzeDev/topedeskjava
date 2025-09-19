package org.mockito.internal.util;

import java.util.Iterator;

public final class Checks {
   private Checks() {
   }

   public static <T extends Iterable<?>> T checkItemsNotNull(T var0, String var1) {
      checkNotNull(var0, var1);
      Iterator var3 = var0.iterator();

      while(var3.hasNext()) {
         Object var4 = var3.next();
         StringBuilder var2 = new StringBuilder();
         var2.append("item in ");
         var2.append(var1);
         checkNotNull(var4, var2.toString());
      }

      return var0;
   }

   public static <T> T checkNotNull(T var0, String var1) {
      return checkNotNull(var0, var1, (String)null);
   }

   public static <T> T checkNotNull(T var0, String var1, String var2) {
      if (var0 == null) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var1);
         var3.append(" should not be null");
         var1 = var3.toString();
         String var4 = var1;
         if (var2 != null) {
            var3 = new StringBuilder();
            var3.append(var1);
            var3.append(". ");
            var3.append(var2);
            var4 = var3.toString();
         }

         throw new IllegalArgumentException(var4);
      } else {
         return var0;
      }
   }
}
