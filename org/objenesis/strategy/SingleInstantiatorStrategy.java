package org.objenesis.strategy;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;

public class SingleInstantiatorStrategy implements InstantiatorStrategy {
   private final Constructor<?> constructor;

   public <T extends ObjectInstantiator<?>> SingleInstantiatorStrategy(Class<T> var1) {
      try {
         this.constructor = var1.getConstructor(Class.class);
      } catch (NoSuchMethodException var2) {
         throw new ObjenesisException(var2);
      }
   }

   public <T> ObjectInstantiator<T> newInstantiatorOf(Class<T> var1) {
      Object var5;
      try {
         ObjectInstantiator var6 = (ObjectInstantiator)this.constructor.newInstance(var1);
         return var6;
      } catch (InstantiationException var2) {
         var5 = var2;
      } catch (IllegalAccessException var3) {
         var5 = var3;
      } catch (InvocationTargetException var4) {
         var5 = var4;
      }

      throw new ObjenesisException((Throwable)var5);
   }
}
