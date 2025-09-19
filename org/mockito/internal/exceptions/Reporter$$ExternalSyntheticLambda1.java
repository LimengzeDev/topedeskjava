package org.mockito.internal.exceptions;

import java.util.function.Function;
import org.mockito.internal.util.MockUtil;

// $FF: synthetic class
public final class Reporter$$ExternalSyntheticLambda1 implements Function {
   public static final Reporter$$ExternalSyntheticLambda1 INSTANCE = new Reporter$$ExternalSyntheticLambda1();

   // $FF: synthetic method
   private Reporter$$ExternalSyntheticLambda1() {
   }

   public final Object apply(Object var1) {
      return MockUtil.getMockName(var1);
   }
}
