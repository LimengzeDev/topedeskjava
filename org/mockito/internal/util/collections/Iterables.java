package org.mockito.internal.util.collections;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;

public final class Iterables {
   private Iterables() {
   }

   public static <T> T firstOf(Iterable<T> var0) {
      Iterator var1 = var0.iterator();
      if (var1.hasNext()) {
         return var1.next();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot provide 1st element from empty iterable: ");
         var2.append(var0);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public static <T> Iterable<T> toIterable(Enumeration<T> var0) {
      ArrayList var1 = new ArrayList();

      while(var0.hasMoreElements()) {
         var1.add(var0.nextElement());
      }

      return var1;
   }
}
