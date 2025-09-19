package com.google.android.gms.common.internal;

import android.os.Bundle;
import com.google.android.gms.common.api.GoogleApiClient;

final class zaf implements BaseGmsClient.BaseConnectionCallbacks {
   private final GoogleApiClient.ConnectionCallbacks zaoj;

   zaf(GoogleApiClient.ConnectionCallbacks var1) {
      this.zaoj = var1;
   }

   public final void onConnected(Bundle var1) {
      this.zaoj.onConnected(var1);
   }

   public final void onConnectionSuspended(int var1) {
      this.zaoj.onConnectionSuspended(var1);
   }
}
