package com.google.android.gms.common.api.internal;

import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.TimeUnit;

public class zaag extends GoogleApiClient {
   private final String zafs;

   public zaag(String var1) {
      this.zafs = var1;
   }

   public ConnectionResult blockingConnect() {
      throw new UnsupportedOperationException(this.zafs);
   }

   public ConnectionResult blockingConnect(long var1, TimeUnit var3) {
      throw new UnsupportedOperationException(this.zafs);
   }

   public PendingResult<Status> clearDefaultAccountAndReconnect() {
      throw new UnsupportedOperationException(this.zafs);
   }

   public void connect() {
      throw new UnsupportedOperationException(this.zafs);
   }

   public void disconnect() {
      throw new UnsupportedOperationException(this.zafs);
   }

   public void dump(String var1, FileDescriptor var2, PrintWriter var3, String[] var4) {
      throw new UnsupportedOperationException(this.zafs);
   }

   public ConnectionResult getConnectionResult(Api<?> var1) {
      throw new UnsupportedOperationException(this.zafs);
   }

   public boolean hasConnectedApi(Api<?> var1) {
      throw new UnsupportedOperationException(this.zafs);
   }

   public boolean isConnected() {
      throw new UnsupportedOperationException(this.zafs);
   }

   public boolean isConnecting() {
      throw new UnsupportedOperationException(this.zafs);
   }

   public boolean isConnectionCallbacksRegistered(GoogleApiClient.ConnectionCallbacks var1) {
      throw new UnsupportedOperationException(this.zafs);
   }

   public boolean isConnectionFailedListenerRegistered(GoogleApiClient.OnConnectionFailedListener var1) {
      throw new UnsupportedOperationException(this.zafs);
   }

   public void reconnect() {
      throw new UnsupportedOperationException(this.zafs);
   }

   public void registerConnectionCallbacks(GoogleApiClient.ConnectionCallbacks var1) {
      throw new UnsupportedOperationException(this.zafs);
   }

   public void registerConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener var1) {
      throw new UnsupportedOperationException(this.zafs);
   }

   public void stopAutoManage(FragmentActivity var1) {
      throw new UnsupportedOperationException(this.zafs);
   }

   public void unregisterConnectionCallbacks(GoogleApiClient.ConnectionCallbacks var1) {
      throw new UnsupportedOperationException(this.zafs);
   }

   public void unregisterConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener var1) {
      throw new UnsupportedOperationException(this.zafs);
   }
}
