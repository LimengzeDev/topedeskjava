package org.mockito.internal.verification;

import org.mockito.exceptions.base.MockitoAssertionError;
import org.mockito.internal.verification.api.VerificationData;
import org.mockito.verification.VerificationMode;
import org.mockito.verification.VerificationMode$-CC;

public class Description implements VerificationMode {
   private final String description;
   private final VerificationMode verification;

   public Description(VerificationMode var1, String var2) {
      this.verification = var1;
      this.description = var2;
   }

   // $FF: synthetic method
   public VerificationMode description(String var1) {
      return VerificationMode$-CC.$default$description(this, var1);
   }

   public void verify(VerificationData var1) {
      try {
         this.verification.verify(var1);
      } catch (AssertionError var2) {
         throw new MockitoAssertionError(var2, this.description);
      }
   }
}
