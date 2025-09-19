package org.mockito.internal.verification;

import org.mockito.internal.verification.api.VerificationData;
import org.mockito.verification.VerificationMode;
import org.mockito.verification.VerificationMode$-CC;

public abstract class VerificationWrapper<WrapperT extends VerificationMode> implements VerificationMode {
   protected final WrapperT wrappedVerification;

   public VerificationWrapper(WrapperT var1) {
      this.wrappedVerification = var1;
   }

   public VerificationMode atLeast(int var1) {
      return this.copySelfWithNewVerificationMode(VerificationModeFactory.atLeast(var1));
   }

   public VerificationMode atLeastOnce() {
      return this.copySelfWithNewVerificationMode(VerificationModeFactory.atLeastOnce());
   }

   public VerificationMode atMost(int var1) {
      return this.copySelfWithNewVerificationMode(VerificationModeFactory.atMost(var1));
   }

   public VerificationMode atMostOnce() {
      return this.copySelfWithNewVerificationMode(VerificationModeFactory.atMostOnce());
   }

   protected abstract VerificationMode copySelfWithNewVerificationMode(VerificationMode var1);

   // $FF: synthetic method
   public VerificationMode description(String var1) {
      return VerificationMode$-CC.$default$description(this, var1);
   }

   public VerificationMode never() {
      return this.copySelfWithNewVerificationMode(VerificationModeFactory.atMost(0));
   }

   public VerificationMode only() {
      return this.copySelfWithNewVerificationMode(VerificationModeFactory.only());
   }

   public VerificationMode times(int var1) {
      return this.copySelfWithNewVerificationMode(VerificationModeFactory.times(var1));
   }

   public void verify(VerificationData var1) {
      this.wrappedVerification.verify(var1);
   }
}
