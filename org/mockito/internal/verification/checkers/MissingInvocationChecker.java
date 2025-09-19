package org.mockito.internal.verification.checkers;

import java.util.List;
import java.util.stream.Collectors;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.invocation.InvocationsFinder;
import org.mockito.internal.reporting.SmartPrinter;
import org.mockito.internal.verification.api.InOrderContext;
import org.mockito.internal.verification.argumentmatching.ArgumentMatchingTool;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.MatchableInvocation;

public class MissingInvocationChecker {
   private MissingInvocationChecker() {
   }

   public static void checkMissingInvocation(List<Invocation> var0, MatchableInvocation var1) {
      if (InvocationsFinder.findInvocations(var0, var1).isEmpty()) {
         Invocation var3 = InvocationsFinder.findSimilarInvocation(var0, var1);
         if (var3 == null) {
            throw Reporter.wantedButNotInvoked(var1, var0);
         } else {
            SmartPrinter var2 = new SmartPrinter(var1, var0, ArgumentMatchingTool.getSuspiciouslyNotMatchingArgsIndexes(var1.getMatchers(), var3.getArguments()), ArgumentMatchingTool.getNotMatchingArgsWithSameName(var1.getMatchers(), var3.getArguments()));
            var0 = (List)var0.stream().map(MissingInvocationChecker$$ExternalSyntheticLambda0.INSTANCE).collect(Collectors.toList());
            throw Reporter.argumentsAreDifferent(var3, var1, var2.getWanted(), var2.getActuals(), var0);
         }
      }
   }

   public static void checkMissingInvocation(List<Invocation> var0, MatchableInvocation var1, InOrderContext var2) {
      if (InvocationsFinder.findAllMatchingUnverifiedChunks(var0, var1, var2).isEmpty()) {
         Invocation var3 = InvocationsFinder.findPreviousVerifiedInOrder(var0, var2);
         if (var3 == null) {
            checkMissingInvocation(var0, var1);
         } else {
            throw Reporter.wantedButNotInvokedInOrder(var1, var3);
         }
      }
   }
}
