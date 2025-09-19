package org.mockito.verification;

import org.mockito.internal.verification.VerificationOverTimeImpl;
import org.mockito.internal.verification.VerificationWrapper;

public class After extends VerificationWrapper<VerificationOverTimeImpl> implements VerificationAfterDelay {
   After(long var1, long var3, VerificationMode var5) {
      this(new VerificationOverTimeImpl(var1, var3, var5, false));
   }

   public After(long var1, VerificationMode var3) {
      this(10L, var1, var3);
   }

   After(VerificationOverTimeImpl var1) {
      super(var1);
   }

   protected VerificationMode copySelfWithNewVerificationMode(VerificationMode var1) {
      return new After(((VerificationOverTimeImpl)this.wrappedVerification).copyWithVerificationMode(var1));
   }

   public String toString() {
      long var1 = ((VerificationOverTimeImpl)this.wrappedVerification).getTimer().duration();
      VerificationMode var3 = ((VerificationOverTimeImpl)this.wrappedVerification).getDelegate();
      StringBuilder var4 = new StringBuilder();
      var4.append("Wanted after ");
      var4.append(var1);
      var4.append(" ms: [");
      var4.append(var3);
      var4.append("]");
      return var4.toString();
   }
}
