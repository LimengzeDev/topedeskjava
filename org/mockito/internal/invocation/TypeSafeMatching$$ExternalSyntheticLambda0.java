package org.mockito.internal.invocation;

import java.util.function.Function;
import org.mockito.ArgumentMatcher;

// $FF: synthetic class
public final class TypeSafeMatching$$ExternalSyntheticLambda0 implements Function {
   public final ArgumentMatcher f$0;

   // $FF: synthetic method
   public TypeSafeMatching$$ExternalSyntheticLambda0(ArgumentMatcher var1) {
      this.f$0 = var1;
   }

   public final Object apply(Object var1) {
      return TypeSafeMatching.lambda$getArgumentType$0(this.f$0, (Class)var1);
   }
}
