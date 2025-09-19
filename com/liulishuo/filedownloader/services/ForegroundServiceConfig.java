package com.liulishuo.filedownloader.services;

import android.app.Notification;
import android.content.Context;
import com.liulishuo.filedownloader.R;
import com.liulishuo.filedownloader.util.FileDownloadLog;

public class ForegroundServiceConfig {
   private static final String DEFAULT_NOTIFICATION_CHANNEL_ID = "filedownloader_channel";
   private static final String DEFAULT_NOTIFICATION_CHANNEL_NAME = "Filedownloader";
   private static final int DEFAULT_NOTIFICATION_ID = 17301506;
   private boolean needRecreateChannelId;
   private Notification notification;
   private String notificationChannelId;
   private String notificationChannelName;
   private int notificationId;

   private ForegroundServiceConfig() {
   }

   // $FF: synthetic method
   ForegroundServiceConfig(Object var1) {
      this();
   }

   private Notification buildDefaultNotification(Context var1) {
      String var2 = var1.getString(R.string.default_filedownloader_notification_title);
      String var3 = var1.getString(R.string.default_filedownloader_notification_content);
      Notification.Builder var4 = new Notification.Builder(var1, this.notificationChannelId);
      var4.setContentTitle(var2).setContentText(var3).setSmallIcon(17301506);
      return var4.build();
   }

   public Notification getNotification(Context var1) {
      if (this.notification == null) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "build default notification");
         }

         this.notification = this.buildDefaultNotification(var1);
      }

      return this.notification;
   }

   public String getNotificationChannelId() {
      return this.notificationChannelId;
   }

   public String getNotificationChannelName() {
      return this.notificationChannelName;
   }

   public int getNotificationId() {
      return this.notificationId;
   }

   public boolean isNeedRecreateChannelId() {
      return this.needRecreateChannelId;
   }

   public void setNeedRecreateChannelId(boolean var1) {
      this.needRecreateChannelId = var1;
   }

   public void setNotification(Notification var1) {
      this.notification = var1;
   }

   public void setNotificationChannelId(String var1) {
      this.notificationChannelId = var1;
   }

   public void setNotificationChannelName(String var1) {
      this.notificationChannelName = var1;
   }

   public void setNotificationId(int var1) {
      this.notificationId = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ForegroundServiceConfig{notificationId=");
      var1.append(this.notificationId);
      var1.append(", notificationChannelId='");
      var1.append(this.notificationChannelId);
      var1.append('\'');
      var1.append(", notificationChannelName='");
      var1.append(this.notificationChannelName);
      var1.append('\'');
      var1.append(", notification=");
      var1.append(this.notification);
      var1.append(", needRecreateChannelId=");
      var1.append(this.needRecreateChannelId);
      var1.append('}');
      return var1.toString();
   }

   public static class Builder {
      private boolean needRecreateChannelId;
      private Notification notification;
      private String notificationChannelId;
      private String notificationChannelName;
      private int notificationId;

      public ForegroundServiceConfig build() {
         ForegroundServiceConfig var5 = new ForegroundServiceConfig();
         String var4 = this.notificationChannelId;
         String var3 = var4;
         if (var4 == null) {
            var3 = "filedownloader_channel";
         }

         var5.setNotificationChannelId(var3);
         var4 = this.notificationChannelName;
         var3 = var4;
         if (var4 == null) {
            var3 = "Filedownloader";
         }

         var5.setNotificationChannelName(var3);
         int var2 = this.notificationId;
         int var1 = var2;
         if (var2 == 0) {
            var1 = 17301506;
         }

         var5.setNotificationId(var1);
         var5.setNeedRecreateChannelId(this.needRecreateChannelId);
         var5.setNotification(this.notification);
         return var5;
      }

      public Builder needRecreateChannelId(boolean var1) {
         this.needRecreateChannelId = var1;
         return this;
      }

      public Builder notification(Notification var1) {
         this.notification = var1;
         return this;
      }

      public Builder notificationChannelId(String var1) {
         this.notificationChannelId = var1;
         return this;
      }

      public Builder notificationChannelName(String var1) {
         this.notificationChannelName = var1;
         return this;
      }

      public Builder notificationId(int var1) {
         this.notificationId = var1;
         return this;
      }
   }
}
