package org.mockito.internal.util.reflection;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public final class GenericTypeExtractor {
   private GenericTypeExtractor() {
   }

   private static Class<?> extractGeneric(Type var0) {
      if (var0 instanceof ParameterizedType) {
         Type[] var1 = ((ParameterizedType)var0).getActualTypeArguments();
         if (var1.length > 0 && var1[0] instanceof Class) {
            return (Class)var1[0];
         }
      }

      return Object.class;
   }

   private static Type findGenericInterface(Class<?> var0, Class<?> var1) {
      for(int var2 = 0; var2 < var0.getInterfaces().length; ++var2) {
         Class var3 = var0.getInterfaces()[var2];
         if (var3 == var1) {
            return var0.getGenericInterfaces()[var2];
         }

         Type var4 = findGenericInterface(var3, var1);
         if (var4 != null) {
            return var4;
         }
      }

      return null;
   }

   public static Class<?> genericTypeOf(Class<?> var0, Class<?> var1, Class<?> var2) {
      while(var0 != Object.class) {
         if (var0.getSuperclass() == var1) {
            return extractGeneric(var0.getGenericSuperclass());
         }

         Type var3 = findGenericInterface(var0, var2);
         if (var3 != null) {
            return extractGeneric(var3);
         }

         var0 = var0.getSuperclass();
      }

      return Object.class;
   }
}
