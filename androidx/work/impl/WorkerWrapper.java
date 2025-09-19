package androidx.work.impl;

import android.content.Context;
import androidx.work.Configuration;
import androidx.work.Data;
import androidx.work.InputMerger;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.WorkerParameters;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.foreground.ForegroundProcessor;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkTagDao;
import androidx.work.impl.utils.PackageManagerHelper;
import androidx.work.impl.utils.WorkForegroundUpdater;
import androidx.work.impl.utils.WorkProgressUpdater;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

public class WorkerWrapper implements Runnable {
   static final String TAG = Logger.tagWithPrefix("WorkerWrapper");
   Context mAppContext;
   private Configuration mConfiguration;
   private DependencyDao mDependencyDao;
   private ForegroundProcessor mForegroundProcessor;
   SettableFuture<Boolean> mFuture = SettableFuture.create();
   ListenableFuture<ListenableWorker.Result> mInnerFuture = null;
   private volatile boolean mInterrupted;
   ListenableWorker.Result mResult = ListenableWorker.Result.failure();
   private WorkerParameters.RuntimeExtras mRuntimeExtras;
   private List<Scheduler> mSchedulers;
   private List<String> mTags;
   private WorkDatabase mWorkDatabase;
   private String mWorkDescription;
   WorkSpec mWorkSpec;
   private WorkSpecDao mWorkSpecDao;
   private String mWorkSpecId;
   private WorkTagDao mWorkTagDao;
   private TaskExecutor mWorkTaskExecutor;
   ListenableWorker mWorker;

   WorkerWrapper(Builder var1) {
      this.mAppContext = var1.mAppContext;
      this.mWorkTaskExecutor = var1.mWorkTaskExecutor;
      this.mForegroundProcessor = var1.mForegroundProcessor;
      this.mWorkSpecId = var1.mWorkSpecId;
      this.mSchedulers = var1.mSchedulers;
      this.mRuntimeExtras = var1.mRuntimeExtras;
      this.mWorker = var1.mWorker;
      this.mConfiguration = var1.mConfiguration;
      WorkDatabase var2 = var1.mWorkDatabase;
      this.mWorkDatabase = var2;
      this.mWorkSpecDao = var2.workSpecDao();
      this.mDependencyDao = this.mWorkDatabase.dependencyDao();
      this.mWorkTagDao = this.mWorkDatabase.workTagDao();
   }

   private String createWorkDescription(List<String> var1) {
      StringBuilder var3 = new StringBuilder("Work [ id=");
      var3.append(this.mWorkSpecId);
      var3.append(", tags={ ");
      Iterator var5 = var1.iterator();

      String var4;
      for(boolean var2 = true; var5.hasNext(); var3.append(var4)) {
         var4 = (String)var5.next();
         if (var2) {
            var2 = false;
         } else {
            var3.append(", ");
         }
      }

      var3.append(" } ]");
      return var3.toString();
   }

   private void handleResult(ListenableWorker.Result var1) {
      if (var1 instanceof ListenableWorker.Result.Success) {
         Logger.get().info(TAG, String.format("Worker result SUCCESS for %s", this.mWorkDescription));
         if (this.mWorkSpec.isPeriodic()) {
            this.resetPeriodicAndResolve();
         } else {
            this.setSucceededAndResolve();
         }
      } else if (var1 instanceof ListenableWorker.Result.Retry) {
         Logger.get().info(TAG, String.format("Worker result RETRY for %s", this.mWorkDescription));
         this.rescheduleAndResolve();
      } else {
         Logger.get().info(TAG, String.format("Worker result FAILURE for %s", this.mWorkDescription));
         if (this.mWorkSpec.isPeriodic()) {
            this.resetPeriodicAndResolve();
         } else {
            this.setFailedAndResolve();
         }
      }

   }

   private void iterativelyFailWorkAndDependents(String var1) {
      LinkedList var2 = new LinkedList();
      var2.add(var1);

      for(; !var2.isEmpty(); var2.addAll(this.mDependencyDao.getDependentWorkIds(var1))) {
         var1 = (String)var2.remove();
         if (this.mWorkSpecDao.getState(var1) != WorkInfo.State.CANCELLED) {
            this.mWorkSpecDao.setState(WorkInfo.State.FAILED, var1);
         }
      }

   }

   private void rescheduleAndResolve() {
      this.mWorkDatabase.beginTransaction();

      try {
         this.mWorkSpecDao.setState(WorkInfo.State.ENQUEUED, this.mWorkSpecId);
         this.mWorkSpecDao.setPeriodStartTime(this.mWorkSpecId, System.currentTimeMillis());
         this.mWorkSpecDao.markWorkSpecScheduled(this.mWorkSpecId, -1L);
         this.mWorkDatabase.setTransactionSuccessful();
      } finally {
         this.mWorkDatabase.endTransaction();
         this.resolve(true);
      }

   }

   private void resetPeriodicAndResolve() {
      this.mWorkDatabase.beginTransaction();

      try {
         this.mWorkSpecDao.setPeriodStartTime(this.mWorkSpecId, System.currentTimeMillis());
         this.mWorkSpecDao.setState(WorkInfo.State.ENQUEUED, this.mWorkSpecId);
         this.mWorkSpecDao.resetWorkSpecRunAttemptCount(this.mWorkSpecId);
         this.mWorkSpecDao.markWorkSpecScheduled(this.mWorkSpecId, -1L);
         this.mWorkDatabase.setTransactionSuccessful();
      } finally {
         this.mWorkDatabase.endTransaction();
         this.resolve(false);
      }

   }

   private void resolve(boolean var1) {
      this.mWorkDatabase.beginTransaction();

      label533: {
         Throwable var10000;
         label537: {
            List var3;
            boolean var10001;
            try {
               var3 = this.mWorkDatabase.workSpecDao().getAllUnfinishedWork();
            } catch (Throwable var59) {
               var10000 = var59;
               var10001 = false;
               break label537;
            }

            boolean var2;
            label528: {
               label527: {
                  if (var3 != null) {
                     try {
                        if (!var3.isEmpty()) {
                           break label527;
                        }
                     } catch (Throwable var58) {
                        var10000 = var58;
                        var10001 = false;
                        break label537;
                     }
                  }

                  var2 = true;
                  break label528;
               }

               var2 = false;
            }

            if (var2) {
               try {
                  PackageManagerHelper.setComponentEnabled(this.mAppContext, RescheduleReceiver.class, false);
               } catch (Throwable var57) {
                  var10000 = var57;
                  var10001 = false;
                  break label537;
               }
            }

            if (var1) {
               try {
                  this.mWorkSpecDao.markWorkSpecScheduled(this.mWorkSpecId, -1L);
               } catch (Throwable var56) {
                  var10000 = var56;
                  var10001 = false;
                  break label537;
               }
            }

            label511: {
               ListenableWorker var60;
               try {
                  if (this.mWorkSpec == null) {
                     break label511;
                  }

                  var60 = this.mWorker;
               } catch (Throwable var55) {
                  var10000 = var55;
                  var10001 = false;
                  break label537;
               }

               if (var60 != null) {
                  try {
                     if (var60.isRunInForeground()) {
                        this.mForegroundProcessor.stopForeground(this.mWorkSpecId);
                     }
                  } catch (Throwable var54) {
                     var10000 = var54;
                     var10001 = false;
                     break label537;
                  }
               }
            }

            label503:
            try {
               this.mWorkDatabase.setTransactionSuccessful();
               break label533;
            } catch (Throwable var53) {
               var10000 = var53;
               var10001 = false;
               break label503;
            }
         }

         Throwable var61 = var10000;
         this.mWorkDatabase.endTransaction();
         throw var61;
      }

      this.mWorkDatabase.endTransaction();
      this.mFuture.set(var1);
   }

   private void resolveIncorrectStatus() {
      WorkInfo.State var1 = this.mWorkSpecDao.getState(this.mWorkSpecId);
      if (var1 == WorkInfo.State.RUNNING) {
         Logger.get().debug(TAG, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", this.mWorkSpecId));
         this.resolve(true);
      } else {
         Logger.get().debug(TAG, String.format("Status for %s is %s; not doing any work", this.mWorkSpecId, var1));
         this.resolve(false);
      }

   }

   private void runWorker() {
      if (!this.tryCheckForInterruptionAndResolve()) {
         this.mWorkDatabase.beginTransaction();

         label850: {
            label849: {
               Throwable var10000;
               label856: {
                  WorkSpec var4;
                  boolean var10001;
                  try {
                     var4 = this.mWorkSpecDao.getWorkSpec(this.mWorkSpecId);
                     this.mWorkSpec = var4;
                  } catch (Throwable var59) {
                     var10000 = var59;
                     var10001 = false;
                     break label856;
                  }

                  if (var4 == null) {
                     label817: {
                        try {
                           Logger.get().error(TAG, String.format("Didn't find WorkSpec for id %s", this.mWorkSpecId));
                           this.resolve(false);
                        } catch (Throwable var55) {
                           var10000 = var55;
                           var10001 = false;
                           break label817;
                        }

                        this.mWorkDatabase.endTransaction();
                        return;
                     }
                  } else {
                     label859: {
                        try {
                           if (var4.state != WorkInfo.State.ENQUEUED) {
                              this.resolveIncorrectStatus();
                              this.mWorkDatabase.setTransactionSuccessful();
                              Logger.get().debug(TAG, String.format("%s is not in ENQUEUED state. Nothing more to do.", this.mWorkSpec.workerClassName));
                              break label849;
                           }
                        } catch (Throwable var58) {
                           var10000 = var58;
                           var10001 = false;
                           break label859;
                        }

                        label857: {
                           try {
                              if (!this.mWorkSpec.isPeriodic() && !this.mWorkSpec.isBackedOff()) {
                                 break label857;
                              }
                           } catch (Throwable var61) {
                              var10000 = var61;
                              var10001 = false;
                              break label859;
                           }

                           boolean var1;
                           long var2;
                           label835: {
                              label834: {
                                 try {
                                    var2 = System.currentTimeMillis();
                                    if (this.mWorkSpec.periodStartTime == 0L) {
                                       break label834;
                                    }
                                 } catch (Throwable var60) {
                                    var10000 = var60;
                                    var10001 = false;
                                    break label859;
                                 }

                                 var1 = false;
                                 break label835;
                              }

                              var1 = true;
                           }

                           if (!var1) {
                              try {
                                 if (var2 < this.mWorkSpec.calculateNextRunTime()) {
                                    Logger.get().debug(TAG, String.format("Delaying execution for %s because it is being executed before schedule.", this.mWorkSpec.workerClassName));
                                    this.resolve(true);
                                    break label850;
                                 }
                              } catch (Throwable var57) {
                                 var10000 = var57;
                                 var10001 = false;
                                 break label859;
                              }
                           }
                        }

                        try {
                           this.mWorkDatabase.setTransactionSuccessful();
                        } catch (Throwable var56) {
                           var10000 = var56;
                           var10001 = false;
                           break label859;
                        }

                        this.mWorkDatabase.endTransaction();
                        Data var62;
                        if (this.mWorkSpec.isPeriodic()) {
                           var62 = this.mWorkSpec.input;
                        } else {
                           InputMerger var63 = this.mConfiguration.getInputMergerFactory().createInputMergerWithDefaultFallback(this.mWorkSpec.inputMergerClassName);
                           if (var63 == null) {
                              Logger.get().error(TAG, String.format("Could not create Input Merger %s", this.mWorkSpec.inputMergerClassName));
                              this.setFailedAndResolve();
                              return;
                           }

                           ArrayList var5 = new ArrayList();
                           var5.add(this.mWorkSpec.input);
                           var5.addAll(this.mWorkSpecDao.getInputsFromPrerequisites(this.mWorkSpecId));
                           var62 = var63.merge(var5);
                        }

                        WorkerParameters var64 = new WorkerParameters(UUID.fromString(this.mWorkSpecId), var62, this.mTags, this.mRuntimeExtras, this.mWorkSpec.runAttemptCount, this.mConfiguration.getExecutor(), this.mWorkTaskExecutor, this.mConfiguration.getWorkerFactory(), new WorkProgressUpdater(this.mWorkDatabase, this.mWorkTaskExecutor), new WorkForegroundUpdater(this.mForegroundProcessor, this.mWorkTaskExecutor));
                        if (this.mWorker == null) {
                           this.mWorker = this.mConfiguration.getWorkerFactory().createWorkerWithDefaultFallback(this.mAppContext, this.mWorkSpec.workerClassName, var64);
                        }

                        ListenableWorker var65 = this.mWorker;
                        if (var65 == null) {
                           Logger.get().error(TAG, String.format("Could not create Worker %s", this.mWorkSpec.workerClassName));
                           this.setFailedAndResolve();
                           return;
                        }

                        if (var65.isUsed()) {
                           Logger.get().error(TAG, String.format("Received an already-used Worker %s; WorkerFactory should return new instances", this.mWorkSpec.workerClassName));
                           this.setFailedAndResolve();
                           return;
                        }

                        this.mWorker.setUsed();
                        if (this.trySetRunning()) {
                           if (this.tryCheckForInterruptionAndResolve()) {
                              return;
                           }

                           SettableFuture var66 = SettableFuture.create();
                           this.mWorkTaskExecutor.getMainThreadExecutor().execute(new Runnable(this, var66) {
                              final WorkerWrapper this$0;
                              final SettableFuture val$future;

                              {
                                 this.this$0 = var1;
                                 this.val$future = var2;
                              }

                              public void run() {
                                 try {
                                    Logger.get().debug(WorkerWrapper.TAG, String.format("Starting work for %s", this.this$0.mWorkSpec.workerClassName));
                                    WorkerWrapper var1 = this.this$0;
                                    var1.mInnerFuture = var1.mWorker.startWork();
                                    this.val$future.setFuture(this.this$0.mInnerFuture);
                                 } catch (Throwable var3) {
                                    this.val$future.setException(var3);
                                    return;
                                 }

                              }
                           });
                           var66.addListener(new Runnable(this, var66, this.mWorkDescription) {
                              final WorkerWrapper this$0;
                              final SettableFuture val$future;
                              final String val$workDescription;

                              {
                                 this.this$0 = var1;
                                 this.val$future = var2;
                                 this.val$workDescription = var3;
                              }

                              public void run() {
                                 // $FF: Couldn't be decompiled
                              }
                           }, this.mWorkTaskExecutor.getBackgroundExecutor());
                        } else {
                           this.resolveIncorrectStatus();
                        }

                        return;
                     }
                  }
               }

               Throwable var67 = var10000;
               this.mWorkDatabase.endTransaction();
               throw var67;
            }

            this.mWorkDatabase.endTransaction();
            return;
         }

         this.mWorkDatabase.endTransaction();
      }
   }

   private void setSucceededAndResolve() {
      this.mWorkDatabase.beginTransaction();

      label161: {
         Throwable var10000;
         label165: {
            long var1;
            boolean var10001;
            Iterator var4;
            try {
               this.mWorkSpecDao.setState(WorkInfo.State.SUCCEEDED, this.mWorkSpecId);
               Data var3 = ((ListenableWorker.Result.Success)this.mResult).getOutputData();
               this.mWorkSpecDao.setOutput(this.mWorkSpecId, var3);
               var1 = System.currentTimeMillis();
               var4 = this.mDependencyDao.getDependentWorkIds(this.mWorkSpecId).iterator();
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label165;
            }

            while(true) {
               try {
                  if (!var4.hasNext()) {
                     break;
                  }

                  String var17 = (String)var4.next();
                  if (this.mWorkSpecDao.getState(var17) == WorkInfo.State.BLOCKED && this.mDependencyDao.hasCompletedAllPrerequisites(var17)) {
                     Logger.get().info(TAG, String.format("Setting status to enqueued for %s", var17));
                     this.mWorkSpecDao.setState(WorkInfo.State.ENQUEUED, var17);
                     this.mWorkSpecDao.setPeriodStartTime(var17, var1);
                  }
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label165;
               }
            }

            label145:
            try {
               this.mWorkDatabase.setTransactionSuccessful();
               break label161;
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label145;
            }
         }

         Throwable var18 = var10000;
         this.mWorkDatabase.endTransaction();
         this.resolve(false);
         throw var18;
      }

      this.mWorkDatabase.endTransaction();
      this.resolve(false);
   }

   private boolean tryCheckForInterruptionAndResolve() {
      if (this.mInterrupted) {
         Logger.get().debug(TAG, String.format("Work interrupted for %s", this.mWorkDescription));
         WorkInfo.State var1 = this.mWorkSpecDao.getState(this.mWorkSpecId);
         if (var1 == null) {
            this.resolve(false);
         } else {
            this.resolve(var1.isFinished() ^ true);
         }

         return true;
      } else {
         return false;
      }
   }

   private boolean trySetRunning() {
      this.mWorkDatabase.beginTransaction();

      boolean var1;
      label124: {
         Throwable var10000;
         label128: {
            boolean var10001;
            WorkInfo.State var2;
            WorkInfo.State var3;
            try {
               var2 = this.mWorkSpecDao.getState(this.mWorkSpecId);
               var3 = WorkInfo.State.ENQUEUED;
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label128;
            }

            var1 = true;
            if (var2 == var3) {
               try {
                  this.mWorkSpecDao.setState(WorkInfo.State.RUNNING, this.mWorkSpecId);
                  this.mWorkSpecDao.incrementWorkSpecRunAttemptCount(this.mWorkSpecId);
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label128;
               }
            } else {
               var1 = false;
            }

            label115:
            try {
               this.mWorkDatabase.setTransactionSuccessful();
               break label124;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label115;
            }
         }

         Throwable var16 = var10000;
         this.mWorkDatabase.endTransaction();
         throw var16;
      }

      this.mWorkDatabase.endTransaction();
      return var1;
   }

   public ListenableFuture<Boolean> getFuture() {
      return this.mFuture;
   }

   public void interrupt() {
      this.mInterrupted = true;
      this.tryCheckForInterruptionAndResolve();
      ListenableFuture var2 = this.mInnerFuture;
      boolean var1;
      if (var2 != null) {
         var1 = var2.isDone();
         this.mInnerFuture.cancel(true);
      } else {
         var1 = false;
      }

      ListenableWorker var3 = this.mWorker;
      if (var3 != null && !var1) {
         var3.stop();
      } else {
         String var4 = String.format("WorkSpec %s is already done. Not interrupting.", this.mWorkSpec);
         Logger.get().debug(TAG, var4);
      }

   }

   void onWorkFinished() {
      if (!this.tryCheckForInterruptionAndResolve()) {
         this.mWorkDatabase.beginTransaction();

         label408: {
            Throwable var10000;
            label414: {
               WorkInfo.State var1;
               boolean var10001;
               try {
                  var1 = this.mWorkSpecDao.getState(this.mWorkSpecId);
                  this.mWorkDatabase.workProgressDao().delete(this.mWorkSpecId);
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  break label414;
               }

               if (var1 == null) {
                  try {
                     this.resolve(false);
                  } catch (Throwable var29) {
                     var10000 = var29;
                     var10001 = false;
                     break label414;
                  }
               } else {
                  label418: {
                     try {
                        if (var1 == WorkInfo.State.RUNNING) {
                           this.handleResult(this.mResult);
                           break label418;
                        }
                     } catch (Throwable var30) {
                        var10000 = var30;
                        var10001 = false;
                        break label414;
                     }

                     try {
                        if (!var1.isFinished()) {
                           this.rescheduleAndResolve();
                        }
                     } catch (Throwable var28) {
                        var10000 = var28;
                        var10001 = false;
                        break label414;
                     }
                  }
               }

               label391:
               try {
                  this.mWorkDatabase.setTransactionSuccessful();
                  break label408;
               } catch (Throwable var27) {
                  var10000 = var27;
                  var10001 = false;
                  break label391;
               }
            }

            Throwable var32 = var10000;
            this.mWorkDatabase.endTransaction();
            throw var32;
         }

         this.mWorkDatabase.endTransaction();
      }

      List var33 = this.mSchedulers;
      if (var33 != null) {
         Iterator var34 = var33.iterator();

         while(var34.hasNext()) {
            ((Scheduler)var34.next()).cancel(this.mWorkSpecId);
         }

         Schedulers.schedule(this.mConfiguration, this.mWorkDatabase, this.mSchedulers);
      }

   }

   public void run() {
      List var1 = this.mWorkTagDao.getTagsForWorkSpecId(this.mWorkSpecId);
      this.mTags = var1;
      this.mWorkDescription = this.createWorkDescription(var1);
      this.runWorker();
   }

   void setFailedAndResolve() {
      this.mWorkDatabase.beginTransaction();

      try {
         this.iterativelyFailWorkAndDependents(this.mWorkSpecId);
         Data var1 = ((ListenableWorker.Result.Failure)this.mResult).getOutputData();
         this.mWorkSpecDao.setOutput(this.mWorkSpecId, var1);
         this.mWorkDatabase.setTransactionSuccessful();
      } finally {
         this.mWorkDatabase.endTransaction();
         this.resolve(false);
      }

   }

   public static class Builder {
      Context mAppContext;
      Configuration mConfiguration;
      ForegroundProcessor mForegroundProcessor;
      WorkerParameters.RuntimeExtras mRuntimeExtras = new WorkerParameters.RuntimeExtras();
      List<Scheduler> mSchedulers;
      WorkDatabase mWorkDatabase;
      String mWorkSpecId;
      TaskExecutor mWorkTaskExecutor;
      ListenableWorker mWorker;

      public Builder(Context var1, Configuration var2, TaskExecutor var3, ForegroundProcessor var4, WorkDatabase var5, String var6) {
         this.mAppContext = var1.getApplicationContext();
         this.mWorkTaskExecutor = var3;
         this.mForegroundProcessor = var4;
         this.mConfiguration = var2;
         this.mWorkDatabase = var5;
         this.mWorkSpecId = var6;
      }

      public WorkerWrapper build() {
         return new WorkerWrapper(this);
      }

      public Builder withRuntimeExtras(WorkerParameters.RuntimeExtras var1) {
         if (var1 != null) {
            this.mRuntimeExtras = var1;
         }

         return this;
      }

      public Builder withSchedulers(List<Scheduler> var1) {
         this.mSchedulers = var1;
         return this;
      }

      public Builder withWorker(ListenableWorker var1) {
         this.mWorker = var1;
         return this;
      }
   }
}
