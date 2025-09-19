package org.mockito.internal.verification.api;

import org.mockito.invocation.Invocation;

public interface InOrderContext {
   boolean isVerified(Invocation var1);

   void markVerified(Invocation var1);
}
