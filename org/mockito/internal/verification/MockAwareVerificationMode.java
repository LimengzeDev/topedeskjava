package org.mockito.internal.verification;

import java.util.Iterator;
import java.util.Set;
import org.mockito.internal.verification.api.VerificationData;
import org.mockito.listeners.VerificationListener;
import org.mockito.verification.VerificationEvent;
import org.mockito.verification.VerificationMode;
import org.mockito.verification.VerificationMode$-CC;

public class MockAwareVerificationMode implements VerificationMode {
   private final Set<VerificationListener> listeners;
   private final Object mock;
   private final VerificationMode mode;

   public MockAwareVerificationMode(Object var1, VerificationMode var2, Set<VerificationListener> var3) {
      this.mock = var1;
      this.mode = var2;
      this.listeners = var3;
   }

   private void notifyListeners(VerificationEvent var1) {
      Iterator var2 = this.listeners.iterator();

      while(var2.hasNext()) {
         ((VerificationListener)var2.next()).onVerification(var1);
      }

   }

   // $FF: synthetic method
   public VerificationMode description(String var1) {
      return VerificationMode$-CC.$default$description(this, var1);
   }

   public Object getMock() {
      return this.mock;
   }

   public void verify(VerificationData var1) {
      Object var2;
      try {
         this.mode.verify(var1);
         VerificationEventImpl var5 = new VerificationEventImpl(this.mock, this.mode, var1, (Throwable)null);
         this.notifyListeners(var5);
         return;
      } catch (RuntimeException var3) {
         var2 = var3;
      } catch (Error var4) {
         var2 = var4;
      }

      this.notifyListeners(new VerificationEventImpl(this.mock, this.mode, var1, (Throwable)var2));
      throw var2;
   }
}
