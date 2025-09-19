package org.mockito.internal.runners.util;

import java.lang.reflect.Method;
import org.junit.Test;

public class TestMethodsFinder {
   private TestMethodsFinder() {
   }

   public static boolean hasTestMethods(Class<?> var0) {
      Method[] var3 = var0.getMethods();
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         if (var3[var1].isAnnotationPresent(Test.class)) {
            return true;
         }
      }

      return false;
   }
}
