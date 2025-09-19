package org.objenesis.instantiator.basic;

import java.io.ObjectStreamClass;
import java.lang.reflect.Method;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.instantiator.annotations.Instantiator;
import org.objenesis.instantiator.annotations.Typology;

@Instantiator(Typology.SERIALIZATION)
public class ObjectStreamClassInstantiator<T> implements ObjectInstantiator<T> {
   private static Method newInstanceMethod;
   private final ObjectStreamClass objStreamClass;

   public ObjectStreamClassInstantiator(Class<T> var1) {
      initialize();
      this.objStreamClass = ObjectStreamClass.lookup(var1);
   }

   private static void initialize() {
      if (newInstanceMethod == null) {
         Object var0;
         try {
            Method var3 = ObjectStreamClass.class.getDeclaredMethod("newInstance");
            newInstanceMethod = var3;
            var3.setAccessible(true);
            return;
         } catch (RuntimeException var1) {
            var0 = var1;
         } catch (NoSuchMethodException var2) {
            var0 = var2;
         }

         throw new ObjenesisException((Throwable)var0);
      }
   }

   public T newInstance() {
      try {
         Object var1 = newInstanceMethod.invoke(this.objStreamClass);
         return var1;
      } catch (Exception var2) {
         throw new ObjenesisException(var2);
      }
   }
}
