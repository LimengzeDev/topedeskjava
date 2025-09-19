package org.mockito.internal.stubbing.answers;

import java.util.function.Predicate;

// $FF: synthetic class
public final class InvocationInfo$$ExternalSyntheticLambda1 implements Predicate {
   public final InvocationInfo f$0;
   public final Throwable f$1;

   // $FF: synthetic method
   public InvocationInfo$$ExternalSyntheticLambda1(InvocationInfo var1, Throwable var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final boolean test(Object var1) {
      return this.f$0.lambda$isValidExceptionForParents$1$org-mockito-internal-stubbing-answers-InvocationInfo(this.f$1, (Class)var1);
   }
}
