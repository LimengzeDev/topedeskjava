package org.mockito.internal.verification;

import org.mockito.internal.verification.api.VerificationData;
import org.mockito.verification.VerificationEvent;
import org.mockito.verification.VerificationMode;

public class VerificationEventImpl implements VerificationEvent {
   private final Throwable cause;
   private final VerificationData data;
   private final Object mock;
   private final VerificationMode mode;

   public VerificationEventImpl(Object var1, VerificationMode var2, VerificationData var3, Throwable var4) {
      this.mock = var1;
      this.mode = var2;
      this.data = var3;
      this.cause = var4;
   }

   public VerificationData getData() {
      return this.data;
   }

   public Object getMock() {
      return this.mock;
   }

   public VerificationMode getMode() {
      return this.mode;
   }

   public Throwable getVerificationError() {
      return this.cause;
   }
}
