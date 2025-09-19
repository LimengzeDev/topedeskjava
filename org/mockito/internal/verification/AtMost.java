package org.mockito.internal.verification;

import java.util.Iterator;
import java.util.List;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.invocation.InvocationMarker;
import org.mockito.internal.invocation.InvocationsFinder;
import org.mockito.internal.verification.api.VerificationData;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.MatchableInvocation;
import org.mockito.verification.VerificationMode;
import org.mockito.verification.VerificationMode$-CC;

public class AtMost implements VerificationMode {
   private final int maxNumberOfInvocations;

   public AtMost(int var1) {
      if (var1 >= 0) {
         this.maxNumberOfInvocations = var1;
      } else {
         throw new MockitoException("Negative value is not allowed here");
      }
   }

   private void removeAlreadyVerified(List<Invocation> var1) {
      Iterator var2 = var1.iterator();

      while(var2.hasNext()) {
         if (((Invocation)var2.next()).isVerified()) {
            var2.remove();
         }
      }

   }

   // $FF: synthetic method
   public VerificationMode description(String var1) {
      return VerificationMode$-CC.$default$description(this, var1);
   }

   public String toString() {
      int var1 = this.maxNumberOfInvocations;
      StringBuilder var2 = new StringBuilder();
      var2.append("Wanted invocations count: at most ");
      var2.append(var1);
      return var2.toString();
   }

   public void verify(VerificationData var1) {
      List var4 = var1.getAllInvocations();
      MatchableInvocation var5 = var1.getTarget();
      var4 = InvocationsFinder.findInvocations(var4, var5);
      int var3 = var4.size();
      int var2 = this.maxNumberOfInvocations;
      if (var3 <= var2) {
         this.removeAlreadyVerified(var4);
         InvocationMarker.markVerified(var4, var5);
      } else {
         throw Reporter.wantedAtMostX(var2, var3);
      }
   }
}
