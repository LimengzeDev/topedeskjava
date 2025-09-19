package androidx.work.impl.model;

import androidx.arch.core.util.Function;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

public final class WorkSpec {
   public static final long SCHEDULE_NOT_REQUESTED_YET = -1L;
   private static final String TAG = Logger.tagWithPrefix("WorkSpec");
   public static final Function<List<WorkInfoPojo>, List<WorkInfo>> WORK_INFO_MAPPER = new Function<List<WorkInfoPojo>, List<WorkInfo>>() {
      public List<WorkInfo> apply(List<WorkInfoPojo> var1) {
         if (var1 == null) {
            return null;
         } else {
            ArrayList var2 = new ArrayList(var1.size());
            Iterator var3 = var1.iterator();

            while(var3.hasNext()) {
               var2.add(((WorkInfoPojo)var3.next()).toWorkInfo());
            }

            return var2;
         }
      }
   };
   public long backoffDelayDuration;
   public BackoffPolicy backoffPolicy;
   public Constraints constraints;
   public long flexDuration;
   public String id;
   public long initialDelay;
   public Data input;
   public String inputMergerClassName;
   public long intervalDuration;
   public long minimumRetentionDuration;
   public Data output;
   public long periodStartTime;
   public int runAttemptCount;
   public boolean runInForeground;
   public long scheduleRequestedAt;
   public WorkInfo.State state;
   public String workerClassName;

   public WorkSpec(WorkSpec var1) {
      this.state = WorkInfo.State.ENQUEUED;
      this.input = Data.EMPTY;
      this.output = Data.EMPTY;
      this.constraints = Constraints.NONE;
      this.backoffPolicy = BackoffPolicy.EXPONENTIAL;
      this.backoffDelayDuration = 30000L;
      this.scheduleRequestedAt = -1L;
      this.id = var1.id;
      this.workerClassName = var1.workerClassName;
      this.state = var1.state;
      this.inputMergerClassName = var1.inputMergerClassName;
      this.input = new Data(var1.input);
      this.output = new Data(var1.output);
      this.initialDelay = var1.initialDelay;
      this.intervalDuration = var1.intervalDuration;
      this.flexDuration = var1.flexDuration;
      this.constraints = new Constraints(var1.constraints);
      this.runAttemptCount = var1.runAttemptCount;
      this.backoffPolicy = var1.backoffPolicy;
      this.backoffDelayDuration = var1.backoffDelayDuration;
      this.periodStartTime = var1.periodStartTime;
      this.minimumRetentionDuration = var1.minimumRetentionDuration;
      this.scheduleRequestedAt = var1.scheduleRequestedAt;
      this.runInForeground = var1.runInForeground;
   }

   public WorkSpec(String var1, String var2) {
      this.state = WorkInfo.State.ENQUEUED;
      this.input = Data.EMPTY;
      this.output = Data.EMPTY;
      this.constraints = Constraints.NONE;
      this.backoffPolicy = BackoffPolicy.EXPONENTIAL;
      this.backoffDelayDuration = 30000L;
      this.scheduleRequestedAt = -1L;
      this.id = var1;
      this.workerClassName = var2;
   }

   public long calculateNextRunTime() {
      boolean var13 = this.isBackedOff();
      boolean var1 = false;
      boolean var2 = false;
      long var3;
      if (var13) {
         var1 = var2;
         if (this.backoffPolicy == BackoffPolicy.LINEAR) {
            var1 = true;
         }

         if (var1) {
            var3 = this.backoffDelayDuration * (long)this.runAttemptCount;
         } else {
            var3 = (long)Math.scalb((float)this.backoffDelayDuration, this.runAttemptCount - 1);
         }

         return this.periodStartTime + Math.min(18000000L, var3);
      } else {
         var13 = this.isPeriodic();
         long var5 = 0L;
         if (var13) {
            var3 = System.currentTimeMillis();
            long var7 = this.periodStartTime;
            if (var7 == 0L) {
               var3 += this.initialDelay;
            } else {
               var3 = var7;
            }

            long var11 = this.flexDuration;
            long var9 = this.intervalDuration;
            if (var11 != var9) {
               var1 = true;
            }

            if (var1) {
               if (var7 == 0L) {
                  var5 = var11 * -1L;
               }

               return var3 + var9 + var5;
            } else {
               if (var7 != 0L) {
                  var5 = var9;
               }

               return var3 + var5;
            }
         } else {
            var5 = this.periodStartTime;
            var3 = var5;
            if (var5 == 0L) {
               var3 = System.currentTimeMillis();
            }

            return var3 + this.initialDelay;
         }
      }
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof WorkSpec)) {
         return false;
      } else {
         WorkSpec var4 = (WorkSpec)var1;
         if (this.initialDelay != var4.initialDelay) {
            return false;
         } else if (this.intervalDuration != var4.intervalDuration) {
            return false;
         } else if (this.flexDuration != var4.flexDuration) {
            return false;
         } else if (this.runAttemptCount != var4.runAttemptCount) {
            return false;
         } else if (this.backoffDelayDuration != var4.backoffDelayDuration) {
            return false;
         } else if (this.periodStartTime != var4.periodStartTime) {
            return false;
         } else if (this.minimumRetentionDuration != var4.minimumRetentionDuration) {
            return false;
         } else if (this.scheduleRequestedAt != var4.scheduleRequestedAt) {
            return false;
         } else if (this.runInForeground != var4.runInForeground) {
            return false;
         } else if (!this.id.equals(var4.id)) {
            return false;
         } else if (this.state != var4.state) {
            return false;
         } else if (!this.workerClassName.equals(var4.workerClassName)) {
            return false;
         } else {
            String var3 = this.inputMergerClassName;
            if (var3 != null) {
               if (!var3.equals(var4.inputMergerClassName)) {
                  return false;
               }
            } else if (var4.inputMergerClassName != null) {
               return false;
            }

            if (!this.input.equals(var4.input)) {
               return false;
            } else if (!this.output.equals(var4.output)) {
               return false;
            } else if (!this.constraints.equals(var4.constraints)) {
               return false;
            } else {
               if (this.backoffPolicy != var4.backoffPolicy) {
                  var2 = false;
               }

               return var2;
            }
         }
      }
   }

   public boolean hasConstraints() {
      return Constraints.NONE.equals(this.constraints) ^ true;
   }

   public int hashCode() {
      int var2 = this.id.hashCode();
      int var3 = this.state.hashCode();
      int var4 = this.workerClassName.hashCode();
      String var18 = this.inputMergerClassName;
      int var1;
      if (var18 != null) {
         var1 = var18.hashCode();
      } else {
         var1 = 0;
      }

      int var7 = this.input.hashCode();
      int var15 = this.output.hashCode();
      long var16 = this.initialDelay;
      int var5 = (int)(var16 ^ var16 >>> 32);
      var16 = this.intervalDuration;
      int var14 = (int)(var16 ^ var16 >>> 32);
      var16 = this.flexDuration;
      int var12 = (int)(var16 ^ var16 >>> 32);
      int var9 = this.constraints.hashCode();
      int var13 = this.runAttemptCount;
      int var6 = this.backoffPolicy.hashCode();
      var16 = this.backoffDelayDuration;
      int var10 = (int)(var16 ^ var16 >>> 32);
      var16 = this.periodStartTime;
      int var11 = (int)(var16 ^ var16 >>> 32);
      var16 = this.minimumRetentionDuration;
      int var8 = (int)(var16 ^ var16 >>> 32);
      var16 = this.scheduleRequestedAt;
      return (((((((((((((((var2 * 31 + var3) * 31 + var4) * 31 + var1) * 31 + var7) * 31 + var15) * 31 + var5) * 31 + var14) * 31 + var12) * 31 + var9) * 31 + var13) * 31 + var6) * 31 + var10) * 31 + var11) * 31 + var8) * 31 + (int)(var16 ^ var16 >>> 32)) * 31 + this.runInForeground;
   }

   public boolean isBackedOff() {
      boolean var1;
      if (this.state == WorkInfo.State.ENQUEUED && this.runAttemptCount > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isPeriodic() {
      boolean var1;
      if (this.intervalDuration != 0L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void setBackoffDelayDuration(long var1) {
      long var3 = var1;
      if (var1 > 18000000L) {
         Logger.get().warning(TAG, "Backoff delay duration exceeds maximum value");
         var3 = 18000000L;
      }

      var1 = var3;
      if (var3 < 10000L) {
         Logger.get().warning(TAG, "Backoff delay duration less than minimum value");
         var1 = 10000L;
      }

      this.backoffDelayDuration = var1;
   }

   public void setPeriodic(long var1) {
      long var3 = var1;
      if (var1 < 900000L) {
         Logger.get().warning(TAG, String.format("Interval duration lesser than minimum allowed value; Changed to %s", 900000L));
         var3 = 900000L;
      }

      this.setPeriodic(var3, var3);
   }

   public void setPeriodic(long var1, long var3) {
      long var5 = var1;
      if (var1 < 900000L) {
         Logger.get().warning(TAG, String.format("Interval duration lesser than minimum allowed value; Changed to %s", 900000L));
         var5 = 900000L;
      }

      var1 = var3;
      if (var3 < 300000L) {
         Logger.get().warning(TAG, String.format("Flex duration lesser than minimum allowed value; Changed to %s", 300000L));
         var1 = 300000L;
      }

      var3 = var1;
      if (var1 > var5) {
         Logger.get().warning(TAG, String.format("Flex duration greater than interval duration; Changed to %s", var5));
         var3 = var5;
      }

      this.intervalDuration = var5;
      this.flexDuration = var3;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("{WorkSpec: ");
      var1.append(this.id);
      var1.append("}");
      return var1.toString();
   }

   public static class IdAndState {
      public String id;
      public WorkInfo.State state;

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof IdAndState)) {
            return false;
         } else {
            IdAndState var2 = (IdAndState)var1;
            return this.state != var2.state ? false : this.id.equals(var2.id);
         }
      }

      public int hashCode() {
         return this.id.hashCode() * 31 + this.state.hashCode();
      }
   }

   public static class WorkInfoPojo {
      public String id;
      public Data output;
      public List<Data> progress;
      public int runAttemptCount;
      public WorkInfo.State state;
      public List<String> tags;

      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof WorkInfoPojo)) {
            return false;
         } else {
            WorkInfoPojo var4 = (WorkInfoPojo)var1;
            if (this.runAttemptCount != var4.runAttemptCount) {
               return false;
            } else {
               label59: {
                  String var3 = this.id;
                  if (var3 != null) {
                     if (var3.equals(var4.id)) {
                        break label59;
                     }
                  } else if (var4.id == null) {
                     break label59;
                  }

                  return false;
               }

               if (this.state != var4.state) {
                  return false;
               } else {
                  Data var6 = this.output;
                  if (var6 != null) {
                     if (!var6.equals(var4.output)) {
                        return false;
                     }
                  } else if (var4.output != null) {
                     return false;
                  }

                  List var7;
                  label44: {
                     var7 = this.tags;
                     if (var7 != null) {
                        if (var7.equals(var4.tags)) {
                           break label44;
                        }
                     } else if (var4.tags == null) {
                        break label44;
                     }

                     return false;
                  }

                  var7 = this.progress;
                  List var5 = var4.progress;
                  if (var7 != null) {
                     var2 = var7.equals(var5);
                  } else if (var5 != null) {
                     var2 = false;
                  }

                  return var2;
               }
            }
         }
      }

      public int hashCode() {
         String var7 = this.id;
         int var5 = 0;
         int var1;
         if (var7 != null) {
            var1 = var7.hashCode();
         } else {
            var1 = 0;
         }

         WorkInfo.State var8 = this.state;
         int var2;
         if (var8 != null) {
            var2 = var8.hashCode();
         } else {
            var2 = 0;
         }

         Data var9 = this.output;
         int var3;
         if (var9 != null) {
            var3 = var9.hashCode();
         } else {
            var3 = 0;
         }

         int var6 = this.runAttemptCount;
         List var10 = this.tags;
         int var4;
         if (var10 != null) {
            var4 = var10.hashCode();
         } else {
            var4 = 0;
         }

         var10 = this.progress;
         if (var10 != null) {
            var5 = var10.hashCode();
         }

         return ((((var1 * 31 + var2) * 31 + var3) * 31 + var6) * 31 + var4) * 31 + var5;
      }

      public WorkInfo toWorkInfo() {
         List var1 = this.progress;
         Data var2;
         if (var1 != null && !var1.isEmpty()) {
            var2 = (Data)this.progress.get(0);
         } else {
            var2 = Data.EMPTY;
         }

         return new WorkInfo(UUID.fromString(this.id), this.state, this.output, this.tags, var2, this.runAttemptCount);
      }
   }
}
