package org.mockito.internal.verification.api;

import java.util.List;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.MatchableInvocation;

public class VerificationDataInOrderImpl implements VerificationDataInOrder {
   private final List<Invocation> allInvocations;
   private final InOrderContext inOrder;
   private final MatchableInvocation wanted;

   public VerificationDataInOrderImpl(InOrderContext var1, List<Invocation> var2, MatchableInvocation var3) {
      this.inOrder = var1;
      this.allInvocations = var2;
      this.wanted = var3;
   }

   public List<Invocation> getAllInvocations() {
      return this.allInvocations;
   }

   public InOrderContext getOrderingContext() {
      return this.inOrder;
   }

   public MatchableInvocation getWanted() {
      return this.wanted;
   }
}
