package org.mockito.internal.verification;

import java.util.List;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.invocation.InvocationsFinder;
import org.mockito.internal.verification.api.VerificationData;
import org.mockito.internal.verification.api.VerificationDataInOrder;
import org.mockito.internal.verification.api.VerificationInOrderMode;
import org.mockito.invocation.Invocation;
import org.mockito.verification.VerificationMode;
import org.mockito.verification.VerificationMode$-CC;

public class NoMoreInteractions implements VerificationMode, VerificationInOrderMode {
   // $FF: synthetic method
   public VerificationMode description(String var1) {
      return VerificationMode$-CC.$default$description(this, var1);
   }

   public void verify(VerificationData var1) {
      Invocation var2 = InvocationsFinder.findFirstUnverified(var1.getAllInvocations());
      if (var2 != null) {
         throw Reporter.noMoreInteractionsWanted(var2, var1.getAllInvocations());
      }
   }

   public void verifyInOrder(VerificationDataInOrder var1) {
      List var2 = var1.getAllInvocations();
      Invocation var3 = InvocationsFinder.findFirstUnverifiedInOrder(var1.getOrderingContext(), var2);
      if (var3 != null) {
         throw Reporter.noMoreInteractionsWantedInOrder(var3);
      }
   }
}
