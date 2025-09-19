package org.objenesis.instantiator.gcj;

import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.SerializationInstantiatorHelper;
import org.objenesis.instantiator.annotations.Instantiator;
import org.objenesis.instantiator.annotations.Typology;

@Instantiator(Typology.SERIALIZATION)
public class GCJSerializationInstantiator<T> extends GCJInstantiatorBase<T> {
   private final Class<? super T> superType;

   public GCJSerializationInstantiator(Class<T> var1) {
      super(var1);
      this.superType = SerializationInstantiatorHelper.getNonSerializableSuperClass(var1);
   }

   public T newInstance() {
      try {
         Object var1 = this.type.cast(newObjectMethod.invoke(dummyStream, this.type, this.superType));
         return var1;
      } catch (Exception var2) {
         throw new ObjenesisException(var2);
      }
   }
}
