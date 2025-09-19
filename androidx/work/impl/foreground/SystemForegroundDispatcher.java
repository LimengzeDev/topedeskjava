package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build.VERSION;
import android.text.TextUtils;
import androidx.work.ForegroundInfo;
import androidx.work.Logger;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.constraints.WorkConstraintsCallback;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class SystemForegroundDispatcher implements WorkConstraintsCallback, ExecutionListener {
   private static final String ACTION_CANCEL_WORK = "ACTION_CANCEL_WORK";
   private static final String ACTION_NOTIFY = "ACTION_NOTIFY";
   private static final String ACTION_START_FOREGROUND = "ACTION_START_FOREGROUND";
   private static final String KEY_FOREGROUND_SERVICE_TYPE = "KEY_FOREGROUND_SERVICE_TYPE";
   private static final String KEY_NOTIFICATION = "KEY_NOTIFICATION";
   private static final String KEY_NOTIFICATION_ID = "KEY_NOTIFICATION_ID";
   private static final String KEY_WORKSPEC_ID = "KEY_WORKSPEC_ID";
   static final String TAG = Logger.tagWithPrefix("SystemFgDispatcher");
   private Callback mCallback;
   final WorkConstraintsTracker mConstraintsTracker;
   private Context mContext;
   String mCurrentForegroundWorkSpecId;
   final Map<String, ForegroundInfo> mForegroundInfoById;
   ForegroundInfo mLastForegroundInfo;
   final Object mLock;
   private final TaskExecutor mTaskExecutor;
   final Set<WorkSpec> mTrackedWorkSpecs;
   private WorkManagerImpl mWorkManagerImpl;
   final Map<String, WorkSpec> mWorkSpecById;

   SystemForegroundDispatcher(Context var1) {
      this.mContext = var1;
      this.mLock = new Object();
      WorkManagerImpl var2 = WorkManagerImpl.getInstance(this.mContext);
      this.mWorkManagerImpl = var2;
      TaskExecutor var3 = var2.getWorkTaskExecutor();
      this.mTaskExecutor = var3;
      this.mCurrentForegroundWorkSpecId = null;
      this.mLastForegroundInfo = null;
      this.mForegroundInfoById = new LinkedHashMap();
      this.mTrackedWorkSpecs = new HashSet();
      this.mWorkSpecById = new HashMap();
      this.mConstraintsTracker = new WorkConstraintsTracker(this.mContext, var3, this);
      this.mWorkManagerImpl.getProcessor().addExecutionListener(this);
   }

   SystemForegroundDispatcher(Context var1, WorkManagerImpl var2, WorkConstraintsTracker var3) {
      this.mContext = var1;
      this.mLock = new Object();
      this.mWorkManagerImpl = var2;
      this.mTaskExecutor = var2.getWorkTaskExecutor();
      this.mCurrentForegroundWorkSpecId = null;
      this.mForegroundInfoById = new LinkedHashMap();
      this.mTrackedWorkSpecs = new HashSet();
      this.mWorkSpecById = new HashMap();
      this.mConstraintsTracker = var3;
      this.mWorkManagerImpl.getProcessor().addExecutionListener(this);
   }

   public static Intent createCancelWorkIntent(Context var0, String var1) {
      Intent var2 = new Intent(var0, SystemForegroundService.class);
      var2.setAction("ACTION_CANCEL_WORK");
      var2.setData(Uri.parse(String.format("workspec://%s", var1)));
      var2.putExtra("KEY_WORKSPEC_ID", var1);
      return var2;
   }

   public static Intent createNotifyIntent(Context var0, String var1, ForegroundInfo var2) {
      Intent var3 = new Intent(var0, SystemForegroundService.class);
      var3.setAction("ACTION_NOTIFY");
      var3.putExtra("KEY_NOTIFICATION_ID", var2.getNotificationId());
      var3.putExtra("KEY_FOREGROUND_SERVICE_TYPE", var2.getForegroundServiceType());
      var3.putExtra("KEY_NOTIFICATION", var2.getNotification());
      var3.putExtra("KEY_WORKSPEC_ID", var1);
      return var3;
   }

   public static Intent createStartForegroundIntent(Context var0, String var1, ForegroundInfo var2) {
      Intent var3 = new Intent(var0, SystemForegroundService.class);
      var3.setAction("ACTION_START_FOREGROUND");
      var3.putExtra("KEY_WORKSPEC_ID", var1);
      var3.putExtra("KEY_NOTIFICATION_ID", var2.getNotificationId());
      var3.putExtra("KEY_FOREGROUND_SERVICE_TYPE", var2.getForegroundServiceType());
      var3.putExtra("KEY_NOTIFICATION", var2.getNotification());
      var3.putExtra("KEY_WORKSPEC_ID", var1);
      return var3;
   }

   private void handleCancelWork(Intent var1) {
      Logger.get().info(TAG, String.format("Stopping foreground work for %s", var1));
      String var2 = var1.getStringExtra("KEY_WORKSPEC_ID");
      if (var2 != null && !TextUtils.isEmpty(var2)) {
         this.mWorkManagerImpl.cancelWorkById(UUID.fromString(var2));
      }

   }

   private void handleNotify(Intent var1) {
      int var2 = 0;
      int var4 = var1.getIntExtra("KEY_NOTIFICATION_ID", 0);
      int var3 = var1.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
      String var5 = var1.getStringExtra("KEY_WORKSPEC_ID");
      Notification var6 = (Notification)var1.getParcelableExtra("KEY_NOTIFICATION");
      Logger.get().debug(TAG, String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", var4, var5, var3));
      if (var6 != null && this.mCallback != null) {
         ForegroundInfo var7 = new ForegroundInfo(var4, var6, var3);
         this.mForegroundInfoById.put(var5, var7);
         if (TextUtils.isEmpty(this.mCurrentForegroundWorkSpecId)) {
            this.mCurrentForegroundWorkSpecId = var5;
            this.mCallback.startForeground(var4, var3, var6);
         } else {
            this.mCallback.notify(var4, var6);
            if (var3 != 0 && VERSION.SDK_INT >= 29) {
               for(Iterator var8 = this.mForegroundInfoById.entrySet().iterator(); var8.hasNext(); var2 |= ((ForegroundInfo)((Map.Entry)var8.next()).getValue()).getForegroundServiceType()) {
               }

               var7 = (ForegroundInfo)this.mForegroundInfoById.get(this.mCurrentForegroundWorkSpecId);
               if (var7 != null) {
                  this.mCallback.startForeground(var7.getNotificationId(), var2, var7.getNotification());
               }
            }
         }
      }

   }

   private void handleStartForeground(Intent var1) {
      Logger.get().info(TAG, String.format("Started foreground service %s", var1));
      String var3 = var1.getStringExtra("KEY_WORKSPEC_ID");
      WorkDatabase var2 = this.mWorkManagerImpl.getWorkDatabase();
      this.mTaskExecutor.executeOnBackgroundThread(new Runnable(this, var2, var3) {
         final SystemForegroundDispatcher this$0;
         final WorkDatabase val$database;
         final String val$workSpecId;

         {
            this.this$0 = var1;
            this.val$database = var2;
            this.val$workSpecId = var3;
         }

         public void run() {
            // $FF: Couldn't be decompiled
         }
      });
   }

   WorkManagerImpl getWorkManager() {
      return this.mWorkManagerImpl;
   }

   void handleStop() {
      Logger.get().info(TAG, "Stopping foreground service");
      Callback var2 = this.mCallback;
      if (var2 != null) {
         ForegroundInfo var1 = this.mLastForegroundInfo;
         if (var1 != null) {
            var2.cancelNotification(var1.getNotificationId());
            this.mLastForegroundInfo = null;
         }

         this.mCallback.stop();
      }

   }

   public void onAllConstraintsMet(List<String> var1) {
   }

   public void onAllConstraintsNotMet(List<String> var1) {
      if (!var1.isEmpty()) {
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            String var2 = (String)var3.next();
            Logger.get().debug(TAG, String.format("Constraints unmet for WorkSpec %s", var2));
            this.mWorkManagerImpl.stopForegroundWork(var2);
         }
      }

   }

   void onDestroy() {
      this.mCallback = null;
      this.mConstraintsTracker.reset();
      this.mWorkManagerImpl.getProcessor().removeExecutionListener(this);
   }

   public void onExecuted(String var1, boolean var2) {
      Object var3 = this.mLock;
      synchronized(var3){}

      label338: {
         Throwable var10000;
         boolean var10001;
         label339: {
            WorkSpec var4;
            try {
               var4 = (WorkSpec)this.mWorkSpecById.remove(var1);
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label339;
            }

            if (var4 != null) {
               try {
                  var2 = this.mTrackedWorkSpecs.remove(var4);
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label339;
               }
            } else {
               var2 = false;
            }

            label325:
            try {
               break label338;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label325;
            }
         }

         while(true) {
            Throwable var25 = var10000;

            try {
               throw var25;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               continue;
            }
         }
      }

      if (var2) {
         this.mConstraintsTracker.replace(this.mTrackedWorkSpecs);
      }

      this.mLastForegroundInfo = (ForegroundInfo)this.mForegroundInfoById.remove(var1);
      if (var1.equals(this.mCurrentForegroundWorkSpecId)) {
         if (this.mForegroundInfoById.size() > 0) {
            Iterator var29 = this.mForegroundInfoById.entrySet().iterator();

            Map.Entry var26;
            for(var26 = (Map.Entry)var29.next(); var29.hasNext(); var26 = (Map.Entry)var29.next()) {
            }

            this.mCurrentForegroundWorkSpecId = (String)var26.getKey();
            if (this.mCallback != null) {
               ForegroundInfo var27 = (ForegroundInfo)var26.getValue();
               this.mCallback.startForeground(var27.getNotificationId(), var27.getForegroundServiceType(), var27.getNotification());
               this.mCallback.cancelNotification(var27.getNotificationId());
            }
         }
      } else {
         ForegroundInfo var30 = this.mLastForegroundInfo;
         if (var30 != null) {
            Callback var28 = this.mCallback;
            if (var28 != null) {
               var28.cancelNotification(var30.getNotificationId());
            }
         }
      }

   }

   void onStartCommand(Intent var1) {
      String var2 = var1.getAction();
      if ("ACTION_START_FOREGROUND".equals(var2)) {
         this.handleStartForeground(var1);
         this.handleNotify(var1);
      } else if ("ACTION_NOTIFY".equals(var2)) {
         this.handleNotify(var1);
      } else if ("ACTION_CANCEL_WORK".equals(var2)) {
         this.handleCancelWork(var1);
      }

   }

   void setCallback(Callback var1) {
      if (this.mCallback != null) {
         Logger.get().error(TAG, "A callback already exists.");
      } else {
         this.mCallback = var1;
      }
   }

   interface Callback {
      void cancelNotification(int var1);

      void notify(int var1, Notification var2);

      void startForeground(int var1, int var2, Notification var3);

      void stop();
   }
}
