package org.mockito.internal.verification;

import java.util.function.Predicate;
import org.mockito.invocation.Invocation;

// $FF: synthetic class
public final class DefaultRegisteredInvocations$$ExternalSyntheticLambda0 implements Predicate {
   public static final DefaultRegisteredInvocations$$ExternalSyntheticLambda0 INSTANCE = new DefaultRegisteredInvocations$$ExternalSyntheticLambda0();

   // $FF: synthetic method
   private DefaultRegisteredInvocations$$ExternalSyntheticLambda0() {
   }

   public final boolean test(Object var1) {
      return DefaultRegisteredInvocations.lambda$getAll$0((Invocation)var1);
   }
}
