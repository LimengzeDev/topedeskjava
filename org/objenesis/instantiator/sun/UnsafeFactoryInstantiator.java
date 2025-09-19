package org.objenesis.instantiator.sun;

import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.instantiator.annotations.Instantiator;
import org.objenesis.instantiator.annotations.Typology;
import org.objenesis.instantiator.util.UnsafeUtils;
import sun.misc.Unsafe;

@Instantiator(Typology.STANDARD)
public class UnsafeFactoryInstantiator<T> implements ObjectInstantiator<T> {
   private final Class<T> type;
   private final Unsafe unsafe = UnsafeUtils.getUnsafe();

   public UnsafeFactoryInstantiator(Class<T> var1) {
      this.type = var1;
   }

   public T newInstance() {
      try {
         Class var1 = this.type;
         Object var3 = var1.cast(this.unsafe.allocateInstance(var1));
         return var3;
      } catch (InstantiationException var2) {
         throw new ObjenesisException(var2);
      }
   }
}
