package org.mockito.plugins;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public interface MemberAccessor {
   Object get(Field var1, Object var2) throws IllegalAccessException;

   Object invoke(Method var1, Object var2, Object... var3) throws InvocationTargetException, IllegalAccessException;

   Object newInstance(Constructor<?> var1, OnConstruction var2, Object... var3) throws InstantiationException, InvocationTargetException, IllegalAccessException;

   Object newInstance(Constructor<?> var1, Object... var2) throws InstantiationException, InvocationTargetException, IllegalAccessException;

   void set(Field var1, Object var2, Object var3) throws IllegalAccessException;

   public interface ConstructionDispatcher {
      Object newInstance() throws InstantiationException, InvocationTargetException, IllegalAccessException;
   }

   public interface OnConstruction {
      Object invoke(ConstructionDispatcher var1) throws InstantiationException, InvocationTargetException, IllegalAccessException;
   }
}
