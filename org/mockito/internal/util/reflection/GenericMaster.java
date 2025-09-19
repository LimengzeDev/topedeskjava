package org.mockito.internal.util.reflection;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public class GenericMaster {
   public Class<?> getGenericType(Field var1) {
      Type var2 = var1.getGenericType();
      if (var2 instanceof ParameterizedType) {
         var2 = ((ParameterizedType)var2).getActualTypeArguments()[0];
         if (var2 instanceof Class) {
            return (Class)var2;
         }

         if (var2 instanceof ParameterizedType) {
            return (Class)((ParameterizedType)var2).getRawType();
         }
      }

      return Object.class;
   }
}
