package org.mockito.internal.util;

import java.util.function.Function;
import org.mockito.MockedConstruction;

// $FF: synthetic class
public final class MockUtil$$ExternalSyntheticLambda0 implements Function {
   public final Function f$0;

   // $FF: synthetic method
   public MockUtil$$ExternalSyntheticLambda0(Function var1) {
      this.f$0 = var1;
   }

   public final Object apply(Object var1) {
      return MockUtil.lambda$createConstructionMock$2(this.f$0, (MockedConstruction.Context)var1);
   }
}
