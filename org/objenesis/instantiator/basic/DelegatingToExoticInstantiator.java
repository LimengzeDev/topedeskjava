package org.objenesis.instantiator.basic;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;

public abstract class DelegatingToExoticInstantiator<T> implements ObjectInstantiator<T> {
   private final ObjectInstantiator<T> wrapped;

   protected DelegatingToExoticInstantiator(String var1, Class<T> var2) {
      this.wrapped = this.instantiator(var1, var2, this.instantiatorConstructor(var1, this.instantiatorClass(var1)));
   }

   private ObjectInstantiator<T> instantiator(String var1, Class<T> var2, Constructor<ObjectInstantiator<T>> var3) {
      Object var7;
      try {
         ObjectInstantiator var9 = (ObjectInstantiator)var3.newInstance(var2);
         return var9;
      } catch (InstantiationException var4) {
         var7 = var4;
      } catch (IllegalAccessException var5) {
         var7 = var5;
      } catch (InvocationTargetException var6) {
         var7 = var6;
      }

      StringBuilder var8 = new StringBuilder();
      var8.append("Failed to call constructor of ");
      var8.append(var1);
      throw new RuntimeException(var8.toString(), (Throwable)var7);
   }

   private Class<ObjectInstantiator<T>> instantiatorClass(String var1) {
      try {
         Class var5 = Class.forName(var1);
         return var5;
      } catch (ClassNotFoundException var3) {
         StringBuilder var4 = new StringBuilder();
         var4.append(this.getClass().getSimpleName());
         var4.append(" now requires objenesis-exotic to be in the classpath");
         throw new ObjenesisException(var4.toString(), var3);
      }
   }

   private Constructor<ObjectInstantiator<T>> instantiatorConstructor(String var1, Class<ObjectInstantiator<T>> var2) {
      try {
         Constructor var6 = var2.getConstructor(Class.class);
         return var6;
      } catch (NoSuchMethodException var4) {
         StringBuilder var5 = new StringBuilder();
         var5.append("Try to find constructor taking a Class<T> in parameter on ");
         var5.append(var1);
         var5.append(" but can't find it");
         throw new ObjenesisException(var5.toString(), var4);
      }
   }

   public T newInstance() {
      return this.wrapped.newInstance();
   }
}
