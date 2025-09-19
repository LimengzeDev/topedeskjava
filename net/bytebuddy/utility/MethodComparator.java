package net.bytebuddy.utility;

import java.lang.reflect.Method;
import java.util.Comparator;

public enum MethodComparator implements Comparator<Method> {
   private static final MethodComparator[] $VALUES;
   INSTANCE;

   static {
      MethodComparator var0 = new MethodComparator("INSTANCE", 0);
      INSTANCE = var0;
      $VALUES = new MethodComparator[]{var0};
   }

   public int compare(Method var1, Method var2) {
      int var3 = 0;
      if (var1 == var2) {
         return 0;
      } else {
         int var4 = var1.getName().compareTo(var2.getName());
         if (var4 == 0) {
            Class[] var6 = var1.getParameterTypes();
            Class[] var5 = var2.getParameterTypes();
            if (var6.length < var5.length) {
               return -1;
            } else if (var6.length > var5.length) {
               return 1;
            } else {
               while(var3 < var6.length) {
                  var4 = var6[var3].getName().compareTo(var5[var3].getName());
                  if (var4 != 0) {
                     return var4;
                  }

                  ++var3;
               }

               return var1.getReturnType().getName().compareTo(var2.getReturnType().getName());
            }
         } else {
            return var4;
         }
      }
   }
}
