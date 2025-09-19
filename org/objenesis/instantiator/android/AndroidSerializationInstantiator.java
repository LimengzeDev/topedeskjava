package org.objenesis.instantiator.android;

import java.io.ObjectStreamClass;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.instantiator.annotations.Instantiator;
import org.objenesis.instantiator.annotations.Typology;

@Instantiator(Typology.SERIALIZATION)
public class AndroidSerializationInstantiator<T> implements ObjectInstantiator<T> {
   private final Method newInstanceMethod;
   private final ObjectStreamClass objectStreamClass;
   private final Class<T> type;

   public AndroidSerializationInstantiator(Class<T> var1) {
      this.type = var1;
      this.newInstanceMethod = getNewInstanceMethod();

      Method var2;
      try {
         var2 = ObjectStreamClass.class.getMethod("lookupAny", Class.class);
      } catch (NoSuchMethodException var5) {
         throw new ObjenesisException(var5);
      }

      Object var6;
      try {
         this.objectStreamClass = (ObjectStreamClass)var2.invoke((Object)null, var1);
         return;
      } catch (IllegalAccessException var3) {
         var6 = var3;
      } catch (InvocationTargetException var4) {
         var6 = var4;
      }

      throw new ObjenesisException((Throwable)var6);
   }

   private static Method getNewInstanceMethod() {
      Object var0;
      try {
         Method var3 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class);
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
      Object var1;
      try {
         Class var5 = this.type;
         var1 = var5.cast(this.newInstanceMethod.invoke(this.objectStreamClass, var5));
         return var1;
      } catch (IllegalAccessException var2) {
         var1 = var2;
      } catch (IllegalArgumentException var3) {
         var1 = var3;
      } catch (InvocationTargetException var4) {
         var1 = var4;
      }

      throw new ObjenesisException((Throwable)var1);
   }
}
