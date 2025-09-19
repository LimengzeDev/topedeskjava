package org.mockito.internal.creation.proxy;

import java.lang.reflect.Method;
import org.mockito.internal.invocation.RealMethod;

// $FF: synthetic class
public final class ProxyRealMethod$-CC {
   // $FF: synthetic method
   public static RealMethod lambda$make$0(Object var0, Method var1, Object[] var2) {
      return RealMethod.IsIllegal.INSTANCE;
   }

   public static ProxyRealMethod make() {
      try {
         InvokeDefaultProxy var0 = new InvokeDefaultProxy();
         return var0;
      } finally {
         try {
            MethodHandleProxy.LegacyVersion var13 = new MethodHandleProxy.LegacyVersion();
            return var13;
         } finally {
            try {
               MethodHandleProxy var14 = new MethodHandleProxy();
               return var14;
            } finally {
               ;
            }
         }
      }
   }
}
