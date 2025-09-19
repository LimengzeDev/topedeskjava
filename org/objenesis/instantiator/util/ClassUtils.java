package org.objenesis.instantiator.util;

import org.objenesis.ObjenesisException;

public final class ClassUtils {
   private ClassUtils() {
   }

   public static String classNameToInternalClassName(String var0) {
      return var0.replace('.', '/');
   }

   public static String classNameToResource(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(classNameToInternalClassName(var0));
      var1.append(".class");
      return var1.toString();
   }

   public static <T> Class<T> getExistingClass(ClassLoader var0, String var1) {
      try {
         Class var3 = Class.forName(var1, true, var0);
         return var3;
      } catch (ClassNotFoundException var2) {
         return null;
      }
   }

   public static <T> T newInstance(Class<T> var0) {
      Object var3;
      try {
         var3 = var0.newInstance();
         return var3;
      } catch (InstantiationException var1) {
         var3 = var1;
      } catch (IllegalAccessException var2) {
         var3 = var2;
      }

      throw new ObjenesisException((Throwable)var3);
   }
}
