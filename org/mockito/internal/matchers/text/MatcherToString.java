package org.mockito.internal.matchers.text;

import java.lang.reflect.Method;
import org.mockito.ArgumentMatcher;
import org.mockito.internal.util.ObjectMethodsGuru;
import org.mockito.internal.util.StringUtil;

final class MatcherToString {
   private MatcherToString() {
   }

   static String toString(ArgumentMatcher<?> var0) {
      for(Class var3 = var0.getClass(); var3 != Object.class; var3 = var3.getSuperclass()) {
         Method[] var4 = var3.getDeclaredMethods();
         int var2 = var4.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            if (ObjectMethodsGuru.isToStringMethod(var4[var1])) {
               return var0.toString();
            }
         }
      }

      Class var5 = var0.getClass();
      String var6;
      if (var5.isSynthetic()) {
         var6 = "";
      } else {
         var6 = var5.getSimpleName();
      }

      return StringUtil.decamelizeMatcherName(var6);
   }
}
