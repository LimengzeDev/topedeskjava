package org.mockito.internal.junit;

import java.util.function.Predicate;
import org.mockito.internal.stubbing.UnusedStubbingReporting;
import org.mockito.stubbing.Stubbing;

// $FF: synthetic class
public final class UnusedStubbingsFinder$$ExternalSyntheticLambda0 implements Predicate {
   public static final UnusedStubbingsFinder$$ExternalSyntheticLambda0 INSTANCE = new UnusedStubbingsFinder$$ExternalSyntheticLambda0();

   // $FF: synthetic method
   private UnusedStubbingsFinder$$ExternalSyntheticLambda0() {
   }

   public final boolean test(Object var1) {
      return UnusedStubbingReporting.shouldBeReported((Stubbing)var1);
   }
}
