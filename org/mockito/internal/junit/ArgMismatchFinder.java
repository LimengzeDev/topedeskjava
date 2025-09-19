package org.mockito.internal.junit;

import java.util.Iterator;
import org.mockito.internal.invocation.finder.AllInvocationsFinder;
import org.mockito.invocation.Invocation;
import org.mockito.stubbing.Stubbing;

class ArgMismatchFinder {
   StubbingArgMismatches getStubbingArgMismatches(Iterable<?> var1) {
      StubbingArgMismatches var5 = new StubbingArgMismatches();
      Iterator var6 = AllInvocationsFinder.find(var1).iterator();

      while(true) {
         Invocation var3;
         do {
            if (!var6.hasNext()) {
               return var5;
            }

            var3 = (Invocation)var6.next();
         } while(var3.stubInfo() != null);

         Iterator var4 = AllInvocationsFinder.findStubbings(var1).iterator();

         while(var4.hasNext()) {
            Stubbing var2 = (Stubbing)var4.next();
            if (!var2.wasUsed() && var2.getInvocation().getMock() == var3.getMock() && var2.getInvocation().getMethod().getName().equals(var3.getMethod().getName())) {
               var5.add(var3, var2.getInvocation());
            }
         }
      }
   }
}
