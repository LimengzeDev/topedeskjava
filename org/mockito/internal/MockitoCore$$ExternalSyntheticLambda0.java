package org.mockito.internal;

import java.util.function.Function;
import org.mockito.MockedConstruction;

// $FF: synthetic class
public final class MockitoCore$$ExternalSyntheticLambda0 implements Function {
   public final Function f$0;
   public final Class f$1;

   // $FF: synthetic method
   public MockitoCore$$ExternalSyntheticLambda0(Function var1, Class var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final Object apply(Object var1) {
      return MockitoCore.lambda$mockConstruction$0(this.f$0, this.f$1, (MockedConstruction.Context)var1);
   }
}
