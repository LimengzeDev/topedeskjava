package org.mockito.internal.debugging;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import org.mockito.Mockito;
import org.mockito.invocation.Invocation;
import org.mockito.stubbing.Stubbing;

public class InvocationsPrinter {
   // $FF: synthetic method
   static boolean lambda$printInvocations$0(Stubbing var0) {
      return var0.wasUsed() ^ true;
   }

   public String printInvocations(Object var1) {
      Collection var6 = Mockito.mockingDetails(var1).getInvocations();
      Collection var5 = Mockito.mockingDetails(var1).getStubbings();
      StringBuilder var4;
      if (var6.isEmpty() && var5.isEmpty()) {
         var4 = new StringBuilder();
         var4.append("No interactions and stubbings found for mock: ");
         var4.append(var1);
         return var4.toString();
      } else {
         var4 = new StringBuilder();
         Iterator var7 = var6.iterator();
         byte var3 = 1;

         int var2;
         for(var2 = 1; var7.hasNext(); ++var2) {
            Invocation var10 = (Invocation)var7.next();
            if (var2 == 1) {
               var4.append("[Mockito] Interactions of: ");
               var4.append(var1);
               var4.append("\n");
            }

            var4.append(" ");
            var4.append(var2);
            var4.append(". ");
            var4.append(var10);
            var4.append("\n");
            var4.append("  ");
            var4.append(var10.getLocation());
            var4.append("\n");
            if (var10.stubInfo() != null) {
               var4.append("   - stubbed ");
               var4.append(var10.stubInfo().stubbedAt());
               var4.append("\n");
            }
         }

         if (((List)var5.stream().filter(InvocationsPrinter$$ExternalSyntheticLambda0.INSTANCE).collect(Collectors.toList())).isEmpty()) {
            return var4.toString();
         } else {
            var4.append("[Mockito] Unused stubbings of: ");
            var4.append(var1);
            var4.append("\n");
            Iterator var8 = var5.iterator();

            for(var2 = var3; var8.hasNext(); ++var2) {
               Stubbing var9 = (Stubbing)var8.next();
               var4.append(" ");
               var4.append(var2);
               var4.append(". ");
               var4.append(var9.getInvocation());
               var4.append("\n");
               var4.append("  - stubbed ");
               var4.append(var9.getInvocation().getLocation());
               var4.append("\n");
            }

            return var4.toString();
         }
      }
   }
}
