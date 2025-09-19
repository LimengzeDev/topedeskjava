package org.mockito.internal.stubbing;

import java.util.Comparator;
import org.mockito.internal.invocation.InvocationComparator;
import org.mockito.stubbing.Stubbing;

public class StubbingComparator implements Comparator<Stubbing> {
   private final InvocationComparator invocationComparator = new InvocationComparator();

   public int compare(Stubbing var1, Stubbing var2) {
      return this.invocationComparator.compare(var1.getInvocation(), var2.getInvocation());
   }
}
