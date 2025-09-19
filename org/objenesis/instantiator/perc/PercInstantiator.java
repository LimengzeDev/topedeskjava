package org.objenesis.instantiator.perc;

import java.io.ObjectInputStream;
import java.lang.reflect.Method;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.instantiator.annotations.Instantiator;
import org.objenesis.instantiator.annotations.Typology;

@Instantiator(Typology.STANDARD)
public class PercInstantiator<T> implements ObjectInstantiator<T> {
   private final Method newInstanceMethod;
   private final Object[] typeArgs;

   public PercInstantiator(Class<T> var1) {
      Object[] var2 = new Object[]{null, Boolean.FALSE};
      this.typeArgs = var2;
      var2[0] = var1;

      Object var5;
      try {
         Method var6 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Boolean.TYPE);
         this.newInstanceMethod = var6;
         var6.setAccessible(true);
         return;
      } catch (RuntimeException var3) {
         var5 = var3;
      } catch (NoSuchMethodException var4) {
         var5 = var4;
      }

      throw new ObjenesisException((Throwable)var5);
   }

   public T newInstance() {
      try {
         Object var1 = this.newInstanceMethod.invoke((Object)null, this.typeArgs);
         return var1;
      } catch (Exception var2) {
         throw new ObjenesisException(var2);
      }
   }
}
