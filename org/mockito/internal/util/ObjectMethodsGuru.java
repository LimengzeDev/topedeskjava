package org.mockito.internal.util;

import java.lang.reflect.Method;
import org.mockito.internal.creation.DelegatingMethod;

public class ObjectMethodsGuru {
   private ObjectMethodsGuru() {
   }

   public static boolean isCompareToMethod(Method var0) {
      boolean var2 = Comparable.class.isAssignableFrom(var0.getDeclaringClass());
      boolean var1 = true;
      if (!var2 || !"compareTo".equals(var0.getName()) || var0.getParameterTypes().length != 1 || var0.getParameterTypes()[0] != var0.getDeclaringClass()) {
         var1 = false;
      }

      return var1;
   }

   public static boolean isToStringMethod(Method var0) {
      DelegatingMethod var2 = new DelegatingMethod(var0);
      boolean var1;
      if (var2.getReturnType() == String.class && var2.getParameterTypes().length == 0 && "toString".equals(var2.getName())) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
