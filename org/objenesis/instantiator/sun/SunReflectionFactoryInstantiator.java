package org.objenesis.instantiator.sun;

import java.lang.reflect.Constructor;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.instantiator.annotations.Instantiator;
import org.objenesis.instantiator.annotations.Typology;

@Instantiator(Typology.STANDARD)
public class SunReflectionFactoryInstantiator<T> implements ObjectInstantiator<T> {
   private final Constructor<T> mungedConstructor;

   public SunReflectionFactoryInstantiator(Class<T> var1) {
      Constructor var2 = SunReflectionFactoryHelper.newConstructorForSerialization(var1, getJavaLangObjectConstructor());
      this.mungedConstructor = var2;
      var2.setAccessible(true);
   }

   private static Constructor<Object> getJavaLangObjectConstructor() {
      try {
         Class[] var0 = (Class[])null;
         Constructor var2 = Object.class.getConstructor((Class[])null);
         return var2;
      } catch (NoSuchMethodException var1) {
         throw new ObjenesisException(var1);
      }
   }

   public T newInstance() {
      try {
         Constructor var1 = this.mungedConstructor;
         Object[] var2 = (Object[])null;
         Object var4 = var1.newInstance((Object[])null);
         return var4;
      } catch (Exception var3) {
         throw new ObjenesisException(var3);
      }
   }
}
