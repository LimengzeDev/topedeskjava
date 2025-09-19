package org.mockito.internal.verification;

import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.verification.api.VerificationData;
import org.mockito.internal.verification.api.VerificationDataInOrder;
import org.mockito.internal.verification.api.VerificationInOrderMode;
import org.mockito.internal.verification.checkers.AtLeastXNumberOfInvocationsChecker;
import org.mockito.internal.verification.checkers.MissingInvocationChecker;
import org.mockito.verification.VerificationMode;
import org.mockito.verification.VerificationMode$-CC;

public class AtLeast implements VerificationInOrderMode, VerificationMode {
   final int wantedCount;

   public AtLeast(int var1) {
      if (var1 >= 0) {
         this.wantedCount = var1;
      } else {
         throw new MockitoException("Negative value is not allowed here");
      }
   }

   // $FF: synthetic method
   public VerificationMode description(String var1) {
      return VerificationMode$-CC.$default$description(this, var1);
   }

   public String toString() {
      int var1 = this.wantedCount;
      StringBuilder var2 = new StringBuilder();
      var2.append("Wanted invocations count: at least ");
      var2.append(var1);
      return var2.toString();
   }

   public void verify(VerificationData var1) {
      if (this.wantedCount == 1) {
         MissingInvocationChecker.checkMissingInvocation(var1.getAllInvocations(), var1.getTarget());
      }

      AtLeastXNumberOfInvocationsChecker.checkAtLeastNumberOfInvocations(var1.getAllInvocations(), var1.getTarget(), this.wantedCount);
   }

   public void verifyInOrder(VerificationDataInOrder var1) {
      if (this.wantedCount == 1) {
         MissingInvocationChecker.checkMissingInvocation(var1.getAllInvocations(), var1.getWanted(), var1.getOrderingContext());
      }

      AtLeastXNumberOfInvocationsChecker.checkAtLeastNumberOfInvocations(var1.getAllInvocations(), var1.getWanted(), this.wantedCount, var1.getOrderingContext());
   }
}
