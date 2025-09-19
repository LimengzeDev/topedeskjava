package org.mockito.internal.runners.util;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import org.mockito.internal.runners.InternalRunner;

public class RunnerProvider {
   public InternalRunner newInstance(String var1, Object... var2) throws Exception {
      Constructor var7;
      try {
         Class var3 = Class.forName(var1);
         if (var3.getConstructors().length != 1) {
            StringBuilder var10 = new StringBuilder();
            var10.append("Expected ");
            var10.append(var1);
            var10.append(" to have exactly one constructor.");
            IllegalArgumentException var9 = new IllegalArgumentException(var10.toString());
            throw var9;
         }

         var7 = var3.getConstructors()[0];
      } catch (Exception var6) {
         throw new RuntimeException(var6);
      }

      try {
         InternalRunner var8 = (InternalRunner)var7.newInstance(var2);
         return var8;
      } catch (InvocationTargetException var4) {
         throw var4;
      } catch (Exception var5) {
         throw new RuntimeException(var5);
      }
   }
}
