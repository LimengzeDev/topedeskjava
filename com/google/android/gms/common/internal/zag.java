package com.google.android.gms.common.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;

final class zag implements BaseGmsClient.BaseOnConnectionFailedListener {
   private final GoogleApiClient.OnConnectionFailedListener zaok;

   zag(GoogleApiClient.OnConnectionFailedListener var1) {
      this.zaok = var1;
   }

   public final void onConnectionFailed(ConnectionResult var1) {
      this.zaok.onConnectionFailed(var1);
   }
}
