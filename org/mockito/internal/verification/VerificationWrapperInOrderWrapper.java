package org.mockito.internal.verification;

import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.InOrderImpl;
import org.mockito.internal.verification.api.VerificationData;
import org.mockito.internal.verification.api.VerificationInOrderMode;
import org.mockito.verification.VerificationMode;
import org.mockito.verification.VerificationMode$-CC;

public class VerificationWrapperInOrderWrapper implements VerificationMode {
   private final VerificationMode delegate;

   public VerificationWrapperInOrderWrapper(VerificationWrapper<?> var1, InOrderImpl var2) {
      this.delegate = var1.copySelfWithNewVerificationMode(this.wrapInOrder(var1, var1.wrappedVerification, var2));
   }

   private VerificationMode wrapInOrder(VerificationWrapper<?> var1, VerificationMode var2, InOrderImpl var3) {
      if (var2 instanceof VerificationInOrderMode) {
         return new InOrderWrapper((VerificationInOrderMode)var2, var3);
      } else {
         if (var2 instanceof VerificationOverTimeImpl) {
            VerificationOverTimeImpl var4 = (VerificationOverTimeImpl)var2;
            if (var4.isReturnOnSuccess()) {
               return new VerificationOverTimeImpl(var4.getPollingPeriodMillis(), var4.getTimer().duration(), this.wrapInOrder(var1, var4.getDelegate(), var3), var4.isReturnOnSuccess());
            }
         }

         String var6 = var2.getClass().getSimpleName();
         String var5 = var1.getClass().getSimpleName();
         StringBuilder var7 = new StringBuilder();
         var7.append(var6);
         var7.append(" is not implemented to work with InOrder wrapped inside a ");
         var7.append(var5);
         throw new MockitoException(var7.toString());
      }
   }

   // $FF: synthetic method
   public VerificationMode description(String var1) {
      return VerificationMode$-CC.$default$description(this, var1);
   }

   public void verify(VerificationData var1) {
      this.delegate.verify(var1);
   }
}
