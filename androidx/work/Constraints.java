package androidx.work;

import android.net.Uri;
import android.os.Build.VERSION;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public final class Constraints {
   public static final Constraints NONE = (new Builder()).build();
   private ContentUriTriggers mContentUriTriggers;
   private NetworkType mRequiredNetworkType;
   private boolean mRequiresBatteryNotLow;
   private boolean mRequiresCharging;
   private boolean mRequiresDeviceIdle;
   private boolean mRequiresStorageNotLow;
   private long mTriggerContentUpdateDelay;
   private long mTriggerMaxContentDelay;

   public Constraints() {
      this.mRequiredNetworkType = NetworkType.NOT_REQUIRED;
      this.mTriggerContentUpdateDelay = -1L;
      this.mTriggerMaxContentDelay = -1L;
      this.mContentUriTriggers = new ContentUriTriggers();
   }

   Constraints(Builder var1) {
      this.mRequiredNetworkType = NetworkType.NOT_REQUIRED;
      this.mTriggerContentUpdateDelay = -1L;
      this.mTriggerMaxContentDelay = -1L;
      this.mContentUriTriggers = new ContentUriTriggers();
      this.mRequiresCharging = var1.mRequiresCharging;
      boolean var2;
      if (VERSION.SDK_INT >= 23 && var1.mRequiresDeviceIdle) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.mRequiresDeviceIdle = var2;
      this.mRequiredNetworkType = var1.mRequiredNetworkType;
      this.mRequiresBatteryNotLow = var1.mRequiresBatteryNotLow;
      this.mRequiresStorageNotLow = var1.mRequiresStorageNotLow;
      if (VERSION.SDK_INT >= 24) {
         this.mContentUriTriggers = var1.mContentUriTriggers;
         this.mTriggerContentUpdateDelay = var1.mTriggerContentUpdateDelay;
         this.mTriggerMaxContentDelay = var1.mTriggerContentMaxDelay;
      }

   }

   public Constraints(Constraints var1) {
      this.mRequiredNetworkType = NetworkType.NOT_REQUIRED;
      this.mTriggerContentUpdateDelay = -1L;
      this.mTriggerMaxContentDelay = -1L;
      this.mContentUriTriggers = new ContentUriTriggers();
      this.mRequiresCharging = var1.mRequiresCharging;
      this.mRequiresDeviceIdle = var1.mRequiresDeviceIdle;
      this.mRequiredNetworkType = var1.mRequiredNetworkType;
      this.mRequiresBatteryNotLow = var1.mRequiresBatteryNotLow;
      this.mRequiresStorageNotLow = var1.mRequiresStorageNotLow;
      this.mContentUriTriggers = var1.mContentUriTriggers;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         Constraints var2 = (Constraints)var1;
         if (this.mRequiresCharging != var2.mRequiresCharging) {
            return false;
         } else if (this.mRequiresDeviceIdle != var2.mRequiresDeviceIdle) {
            return false;
         } else if (this.mRequiresBatteryNotLow != var2.mRequiresBatteryNotLow) {
            return false;
         } else if (this.mRequiresStorageNotLow != var2.mRequiresStorageNotLow) {
            return false;
         } else if (this.mTriggerContentUpdateDelay != var2.mTriggerContentUpdateDelay) {
            return false;
         } else if (this.mTriggerMaxContentDelay != var2.mTriggerMaxContentDelay) {
            return false;
         } else {
            return this.mRequiredNetworkType != var2.mRequiredNetworkType ? false : this.mContentUriTriggers.equals(var2.mContentUriTriggers);
         }
      } else {
         return false;
      }
   }

   public ContentUriTriggers getContentUriTriggers() {
      return this.mContentUriTriggers;
   }

   public NetworkType getRequiredNetworkType() {
      return this.mRequiredNetworkType;
   }

   public long getTriggerContentUpdateDelay() {
      return this.mTriggerContentUpdateDelay;
   }

   public long getTriggerMaxContentDelay() {
      return this.mTriggerMaxContentDelay;
   }

   public boolean hasContentUriTriggers() {
      boolean var1;
      if (this.mContentUriTriggers.size() > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public int hashCode() {
      int var6 = this.mRequiredNetworkType.hashCode();
      byte var3 = this.mRequiresCharging;
      byte var5 = this.mRequiresDeviceIdle;
      byte var2 = this.mRequiresBatteryNotLow;
      byte var4 = this.mRequiresStorageNotLow;
      long var7 = this.mTriggerContentUpdateDelay;
      int var1 = (int)(var7 ^ var7 >>> 32);
      var7 = this.mTriggerMaxContentDelay;
      return ((((((var6 * 31 + var3) * 31 + var5) * 31 + var2) * 31 + var4) * 31 + var1) * 31 + (int)(var7 ^ var7 >>> 32)) * 31 + this.mContentUriTriggers.hashCode();
   }

   public boolean requiresBatteryNotLow() {
      return this.mRequiresBatteryNotLow;
   }

   public boolean requiresCharging() {
      return this.mRequiresCharging;
   }

   public boolean requiresDeviceIdle() {
      return this.mRequiresDeviceIdle;
   }

   public boolean requiresStorageNotLow() {
      return this.mRequiresStorageNotLow;
   }

   public void setContentUriTriggers(ContentUriTriggers var1) {
      this.mContentUriTriggers = var1;
   }

   public void setRequiredNetworkType(NetworkType var1) {
      this.mRequiredNetworkType = var1;
   }

   public void setRequiresBatteryNotLow(boolean var1) {
      this.mRequiresBatteryNotLow = var1;
   }

   public void setRequiresCharging(boolean var1) {
      this.mRequiresCharging = var1;
   }

   public void setRequiresDeviceIdle(boolean var1) {
      this.mRequiresDeviceIdle = var1;
   }

   public void setRequiresStorageNotLow(boolean var1) {
      this.mRequiresStorageNotLow = var1;
   }

   public void setTriggerContentUpdateDelay(long var1) {
      this.mTriggerContentUpdateDelay = var1;
   }

   public void setTriggerMaxContentDelay(long var1) {
      this.mTriggerMaxContentDelay = var1;
   }

   public static final class Builder {
      ContentUriTriggers mContentUriTriggers;
      NetworkType mRequiredNetworkType;
      boolean mRequiresBatteryNotLow;
      boolean mRequiresCharging = false;
      boolean mRequiresDeviceIdle = false;
      boolean mRequiresStorageNotLow;
      long mTriggerContentMaxDelay;
      long mTriggerContentUpdateDelay;

      public Builder() {
         this.mRequiredNetworkType = NetworkType.NOT_REQUIRED;
         this.mRequiresBatteryNotLow = false;
         this.mRequiresStorageNotLow = false;
         this.mTriggerContentUpdateDelay = -1L;
         this.mTriggerContentMaxDelay = -1L;
         this.mContentUriTriggers = new ContentUriTriggers();
      }

      public Builder addContentUriTrigger(Uri var1, boolean var2) {
         this.mContentUriTriggers.add(var1, var2);
         return this;
      }

      public Constraints build() {
         return new Constraints(this);
      }

      public Builder setRequiredNetworkType(NetworkType var1) {
         this.mRequiredNetworkType = var1;
         return this;
      }

      public Builder setRequiresBatteryNotLow(boolean var1) {
         this.mRequiresBatteryNotLow = var1;
         return this;
      }

      public Builder setRequiresCharging(boolean var1) {
         this.mRequiresCharging = var1;
         return this;
      }

      public Builder setRequiresDeviceIdle(boolean var1) {
         this.mRequiresDeviceIdle = var1;
         return this;
      }

      public Builder setRequiresStorageNotLow(boolean var1) {
         this.mRequiresStorageNotLow = var1;
         return this;
      }

      public Builder setTriggerContentMaxDelay(long var1, TimeUnit var3) {
         this.mTriggerContentMaxDelay = var3.toMillis(var1);
         return this;
      }

      public Builder setTriggerContentMaxDelay(Duration var1) {
         this.mTriggerContentMaxDelay = var1.toMillis();
         return this;
      }

      public Builder setTriggerContentUpdateDelay(long var1, TimeUnit var3) {
         this.mTriggerContentUpdateDelay = var3.toMillis(var1);
         return this;
      }

      public Builder setTriggerContentUpdateDelay(Duration var1) {
         this.mTriggerContentUpdateDelay = var1.toMillis();
         return this;
      }
   }
}
