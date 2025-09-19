package org.objenesis.instantiator.sun;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.objenesis.ObjenesisException;

class SunReflectionFactoryHelper {
   private static Object createReflectionFactory(Class<?> var0) {
      Object var5;
      try {
         var5 = var0.getDeclaredMethod("getReflectionFactory").invoke((Object)null);
         return var5;
      } catch (NoSuchMethodException var1) {
         var5 = var1;
      } catch (IllegalAccessException var2) {
         var5 = var2;
      } catch (InvocationTargetException var3) {
         var5 = var3;
      } catch (IllegalArgumentException var4) {
         var5 = var4;
      }

      throw new ObjenesisException((Throwable)var5);
   }

   private static Method getNewConstructorForSerializationMethod(Class<?> var0) {
      try {
         Method var2 = var0.getDeclaredMethod("newConstructorForSerialization", Class.class, Constructor.class);
         return var2;
      } catch (NoSuchMethodException var1) {
         throw new ObjenesisException(var1);
      }
   }

   private static Class<?> getReflectionFactoryClass() {
      try {
         Class var0 = Class.forName("sun.reflect.ReflectionFactory");
         return var0;
      } catch (ClassNotFoundException var1) {
         throw new ObjenesisException(var1);
      }
   }

   public static <T> Constructor<T> newConstructorForSerialization(Class<T> var0, Constructor<?> var1) {
      Class var3 = getReflectionFactoryClass();
      Object var2 = createReflectionFactory(var3);
      Method var9 = getNewConstructorForSerializationMethod(var3);

      Object var7;
      try {
         Constructor var8 = (Constructor)var9.invoke(var2, var0, var1);
         return var8;
      } catch (IllegalArgumentException var4) {
         var7 = var4;
      } catch (IllegalAccessException var5) {
         var7 = var5;
      } catch (InvocationTargetException var6) {
         var7 = var6;
      }

      throw new ObjenesisException((Throwable)var7);
   }
}
