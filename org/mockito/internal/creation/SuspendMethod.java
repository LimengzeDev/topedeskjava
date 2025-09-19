package org.mockito.internal.creation;

import java.util.Arrays;

public final class SuspendMethod {
   private static final String KOTLIN_CONTINUATION = "kotlin.coroutines.Continuation";
   private static final String KOTLIN_EXPERIMENTAL_CONTINUATION = "kotlin.coroutines.experimental.Continuation";

   private SuspendMethod() {
   }

   private static boolean isContinuationType(Class<?> var0) {
      String var2 = var0.getName();
      boolean var1;
      if (!var2.equals("kotlin.coroutines.Continuation") && !var2.equals("kotlin.coroutines.experimental.Continuation")) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static Class<?>[] trimSuspendParameterTypes(Class<?>[] var0) {
      int var1 = var0.length;
      Class[] var2 = var0;
      if (var1 > 0) {
         --var1;
         var2 = var0;
         if (isContinuationType(var0[var1])) {
            var2 = (Class[])Arrays.copyOf(var0, var1);
         }
      }

      return var2;
   }
}
