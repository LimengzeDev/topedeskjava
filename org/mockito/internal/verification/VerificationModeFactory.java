package org.mockito.internal.verification;

import org.mockito.verification.VerificationMode;

public final class VerificationModeFactory {
   private VerificationModeFactory() {
   }

   public static VerificationMode atLeast(int var0) {
      return new AtLeast(var0);
   }

   public static VerificationMode atLeastOnce() {
      return atLeast(1);
   }

   public static VerificationMode atMost(int var0) {
      return new AtMost(var0);
   }

   public static VerificationMode atMostOnce() {
      return atMost(1);
   }

   public static Calls calls(int var0) {
      return new Calls(var0);
   }

   public static VerificationMode description(VerificationMode var0, String var1) {
      return new Description(var0, var1);
   }

   public static NoInteractions noInteractions() {
      return new NoInteractions();
   }

   public static NoMoreInteractions noMoreInteractions() {
      return new NoMoreInteractions();
   }

   public static VerificationMode only() {
      return new Only();
   }

   public static Times times(int var0) {
      return new Times(var0);
   }
}
