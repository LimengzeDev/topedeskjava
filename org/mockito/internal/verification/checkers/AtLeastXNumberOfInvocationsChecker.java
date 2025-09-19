package org.mockito.internal.verification.checkers;

import java.util.List;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.invocation.InvocationMarker;
import org.mockito.internal.invocation.InvocationsFinder;
import org.mockito.internal.verification.api.InOrderContext;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.MatchableInvocation;

public final class AtLeastXNumberOfInvocationsChecker {
   private AtLeastXNumberOfInvocationsChecker() {
   }

   public static void checkAtLeastNumberOfInvocations(List<Invocation> var0, MatchableInvocation var1, int var2) {
      var0 = InvocationsFinder.findInvocations(var0, var1);
      int var3 = var0.size();
      if (var2 <= var3) {
         InvocationMarker.markVerified(var0, var1);
      } else {
         var0 = InvocationsFinder.getAllLocations(var0);
         throw Reporter.tooFewActualInvocations(new AtLeastDiscrepancy(var2, var3), var1, var0);
      }
   }

   public static void checkAtLeastNumberOfInvocations(List<Invocation> var0, MatchableInvocation var1, int var2, InOrderContext var3) {
      var0 = InvocationsFinder.findAllMatchingUnverifiedChunks(var0, var1, var3);
      int var4 = var0.size();
      if (var2 <= var4) {
         InvocationMarker.markVerifiedInOrder(var0, var1, var3);
      } else {
         var0 = InvocationsFinder.getAllLocations(var0);
         throw Reporter.tooFewActualInvocationsInOrder(new AtLeastDiscrepancy(var2, var4), var1, var0);
      }
   }
}
