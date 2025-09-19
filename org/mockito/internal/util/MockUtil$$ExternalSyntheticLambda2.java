package org.mockito.internal.util;

import org.mockito.invocation.MockHandler;
import org.mockito.mock.MockCreationSettings;
import org.mockito.plugins.MockMaker;

// $FF: synthetic class
public final class MockUtil$$ExternalSyntheticLambda2 implements java.util.function.Supplier {
   public final MockMaker f$0;
   public final MockCreationSettings f$1;
   public final MockHandler f$2;
   public final Object f$3;

   // $FF: synthetic method
   public MockUtil$$ExternalSyntheticLambda2(MockMaker var1, MockCreationSettings var2, MockHandler var3, Object var4) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
      this.f$3 = var4;
   }

   public final Object get() {
      return MockUtil.lambda$createMock$1(this.f$0, this.f$1, this.f$2, this.f$3);
   }
}
