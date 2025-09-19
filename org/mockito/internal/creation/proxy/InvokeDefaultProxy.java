package org.mockito.internal.creation.proxy;

import java.io.Serializable;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.invocation.RealMethod;
import org.mockito.internal.invocation.SerializableMethod;
import org.mockito.internal.util.Platform;
import org.mockito.internal.util.StringUtil;

class InvokeDefaultProxy implements ProxyRealMethod {
   private final Method invokeDefault = InvocationHandler.class.getMethod("invokeDefault", Object.class, Method.class, Object[].class);

   InvokeDefaultProxy() throws Throwable {
   }

   public RealMethod resolve(Object var1, Method var2, Object[] var3) {
      return new InvokeDefaultRealMethod(this, var1, var2, var3, (InvokeDefaultProxy$InvokeDefaultRealMethod-IA)null);
   }

   private class InvokeDefaultRealMethod implements RealMethod, Serializable {
      private static final long serialVersionUID = -1L;
      private final Object[] args;
      private final Object proxy;
      private final SerializableMethod serializableMethod;
      final InvokeDefaultProxy this$0;

      private InvokeDefaultRealMethod(InvokeDefaultProxy var1, Object var2, Method var3, Object[] var4) {
         this.this$0 = var1;
         this.proxy = var2;
         this.serializableMethod = new SerializableMethod(var3);
         this.args = var4;
      }

      // $FF: synthetic method
      InvokeDefaultRealMethod(InvokeDefaultProxy var1, Object var2, Method var3, Object[] var4, InvokeDefaultProxy$InvokeDefaultRealMethod-IA var5) {
         this(var1, var2, var3, var4);
      }

      public Object invoke() throws Throwable {
         Object var1;
         try {
            var1 = this.this$0.invokeDefault.invoke((Object)null, this.proxy, this.serializableMethod.getJavaMethod(), this.args);
            return var1;
         } catch (InvocationTargetException var4) {
            throw var4.getTargetException();
         } catch (IllegalAccessException var5) {
            var1 = var5;
         } catch (IllegalArgumentException var6) {
            var1 = var6;
         }

         Method var2 = this.serializableMethod.getJavaMethod();
         StringBuilder var3 = new StringBuilder();
         var3.append("Method ");
         var3.append(var2);
         var3.append(" could not be delegated, this is not supposed to happen");
         throw new MockitoException(StringUtil.join("Failed to access default method or invoked method with illegal arguments", "", var3.toString(), Platform.describe()), (Throwable)var1);
      }

      public boolean isInvokable() {
         return true;
      }
   }
}
