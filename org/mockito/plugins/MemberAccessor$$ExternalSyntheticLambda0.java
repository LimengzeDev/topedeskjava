package org.mockito.plugins;

import java.lang.reflect.Constructor;

// $FF: synthetic class
public final class MemberAccessor$$ExternalSyntheticLambda0 implements MemberAccessor.ConstructionDispatcher {
   public final MemberAccessor f$0;
   public final Constructor f$1;
   public final Object[] f$2;

   // $FF: synthetic method
   public MemberAccessor$$ExternalSyntheticLambda0(MemberAccessor var1, Constructor var2, Object[] var3) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
   }

   public final Object newInstance() {
      return MemberAccessor$-CC.lambda$newInstance$0(this.f$0, this.f$1, this.f$2);
   }
}
