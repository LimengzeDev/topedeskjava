package org.mockito.internal.debugging;

import java.util.function.Function;
import java.util.stream.Stream;

// $FF: synthetic class
public final class LocationImpl$$ExternalSyntheticLambda0 implements Function {
   public final boolean f$0;

   // $FF: synthetic method
   public LocationImpl$$ExternalSyntheticLambda0(boolean var1) {
      this.f$0 = var1;
   }

   public final Object apply(Object var1) {
      return LocationImpl.lambda$getStackFrame$2(this.f$0, (Stream)var1);
   }
}
