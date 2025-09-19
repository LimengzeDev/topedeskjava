package org.mockito.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mockito.InOrder;
import org.mockito.InOrder$-CC;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.verification.InOrderContextImpl;
import org.mockito.internal.verification.InOrderWrapper;
import org.mockito.internal.verification.VerificationModeFactory;
import org.mockito.internal.verification.VerificationWrapper;
import org.mockito.internal.verification.VerificationWrapperInOrderWrapper;
import org.mockito.internal.verification.api.InOrderContext;
import org.mockito.internal.verification.api.VerificationInOrderMode;
import org.mockito.invocation.Invocation;
import org.mockito.verification.VerificationMode;

public class InOrderImpl implements InOrder, InOrderContext {
   private final InOrderContext inOrderContext;
   private final MockitoCore mockitoCore = new MockitoCore();
   private final List<Object> mocksToBeVerifiedInOrder;

   public InOrderImpl(List<?> var1) {
      ArrayList var2 = new ArrayList();
      this.mocksToBeVerifiedInOrder = var2;
      this.inOrderContext = new InOrderContextImpl();
      var2.addAll(var1);
   }

   private boolean objectIsMockToBeVerified(Object var1) {
      Iterator var2 = this.mocksToBeVerifiedInOrder.iterator();

      do {
         if (!var2.hasNext()) {
            return false;
         }
      } while(var2.next() != var1);

      return true;
   }

   public List<Object> getMocksToBeVerifiedInOrder() {
      return this.mocksToBeVerifiedInOrder;
   }

   public boolean isVerified(Invocation var1) {
      return this.inOrderContext.isVerified(var1);
   }

   public void markVerified(Invocation var1) {
      this.inOrderContext.markVerified(var1);
   }

   public <T> T verify(T var1) {
      return this.verify((Object)var1, (VerificationMode)VerificationModeFactory.times(1));
   }

   public <T> T verify(T var1, VerificationMode var2) {
      if (var1 != null) {
         if (Mockito.mockingDetails(var1).isMock()) {
            if (this.objectIsMockToBeVerified(var1)) {
               if (var2 instanceof VerificationWrapper) {
                  return this.mockitoCore.verify(var1, new VerificationWrapperInOrderWrapper((VerificationWrapper)var2, this));
               } else if (var2 instanceof VerificationInOrderMode) {
                  return this.mockitoCore.verify(var1, new InOrderWrapper((VerificationInOrderMode)var2, this));
               } else {
                  String var3 = var2.getClass().getSimpleName();
                  StringBuilder var4 = new StringBuilder();
                  var4.append(var3);
                  var4.append(" is not implemented to work with InOrder");
                  throw new MockitoException(var4.toString());
               }
            } else {
               throw Reporter.inOrderRequiresFamiliarMock();
            }
         } else {
            throw Reporter.notAMockPassedToVerify(var1.getClass());
         }
      } else {
         throw Reporter.nullPassedToVerify();
      }
   }

   // $FF: synthetic method
   public void verify(MockedStatic var1, MockedStatic.Verification var2) {
      InOrder$-CC.$default$verify(this, var1, var2);
   }

   public void verify(MockedStatic<?> var1, MockedStatic.Verification var2, VerificationMode var3) {
      if (var3 instanceof VerificationWrapper) {
         var1.verify(var2, new VerificationWrapperInOrderWrapper((VerificationWrapper)var3, this));
      } else {
         if (!(var3 instanceof VerificationInOrderMode)) {
            String var4 = var3.getClass().getSimpleName();
            StringBuilder var5 = new StringBuilder();
            var5.append(var4);
            var5.append(" is not implemented to work with InOrder");
            throw new MockitoException(var5.toString());
         }

         var1.verify(var2, new InOrderWrapper((VerificationInOrderMode)var3, this));
      }

   }

   public void verifyNoMoreInteractions() {
      this.mockitoCore.verifyNoMoreInteractionsInOrder(this.mocksToBeVerifiedInOrder, this);
   }
}
