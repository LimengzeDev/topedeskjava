package org.mockito;

import java.util.function.Function;

// $FF: synthetic class
public final class Mockito$$ExternalSyntheticLambda0 implements Function {
   public final MockSettings f$0;

   // $FF: synthetic method
   public Mockito$$ExternalSyntheticLambda0(MockSettings var1) {
      this.f$0 = var1;
   }

   public final Object apply(Object var1) {
      return Mockito.lambda$mockConstruction$4(this.f$0, (MockedConstruction.Context)var1);
   }
}
