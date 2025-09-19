package com.bumptech.glide.manager;

import android.content.Context;

final class DefaultConnectivityMonitor implements ConnectivityMonitor {
   private final Context context;
   final ConnectivityMonitor.ConnectivityListener listener;

   DefaultConnectivityMonitor(Context var1, ConnectivityMonitor.ConnectivityListener var2) {
      this.context = var1.getApplicationContext();
      this.listener = var2;
   }

   private void register() {
      SingletonConnectivityReceiver.get(this.context).register(this.listener);
   }

   private void unregister() {
      SingletonConnectivityReceiver.get(this.context).unregister(this.listener);
   }

   public void onDestroy() {
   }

   public void onStart() {
      this.register();
   }

   public void onStop() {
      this.unregister();
   }
}
