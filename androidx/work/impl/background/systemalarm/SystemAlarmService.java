package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.lifecycle.LifecycleService;
import androidx.work.Logger;
import androidx.work.impl.utils.WakeLocks;

public class SystemAlarmService extends LifecycleService implements SystemAlarmDispatcher.CommandsCompletedListener {
   private static final String TAG = Logger.tagWithPrefix("SystemAlarmService");
   private SystemAlarmDispatcher mDispatcher;
   private boolean mIsShutdown;

   private void initializeDispatcher() {
      SystemAlarmDispatcher var1 = new SystemAlarmDispatcher(this);
      this.mDispatcher = var1;
      var1.setCompletedListener(this);
   }

   public void onAllCommandsCompleted() {
      this.mIsShutdown = true;
      Logger.get().debug(TAG, "All commands completed in dispatcher");
      WakeLocks.checkWakeLocks();
      this.stopSelf();
   }

   public void onCreate() {
      super.onCreate();
      this.initializeDispatcher();
      this.mIsShutdown = false;
   }

   public void onDestroy() {
      super.onDestroy();
      this.mIsShutdown = true;
      this.mDispatcher.onDestroy();
   }

   public int onStartCommand(Intent var1, int var2, int var3) {
      super.onStartCommand(var1, var2, var3);
      if (this.mIsShutdown) {
         Logger.get().info(TAG, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
         this.mDispatcher.onDestroy();
         this.initializeDispatcher();
         this.mIsShutdown = false;
      }

      if (var1 != null) {
         this.mDispatcher.add(var1, var3);
      }

      return 3;
   }
}
