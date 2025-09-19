package org.mockito.internal.creation.proxy;

import java.io.Serializable;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.mockito.internal.invocation.RealMethod;

class MethodHandleProxy implements ProxyRealMethod {
   private final MethodHandles.Lookup lookup = MethodHandles.lookup();

   MethodHandleProxy() throws Throwable {
   }

   public RealMethod resolve(Object var1, Method var2, Object[] var3) {
      try {
         MethodHandleRealMethod var6 = new MethodHandleRealMethod(this.lookup.findSpecial(var2.getDeclaringClass(), var2.getName(), MethodType.methodType(var2.getReturnType(), var2.getParameterTypes()), var2.getDeclaringClass()).bindTo(var1), var3, (MethodHandleProxy$MethodHandleRealMethod-IA)null);
         return var6;
      } finally {
         ;
      }
   }

   static class LegacyVersion implements ProxyRealMethod {
      private final Constructor<MethodHandles.Lookup> constructor;

      LegacyVersion() throws Throwable {
         try {
            Class.forName("java.lang.Module");
            RuntimeException var3 = new RuntimeException("Must not be used when modules are available");
            throw var3;
         } catch (ClassNotFoundException var2) {
            Constructor var1 = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class);
            this.constructor = var1;
            var1.setAccessible(true);
         }
      }

      public RealMethod resolve(Object var1, Method var2, Object[] var3) {
         try {
            MethodHandleRealMethod var6 = new MethodHandleRealMethod(((MethodHandles.Lookup)this.constructor.newInstance(var2.getDeclaringClass())).in(var2.getDeclaringClass()).unreflectSpecial(var2, var2.getDeclaringClass()).bindTo(var1), var3, (MethodHandleProxy$MethodHandleRealMethod-IA)null);
            return var6;
         } finally {
            ;
         }
      }
   }

   private static class MethodHandleRealMethod implements RealMethod, Serializable {
      private static final long serialVersionUID = -1L;
      private final Object[] args;
      private final MethodHandle handle;

      private MethodHandleRealMethod(MethodHandle var1, Object[] var2) {
         this.handle = var1;
         this.args = var2;
      }

      // $FF: synthetic method
      MethodHandleRealMethod(MethodHandle var1, Object[] var2, MethodHandleProxy$MethodHandleRealMethod-IA var3) {
         this(var1, var2);
      }

      public Object invoke() throws Throwable {
         return this.handle.invokeWithArguments(this.args);
      }

      public boolean isInvokable() {
         return true;
      }
   }
}
