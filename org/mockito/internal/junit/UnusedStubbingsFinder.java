package org.mockito.internal.junit;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.stream.Collectors;
import org.mockito.internal.invocation.finder.AllInvocationsFinder;
import org.mockito.internal.stubbing.UnusedStubbingReporting;
import org.mockito.invocation.Invocation;
import org.mockito.stubbing.Stubbing;

public class UnusedStubbingsFinder {
   public UnusedStubbings getUnusedStubbings(Iterable<Object> var1) {
      return new UnusedStubbings((Collection)AllInvocationsFinder.findStubbings(var1).stream().filter(UnusedStubbingsFinder$$ExternalSyntheticLambda0.INSTANCE).collect(Collectors.toList()));
   }

   public Collection<Invocation> getUnusedStubbingsByLocation(Iterable<Object> var1) {
      Set var3 = AllInvocationsFinder.findStubbings(var1);
      HashSet var6 = new HashSet();
      Iterator var2 = var3.iterator();

      while(var2.hasNext()) {
         Stubbing var4 = (Stubbing)var2.next();
         if (!UnusedStubbingReporting.shouldBeReported(var4)) {
            var6.add(var4.getInvocation().getLocation().toString());
         }
      }

      LinkedHashMap var7 = new LinkedHashMap();
      Iterator var8 = var3.iterator();

      while(var8.hasNext()) {
         Stubbing var5 = (Stubbing)var8.next();
         String var9 = var5.getInvocation().getLocation().toString();
         if (!var6.contains(var9)) {
            var7.put(var9, var5.getInvocation());
         }
      }

      return var7.values();
   }
}
