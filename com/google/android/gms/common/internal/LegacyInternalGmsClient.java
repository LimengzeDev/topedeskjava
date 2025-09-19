package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.IInterface;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;

@Deprecated
public abstract class LegacyInternalGmsClient<T extends IInterface> extends GmsClient<T> {
   private final GmsClientEventManager zags;

   public LegacyInternalGmsClient(Context var1, int var2, ClientSettings var3, GoogleApiClient.ConnectionCallbacks var4, GoogleApiClient.OnConnectionFailedListener var5) {
      super(var1, var1.getMainLooper(), var2, var3);
      GmsClientEventManager var6 = new GmsClientEventManager(var1.getMainLooper(), this);
      this.zags = var6;
      var6.registerConnectionCallbacks(var4);
      var6.registerConnectionFailedListener(var5);
   }

   public void checkAvailabilityAndConnect() {
      this.zags.enableCallbacks();
      super.checkAvailabilityAndConnect();
   }

   public void disconnect() {
      this.zags.disableCallbacks();
      super.disconnect();
   }

   public int getMinApkVersion() {
      return super.getMinApkVersion();
   }

   public boolean isConnectionCallbacksRegistered(GoogleApiClient.ConnectionCallbacks var1) {
      return this.zags.isConnectionCallbacksRegistered(var1);
   }

   public boolean isConnectionFailedListenerRegistered(GoogleApiClient.OnConnectionFailedListener var1) {
      return this.zags.isConnectionFailedListenerRegistered(var1);
   }

   public void onConnectedLocked(T var1) {
      super.onConnectedLocked(var1);
      this.zags.onConnectionSuccess(this.getConnectionHint());
   }

   public void onConnectionFailed(ConnectionResult var1) {
      super.onConnectionFailed(var1);
      this.zags.onConnectionFailure(var1);
   }

   public void onConnectionSuspended(int var1) {
      super.onConnectionSuspended(var1);
      this.zags.onUnintentionalDisconnection(var1);
   }

   public void registerConnectionCallbacks(GoogleApiClient.ConnectionCallbacks var1) {
      this.zags.registerConnectionCallbacks(var1);
   }

   public void registerConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener var1) {
      this.zags.registerConnectionFailedListener(var1);
   }

   public void unregisterConnectionCallbacks(GoogleApiClient.ConnectionCallbacks var1) {
      this.zags.unregisterConnectionCallbacks(var1);
   }

   public void unregisterConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener var1) {
      this.zags.unregisterConnectionFailedListener(var1);
   }
}
