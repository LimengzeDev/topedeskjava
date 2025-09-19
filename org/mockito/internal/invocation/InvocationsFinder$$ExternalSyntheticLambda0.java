package org.mockito.internal.invocation;

import java.util.function.Predicate;
import org.mockito.internal.verification.api.InOrderContext;
import org.mockito.invocation.Invocation;

// $FF: synthetic class
public final class InvocationsFinder$$ExternalSyntheticLambda0 implements Predicate {
   public final InOrderContext f$0;

   // $FF: synthetic method
   public InvocationsFinder$$ExternalSyntheticLambda0(InOrderContext var1) {
      this.f$0 = var1;
   }

   public final boolean test(Object var1) {
      return this.f$0.isVerified((Invocation)var1);
   }
}
