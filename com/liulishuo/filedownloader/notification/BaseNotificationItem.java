package com.liulishuo.filedownloader.notification;

import android.app.NotificationManager;
import com.liulishuo.filedownloader.util.FileDownloadHelper;

public abstract class BaseNotificationItem {
   private String desc;
   private int id;
   private int lastStatus = 0;
   private NotificationManager manager;
   private int sofar;
   private int status = 0;
   private String title;
   private int total;

   public BaseNotificationItem(int var1, String var2, String var3) {
      this.id = var1;
      this.title = var2;
      this.desc = var3;
   }

   public void cancel() {
      this.getManager().cancel(this.id);
   }

   public String getDesc() {
      return this.desc;
   }

   public int getId() {
      return this.id;
   }

   public int getLastStatus() {
      return this.lastStatus;
   }

   protected NotificationManager getManager() {
      if (this.manager == null) {
         this.manager = (NotificationManager)FileDownloadHelper.getAppContext().getSystemService("notification");
      }

      return this.manager;
   }

   public int getSofar() {
      return this.sofar;
   }

   public int getStatus() {
      int var1 = this.status;
      this.lastStatus = var1;
      return var1;
   }

   public String getTitle() {
      return this.title;
   }

   public int getTotal() {
      return this.total;
   }

   public boolean isChanged() {
      boolean var1;
      if (this.lastStatus != this.status) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void setDesc(String var1) {
      this.desc = var1;
   }

   public void setId(int var1) {
      this.id = var1;
   }

   public void setSofar(int var1) {
      this.sofar = var1;
   }

   public void setStatus(int var1) {
      this.status = var1;
   }

   public void setTitle(String var1) {
      this.title = var1;
   }

   public void setTotal(int var1) {
      this.total = var1;
   }

   public void show(boolean var1) {
      this.show(this.isChanged(), this.getStatus(), var1);
   }

   public abstract void show(boolean var1, int var2, boolean var3);

   public void update(int var1, int var2) {
      this.sofar = var1;
      this.total = var2;
      this.show(true);
   }

   public void updateStatus(int var1) {
      this.status = var1;
   }
}
