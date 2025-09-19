package org.mockito.internal.verification;

import java.util.List;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.invocation.InvocationMatcher;
import org.mockito.internal.stubbing.InvocationContainerImpl;
import org.mockito.internal.util.ObjectMethodsGuru;
import org.mockito.internal.verification.api.VerificationData;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.MatchableInvocation;

public class VerificationDataImpl implements VerificationData {
   private final InvocationContainerImpl invocations;
   private final InvocationMatcher wanted;

   public VerificationDataImpl(InvocationContainerImpl var1, InvocationMatcher var2) {
      this.invocations = var1;
      this.wanted = var2;
      this.assertWantedIsVerifiable();
   }

   private void assertWantedIsVerifiable() {
      InvocationMatcher var1 = this.wanted;
      if (var1 != null) {
         if (ObjectMethodsGuru.isToStringMethod(var1.getMethod())) {
            throw Reporter.cannotVerifyToString();
         }
      }
   }

   public List<Invocation> getAllInvocations() {
      return this.invocations.getInvocations();
   }

   public MatchableInvocation getTarget() {
      return this.wanted;
   }
}
