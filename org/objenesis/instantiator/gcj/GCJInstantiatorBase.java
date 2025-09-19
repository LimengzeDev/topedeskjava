package org.objenesis.instantiator.gcj;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.lang.reflect.Method;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;

public abstract class GCJInstantiatorBase<T> implements ObjectInstantiator<T> {
   static ObjectInputStream dummyStream;
   static Method newObjectMethod;
   protected final Class<T> type;

   public GCJInstantiatorBase(Class<T> var1) {
      this.type = var1;
      initialize();
   }

   private static void initialize() {
      if (newObjectMethod == null) {
         Object var0;
         try {
            Method var4 = ObjectInputStream.class.getDeclaredMethod("newObject", Class.class, Class.class);
            newObjectMethod = var4;
            var4.setAccessible(true);
            DummyStream var5 = new DummyStream();
            dummyStream = var5;
            return;
         } catch (RuntimeException var1) {
            var0 = var1;
         } catch (NoSuchMethodException var2) {
            var0 = var2;
         } catch (IOException var3) {
            var0 = var3;
         }

         throw new ObjenesisException((Throwable)var0);
      }
   }

   public abstract T newInstance();

   private static class DummyStream extends ObjectInputStream {
      public DummyStream() throws IOException {
      }
   }
}
