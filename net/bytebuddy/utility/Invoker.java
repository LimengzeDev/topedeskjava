package net.bytebuddy.utility;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface Invoker {
   @MaybeNull
   Object invoke(Method var1, @MaybeNull Object var2, @MaybeNull Object[] var3) throws IllegalAccessException, InvocationTargetException;

   Object newInstance(Constructor<?> var1, Object[] var2) throws InstantiationException, IllegalAccessException, InvocationTargetException;
}
