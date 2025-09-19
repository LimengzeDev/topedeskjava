package io.sentry.util;

import java.net.URI;
import java.util.Iterator;
import java.util.List;

public final class PropagationTargetsUtils {
   public static boolean contain(List<String> var0, String var1) {
      if (var0.isEmpty()) {
         return false;
      } else {
         Iterator var5 = var0.iterator();

         while(var5.hasNext()) {
            String var3 = (String)var5.next();
            if (var1.contains(var3)) {
               return true;
            }

            boolean var2;
            try {
               var2 = var1.matches(var3);
            } catch (Exception var4) {
               continue;
            }

            if (var2) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean contain(List<String> var0, URI var1) {
      return contain(var0, var1.toString());
   }
}
