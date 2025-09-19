package com.sensorsdata.analytics.android.sdk;

import android.os.SystemClock;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

class EventTimer {
   private long endTime;
   private long eventAccumulatedDuration;
   private boolean isPaused = false;
   private long startTime;
   private final TimeUnit timeUnit;

   EventTimer(TimeUnit var1, long var2) {
      this.startTime = var2;
      this.timeUnit = var1;
      this.eventAccumulatedDuration = 0L;
      this.endTime = -1L;
   }

   String duration() {
      long var2;
      if (this.isPaused) {
         this.endTime = this.startTime;
      } else {
         long var4 = this.endTime;
         var2 = var4;
         if (var4 < 0L) {
            var2 = SystemClock.elapsedRealtime();
         }

         this.endTime = var2;
      }

      var2 = this.endTime - this.startTime + this.eventAccumulatedDuration;
      if (var2 >= 0L && var2 <= 86400000L) {
         Exception var10000;
         label83: {
            float var1;
            boolean var10001;
            label75: {
               label84: {
                  try {
                     if (this.timeUnit == TimeUnit.MILLISECONDS) {
                        break label84;
                     }
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label83;
                  }

                  label72: {
                     try {
                        if (this.timeUnit != TimeUnit.SECONDS) {
                           break label72;
                        }
                     } catch (Exception var13) {
                        var10000 = var13;
                        var10001 = false;
                        break label83;
                     }

                     var1 = (float)var2 / 1000.0F;
                     break label75;
                  }

                  label85: {
                     label65: {
                        try {
                           if (this.timeUnit != TimeUnit.MINUTES) {
                              break label65;
                           }
                        } catch (Exception var12) {
                           var10000 = var12;
                           var10001 = false;
                           break label83;
                        }

                        var1 = (float)var2 / 1000.0F;
                        break label85;
                     }

                     try {
                        if (this.timeUnit != TimeUnit.HOURS) {
                           break label84;
                        }
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label83;
                     }

                     var1 = (float)var2 / 1000.0F / 60.0F;
                  }

                  var1 /= 60.0F;
                  break label75;
               }

               var1 = (float)var2;
            }

            String var6;
            if (var1 < 0.0F) {
               try {
                  var6 = String.valueOf(0);
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label83;
               }
            } else {
               try {
                  var6 = String.format(Locale.CHINA, "%.3f", var1);
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label83;
               }
            }

            try {
               return var6;
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
            }
         }

         Exception var14 = var10000;
         SALog.printStackTrace(var14);
         return String.valueOf(0);
      } else {
         return String.valueOf(0);
      }
   }

   long getEndTime() {
      return this.endTime;
   }

   long getEventAccumulatedDuration() {
      return this.eventAccumulatedDuration;
   }

   long getStartTime() {
      return this.startTime;
   }

   boolean isPaused() {
      return this.isPaused;
   }

   void setEndTime(long var1) {
      this.endTime = var1;
   }

   void setEventAccumulatedDuration(long var1) {
      this.eventAccumulatedDuration = var1;
   }

   void setStartTime(long var1) {
      this.startTime = var1;
   }

   void setTimerState(boolean var1, long var2) {
      this.isPaused = var1;
      if (var1) {
         this.eventAccumulatedDuration = this.eventAccumulatedDuration + var2 - this.startTime;
      }

      this.startTime = var2;
   }
}
