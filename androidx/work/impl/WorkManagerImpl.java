package androidx.work.impl;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build.VERSION;
import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.work.Configuration;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.Logger;
import androidx.work.OneTimeWorkRequest;
import androidx.work.Operation;
import androidx.work.PeriodicWorkRequest;
import androidx.work.R;
import androidx.work.WorkContinuation;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import androidx.work.WorkerParameters;
import androidx.work.impl.background.greedy.GreedyScheduler;
import androidx.work.impl.background.systemjob.SystemJobScheduler;
import androidx.work.impl.foreground.SystemForegroundDispatcher;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.CancelWorkRunnable;
import androidx.work.impl.utils.ForceStopRunnable;
import androidx.work.impl.utils.LiveDataUtils;
import androidx.work.impl.utils.PreferenceUtils;
import androidx.work.impl.utils.PruneWorkRunnable;
import androidx.work.impl.utils.StartWorkRunnable;
import androidx.work.impl.utils.StatusRunnable;
import androidx.work.impl.utils.StopWorkRunnable;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import androidx.work.impl.utils.taskexecutor.WorkManagerTaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class WorkManagerImpl extends WorkManager {
   public static final int MAX_PRE_JOB_SCHEDULER_API_LEVEL = 22;
   public static final int MIN_JOB_SCHEDULER_API_LEVEL = 23;
   private static WorkManagerImpl sDefaultInstance;
   private static WorkManagerImpl sDelegatedInstance;
   private static final Object sLock = new Object();
   private Configuration mConfiguration;
   private Context mContext;
   private boolean mForceStopRunnableCompleted;
   private PreferenceUtils mPreferenceUtils;
   private Processor mProcessor;
   private BroadcastReceiver.PendingResult mRescheduleReceiverResult;
   private List<Scheduler> mSchedulers;
   private WorkDatabase mWorkDatabase;
   private TaskExecutor mWorkTaskExecutor;

   public WorkManagerImpl(Context var1, Configuration var2, TaskExecutor var3) {
      this(var1, var2, var3, var1.getResources().getBoolean(R.bool.workmanager_test_configuration));
   }

   public WorkManagerImpl(Context var1, Configuration var2, TaskExecutor var3, WorkDatabase var4) {
      Context var5 = var1.getApplicationContext();
      Logger.setLogger(new Logger.LogcatLogger(var2.getMinimumLoggingLevel()));
      List var6 = this.createSchedulers(var5, var3);
      this.internalInit(var1, var2, var3, var4, var6, new Processor(var1, var2, var3, var4, var6));
   }

   public WorkManagerImpl(Context var1, Configuration var2, TaskExecutor var3, WorkDatabase var4, List<Scheduler> var5, Processor var6) {
      this.internalInit(var1, var2, var3, var4, var5, var6);
   }

   public WorkManagerImpl(Context var1, Configuration var2, TaskExecutor var3, boolean var4) {
      this(var1, var2, var3, WorkDatabase.create(var1.getApplicationContext(), var3.getBackgroundExecutor(), var4));
   }

   private WorkContinuationImpl createWorkContinuationForUniquePeriodicWork(String var1, ExistingPeriodicWorkPolicy var2, PeriodicWorkRequest var3) {
      ExistingWorkPolicy var4;
      if (var2 == ExistingPeriodicWorkPolicy.KEEP) {
         var4 = ExistingWorkPolicy.KEEP;
      } else {
         var4 = ExistingWorkPolicy.REPLACE;
      }

      return new WorkContinuationImpl(this, var1, var4, Collections.singletonList(var3));
   }

   @Deprecated
   public static WorkManagerImpl getInstance() {
      Object var0 = sLock;
      synchronized(var0){}

      Throwable var10000;
      boolean var10001;
      label164: {
         WorkManagerImpl var1;
         try {
            var1 = sDelegatedInstance;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label164;
         }

         if (var1 != null) {
            label158:
            try {
               return var1;
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               break label158;
            }
         } else {
            label160:
            try {
               var1 = sDefaultInstance;
               return var1;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               break label160;
            }
         }
      }

      while(true) {
         Throwable var22 = var10000;

         try {
            throw var22;
         } catch (Throwable var18) {
            var10000 = var18;
            var10001 = false;
            continue;
         }
      }
   }

   public static WorkManagerImpl getInstance(Context var0) {
      Object var3 = sLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label287: {
         WorkManagerImpl var2;
         try {
            var2 = getInstance();
         } catch (Throwable var33) {
            var10000 = var33;
            var10001 = false;
            break label287;
         }

         label279: {
            WorkManagerImpl var1 = var2;
            if (var2 == null) {
               try {
                  var0 = var0.getApplicationContext();
                  if (!(var0 instanceof Configuration.Provider)) {
                     break label279;
                  }

                  initialize(var0, ((Configuration.Provider)var0).getWorkManagerConfiguration());
                  var1 = getInstance(var0);
               } catch (Throwable var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label287;
               }
            }

            try {
               return var1;
            } catch (Throwable var31) {
               var10000 = var31;
               var10001 = false;
               break label287;
            }
         }

         label269:
         try {
            IllegalStateException var35 = new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
            throw var35;
         } catch (Throwable var30) {
            var10000 = var30;
            var10001 = false;
            break label269;
         }
      }

      while(true) {
         Throwable var34 = var10000;

         try {
            throw var34;
         } catch (Throwable var29) {
            var10000 = var29;
            var10001 = false;
            continue;
         }
      }
   }

   public static void initialize(Context var0, Configuration var1) {
      Object var2 = sLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label473: {
         WorkManagerImpl var3;
         try {
            var3 = sDelegatedInstance;
         } catch (Throwable var60) {
            var10000 = var60;
            var10001 = false;
            break label473;
         }

         if (var3 != null) {
            label472: {
               try {
                  if (sDefaultInstance == null) {
                     break label472;
                  }
               } catch (Throwable var59) {
                  var10000 = var59;
                  var10001 = false;
                  break label473;
               }

               try {
                  IllegalStateException var61 = new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                  throw var61;
               } catch (Throwable var55) {
                  var10000 = var55;
                  var10001 = false;
                  break label473;
               }
            }
         }

         if (var3 == null) {
            try {
               var0 = var0.getApplicationContext();
               if (sDefaultInstance == null) {
                  WorkManagerTaskExecutor var63 = new WorkManagerTaskExecutor(var1.getTaskExecutor());
                  WorkManagerImpl var4 = new WorkManagerImpl(var0, var1, var63);
                  sDefaultInstance = var4;
               }
            } catch (Throwable var58) {
               var10000 = var58;
               var10001 = false;
               break label473;
            }

            try {
               sDelegatedInstance = sDefaultInstance;
            } catch (Throwable var57) {
               var10000 = var57;
               var10001 = false;
               break label473;
            }
         }

         label446:
         try {
            return;
         } catch (Throwable var56) {
            var10000 = var56;
            var10001 = false;
            break label446;
         }
      }

      while(true) {
         Throwable var62 = var10000;

         try {
            throw var62;
         } catch (Throwable var54) {
            var10000 = var54;
            var10001 = false;
            continue;
         }
      }
   }

   private void internalInit(Context var1, Configuration var2, TaskExecutor var3, WorkDatabase var4, List<Scheduler> var5, Processor var6) {
      var1 = var1.getApplicationContext();
      this.mContext = var1;
      this.mConfiguration = var2;
      this.mWorkTaskExecutor = var3;
      this.mWorkDatabase = var4;
      this.mSchedulers = var5;
      this.mProcessor = var6;
      this.mPreferenceUtils = new PreferenceUtils(var4);
      this.mForceStopRunnableCompleted = false;
      this.mWorkTaskExecutor.executeOnBackgroundThread(new ForceStopRunnable(var1, this));
   }

   public static void setDelegate(WorkManagerImpl param0) {
      // $FF: Couldn't be decompiled
   }

   public WorkContinuation beginUniqueWork(String var1, ExistingWorkPolicy var2, List<OneTimeWorkRequest> var3) {
      if (!var3.isEmpty()) {
         return new WorkContinuationImpl(this, var1, var2, var3);
      } else {
         throw new IllegalArgumentException("beginUniqueWork needs at least one OneTimeWorkRequest.");
      }
   }

   public WorkContinuation beginWith(List<OneTimeWorkRequest> var1) {
      if (!var1.isEmpty()) {
         return new WorkContinuationImpl(this, var1);
      } else {
         throw new IllegalArgumentException("beginWith needs at least one OneTimeWorkRequest.");
      }
   }

   public Operation cancelAllWork() {
      CancelWorkRunnable var1 = CancelWorkRunnable.forAll(this);
      this.mWorkTaskExecutor.executeOnBackgroundThread(var1);
      return var1.getOperation();
   }

   public Operation cancelAllWorkByTag(String var1) {
      CancelWorkRunnable var2 = CancelWorkRunnable.forTag(var1, this);
      this.mWorkTaskExecutor.executeOnBackgroundThread(var2);
      return var2.getOperation();
   }

   public Operation cancelUniqueWork(String var1) {
      CancelWorkRunnable var2 = CancelWorkRunnable.forName(var1, this, true);
      this.mWorkTaskExecutor.executeOnBackgroundThread(var2);
      return var2.getOperation();
   }

   public Operation cancelWorkById(UUID var1) {
      CancelWorkRunnable var2 = CancelWorkRunnable.forId(var1, this);
      this.mWorkTaskExecutor.executeOnBackgroundThread(var2);
      return var2.getOperation();
   }

   public PendingIntent createCancelPendingIntent(UUID var1) {
      Intent var2 = SystemForegroundDispatcher.createCancelWorkIntent(this.mContext, var1.toString());
      return PendingIntent.getService(this.mContext, 0, var2, 134217728);
   }

   public List<Scheduler> createSchedulers(Context var1, TaskExecutor var2) {
      return Arrays.asList(Schedulers.createBestAvailableBackgroundScheduler(var1, this), new GreedyScheduler(var1, var2, this));
   }

   public Operation enqueue(List<? extends WorkRequest> var1) {
      if (!var1.isEmpty()) {
         return (new WorkContinuationImpl(this, var1)).enqueue();
      } else {
         throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
      }
   }

   public Operation enqueueUniquePeriodicWork(String var1, ExistingPeriodicWorkPolicy var2, PeriodicWorkRequest var3) {
      return this.createWorkContinuationForUniquePeriodicWork(var1, var2, var3).enqueue();
   }

   public Operation enqueueUniqueWork(String var1, ExistingWorkPolicy var2, List<OneTimeWorkRequest> var3) {
      return (new WorkContinuationImpl(this, var1, var2, var3)).enqueue();
   }

   public Context getApplicationContext() {
      return this.mContext;
   }

   public Configuration getConfiguration() {
      return this.mConfiguration;
   }

   public ListenableFuture<Long> getLastCancelAllTimeMillis() {
      SettableFuture var1 = SettableFuture.create();
      PreferenceUtils var2 = this.mPreferenceUtils;
      this.mWorkTaskExecutor.executeOnBackgroundThread(new Runnable(this, var1, var2) {
         final WorkManagerImpl this$0;
         final SettableFuture val$future;
         final PreferenceUtils val$preferenceUtils;

         {
            this.this$0 = var1;
            this.val$future = var2;
            this.val$preferenceUtils = var3;
         }

         public void run() {
            try {
               this.val$future.set(this.val$preferenceUtils.getLastCancelAllTimeMillis());
            } catch (Throwable var3) {
               this.val$future.setException(var3);
               return;
            }

         }
      });
      return var1;
   }

   public LiveData<Long> getLastCancelAllTimeMillisLiveData() {
      return this.mPreferenceUtils.getLastCancelAllTimeMillisLiveData();
   }

   public PreferenceUtils getPreferenceUtils() {
      return this.mPreferenceUtils;
   }

   public Processor getProcessor() {
      return this.mProcessor;
   }

   public List<Scheduler> getSchedulers() {
      return this.mSchedulers;
   }

   public WorkDatabase getWorkDatabase() {
      return this.mWorkDatabase;
   }

   public ListenableFuture<WorkInfo> getWorkInfoById(UUID var1) {
      StatusRunnable var2 = StatusRunnable.forUUID(this, var1);
      this.mWorkTaskExecutor.getBackgroundExecutor().execute(var2);
      return var2.getFuture();
   }

   public LiveData<WorkInfo> getWorkInfoByIdLiveData(UUID var1) {
      return LiveDataUtils.dedupedMappedLiveDataFor(this.mWorkDatabase.workSpecDao().getWorkStatusPojoLiveDataForIds(Collections.singletonList(var1.toString())), new Function<List<WorkSpec.WorkInfoPojo>, WorkInfo>(this) {
         final WorkManagerImpl this$0;

         {
            this.this$0 = var1;
         }

         public WorkInfo apply(List<WorkSpec.WorkInfoPojo> var1) {
            WorkInfo var2;
            if (var1 != null && var1.size() > 0) {
               var2 = ((WorkSpec.WorkInfoPojo)var1.get(0)).toWorkInfo();
            } else {
               var2 = null;
            }

            return var2;
         }
      }, this.mWorkTaskExecutor);
   }

   LiveData<List<WorkInfo>> getWorkInfosById(List<String> var1) {
      return LiveDataUtils.dedupedMappedLiveDataFor(this.mWorkDatabase.workSpecDao().getWorkStatusPojoLiveDataForIds(var1), WorkSpec.WORK_INFO_MAPPER, this.mWorkTaskExecutor);
   }

   public ListenableFuture<List<WorkInfo>> getWorkInfosByTag(String var1) {
      StatusRunnable var2 = StatusRunnable.forTag(this, var1);
      this.mWorkTaskExecutor.getBackgroundExecutor().execute(var2);
      return var2.getFuture();
   }

   public LiveData<List<WorkInfo>> getWorkInfosByTagLiveData(String var1) {
      return LiveDataUtils.dedupedMappedLiveDataFor(this.mWorkDatabase.workSpecDao().getWorkStatusPojoLiveDataForTag(var1), WorkSpec.WORK_INFO_MAPPER, this.mWorkTaskExecutor);
   }

   public ListenableFuture<List<WorkInfo>> getWorkInfosForUniqueWork(String var1) {
      StatusRunnable var2 = StatusRunnable.forUniqueWork(this, var1);
      this.mWorkTaskExecutor.getBackgroundExecutor().execute(var2);
      return var2.getFuture();
   }

   public LiveData<List<WorkInfo>> getWorkInfosForUniqueWorkLiveData(String var1) {
      return LiveDataUtils.dedupedMappedLiveDataFor(this.mWorkDatabase.workSpecDao().getWorkStatusPojoLiveDataForName(var1), WorkSpec.WORK_INFO_MAPPER, this.mWorkTaskExecutor);
   }

   public TaskExecutor getWorkTaskExecutor() {
      return this.mWorkTaskExecutor;
   }

   public void onForceStopRunnableCompleted() {
      Object var1 = sLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label176: {
         BroadcastReceiver.PendingResult var2;
         try {
            this.mForceStopRunnableCompleted = true;
            var2 = this.mRescheduleReceiverResult;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label176;
         }

         if (var2 != null) {
            try {
               var2.finish();
               this.mRescheduleReceiverResult = null;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label176;
            }
         }

         label165:
         try {
            return;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label165;
         }
      }

      while(true) {
         Throwable var23 = var10000;

         try {
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            continue;
         }
      }
   }

   public Operation pruneWork() {
      PruneWorkRunnable var1 = new PruneWorkRunnable(this);
      this.mWorkTaskExecutor.executeOnBackgroundThread(var1);
      return var1.getOperation();
   }

   public void rescheduleEligibleWork() {
      if (VERSION.SDK_INT >= 23) {
         SystemJobScheduler.cancelAll(this.getApplicationContext());
      }

      this.getWorkDatabase().workSpecDao().resetScheduledState();
      Schedulers.schedule(this.getConfiguration(), this.getWorkDatabase(), this.getSchedulers());
   }

   public void setReschedulePendingResult(BroadcastReceiver.PendingResult var1) {
      Object var2 = sLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            this.mRescheduleReceiverResult = var1;
            if (this.mForceStopRunnableCompleted) {
               var1.finish();
               this.mRescheduleReceiverResult = null;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var15 = var10000;

         try {
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   public void startWork(String var1) {
      this.startWork(var1, (WorkerParameters.RuntimeExtras)null);
   }

   public void startWork(String var1, WorkerParameters.RuntimeExtras var2) {
      this.mWorkTaskExecutor.executeOnBackgroundThread(new StartWorkRunnable(this, var1, var2));
   }

   public void stopForegroundWork(String var1) {
      this.mWorkTaskExecutor.executeOnBackgroundThread(new StopWorkRunnable(this, var1, true));
   }

   public void stopWork(String var1) {
      this.mWorkTaskExecutor.executeOnBackgroundThread(new StopWorkRunnable(this, var1, false));
   }
}
