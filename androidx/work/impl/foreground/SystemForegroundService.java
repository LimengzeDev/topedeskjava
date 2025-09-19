package androidx.work.impl.foreground;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Build.VERSION;
import androidx.lifecycle.LifecycleService;
import androidx.work.Logger;

public class SystemForegroundService extends LifecycleService implements SystemForegroundDispatcher.Callback {
   private static final String TAG = Logger.tagWithPrefix("SystemFgService");
   private static SystemForegroundService sForegroundService = null;
   SystemForegroundDispatcher mDispatcher;
   private Handler mHandler;
   private boolean mIsShutdown;
   NotificationManager mNotificationManager;

   public static SystemForegroundService getInstance() {
      return sForegroundService;
   }

   private void initializeDispatcher() {
      this.mHandler = new Handler(Looper.getMainLooper());
      this.mNotificationManager = (NotificationManager)this.getApplicationContext().getSystemService("notification");
      SystemForegroundDispatcher var1 = new SystemForegroundDispatcher(this.getApplicationContext());
      this.mDispatcher = var1;
      var1.setCallback(this);
   }

   public void cancelNotification(int var1) {
      this.mHandler.post(new Runnable(this, var1) {
         final SystemForegroundService this$0;
         final int val$notificationId;

         {
            this.this$0 = var1;
            this.val$notificationId = var2;
         }

         public void run() {
            this.this$0.mNotificationManager.cancel(this.val$notificationId);
         }
      });
   }

   public void notify(int var1, Notification var2) {
      this.mHandler.post(new Runnable(this, var1, var2) {
         final SystemForegroundService this$0;
         final Notification val$notification;
         final int val$notificationId;

         {
            this.this$0 = var1;
            this.val$notificationId = var2;
            this.val$notification = var3;
         }

         public void run() {
            this.this$0.mNotificationManager.notify(this.val$notificationId, this.val$notification);
         }
      });
   }

   public void onCreate() {
      super.onCreate();
      sForegroundService = this;
      this.initializeDispatcher();
   }

   public void onDestroy() {
      super.onDestroy();
      this.mDispatcher.onDestroy();
   }

   public int onStartCommand(Intent var1, int var2, int var3) {
      super.onStartCommand(var1, var2, var3);
      if (this.mIsShutdown) {
         Logger.get().info(TAG, "Re-initializing SystemForegroundService after a request to shut-down.");
         this.mDispatcher.onDestroy();
         this.initializeDispatcher();
         this.mIsShutdown = false;
      }

      if (var1 != null) {
         this.mDispatcher.onStartCommand(var1);
      }

      return 3;
   }

   public void startForeground(int var1, int var2, Notification var3) {
      this.mHandler.post(new Runnable(this, var1, var3, var2) {
         final SystemForegroundService this$0;
         final Notification val$notification;
         final int val$notificationId;
         final int val$notificationType;

         {
            this.this$0 = var1;
            this.val$notificationId = var2;
            this.val$notification = var3;
            this.val$notificationType = var4;
         }

         public void run() {
            if (VERSION.SDK_INT >= 29) {
               this.this$0.startForeground(this.val$notificationId, this.val$notification, this.val$notificationType);
            } else {
               this.this$0.startForeground(this.val$notificationId, this.val$notification);
            }

         }
      });
   }

   public void stop() {
      this.mIsShutdown = true;
      Logger.get().debug(TAG, "All commands completed.");
      if (VERSION.SDK_INT >= 26) {
         this.stopForeground(true);
      }

      sForegroundService = null;
      this.stopSelf();
   }

   public void stopForegroundService() {
      this.mHandler.post(new Runnable(this) {
         final SystemForegroundService this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            this.this$0.mDispatcher.handleStop();
         }
      });
   }
}
