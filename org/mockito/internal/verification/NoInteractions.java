package org.mockito.internal.verification;

import java.util.List;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.verification.api.VerificationData;
import org.mockito.invocation.Invocation;
import org.mockito.verification.VerificationMode;
import org.mockito.verification.VerificationMode$-CC;

public class NoInteractions implements VerificationMode {
   // $FF: synthetic method
   public VerificationMode description(String var1) {
      return VerificationMode$-CC.$default$description(this, var1);
   }

   public void verify(VerificationData var1) {
      List var2 = var1.getAllInvocations();
      if (!var2.isEmpty()) {
         throw Reporter.noInteractionsWanted(((Invocation)var2.get(0)).getMock(), var2);
      }
   }
}
