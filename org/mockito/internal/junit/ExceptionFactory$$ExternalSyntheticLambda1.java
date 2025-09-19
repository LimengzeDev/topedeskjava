package org.mockito.internal.junit;

import org.mockito.exceptions.verification.junit.ArgumentsAreDifferent;

// $FF: synthetic class
public final class ExceptionFactory$$ExternalSyntheticLambda1 implements ExceptionFactory.ExceptionFactoryImpl {
   public static final ExceptionFactory$$ExternalSyntheticLambda1 INSTANCE = new ExceptionFactory$$ExternalSyntheticLambda1();

   // $FF: synthetic method
   private ExceptionFactory$$ExternalSyntheticLambda1() {
   }

   public final AssertionError create(String var1, String var2, String var3) {
      return (AssertionError)(new ArgumentsAreDifferent(var1, var2, var3));
   }
}
