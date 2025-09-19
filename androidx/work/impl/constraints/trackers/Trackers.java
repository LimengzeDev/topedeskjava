package androidx.work.impl.constraints.trackers;

import android.content.Context;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

public class Trackers {
   private static Trackers sInstance;
   private BatteryChargingTracker mBatteryChargingTracker;
   private BatteryNotLowTracker mBatteryNotLowTracker;
   private NetworkStateTracker mNetworkStateTracker;
   private StorageNotLowTracker mStorageNotLowTracker;

   private Trackers(Context var1, TaskExecutor var2) {
      var1 = var1.getApplicationContext();
      this.mBatteryChargingTracker = new BatteryChargingTracker(var1, var2);
      this.mBatteryNotLowTracker = new BatteryNotLowTracker(var1, var2);
      this.mNetworkStateTracker = new NetworkStateTracker(var1, var2);
      this.mStorageNotLowTracker = new StorageNotLowTracker(var1, var2);
   }

   public static Trackers getInstance(Context var0, TaskExecutor var1) {
      Class var2 = Trackers.class;
      synchronized(var2){}

      Trackers var6;
      try {
         if (sInstance == null) {
            Trackers var3 = new Trackers(var0, var1);
            sInstance = var3;
         }

         var6 = sInstance;
      } finally {
         ;
      }

      return var6;
   }

   public static void setInstance(Trackers var0) {
      Class var1 = Trackers.class;
      synchronized(var1){}

      try {
         sInstance = var0;
      } finally {
         ;
      }

   }

   public BatteryChargingTracker getBatteryChargingTracker() {
      return this.mBatteryChargingTracker;
   }

   public BatteryNotLowTracker getBatteryNotLowTracker() {
      return this.mBatteryNotLowTracker;
   }

   public NetworkStateTracker getNetworkStateTracker() {
      return this.mNetworkStateTracker;
   }

   public StorageNotLowTracker getStorageNotLowTracker() {
      return this.mStorageNotLowTracker;
   }
}
