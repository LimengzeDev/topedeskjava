package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.constraints.WorkConstraintsCallback;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;

public class ConstraintTrackingWorker extends ListenableWorker implements WorkConstraintsCallback {
   public static final String ARGUMENT_CLASS_NAME = "androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME";
   private static final String TAG = Logger.tagWithPrefix("ConstraintTrkngWrkr");
   volatile boolean mAreConstraintsUnmet;
   private ListenableWorker mDelegate;
   SettableFuture<ListenableWorker.Result> mFuture;
   final Object mLock;
   private WorkerParameters mWorkerParameters;

   public ConstraintTrackingWorker(Context var1, WorkerParameters var2) {
      super(var1, var2);
      this.mWorkerParameters = var2;
      this.mLock = new Object();
      this.mAreConstraintsUnmet = false;
      this.mFuture = SettableFuture.create();
   }

   public ListenableWorker getDelegate() {
      return this.mDelegate;
   }

   public TaskExecutor getTaskExecutor() {
      return WorkManagerImpl.getInstance(this.getApplicationContext()).getWorkTaskExecutor();
   }

   public WorkDatabase getWorkDatabase() {
      return WorkManagerImpl.getInstance(this.getApplicationContext()).getWorkDatabase();
   }

   public void onAllConstraintsMet(List<String> var1) {
   }

   public void onAllConstraintsNotMet(List<String> param1) {
      // $FF: Couldn't be decompiled
   }

   public void onStopped() {
      super.onStopped();
      ListenableWorker var1 = this.mDelegate;
      if (var1 != null) {
         var1.stop();
      }

   }

   void setFutureFailed() {
      this.mFuture.set(ListenableWorker.Result.failure());
   }

   void setFutureRetry() {
      this.mFuture.set(ListenableWorker.Result.retry());
   }

   void setupAndRunConstraintTrackingWork() {
      String var1 = this.getInputData().getString("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
      if (TextUtils.isEmpty(var1)) {
         Logger.get().error(TAG, "No worker to delegate to.");
         this.setFutureFailed();
      } else {
         ListenableWorker var2 = this.getWorkerFactory().createWorkerWithDefaultFallback(this.getApplicationContext(), var1, this.mWorkerParameters);
         this.mDelegate = var2;
         if (var2 == null) {
            Logger.get().debug(TAG, "No worker to delegate to.");
            this.setFutureFailed();
         } else {
            WorkSpec var36 = this.getWorkDatabase().workSpecDao().getWorkSpec(this.getId().toString());
            if (var36 == null) {
               this.setFutureFailed();
            } else {
               WorkConstraintsTracker var3 = new WorkConstraintsTracker(this.getApplicationContext(), this.getTaskExecutor(), this);
               var3.replace(Collections.singletonList(var36));
               if (var3.areAllConstraintsMet(this.getId().toString())) {
                  Logger.get().debug(TAG, String.format("Constraints met for delegate %s", var1));

                  try {
                     ListenableFuture var39 = this.mDelegate.startWork();
                     Runnable var40 = new Runnable(this, var39) {
                        final ConstraintTrackingWorker this$0;
                        final ListenableFuture val$innerFuture;

                        {
                           this.this$0 = var1;
                           this.val$innerFuture = var2;
                        }

                        public void run() {
                           Object var2 = this.this$0.mLock;
                           synchronized(var2){}

                           Throwable var10000;
                           boolean var10001;
                           label195: {
                              label189: {
                                 try {
                                    if (this.this$0.mAreConstraintsUnmet) {
                                       this.this$0.setFutureRetry();
                                       break label189;
                                    }
                                 } catch (Throwable var22) {
                                    var10000 = var22;
                                    var10001 = false;
                                    break label195;
                                 }

                                 try {
                                    this.this$0.mFuture.setFuture(this.val$innerFuture);
                                 } catch (Throwable var21) {
                                    var10000 = var21;
                                    var10001 = false;
                                    break label195;
                                 }
                              }

                              label180:
                              try {
                                 return;
                              } catch (Throwable var20) {
                                 var10000 = var20;
                                 var10001 = false;
                                 break label180;
                              }
                           }

                           while(true) {
                              Throwable var1 = var10000;

                              try {
                                 throw var1;
                              } catch (Throwable var19) {
                                 var10000 = var19;
                                 var10001 = false;
                                 continue;
                              }
                           }
                        }
                     };
                     var39.addListener(var40, this.getBackgroundExecutor());
                  } catch (Throwable var34) {
                     Logger var4 = Logger.get();
                     String var37 = TAG;
                     var4.debug(var37, String.format("Delegated worker %s threw exception in startWork.", var1), var34);
                     Object var35 = this.mLock;
                     synchronized(var35){}

                     Throwable var10000;
                     boolean var10001;
                     label361: {
                        label379: {
                           try {
                              if (this.mAreConstraintsUnmet) {
                                 Logger.get().debug(var37, "Constraints were unmet, Retrying.");
                                 this.setFutureRetry();
                                 break label379;
                              }
                           } catch (Throwable var33) {
                              var10000 = var33;
                              var10001 = false;
                              break label361;
                           }

                           try {
                              this.setFutureFailed();
                           } catch (Throwable var32) {
                              var10000 = var32;
                              var10001 = false;
                              break label361;
                           }
                        }

                        label351:
                        try {
                           return;
                        } catch (Throwable var31) {
                           var10000 = var31;
                           var10001 = false;
                           break label351;
                        }
                     }

                     while(true) {
                        Throwable var38 = var10000;

                        try {
                           throw var38;
                        } catch (Throwable var30) {
                           var10000 = var30;
                           var10001 = false;
                           continue;
                        }
                     }
                  }
               } else {
                  Logger.get().debug(TAG, String.format("Constraints not met for delegate %s. Requesting retry.", var1));
                  this.setFutureRetry();
               }

            }
         }
      }
   }

   public ListenableFuture<ListenableWorker.Result> startWork() {
      this.getBackgroundExecutor().execute(new Runnable(this) {
         final ConstraintTrackingWorker this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            this.this$0.setupAndRunConstraintTrackingWork();
         }
      });
      return this.mFuture;
   }
}
