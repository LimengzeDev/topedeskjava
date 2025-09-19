package androidx.work.impl.utils;

import android.os.Build.VERSION;
import android.text.TextUtils;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.ExistingWorkPolicy;
import androidx.work.Logger;
import androidx.work.Operation;
import androidx.work.WorkInfo;
import androidx.work.WorkRequest;
import androidx.work.impl.OperationImpl;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkContinuationImpl;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.model.Dependency;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.WorkName;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkTag;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class EnqueueRunnable implements Runnable {
   private static final String TAG = Logger.tagWithPrefix("EnqueueRunnable");
   private final OperationImpl mOperation;
   private final WorkContinuationImpl mWorkContinuation;

   public EnqueueRunnable(WorkContinuationImpl var1) {
      this.mWorkContinuation = var1;
      this.mOperation = new OperationImpl();
   }

   private static boolean enqueueContinuation(WorkContinuationImpl var0) {
      Set var2 = WorkContinuationImpl.prerequisitesFor(var0);
      boolean var1 = enqueueWorkWithPrerequisites(var0.getWorkManagerImpl(), var0.getWork(), (String[])var2.toArray(new String[0]), var0.getName(), var0.getExistingWorkPolicy());
      var0.markEnqueued();
      return var1;
   }

   private static boolean enqueueWorkWithPrerequisites(WorkManagerImpl var0, List<? extends WorkRequest> var1, String[] var2, String var3, ExistingWorkPolicy var4) {
      long var15 = System.currentTimeMillis();
      WorkDatabase var19 = var0.getWorkDatabase();
      boolean var8;
      if (var2 != null && var2.length > 0) {
         var8 = true;
      } else {
         var8 = false;
      }

      boolean var5;
      boolean var6;
      boolean var7;
      boolean var9;
      boolean var10;
      boolean var11;
      String var18;
      if (var8) {
         int var13 = var2.length;
         int var12 = 0;
         var11 = true;
         var9 = false;
         var10 = false;

         while(true) {
            var7 = var11;
            var6 = var9;
            var5 = var10;
            if (var12 >= var13) {
               break;
            }

            var18 = var2[var12];
            WorkSpec var20 = var19.workSpecDao().getWorkSpec(var18);
            if (var20 == null) {
               Logger.get().error(TAG, String.format("Prerequisite %s doesn't exist; not enqueuing", var18));
               return false;
            }

            WorkInfo.State var31 = var20.state;
            if (var31 == WorkInfo.State.SUCCEEDED) {
               var5 = true;
            } else {
               var5 = false;
            }

            var11 &= var5;
            if (var31 == WorkInfo.State.FAILED) {
               var5 = true;
            } else {
               var5 = var9;
               if (var31 == WorkInfo.State.CANCELLED) {
                  var10 = true;
                  var5 = var9;
               }
            }

            ++var12;
            var9 = var5;
         }
      } else {
         var7 = true;
         var6 = false;
         var5 = false;
      }

      boolean var14 = TextUtils.isEmpty(var3) ^ true;
      boolean var28;
      if (var14 && !var8) {
         var28 = true;
      } else {
         var28 = false;
      }

      boolean var17;
      label171: {
         String[] var32 = var2;
         var9 = var8;
         var10 = var7;
         var11 = var6;
         boolean var27 = var5;
         if (var28) {
            List var34 = var19.workSpecDao().getWorkSpecIdAndStatesForName(var3);
            var32 = var2;
            var9 = var8;
            var10 = var7;
            var11 = var6;
            var27 = var5;
            if (!var34.isEmpty()) {
               if (var4 != ExistingWorkPolicy.APPEND) {
                  Iterator var35;
                  if (var4 == ExistingWorkPolicy.KEEP) {
                     label200: {
                        var35 = var34.iterator();

                        WorkSpec.IdAndState var24;
                        do {
                           if (!var35.hasNext()) {
                              break label200;
                           }

                           var24 = (WorkSpec.IdAndState)var35.next();
                        } while(var24.state != WorkInfo.State.ENQUEUED && var24.state != WorkInfo.State.RUNNING);

                        return false;
                     }
                  }

                  CancelWorkRunnable.forName(var3, var0, false).run();
                  WorkSpecDao var25 = var19.workSpecDao();
                  var35 = var34.iterator();

                  while(var35.hasNext()) {
                     var25.delete(((WorkSpec.IdAndState)var35.next()).id);
                  }

                  var17 = true;
                  break label171;
               }

               DependencyDao var33 = var19.dependencyDao();
               ArrayList var23 = new ArrayList();

               for(Iterator var21 = var34.iterator(); var21.hasNext(); var5 = var9) {
                  WorkSpec.IdAndState var36 = (WorkSpec.IdAndState)var21.next();
                  var10 = var7;
                  var8 = var6;
                  var9 = var5;
                  if (!var33.hasDependents(var36.id)) {
                     if (var36.state == WorkInfo.State.SUCCEEDED) {
                        var9 = true;
                     } else {
                        var9 = false;
                     }

                     if (var36.state == WorkInfo.State.FAILED) {
                        var8 = true;
                     } else {
                        var8 = var6;
                        if (var36.state == WorkInfo.State.CANCELLED) {
                           var5 = true;
                           var8 = var6;
                        }
                     }

                     var23.add(var36.id);
                     var10 = var9 & var7;
                     var9 = var5;
                  }

                  var7 = var10;
                  var6 = var8;
               }

               var32 = (String[])var23.toArray(var2);
               if (var32.length > 0) {
                  var9 = true;
                  var10 = var7;
                  var11 = var6;
                  var27 = var5;
               } else {
                  var9 = false;
                  var27 = var5;
                  var11 = var6;
                  var10 = var7;
               }
            }
         }

         var17 = false;
         var5 = var27;
         var6 = var11;
         var7 = var10;
         var8 = var9;
         var2 = var32;
      }

      Iterator var22 = var1.iterator();

      while(var22.hasNext()) {
         WorkRequest var26 = (WorkRequest)var22.next();
         WorkSpec var37 = var26.getWorkSpec();
         if (var8 && !var7) {
            if (var6) {
               var37.state = WorkInfo.State.FAILED;
            } else if (var5) {
               var37.state = WorkInfo.State.CANCELLED;
            } else {
               var37.state = WorkInfo.State.BLOCKED;
            }
         } else if (!var37.isPeriodic()) {
            var37.periodStartTime = var15;
         } else {
            var37.periodStartTime = 0L;
         }

         if (VERSION.SDK_INT >= 23 && VERSION.SDK_INT <= 25) {
            tryDelegateConstrainedWorkSpec(var37);
         } else if (VERSION.SDK_INT <= 22 && usesScheduler(var0, "androidx.work.impl.background.gcm.GcmScheduler")) {
            tryDelegateConstrainedWorkSpec(var37);
         }

         if (var37.state == WorkInfo.State.ENQUEUED) {
            var17 = true;
         }

         var19.workSpecDao().insertWorkSpec(var37);
         if (var8) {
            int var29 = var2.length;

            for(int var30 = 0; var30 < var29; ++var30) {
               var18 = var2[var30];
               Dependency var39 = new Dependency(var26.getStringId(), var18);
               var19.dependencyDao().insertDependency(var39);
            }
         }

         Iterator var38 = var26.getTags().iterator();

         while(var38.hasNext()) {
            var18 = (String)var38.next();
            var19.workTagDao().insert(new WorkTag(var18, var26.getStringId()));
         }

         if (var14) {
            var19.workNameDao().insert(new WorkName(var3, var26.getStringId()));
         }
      }

      return var17;
   }

   private static boolean processContinuation(WorkContinuationImpl var0) {
      List var2 = var0.getParents();
      boolean var1 = false;
      if (var2 != null) {
         Iterator var4 = var2.iterator();
         var1 = false;

         while(var4.hasNext()) {
            WorkContinuationImpl var3 = (WorkContinuationImpl)var4.next();
            if (!var3.isEnqueued()) {
               var1 |= processContinuation(var3);
            } else {
               Logger.get().warning(TAG, String.format("Already enqueued work ids (%s).", TextUtils.join(", ", var3.getIds())));
            }
         }
      }

      return enqueueContinuation(var0) | var1;
   }

   private static void tryDelegateConstrainedWorkSpec(WorkSpec var0) {
      Constraints var1 = var0.constraints;
      if (var1.requiresBatteryNotLow() || var1.requiresStorageNotLow()) {
         String var2 = var0.workerClassName;
         Data.Builder var3 = new Data.Builder();
         var3.putAll(var0.input).putString("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", var2);
         var0.workerClassName = ConstraintTrackingWorker.class.getName();
         var0.input = var3.build();
      }

   }

   private static boolean usesScheduler(WorkManagerImpl param0, String param1) {
      // $FF: Couldn't be decompiled
   }

   public boolean addToDatabase() {
      WorkDatabase var2 = this.mWorkContinuation.getWorkManagerImpl().getWorkDatabase();
      var2.beginTransaction();

      boolean var1;
      try {
         var1 = processContinuation(this.mWorkContinuation);
         var2.setTransactionSuccessful();
      } finally {
         var2.endTransaction();
      }

      return var1;
   }

   public Operation getOperation() {
      return this.mOperation;
   }

   public void run() {
      try {
         if (this.mWorkContinuation.hasCycles()) {
            IllegalStateException var1 = new IllegalStateException(String.format("WorkContinuation has cycles (%s)", this.mWorkContinuation));
            throw var1;
         }

         if (this.addToDatabase()) {
            PackageManagerHelper.setComponentEnabled(this.mWorkContinuation.getWorkManagerImpl().getApplicationContext(), RescheduleReceiver.class, true);
            this.scheduleWorkInBackground();
         }

         this.mOperation.setState(Operation.SUCCESS);
      } catch (Throwable var3) {
         this.mOperation.setState(new Operation.State.FAILURE(var3));
         return;
      }

   }

   public void scheduleWorkInBackground() {
      WorkManagerImpl var1 = this.mWorkContinuation.getWorkManagerImpl();
      Schedulers.schedule(var1.getConfiguration(), var1.getWorkDatabase(), var1.getSchedulers());
   }
}
