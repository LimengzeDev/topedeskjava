package org.mockito.internal.util.reflection;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.plugins.MemberAccessor;

public class LenientCopyTool {
   MemberAccessor accessor = Plugins.getMemberAccessor();

   private <T> void copy(T var1, T var2, Class<?> var3) {
      while(var3 != Object.class) {
         this.copyValues(var1, var2, var3);
         var3 = var3.getSuperclass();
      }

   }

   private <T> void copyValues(T var1, T var2, Class<?> var3) {
      Field[] var10 = var3.getDeclaredFields();
      int var5 = var10.length;

      for(int var4 = 0; var4 < var5; ++var4) {
         Field var6 = var10[var4];
         if (!Modifier.isStatic(var6.getModifiers())) {
            try {
               Object var7 = this.accessor.get(var6, var1);
               this.accessor.set(var6, var2, var7);
            } finally {
               continue;
            }
         }
      }

   }

   public <T> void copyToMock(T var1, T var2) {
      this.copy(var1, var2, var1.getClass());
   }

   public <T> void copyToRealObject(T var1, T var2) {
      this.copy(var1, var2, var1.getClass());
   }
}
