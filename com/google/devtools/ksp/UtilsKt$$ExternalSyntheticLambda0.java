package com.google.devtools.ksp;

import com.google.devtools.ksp.symbol.KSAnnotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;

// $FF: synthetic class
public final class UtilsKt$$ExternalSyntheticLambda0 implements InvocationHandler {
   public final KSAnnotation f$0;
   public final Class f$1;
   public final ConcurrentHashMap f$2;

   // $FF: synthetic method
   public UtilsKt$$ExternalSyntheticLambda0(KSAnnotation var1, Class var2, ConcurrentHashMap var3) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
   }

   public final Object invoke(Object var1, Method var2, Object[] var3) {
      return UtilsKt.$r8$lambda$Hx27g_61Xs8UAmxuaIyVeCPw2n4(this.f$0, this.f$1, this.f$2, var1, var2, var3);
   }
}
