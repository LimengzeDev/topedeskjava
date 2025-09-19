package org.objenesis.instantiator.basic;

import java.lang.reflect.Constructor;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.instantiator.annotations.Instantiator;
import org.objenesis.instantiator.annotations.Typology;

@Instantiator(Typology.NOT_COMPLIANT)
public class ConstructorInstantiator<T> implements ObjectInstantiator<T> {
   protected Constructor<T> constructor;

   public ConstructorInstantiator(Class<T> var1) {
      try {
         Class[] var2 = (Class[])null;
         this.constructor = var1.getDeclaredConstructor((Class[])null);
      } catch (Exception var3) {
         throw new ObjenesisException(var3);
      }
   }

   public T newInstance() {
      try {
         Constructor var1 = this.constructor;
         Object[] var2 = (Object[])null;
         Object var4 = var1.newInstance((Object[])null);
         return var4;
      } catch (Exception var3) {
         throw new ObjenesisException(var3);
      }
   }
}
