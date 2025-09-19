package org.mockito.internal.creation.bytebuddy;

import java.util.function.Predicate;

// $FF: synthetic class
public final class InlineBytecodeGenerator$$ExternalSyntheticLambda1 implements Predicate {
   public final TypeSupport f$0;

   // $FF: synthetic method
   public InlineBytecodeGenerator$$ExternalSyntheticLambda1(TypeSupport var1) {
      this.f$0 = var1;
   }

   public final boolean test(Object var1) {
      return this.f$0.isSealed((Class)var1);
   }
}
