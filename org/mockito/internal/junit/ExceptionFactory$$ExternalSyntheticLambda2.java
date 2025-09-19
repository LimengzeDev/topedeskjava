package org.mockito.internal.junit;

import org.mockito.exceptions.verification.opentest4j.ArgumentsAreDifferent;

// $FF: synthetic class
public final class ExceptionFactory$$ExternalSyntheticLambda2 implements ExceptionFactory.ExceptionFactoryImpl {
   public static final ExceptionFactory$$ExternalSyntheticLambda2 INSTANCE = new ExceptionFactory$$ExternalSyntheticLambda2();

   // $FF: synthetic method
   private ExceptionFactory$$ExternalSyntheticLambda2() {
   }

   public final AssertionError create(String var1, String var2, String var3) {
      return (AssertionError)(new ArgumentsAreDifferent(var1, var2, var3));
   }
}
