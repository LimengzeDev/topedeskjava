package io.sentry;

import java.util.Iterator;
import java.util.Objects;

// $FF: synthetic class
public final class Baggage$$ExternalSyntheticBackport0 {
   // $FF: synthetic method
   public static String m(CharSequence var0, Iterable var1) {
      Objects.requireNonNull(var0, "delimiter");
      StringBuilder var2 = new StringBuilder();
      Iterator var3 = var1.iterator();
      if (var3.hasNext()) {
         while(true) {
            var2.append((CharSequence)var3.next());
            if (!var3.hasNext()) {
               break;
            }

            var2.append(var0);
         }
      }

      return var2.toString();
   }
}
