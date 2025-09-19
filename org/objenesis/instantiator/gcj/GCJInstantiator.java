package org.objenesis.instantiator.gcj;

import java.lang.reflect.InvocationTargetException;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.annotations.Instantiator;
import org.objenesis.instantiator.annotations.Typology;

@Instantiator(Typology.STANDARD)
public class GCJInstantiator<T> extends GCJInstantiatorBase<T> {
   public GCJInstantiator(Class<T> var1) {
      super(var1);
   }

   public T newInstance() {
      Object var1;
      try {
         var1 = this.type.cast(newObjectMethod.invoke(dummyStream, this.type, Object.class));
         return var1;
      } catch (RuntimeException var2) {
         var1 = var2;
      } catch (IllegalAccessException var3) {
         var1 = var3;
      } catch (InvocationTargetException var4) {
         var1 = var4;
      }

      throw new ObjenesisException((Throwable)var1);
   }
}
