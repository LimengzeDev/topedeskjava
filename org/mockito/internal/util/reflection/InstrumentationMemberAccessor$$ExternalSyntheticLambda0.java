package org.mockito.internal.util.reflection;

import java.lang.invoke.MethodHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import org.mockito.plugins.MemberAccessor;

// $FF: synthetic class
public final class InstrumentationMemberAccessor$$ExternalSyntheticLambda0 implements MemberAccessor.ConstructionDispatcher {
   public final MethodHandle f$0;
   public final Object[] f$1;
   public final AtomicBoolean f$2;

   // $FF: synthetic method
   public InstrumentationMemberAccessor$$ExternalSyntheticLambda0(MethodHandle var1, Object[] var2, AtomicBoolean var3) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
   }

   public final Object newInstance() {
      return InstrumentationMemberAccessor.lambda$newInstance$0(this.f$0, this.f$1, this.f$2);
   }
}
