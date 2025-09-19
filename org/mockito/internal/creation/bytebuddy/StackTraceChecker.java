package org.mockito.internal.creation.bytebuddy;

import java.util.function.Predicate;

class StackTraceChecker implements Predicate<Class<?>> {
   public boolean test(Class<?> var1) {
      StackTraceElement[] var5 = Thread.currentThread().getStackTrace();

      for(int var2 = 1; var2 < var5.length - 1; ++var2) {
         if (!var5[var2].getClassName().startsWith("org.mockito.internal.")) {
            int var3 = var2 + 1;
            if (var5[var3].getMethodName().startsWith("<init>")) {
               boolean var4;
               try {
                  if (var5[var3].getClassName().equals(var1.getName())) {
                     break;
                  }

                  var4 = var1.isAssignableFrom(Class.forName(var5[var3].getClassName(), false, var1.getClassLoader()));
               } catch (ClassNotFoundException var6) {
                  break;
               }

               if (var4) {
                  return true;
               }
               break;
            }
         }
      }

      return false;
   }
}
