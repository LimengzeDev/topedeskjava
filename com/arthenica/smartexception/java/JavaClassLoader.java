package com.arthenica.smartexception.java;

import com.arthenica.smartexception.ClassLoader;

public class JavaClassLoader implements ClassLoader {
   public Class<?> loadClass(String var1) {
      boolean var10001;
      java.lang.ClassLoader var2;
      Class var9;
      label50: {
         try {
            var2 = Thread.currentThread().getContextClassLoader();
         } catch (SecurityException | ClassNotFoundException var7) {
            var10001 = false;
            break label50;
         }

         if (var2 != null) {
            try {
               var9 = var2.loadClass(var1);
               return var9;
            } catch (SecurityException | ClassNotFoundException var6) {
               var10001 = false;
            }
         }
      }

      label51: {
         try {
            var2 = java.lang.ClassLoader.getSystemClassLoader();
         } catch (SecurityException | IllegalStateException | Error | ClassNotFoundException var5) {
            var10001 = false;
            break label51;
         }

         if (var2 != null) {
            try {
               var9 = var2.loadClass(var1);
               return var9;
            } catch (SecurityException | IllegalStateException | Error | ClassNotFoundException var4) {
               var10001 = false;
            }
         }
      }

      try {
         Class var8 = Class.forName(var1);
         return var8;
      } catch (LinkageError | ClassNotFoundException var3) {
         return null;
      }
   }
}
