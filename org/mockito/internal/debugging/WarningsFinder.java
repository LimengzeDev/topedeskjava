package org.mockito.internal.debugging;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.mockito.internal.invocation.InvocationMatcher;
import org.mockito.invocation.Invocation;

public class WarningsFinder {
   private final List<InvocationMatcher> baseAllInvocations;
   private final List<Invocation> baseUnusedStubs;

   public WarningsFinder(List<Invocation> var1, List<InvocationMatcher> var2) {
      this.baseUnusedStubs = var1;
      this.baseAllInvocations = var2;
   }

   public void find(FindingsListener var1) {
      LinkedList var3 = new LinkedList(this.baseUnusedStubs);
      LinkedList var2 = new LinkedList(this.baseAllInvocations);
      Iterator var7 = var3.iterator();

      while(var7.hasNext()) {
         Invocation var4 = (Invocation)var7.next();
         Iterator var6 = var2.iterator();

         while(var6.hasNext()) {
            InvocationMatcher var5 = (InvocationMatcher)var6.next();
            if (var5.hasSimilarMethod(var4)) {
               var1.foundStubCalledWithDifferentArgs(var4, var5);
               var7.remove();
               var6.remove();
            }
         }
      }

      Iterator var9 = var3.iterator();

      while(var9.hasNext()) {
         var1.foundUnusedStub((Invocation)var9.next());
      }

      Iterator var8 = var2.iterator();

      while(var8.hasNext()) {
         var1.foundUnstubbed((InvocationMatcher)var8.next());
      }

   }
}
