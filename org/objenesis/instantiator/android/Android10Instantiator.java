package org.objenesis.instantiator.android;

import java.io.ObjectInputStream;
import java.lang.reflect.Method;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.instantiator.annotations.Instantiator;
import org.objenesis.instantiator.annotations.Typology;

@Instantiator(Typology.STANDARD)
public class Android10Instantiator<T> implements ObjectInstantiator<T> {
   private final Method newStaticMethod;
   private final Class<T> type;

   public Android10Instantiator(Class<T> var1) {
      this.type = var1;
      this.newStaticMethod = getNewStaticMethod();
   }

   private static Method getNewStaticMethod() {
      Object var0;
      try {
         Method var3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
         var3.setAccessible(true);
         return var3;
      } catch (RuntimeException var1) {
         var0 = var1;
      } catch (NoSuchMethodException var2) {
         var0 = var2;
      }

      throw new ObjenesisException((Throwable)var0);
   }

   public T newInstance() {
      try {
         Class var1 = this.type;
         Object var3 = var1.cast(this.newStaticMethod.invoke((Object)null, var1, Object.class));
         return var3;
      } catch (Exception var2) {
         throw new ObjenesisException(var2);
      }
   }
}
