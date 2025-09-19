package org.mockito.verification;

import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.util.Timer;
import org.mockito.internal.verification.VerificationOverTimeImpl;
import org.mockito.internal.verification.VerificationWrapper;

public class Timeout extends VerificationWrapper<VerificationOverTimeImpl> implements VerificationWithTimeout {
   Timeout(long var1, long var3, VerificationMode var5) {
      this(new VerificationOverTimeImpl(var1, var3, var5, true));
   }

   public Timeout(long var1, VerificationMode var3) {
      this(10L, var1, var3);
   }

   Timeout(long var1, VerificationMode var3, Timer var4) {
      this(new VerificationOverTimeImpl(var1, var3, true, var4));
   }

   Timeout(VerificationOverTimeImpl var1) {
      super(var1);
   }

   public VerificationMode atMost(int var1) {
      throw Reporter.atMostAndNeverShouldNotBeUsedWithTimeout();
   }

   protected VerificationMode copySelfWithNewVerificationMode(VerificationMode var1) {
      return new Timeout(((VerificationOverTimeImpl)this.wrappedVerification).copyWithVerificationMode(var1));
   }

   public VerificationMode never() {
      throw Reporter.atMostAndNeverShouldNotBeUsedWithTimeout();
   }

   public String toString() {
      long var1 = ((VerificationOverTimeImpl)this.wrappedVerification).getTimer().duration();
      VerificationMode var3 = ((VerificationOverTimeImpl)this.wrappedVerification).getDelegate();
      StringBuilder var4 = new StringBuilder();
      var4.append("Wanted after at most ");
      var4.append(var1);
      var4.append(" ms: [");
      var4.append(var3);
      var4.append("]");
      return var4.toString();
   }
}
