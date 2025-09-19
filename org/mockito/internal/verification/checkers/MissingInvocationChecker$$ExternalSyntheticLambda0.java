package org.mockito.internal.verification.checkers;

import java.util.function.Function;
import org.mockito.invocation.Invocation;

// $FF: synthetic class
public final class MissingInvocationChecker$$ExternalSyntheticLambda0 implements Function {
   public static final MissingInvocationChecker$$ExternalSyntheticLambda0 INSTANCE = new MissingInvocationChecker$$ExternalSyntheticLambda0();

   // $FF: synthetic method
   private MissingInvocationChecker$$ExternalSyntheticLambda0() {
   }

   public final Object apply(Object var1) {
      return ((Invocation)var1).getLocation();
   }
}
