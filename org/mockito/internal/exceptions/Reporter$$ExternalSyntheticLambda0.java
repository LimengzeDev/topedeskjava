package org.mockito.internal.exceptions;

import java.util.function.Function;
import org.mockito.mock.MockName;

// $FF: synthetic class
public final class Reporter$$ExternalSyntheticLambda0 implements Function {
   public static final Reporter$$ExternalSyntheticLambda0 INSTANCE = new Reporter$$ExternalSyntheticLambda0();

   // $FF: synthetic method
   private Reporter$$ExternalSyntheticLambda0() {
   }

   public final Object apply(Object var1) {
      return ((MockName)var1).toString();
   }
}
