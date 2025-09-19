package org.mockito.internal.verification;

import java.util.List;
import org.mockito.internal.InOrderImpl;
import org.mockito.internal.invocation.finder.VerifiableInvocationsFinder;
import org.mockito.internal.verification.api.VerificationData;
import org.mockito.internal.verification.api.VerificationDataInOrderImpl;
import org.mockito.internal.verification.api.VerificationInOrderMode;
import org.mockito.verification.VerificationMode;
import org.mockito.verification.VerificationMode$-CC;

public class InOrderWrapper implements VerificationMode {
   private final InOrderImpl inOrder;
   private final VerificationInOrderMode mode;

   public InOrderWrapper(VerificationInOrderMode var1, InOrderImpl var2) {
      this.mode = var1;
      this.inOrder = var2;
   }

   // $FF: synthetic method
   public VerificationMode description(String var1) {
      return VerificationMode$-CC.$default$description(this, var1);
   }

   public void verify(VerificationData var1) {
      List var2 = VerifiableInvocationsFinder.find(this.inOrder.getMocksToBeVerifiedInOrder());
      VerificationDataInOrderImpl var3 = new VerificationDataInOrderImpl(this.inOrder, var2, var1.getTarget());
      this.mode.verifyInOrder(var3);
   }
}
