package org.mockito.internal.util;

import org.mockito.internal.exceptions.Reporter;

public class Timer {
   static final boolean $assertionsDisabled = false;
   private final long durationMillis;
   private long startTime = -1L;

   public Timer(long var1) {
      this.validateInput(var1);
      this.durationMillis = var1;
   }

   private void validateInput(long var1) {
      if (var1 < 0L) {
         throw Reporter.cannotCreateTimerWithNegativeDurationTime(var1);
      }
   }

   public long duration() {
      return this.durationMillis;
   }

   public boolean isCounting() {
      boolean var1;
      if (System.currentTimeMillis() - this.startTime <= this.durationMillis) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void start() {
      this.startTime = System.currentTimeMillis();
   }
}
