package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.Preconditions;

public final class zaq implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
   public final Api<?> mApi;
   private final boolean zaec;
   private zar zaed;

   public zaq(Api<?> var1, boolean var2) {
      this.mApi = var1;
      this.zaec = var2;
   }

   private final void zav() {
      Preconditions.checkNotNull(this.zaed, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
   }

   public final void onConnected(Bundle var1) {
      this.zav();
      this.zaed.onConnected(var1);
   }

   public final void onConnectionFailed(ConnectionResult var1) {
      this.zav();
      this.zaed.zaa(var1, this.mApi, this.zaec);
   }

   public final void onConnectionSuspended(int var1) {
      this.zav();
      this.zaed.onConnectionSuspended(var1);
   }

   public final void zaa(zar var1) {
      this.zaed = var1;
   }
}
