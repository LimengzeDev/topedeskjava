package org.mockito.internal.invocation.finder;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import org.mockito.internal.invocation.InvocationComparator;
import org.mockito.internal.stubbing.StubbingComparator;
import org.mockito.internal.util.DefaultMockingDetails;
import org.mockito.invocation.Invocation;
import org.mockito.stubbing.Stubbing;

public class AllInvocationsFinder {
   private AllInvocationsFinder() {
   }

   public static List<Invocation> find(Iterable<?> var0) {
      TreeSet var1 = new TreeSet(new InvocationComparator());
      Iterator var2 = var0.iterator();

      while(var2.hasNext()) {
         var1.addAll((new DefaultMockingDetails(var2.next())).getInvocations());
      }

      return new LinkedList(var1);
   }

   public static Set<Stubbing> findStubbings(Iterable<?> var0) {
      TreeSet var1 = new TreeSet(new StubbingComparator());
      Iterator var2 = var0.iterator();

      while(var2.hasNext()) {
         Object var3 = var2.next();
         if (!(var3 instanceof Class)) {
            var1.addAll((new DefaultMockingDetails(var3)).getStubbings());
         }
      }

      return var1;
   }
}
