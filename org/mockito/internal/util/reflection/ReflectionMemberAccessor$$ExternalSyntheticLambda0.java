package org.mockito.internal.util.reflection;

import java.lang.reflect.Constructor;
import org.mockito.plugins.MemberAccessor;

// $FF: synthetic class
public final class ReflectionMemberAccessor$$ExternalSyntheticLambda0 implements MemberAccessor.ConstructionDispatcher {
   public final Constructor f$0;
   public final Object[] f$1;

   // $FF: synthetic method
   public ReflectionMemberAccessor$$ExternalSyntheticLambda0(Constructor var1, Object[] var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final Object newInstance() {
      return ReflectionMemberAccessor.lambda$newInstance$0(this.f$0, this.f$1);
   }
}
