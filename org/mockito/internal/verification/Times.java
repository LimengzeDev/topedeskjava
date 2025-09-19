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

public class Times implements VerificationInOrderMode, VerificationMode {
   final int wantedCount;

   public Times(int var1) {
      if (var1 >= 0) {
         this.wantedCount = var1;
      } else {
         throw new MockitoException("Negative value is not allowed here");
      }
   }

   public VerificationMode description(String var1) {
      return VerificationModeFactory.description(this, var1);
   }

   public String toString() {
      int var1 = this.wantedCount;
      StringBuilder var2 = new StringBuilder();
      var2.append("Wanted invocations count: ");
      var2.append(var1);
      return var2.toString();
   }

   public void verify(VerificationData var1) {
      List var3 = var1.getAllInvocations();
      MatchableInvocation var2 = var1.getTarget();
      if (this.wantedCount > 0) {
         MissingInvocationChecker.checkMissingInvocation(var1.getAllInvocations(), var1.getTarget());
      }

      NumberOfInvocationsChecker.checkNumberOfInvocations(var3, var2, this.wantedCount);
   }

   public void verifyInOrder(VerificationDataInOrder var1) {
      List var2 = var1.getAllInvocations();
      MatchableInvocation var3 = var1.getWanted();
      if (this.wantedCount > 0) {
         MissingInvocationChecker.checkMissingInvocation(var2, var3, var1.getOrderingContext());
      }

      NumberOfInvocationsChecker.checkNumberOfInvocations(var2, var3, this.wantedCount, var1.getOrderingContext());
   }
}
