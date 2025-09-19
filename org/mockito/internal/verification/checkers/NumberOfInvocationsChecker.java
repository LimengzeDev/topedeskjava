package org.mockito.internal.verification.checkers;

import java.util.Arrays;
import java.util.List;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.invocation.InvocationMarker;
import org.mockito.internal.invocation.InvocationsFinder;
import org.mockito.internal.reporting.Discrepancy;
import org.mockito.internal.verification.api.InOrderContext;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.Location;
import org.mockito.invocation.MatchableInvocation;

public class NumberOfInvocationsChecker {
   private NumberOfInvocationsChecker() {
   }

   public static void checkNumberOfInvocations(List<Invocation> var0, MatchableInvocation var1, int var2) {
      var0 = InvocationsFinder.findInvocations(var0, var1);
      int var3 = var0.size();
      if (var2 <= var3) {
         if (var2 == 0 && var3 > 0) {
            throw Reporter.neverWantedButInvoked(var1, var0);
         } else if (var2 >= var3) {
            InvocationMarker.markVerified(var0, var1);
         } else {
            throw Reporter.tooManyActualInvocations(var2, var3, var1, InvocationsFinder.getAllLocations(var0));
         }
      } else {
         var0 = InvocationsFinder.getAllLocations(var0);
         throw Reporter.tooFewActualInvocations(new Discrepancy(var2, var3), var1, var0);
      }
   }

   public static void checkNumberOfInvocations(List<Invocation> var0, MatchableInvocation var1, int var2, InOrderContext var3) {
      var0 = InvocationsFinder.findMatchingChunk(var0, var1, var2, var3);
      int var4 = var0.size();
      if (var2 <= var4) {
         if (var2 >= var4) {
            InvocationMarker.markVerifiedInOrder(var0, var1, var3);
         } else {
            throw Reporter.tooManyActualInvocationsInOrder(var2, var4, var1, InvocationsFinder.getAllLocations(var0));
         }
      } else {
         var0 = InvocationsFinder.getAllLocations(var0);
         throw Reporter.tooFewActualInvocationsInOrder(new Discrepancy(var2, var4), var1, var0);
      }
   }

   public static void checkNumberOfInvocationsNonGreedy(List<Invocation> var0, MatchableInvocation var1, int var2, InOrderContext var3) {
      Location var5 = null;

      for(int var4 = 0; var4 < var2; ++var4) {
         Invocation var6 = InvocationsFinder.findFirstMatchingUnverifiedInvocation(var0, var1, var3);
         if (var6 == null) {
            throw Reporter.tooFewActualInvocationsInOrder(new Discrepancy(var2, var4), var1, Arrays.asList(var5));
         }

         InvocationMarker.markVerified(var6, var1);
         var3.markVerified(var6);
         var5 = var6.getLocation();
      }

   }
}
