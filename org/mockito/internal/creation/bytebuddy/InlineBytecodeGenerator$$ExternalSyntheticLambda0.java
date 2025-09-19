package org.mockito.internal.creation.bytebuddy;

import java.util.Set;
import java.util.function.Consumer;

// $FF: synthetic class
public final class InlineBytecodeGenerator$$ExternalSyntheticLambda0 implements Consumer {
   public final Set f$0;

   // $FF: synthetic method
   public InlineBytecodeGenerator$$ExternalSyntheticLambda0(Set var1) {
      this.f$0 = var1;
   }

   public final void accept(Object var1) {
      this.f$0.add((Class)var1);
   }
}
