package org.mockito.internal.verification;

import java.util.List;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.invocation.InvocationMarker;
import org.mockito.internal.invocation.InvocationsFinder;
import org.mockito.internal.verification.api.VerificationData;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.MatchableInvocation;
import org.mockito.verification.VerificationMode;
import org.mockito.verification.VerificationMode$-CC;

public class Only implements VerificationMode {
   // $FF: synthetic method
   public VerificationMode description(String var1) {
      return VerificationMode$-CC.$default$description(this, var1);
   }

   public String toString() {
      return "Wanted invocations count: 1 and no other method invoked";
   }

   public void verify(VerificationData var1) {
      MatchableInvocation var2 = var1.getTarget();
      List var3 = var1.getAllInvocations();
      List var4 = InvocationsFinder.findInvocations(var3, var2);
      if (var3.size() != 1 && !var4.isEmpty()) {
         throw Reporter.noMoreInteractionsWanted(InvocationsFinder.findFirstUnverified(var3), var3);
      } else if (var3.size() == 1 && !var4.isEmpty()) {
         InvocationMarker.markVerified((Invocation)var4.get(0), var2);
      } else {
         throw Reporter.wantedButNotInvoked(var2);
      }
   }
}
