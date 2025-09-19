package org.mockito.internal.invocation.finder;

import java.util.List;
import java.util.stream.Collectors;
import org.mockito.invocation.Invocation;

public class VerifiableInvocationsFinder {
   private VerifiableInvocationsFinder() {
   }

   public static List<Invocation> find(List<?> var0) {
      return (List)AllInvocationsFinder.find(var0).stream().filter(VerifiableInvocationsFinder$$ExternalSyntheticLambda0.INSTANCE).collect(Collectors.toList());
   }

   // $FF: synthetic method
   static boolean lambda$find$0(Invocation var0) {
      return var0.isIgnoredForVerification() ^ true;
   }
}
