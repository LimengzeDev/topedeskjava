package org.mockito;

import java.util.function.Function;
import org.mockito.stubbing.Answer;

// $FF: synthetic class
public final class Mockito$$ExternalSyntheticLambda2 implements Function {
   public final Answer[] f$0;
   public final Answer f$1;

   // $FF: synthetic method
   public Mockito$$ExternalSyntheticLambda2(Answer[] var1, Answer var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final Object apply(Object var1) {
      return Mockito.lambda$mockConstructionWithAnswer$0(this.f$0, this.f$1, (MockedConstruction.Context)var1);
   }
}
