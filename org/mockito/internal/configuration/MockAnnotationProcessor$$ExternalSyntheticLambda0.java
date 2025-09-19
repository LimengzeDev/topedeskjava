package org.mockito.internal.configuration;

import java.lang.reflect.Field;
import org.mockito.internal.util.Supplier;

// $FF: synthetic class
public final class MockAnnotationProcessor$$ExternalSyntheticLambda0 implements Supplier {
   public final Field f$0;

   // $FF: synthetic method
   public MockAnnotationProcessor$$ExternalSyntheticLambda0(Field var1) {
      this.f$0 = var1;
   }

   public final Object get() {
      return this.f$0.getGenericType();
   }
}
