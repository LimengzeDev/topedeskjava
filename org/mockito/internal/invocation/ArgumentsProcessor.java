package org.mockito.internal.invocation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.mockito.ArgumentMatcher;
import org.mockito.internal.matchers.ArrayEquals;
import org.mockito.internal.matchers.Equals;

public final class ArgumentsProcessor {
   private ArgumentsProcessor() {
   }

   public static List<ArgumentMatcher> argumentsToMatchers(Object[] var0) {
      ArrayList var3 = new ArrayList(var0.length);
      int var2 = var0.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         Object var4 = var0[var1];
         if (var4 != null && var4.getClass().isArray()) {
            var3.add(new ArrayEquals(var4));
         } else {
            var3.add(new Equals(var4));
         }
      }

      return var3;
   }

   public static Object[] expandArgs(MockitoMethod var0, Object[] var1) {
      int var2 = var0.getParameterTypes().length;
      Object[] var3 = var1;
      if (var1 != null) {
         var3 = var1;
         if (var1.length > var2) {
            var3 = Arrays.copyOf(var1, var2);
         }
      }

      return expandVarArgs(var0.isVarArgs(), var3);
   }

   private static Object[] expandVarArgs(boolean var0, Object[] var1) {
      Object[] var4;
      if (!var0 || isNullOrEmpty(var1) || var1[var1.length - 1] != null && !var1[var1.length - 1].getClass().isArray()) {
         var4 = var1;
         if (var1 == null) {
            var4 = new Object[0];
         }

         return var4;
      } else {
         int var3 = var1.length - 1;
         if (var1[var3] == null) {
            var4 = new Object[]{null};
         } else {
            var4 = ArrayEquals.createObjectArray(var1[var3]);
         }

         int var2 = var4.length;
         Object[] var5 = new Object[var3 + var2];
         System.arraycopy(var1, 0, var5, 0, var3);
         System.arraycopy(var4, 0, var5, var3, var2);
         return var5;
      }
   }

   private static <T> boolean isNullOrEmpty(T[] var0) {
      boolean var1;
      if (var0 != null && var0.length != 0) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }
}
