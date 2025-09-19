package com.liulishuo.filedownloader.notification;

import android.util.SparseArray;

public class FileDownloadNotificationHelper<T extends BaseNotificationItem> {
   private final SparseArray<T> notificationArray = new SparseArray();

   public void add(T var1) {
      this.notificationArray.remove(var1.getId());
      this.notificationArray.put(var1.getId(), var1);
   }

   public void cancel(int var1) {
      BaseNotificationItem var2 = this.remove(var1);
      if (var2 != null) {
         var2.cancel();
      }
   }

   public void clear() {
      SparseArray var2 = this.notificationArray.clone();
      this.notificationArray.clear();

      for(int var1 = 0; var1 < var2.size(); ++var1) {
         ((BaseNotificationItem)var2.get(var2.keyAt(var1))).cancel();
      }

   }

   public boolean contains(int var1) {
      boolean var2;
      if (this.get(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public T get(int var1) {
      return (BaseNotificationItem)this.notificationArray.get(var1);
   }

   public T remove(int var1) {
      BaseNotificationItem var2 = this.get(var1);
      if (var2 != null) {
         this.notificationArray.remove(var1);
         return var2;
      } else {
         return null;
      }
   }

   public void showIndeterminate(int var1, int var2) {
      BaseNotificationItem var3 = this.get(var1);
      if (var3 != null) {
         var3.updateStatus(var2);
         var3.show(false);
      }
   }

   public void showProgress(int var1, int var2, int var3) {
      BaseNotificationItem var4 = this.get(var1);
      if (var4 != null) {
         var4.updateStatus(3);
         var4.update(var2, var3);
      }
   }
}
