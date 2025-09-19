package androidx.work;

import android.app.Notification;

public final class ForegroundInfo {
   private final int mForegroundServiceType;
   private final Notification mNotification;
   private final int mNotificationId;

   public ForegroundInfo(int var1, Notification var2) {
      this(var1, var2, 0);
   }

   public ForegroundInfo(int var1, Notification var2, int var3) {
      this.mNotificationId = var1;
      this.mNotification = var2;
      this.mForegroundServiceType = var3;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ForegroundInfo var2 = (ForegroundInfo)var1;
         if (this.mNotificationId != var2.mNotificationId) {
            return false;
         } else {
            return this.mForegroundServiceType != var2.mForegroundServiceType ? false : this.mNotification.equals(var2.mNotification);
         }
      } else {
         return false;
      }
   }

   public int getForegroundServiceType() {
      return this.mForegroundServiceType;
   }

   public Notification getNotification() {
      return this.mNotification;
   }

   public int getNotificationId() {
      return this.mNotificationId;
   }

   public int hashCode() {
      return (this.mNotificationId * 31 + this.mForegroundServiceType) * 31 + this.mNotification.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("ForegroundInfo{");
      var1.append("mNotificationId=");
      var1.append(this.mNotificationId);
      var1.append(", mForegroundServiceType=");
      var1.append(this.mForegroundServiceType);
      var1.append(", mNotification=");
      var1.append(this.mNotification);
      var1.append('}');
      return var1.toString();
   }
}
