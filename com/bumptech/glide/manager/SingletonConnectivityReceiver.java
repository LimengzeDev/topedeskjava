package com.bumptech.glide.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.os.Build.VERSION;
import android.util.Log;
import com.bumptech.glide.util.GlideSuppliers;
import com.bumptech.glide.util.Util;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;

final class SingletonConnectivityReceiver {
   private static final String TAG = "ConnectivityMonitor";
   private static volatile SingletonConnectivityReceiver instance;
   private final FrameworkConnectivityMonitor frameworkConnectivityMonitor;
   private boolean isRegistered;
   final Set<ConnectivityMonitor.ConnectivityListener> listeners = new HashSet();

   private SingletonConnectivityReceiver(Context var1) {
      GlideSuppliers.GlideSupplier var3 = GlideSuppliers.memorize(new GlideSuppliers.GlideSupplier<ConnectivityManager>(this, var1) {
         final SingletonConnectivityReceiver this$0;
         final Context val$context;

         {
            this.this$0 = var1;
            this.val$context = var2;
         }

         public ConnectivityManager get() {
            return (ConnectivityManager)this.val$context.getSystemService("connectivity");
         }
      });
      ConnectivityMonitor.ConnectivityListener var2 = new ConnectivityMonitor.ConnectivityListener(this) {
         final SingletonConnectivityReceiver this$0;

         {
            this.this$0 = var1;
         }

         public void onConnectivityChanged(boolean param1) {
            // $FF: Couldn't be decompiled
         }
      };
      Object var4;
      if (VERSION.SDK_INT >= 24) {
         var4 = new FrameworkConnectivityMonitorPostApi24(var3, var2);
      } else {
         var4 = new FrameworkConnectivityMonitorPreApi24(var1, var3, var2);
      }

      this.frameworkConnectivityMonitor = (FrameworkConnectivityMonitor)var4;
   }

   static SingletonConnectivityReceiver get(Context var0) {
      if (instance == null) {
         Class var1 = SingletonConnectivityReceiver.class;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (instance == null) {
                  SingletonConnectivityReceiver var2 = new SingletonConnectivityReceiver(var0.getApplicationContext());
                  instance = var2;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return instance;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var15 = var10000;

            try {
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      } else {
         return instance;
      }
   }

   private void maybeRegisterReceiver() {
      if (!this.isRegistered && !this.listeners.isEmpty()) {
         this.isRegistered = this.frameworkConnectivityMonitor.register();
      }

   }

   private void maybeUnregisterReceiver() {
      if (this.isRegistered && this.listeners.isEmpty()) {
         this.frameworkConnectivityMonitor.unregister();
         this.isRegistered = false;
      }

   }

   static void reset() {
      instance = null;
   }

   void register(ConnectivityMonitor.ConnectivityListener var1) {
      synchronized(this){}

      try {
         this.listeners.add(var1);
         this.maybeRegisterReceiver();
      } finally {
         ;
      }

   }

   void unregister(ConnectivityMonitor.ConnectivityListener var1) {
      synchronized(this){}

      try {
         this.listeners.remove(var1);
         this.maybeUnregisterReceiver();
      } finally {
         ;
      }

   }

   private interface FrameworkConnectivityMonitor {
      boolean register();

      void unregister();
   }

   private static final class FrameworkConnectivityMonitorPostApi24 implements FrameworkConnectivityMonitor {
      private final GlideSuppliers.GlideSupplier<ConnectivityManager> connectivityManager;
      boolean isConnected;
      final ConnectivityMonitor.ConnectivityListener listener;
      private final ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback(this) {
         final FrameworkConnectivityMonitorPostApi24 this$0;

         {
            this.this$0 = var1;
         }

         private void postOnConnectivityChange(boolean var1) {
            Util.postOnUiThread(new Runnable(this, var1) {
               final <undefinedtype> this$1;
               final boolean val$newState;

               {
                  this.this$1 = var1;
                  this.val$newState = var2;
               }

               public void run() {
                  this.this$1.onConnectivityChange(this.val$newState);
               }
            });
         }

         public void onAvailable(Network var1) {
            this.postOnConnectivityChange(true);
         }

         void onConnectivityChange(boolean var1) {
            Util.assertMainThread();
            boolean var2 = this.this$0.isConnected;
            this.this$0.isConnected = var1;
            if (var2 != var1) {
               this.this$0.listener.onConnectivityChanged(var1);
            }

         }

         public void onLost(Network var1) {
            this.postOnConnectivityChange(false);
         }
      };

      FrameworkConnectivityMonitorPostApi24(GlideSuppliers.GlideSupplier<ConnectivityManager> var1, ConnectivityMonitor.ConnectivityListener var2) {
         this.connectivityManager = var1;
         this.listener = var2;
      }

      public boolean register() {
         boolean var1;
         if (((ConnectivityManager)this.connectivityManager.get()).getActiveNetwork() != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         this.isConnected = var1;

         try {
            ((ConnectivityManager)this.connectivityManager.get()).registerDefaultNetworkCallback(this.networkCallback);
            return true;
         } catch (RuntimeException var3) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
               Log.w("ConnectivityMonitor", "Failed to register callback", var3);
            }

            return false;
         }
      }

      public void unregister() {
         ((ConnectivityManager)this.connectivityManager.get()).unregisterNetworkCallback(this.networkCallback);
      }
   }

   private static final class FrameworkConnectivityMonitorPreApi24 implements FrameworkConnectivityMonitor {
      static final Executor EXECUTOR;
      private final GlideSuppliers.GlideSupplier<ConnectivityManager> connectivityManager;
      final BroadcastReceiver connectivityReceiver = new BroadcastReceiver(this) {
         final FrameworkConnectivityMonitorPreApi24 this$0;

         {
            this.this$0 = var1;
         }

         public void onReceive(Context var1, Intent var2) {
            this.this$0.onConnectivityChange();
         }
      };
      final Context context;
      volatile boolean isConnected;
      volatile boolean isRegistered;
      final ConnectivityMonitor.ConnectivityListener listener;

      static {
         EXECUTOR = AsyncTask.SERIAL_EXECUTOR;
      }

      FrameworkConnectivityMonitorPreApi24(Context var1, GlideSuppliers.GlideSupplier<ConnectivityManager> var2, ConnectivityMonitor.ConnectivityListener var3) {
         this.context = var1.getApplicationContext();
         this.connectivityManager = var2;
         this.listener = var3;
      }

      boolean isConnected() {
         boolean var1 = true;

         NetworkInfo var2;
         try {
            var2 = ((ConnectivityManager)this.connectivityManager.get()).getActiveNetworkInfo();
         } catch (RuntimeException var3) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
               Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", var3);
            }

            return true;
         }

         if (var2 == null || !var2.isConnected()) {
            var1 = false;
         }

         return var1;
      }

      void notifyChangeOnUiThread(boolean var1) {
         Util.postOnUiThread(new Runnable(this, var1) {
            final FrameworkConnectivityMonitorPreApi24 this$0;
            final boolean val$isConnected;

            {
               this.this$0 = var1;
               this.val$isConnected = var2;
            }

            public void run() {
               this.this$0.listener.onConnectivityChanged(this.val$isConnected);
            }
         });
      }

      void onConnectivityChange() {
         EXECUTOR.execute(new Runnable(this) {
            final FrameworkConnectivityMonitorPreApi24 this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               boolean var1 = this.this$0.isConnected;
               FrameworkConnectivityMonitorPreApi24 var2 = this.this$0;
               var2.isConnected = var2.isConnected();
               if (var1 != this.this$0.isConnected) {
                  if (Log.isLoggable("ConnectivityMonitor", 3)) {
                     StringBuilder var3 = new StringBuilder();
                     var3.append("connectivity changed, isConnected: ");
                     var3.append(this.this$0.isConnected);
                     Log.d("ConnectivityMonitor", var3.toString());
                  }

                  var2 = this.this$0;
                  var2.notifyChangeOnUiThread(var2.isConnected);
               }

            }
         });
      }

      public boolean register() {
         EXECUTOR.execute(new Runnable(this) {
            final FrameworkConnectivityMonitorPreApi24 this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               FrameworkConnectivityMonitorPreApi24 var1 = this.this$0;
               var1.isConnected = var1.isConnected();

               try {
                  Context var3 = this.this$0.context;
                  BroadcastReceiver var5 = this.this$0.connectivityReceiver;
                  IntentFilter var2 = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
                  var3.registerReceiver(var5, var2);
                  this.this$0.isRegistered = true;
               } catch (SecurityException var4) {
                  if (Log.isLoggable("ConnectivityMonitor", 5)) {
                     Log.w("ConnectivityMonitor", "Failed to register", var4);
                  }

                  this.this$0.isRegistered = false;
               }

            }
         });
         return true;
      }

      public void unregister() {
         EXECUTOR.execute(new Runnable(this) {
            final FrameworkConnectivityMonitorPreApi24 this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               if (this.this$0.isRegistered) {
                  this.this$0.isRegistered = false;
                  this.this$0.context.unregisterReceiver(this.this$0.connectivityReceiver);
               }
            }
         });
      }
   }
}
