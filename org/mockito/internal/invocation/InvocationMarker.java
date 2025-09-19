package org.mockito.internal.invocation;

import java.util.Iterator;
import java.util.List;
import org.mockito.internal.verification.api.InOrderContext;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.MatchableInvocation;

public class InvocationMarker {
   private InvocationMarker() {
   }

   public static void markVerified(List<Invocation> var0, MatchableInvocation var1) {
      Iterator var2 = var0.iterator();

      while(var2.hasNext()) {
         markVerified((Invocation)var2.next(), var1);
      }

   }

   public static void markVerified(Invocation var0, MatchableInvocation var1) {
      var0.markVerified();
      var1.captureArgumentsFrom(var0);
   }

   public static void markVerifiedInOrder(List<Invocation> var0, MatchableInvocation var1, InOrderContext var2) {
      markVerified(var0, var1);
      Iterator var3 = var0.iterator();

      while(var3.hasNext()) {
         var2.markVerified((Invocation)var3.next());
      }

   }
}
