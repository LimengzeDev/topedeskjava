package org.mockito.internal.junit;

import org.mockito.exceptions.verification.ArgumentsAreDifferent;

// $FF: synthetic class
public final class ExceptionFactory$$ExternalSyntheticLambda0 implements ExceptionFactory.ExceptionFactoryImpl {
   public static final ExceptionFactory$$ExternalSyntheticLambda0 INSTANCE = new ExceptionFactory$$ExternalSyntheticLambda0();

   // $FF: synthetic method
   private ExceptionFactory$$ExternalSyntheticLambda0() {
   }

   public final AssertionError create(String var1, String var2, String var3) {
      return (AssertionError)(new ArgumentsAreDifferent(var1, var2, var3));
   }
}
