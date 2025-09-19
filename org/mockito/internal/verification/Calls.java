package org.mockito.internal.verification;

import java.util.List;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.verification.api.VerificationData;
import org.mockito.internal.verification.api.VerificationDataInOrder;
import org.mockito.internal.verification.api.VerificationInOrderMode;
import org.mockito.internal.verification.checkers.MissingInvocationChecker;
import org.mockito.internal.verification.checkers.NumberOfInvocationsChecker;
import org.mockito.invocation.MatchableInvocation;
import org.mockito.verification.VerificationMode;
import org.mockito.verification.VerificationMode$-CC;

public class Calls implements VerificationMode, VerificationInOrderMode {
   final int wantedCount;

   public Calls(int var1) {
      if (var1 > 0) {
         this.wantedCount = var1;
      } else {
         throw new MockitoException("Negative and zero values are not allowed here");
      }
   }

   // $FF: synthetic method
   public VerificationMode description(String var1) {
      return VerificationMode$-CC.$default$description(this, var1);
   }

   public String toString() {
      int var1 = this.wantedCount;
      StringBuilder var2 = new StringBuilder();
      var2.append("Wanted invocations count (non-greedy): ");
      var2.append(var1);
      return var2.toString();
   }

   public void verify(VerificationData var1) {
      throw new MockitoException("calls is only intended to work with InOrder");
   }

   public void verifyInOrder(VerificationDataInOrder var1) {
      List var3 = var1.getAllInvocations();
      MatchableInvocation var2 = var1.getWanted();
      MissingInvocationChecker.checkMissingInvocation(var3, var2, var1.getOrderingContext());
      NumberOfInvocationsChecker.checkNumberOfInvocationsNonGreedy(var3, var2, this.wantedCount, var1.getOrderingContext());
   }
}
