package org.mockito.internal.invocation;

import java.util.Comparator;
import org.mockito.invocation.Invocation;

public class InvocationComparator implements Comparator<Invocation> {
   public int compare(Invocation var1, Invocation var2) {
      return Integer.compare(var1.getSequenceNumber(), var2.getSequenceNumber());
   }
}
