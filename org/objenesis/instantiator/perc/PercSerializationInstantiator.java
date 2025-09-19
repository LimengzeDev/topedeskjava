package org.objenesis.instantiator.perc;

import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.instantiator.annotations.Instantiator;
import org.objenesis.instantiator.annotations.Typology;

@Instantiator(Typology.SERIALIZATION)
public class PercSerializationInstantiator<T> implements ObjectInstantiator<T> {
   private final Method newInstanceMethod;
   private final Object[] typeArgs;

   public PercSerializationInstantiator(Class<T> var1) {
      Class var2;
      for(var2 = var1; Serializable.class.isAssignableFrom(var2); var2 = var2.getSuperclass()) {
      }

      Object var8;
      try {
         Method var3 = ObjectInputStream.class.getDeclaredMethod("noArgConstruct", Class.class, Object.class, Class.forName("COM.newmonics.PercClassLoader.Method"));
         this.newInstanceMethod = var3;
         var3.setAccessible(true);
         Object var9 = Class.forName("COM.newmonics.PercClassLoader.PercClass").getDeclaredMethod("getPercClass", Class.class).invoke((Object)null, var2);
         this.typeArgs = new Object[]{var2, var1, var9.getClass().getDeclaredMethod("findMethod", String.class).invoke(var9, "<init>()V")};
         return;
      } catch (ClassNotFoundException var4) {
         var8 = var4;
      } catch (NoSuchMethodException var5) {
         var8 = var5;
      } catch (IllegalAccessException var6) {
         var8 = var6;
      } catch (InvocationTargetException var7) {
         var8 = var7;
      }

      throw new ObjenesisException((Throwable)var8);
   }

   public T newInstance() {
      Object var1;
      try {
         var1 = this.newInstanceMethod.invoke((Object)null, this.typeArgs);
         return var1;
      } catch (IllegalAccessException var2) {
         var1 = var2;
      } catch (InvocationTargetException var3) {
         var1 = var3;
      }

      throw new ObjenesisException((Throwable)var1);
   }
}
