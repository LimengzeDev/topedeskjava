package org.mockito.internal.matchers;

import java.lang.reflect.Array;

public final class Equality {
   private Equality() {
   }

   static boolean areArrayElementsEqual(Object var0, Object var1) {
      for(int var2 = 0; var2 < Array.getLength(var0); ++var2) {
         if (!areEqual(Array.get(var0, var2), Array.get(var1, var2))) {
            return false;
         }
      }

      return true;
   }

   static boolean areArrayLengthsEqual(Object var0, Object var1) {
      boolean var2;
      if (Array.getLength(var0) == Array.getLength(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   static boolean areArraysEqual(Object var0, Object var1) {
      boolean var2;
      if (areArrayLengthsEqual(var0, var1) && areArrayElementsEqual(var0, var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static boolean areEqual(Object var0, Object var1) {
      boolean var2 = true;
      if (var0 == var1) {
         return true;
      } else if (var0 != null && var1 != null) {
         if (!isArray(var0)) {
            return var0.equals(var1);
         } else {
            if (!isArray(var1) || !areArraysEqual(var0, var1)) {
               var2 = false;
            }

            return var2;
         }
      } else {
         return false;
      }
   }

   static boolean isArray(Object var0) {
      return var0.getClass().isArray();
   }
}
