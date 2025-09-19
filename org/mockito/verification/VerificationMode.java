package org.mockito.verification;

import org.mockito.internal.verification.api.VerificationData;

public interface VerificationMode {
   VerificationMode description(String var1);

   void verify(VerificationData var1);
}
