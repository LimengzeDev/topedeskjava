package org.mockito.internal.reporting;

public final class Pluralizer {
   private Pluralizer() {
   }

   public static String pluralize(int var0) {
      String var1;
      if (var0 == 1) {
         var1 = "1 time";
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(var0);
         var2.append(" times");
         var1 = var2.toString();
      }

      return var1;
   }

   public static String were_exactly_x_interactions(int var0) {
      if (var0 == 1) {
         return "was exactly 1 interaction";
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("were exactly ");
         var1.append(var0);
         var1.append(" interactions");
         return var1.toString();
      }
   }
}
