package org.mockito.internal.verification;

import org.mockito.internal.util.collections.IdentitySet;
import org.mockito.internal.verification.api.InOrderContext;
import org.mockito.invocation.Invocation;

public class InOrderContextImpl implements InOrderContext {
   final IdentitySet verified = new IdentitySet();

   public boolean isVerified(Invocation var1) {
      return this.verified.contains(var1);
   }

   public void markVerified(Invocation var1) {
      this.verified.add(var1);
   }
}
