package org.mockito.internal.creation.bytebuddy;

import java.util.List;
import java.util.function.IntConsumer;

// $FF: synthetic class
public final class MockMethodAdvice$$ExternalSyntheticLambda0 implements IntConsumer {
   public final List f$0;

   // $FF: synthetic method
   public MockMethodAdvice$$ExternalSyntheticLambda0(List var1) {
      this.f$0 = var1;
   }

   public final void accept(int var1) {
      this.f$0.remove(var1);
   }
}
