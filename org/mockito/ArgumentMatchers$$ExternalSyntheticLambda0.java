package org.mockito;

import java.util.function.Consumer;

// $FF: synthetic class
public final class ArgumentMatchers$$ExternalSyntheticLambda0 implements ArgumentMatcher {
   public final Consumer f$0;

   // $FF: synthetic method
   public ArgumentMatchers$$ExternalSyntheticLambda0(Consumer var1) {
      this.f$0 = var1;
   }

   public final boolean matches(Object var1) {
      return ArgumentMatchers.lambda$assertArg$0(this.f$0, var1);
   }

   // $FF: synthetic method
   public Class type() {
      return ArgumentMatcher$-CC.$default$type(this);
   }
}
