package org.objenesis.instantiator.sun;

import java.io.NotSerializableException;
import java.lang.reflect.Constructor;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.instantiator.SerializationInstantiatorHelper;
import org.objenesis.instantiator.annotations.Instantiator;
import org.objenesis.instantiator.annotations.Typology;

@Instantiator(Typology.SERIALIZATION)
public class SunReflectionFactorySerializationInstantiator<T> implements ObjectInstantiator<T> {
   private final Constructor<T> mungedConstructor;

   public SunReflectionFactorySerializationInstantiator(Class<T> var1) {
      Class var2 = SerializationInstantiatorHelper.getNonSerializableSuperClass(var1);

      Constructor var7;
      try {
         Class[] var3 = (Class[])null;
         var7 = var2.getDeclaredConstructor((Class[])null);
      } catch (NoSuchMethodException var4) {
         StringBuilder var6 = new StringBuilder();
         var6.append(var1);
         var6.append(" has no suitable superclass constructor");
         throw new ObjenesisException(new NotSerializableException(var6.toString()));
      }

      Constructor var5 = SunReflectionFactoryHelper.newConstructorForSerialization(var1, var7);
      this.mungedConstructor = var5;
      var5.setAccessible(true);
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
