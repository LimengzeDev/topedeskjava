package org.mockito.internal.debugging;

import java.util.function.Predicate;
import org.mockito.stubbing.Stubbing;

// $FF: synthetic class
public final class InvocationsPrinter$$ExternalSyntheticLambda0 implements Predicate {
   public static final InvocationsPrinter$$ExternalSyntheticLambda0 INSTANCE = new InvocationsPrinter$$ExternalSyntheticLambda0();

   // $FF: synthetic method
   private InvocationsPrinter$$ExternalSyntheticLambda0() {
   }

   public final boolean test(Object var1) {
      return InvocationsPrinter.lambda$printInvocations$0((Stubbing)var1);
   }
}
