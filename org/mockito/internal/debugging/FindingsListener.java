package org.mockito.internal.debugging;

import org.mockito.internal.invocation.InvocationMatcher;
import org.mockito.invocation.Invocation;

public interface FindingsListener {
   void foundStubCalledWithDifferentArgs(Invocation var1, InvocationMatcher var2);

   void foundUnstubbed(InvocationMatcher var1);

   void foundUnusedStub(Invocation var1);
}
