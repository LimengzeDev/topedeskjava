package net.bytebuddy.utility;

import java.lang.reflect.Constructor;
import java.util.Comparator;

public enum ConstructorComparator implements Comparator<Constructor<?>> {
   private static final ConstructorComparator[] $VALUES;
   INSTANCE;

   static {
      ConstructorComparator var0 = new ConstructorComparator("INSTANCE", 0);
      INSTANCE = var0;
      $VALUES = new ConstructorComparator[]{var0};
   }

   public int compare(Constructor<?> var1, Constructor<?> var2) {
      if (var1 == var2) {
         return 0;
      } else {
         int var3 = var1.getName().compareTo(var2.getName());
         if (var3 == 0) {
            Class[] var5 = var1.getParameterTypes();
            Class[] var6 = var2.getParameterTypes();
            if (var5.length < var6.length) {
               return -1;
            } else if (var5.length > var6.length) {
               return 1;
            } else {
               for(var3 = 0; var3 < var5.length; ++var3) {
                  int var4 = var5[var3].getName().compareTo(var6[var3].getName());
                  if (var4 != 0) {
                     return var4;
                  }
               }

               return 0;
            }
         } else {
            return var3;
         }
      }
   }
}
