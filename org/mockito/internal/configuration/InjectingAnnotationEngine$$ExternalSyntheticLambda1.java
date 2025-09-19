package org.mockito.internal.configuration;

import java.util.Set;

// $FF: synthetic class
public final class InjectingAnnotationEngine$$ExternalSyntheticLambda1 implements AutoCloseable {
   public final Set f$0;

   // $FF: synthetic method
   public InjectingAnnotationEngine$$ExternalSyntheticLambda1(Set var1) {
      this.f$0 = var1;
   }

   public final void close() {
      InjectingAnnotationEngine.lambda$injectCloseableMocks$1(this.f$0);
   }
}
