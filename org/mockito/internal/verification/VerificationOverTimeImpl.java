package org.mockito.internal.verification;

import org.mockito.internal.util.Timer;
import org.mockito.internal.verification.api.VerificationData;
import org.mockito.verification.VerificationMode;
import org.mockito.verification.VerificationMode$-CC;

public class VerificationOverTimeImpl implements VerificationMode {
   private final VerificationMode delegate;
   private final long pollingPeriodMillis;
   private final boolean returnOnSuccess;
   private final Timer timer;

   public VerificationOverTimeImpl(long var1, long var3, VerificationMode var5, boolean var6) {
      this(var1, var5, var6, new Timer(var3));
   }

   public VerificationOverTimeImpl(long var1, VerificationMode var3, boolean var4, Timer var5) {
      this.pollingPeriodMillis = var1;
      this.delegate = var3;
      this.returnOnSuccess = var4;
      this.timer = var5;
   }

   private AssertionError handleVerifyException(AssertionError var1) {
      if (this.canRecoverFromFailure(this.delegate)) {
         this.sleep(this.pollingPeriodMillis);
         return var1;
      } else {
         throw var1;
      }
   }

   private void sleep(long var1) {
      try {
         Thread.sleep(var1);
      } catch (InterruptedException var4) {
         throw new RuntimeException("Thread sleep has been interrupted", var4);
      }
   }

   protected boolean canRecoverFromFailure(VerificationMode var1) {
      boolean var2;
      if (!(var1 instanceof AtMost) && !(var1 instanceof NoMoreInteractions)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public VerificationOverTimeImpl copyWithVerificationMode(VerificationMode var1) {
      return new VerificationOverTimeImpl(this.pollingPeriodMillis, this.timer.duration(), var1, this.returnOnSuccess);
   }

   // $FF: synthetic method
   public VerificationMode description(String var1) {
      return VerificationMode$-CC.$default$description(this, var1);
   }

   public VerificationMode getDelegate() {
      return this.delegate;
   }

   public long getPollingPeriodMillis() {
      return this.pollingPeriodMillis;
   }

   public Timer getTimer() {
      return this.timer;
   }

   public boolean isReturnOnSuccess() {
      return this.returnOnSuccess;
   }

   public void verify(VerificationData var1) {
      this.timer.start();

      boolean var2;
      label27:
      do {
         AssertionError var3 = null;

         while(this.timer.isCounting()) {
            try {
               this.delegate.verify(var1);
               var2 = this.returnOnSuccess;
               continue label27;
            } catch (AssertionError var4) {
               var3 = this.handleVerifyException(var4);
            }
         }

         if (var3 == null) {
            return;
         } else {
            throw var3;
         }
      } while(!var2);

   }
}
