package org.objenesis.instantiator.android;

import java.io.ObjectStreamClass;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.instantiator.annotations.Instantiator;
import org.objenesis.instantiator.annotations.Typology;

@Instantiator(Typology.STANDARD)
public class Android17Instantiator<T> implements ObjectInstantiator<T> {
   private final Method newInstanceMethod;
   private final Integer objectConstructorId;
   private final Class<T> type;

   public Android17Instantiator(Class<T> var1) {
      this.type = var1;
      this.newInstanceMethod = getNewInstanceMethod();
      this.objectConstructorId = findConstructorIdForJavaLangObjectConstructor();
   }

   private static Integer findConstructorIdForJavaLangObjectConstructor() {
      Object var0;
      try {
         Method var5 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
         var5.setAccessible(true);
         Integer var6 = (Integer)var5.invoke((Object)null, Object.class);
         return var6;
      } catch (RuntimeException var1) {
         var0 = var1;
      } catch (NoSuchMethodException var2) {
         var0 = var2;
      } catch (InvocationTargetException var3) {
         var0 = var3;
      } catch (IllegalAccessException var4) {
         var0 = var4;
      }

      throw new ObjenesisException((Throwable)var0);
   }

   private static Method getNewInstanceMethod() {
      Object var0;
      try {
         Method var3 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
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
         Object var3 = var1.cast(this.newInstanceMethod.invoke((Object)null, var1, this.objectConstructorId));
         return var3;
      } catch (Exception var2) {
         throw new ObjenesisException(var2);
      }
   }
}
