package androidx.work.impl.constraints.trackers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build.VERSION;
import androidx.core.net.ConnectivityManagerCompat;
import androidx.work.Logger;
import androidx.work.impl.constraints.NetworkState;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

public class NetworkStateTracker extends ConstraintTracker<NetworkState> {
   static final String TAG = Logger.tagWithPrefix("NetworkStateTracker");
   private NetworkStateBroadcastReceiver mBroadcastReceiver;
   private final ConnectivityManager mConnectivityManager;
   private NetworkStateCallback mNetworkCallback;

   public NetworkStateTracker(Context var1, TaskExecutor var2) {
      super(var1, var2);
      this.mConnectivityManager = (ConnectivityManager)this.mAppContext.getSystemService("connectivity");
      if (isNetworkCallbackSupported()) {
         this.mNetworkCallback = new NetworkStateCallback(this);
      } else {
         this.mBroadcastReceiver = new NetworkStateBroadcastReceiver(this);
      }

   }

   private boolean isActiveNetworkValidated() {
      int var1 = VERSION.SDK_INT;
      boolean var3 = false;
      if (var1 < 23) {
         return false;
      } else {
         Network var4 = this.mConnectivityManager.getActiveNetwork();
         NetworkCapabilities var5 = this.mConnectivityManager.getNetworkCapabilities(var4);
         boolean var2 = var3;
         if (var5 != null) {
            var2 = var3;
            if (var5.hasCapability(16)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   private static boolean isNetworkCallbackSupported() {
      boolean var0;
      if (VERSION.SDK_INT >= 24) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   NetworkState getActiveNetworkState() {
      NetworkInfo var5 = this.mConnectivityManager.getActiveNetworkInfo();
      boolean var2 = true;
      boolean var1;
      if (var5 != null && var5.isConnected()) {
         var1 = true;
      } else {
         var1 = false;
      }

      boolean var3 = this.isActiveNetworkValidated();
      boolean var4 = ConnectivityManagerCompat.isActiveNetworkMetered(this.mConnectivityManager);
      if (var5 == null || var5.isRoaming()) {
         var2 = false;
      }

      return new NetworkState(var1, var3, var4, var2);
   }

   public NetworkState getInitialState() {
      return this.getActiveNetworkState();
   }

   public void startTracking() {
      if (isNetworkCallbackSupported()) {
         try {
            Logger.get().debug(TAG, "Registering network callback");
            this.mConnectivityManager.registerDefaultNetworkCallback(this.mNetworkCallback);
         } catch (IllegalArgumentException var2) {
            Logger.get().error(TAG, "Received exception while unregistering network callback", var2);
         }
      } else {
         Logger.get().debug(TAG, "Registering broadcast receiver");
         this.mAppContext.registerReceiver(this.mBroadcastReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
      }

   }

   public void stopTracking() {
      if (isNetworkCallbackSupported()) {
         try {
            Logger.get().debug(TAG, "Unregistering network callback");
            this.mConnectivityManager.unregisterNetworkCallback(this.mNetworkCallback);
         } catch (IllegalArgumentException var2) {
            Logger.get().error(TAG, "Received exception while unregistering network callback", var2);
         }
      } else {
         Logger.get().debug(TAG, "Unregistering broadcast receiver");
         this.mAppContext.unregisterReceiver(this.mBroadcastReceiver);
      }

   }

   private class NetworkStateBroadcastReceiver extends BroadcastReceiver {
      final NetworkStateTracker this$0;

      NetworkStateBroadcastReceiver(NetworkStateTracker var1) {
         this.this$0 = var1;
      }

      public void onReceive(Context var1, Intent var2) {
         if (var2 != null && var2.getAction() != null && var2.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
            Logger.get().debug(NetworkStateTracker.TAG, "Network broadcast received");
            NetworkStateTracker var3 = this.this$0;
            var3.setState(var3.getActiveNetworkState());
         }

      }
   }

   private class NetworkStateCallback extends ConnectivityManager.NetworkCallback {
      final NetworkStateTracker this$0;

      NetworkStateCallback(NetworkStateTracker var1) {
         this.this$0 = var1;
      }

      public void onCapabilitiesChanged(Network var1, NetworkCapabilities var2) {
         Logger.get().debug(NetworkStateTracker.TAG, String.format("Network capabilities changed: %s", var2));
         NetworkStateTracker var3 = this.this$0;
         var3.setState(var3.getActiveNetworkState());
      }

      public void onLost(Network var1) {
         Logger.get().debug(NetworkStateTracker.TAG, "Network connection lost");
         NetworkStateTracker var2 = this.this$0;
         var2.setState(var2.getActiveNetworkState());
      }
   }
}
