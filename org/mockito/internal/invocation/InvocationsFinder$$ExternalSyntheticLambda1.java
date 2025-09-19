package org.mockito.internal.invocation;

import java.util.function.Predicate;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.MatchableInvocation;

// $FF: synthetic class
public final class InvocationsFinder$$ExternalSyntheticLambda1 implements Predicate {
   public final MatchableInvocation f$0;

   // $FF: synthetic method
   public InvocationsFinder$$ExternalSyntheticLambda1(MatchableInvocation var1) {
      this.f$0 = var1;
   }

   public final boolean test(Object var1) {
      return this.f$0.matches((Invocation)var1);
   }
}
