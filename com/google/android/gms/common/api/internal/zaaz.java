package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;

final class zaaz implements GoogleApiClient.OnConnectionFailedListener {
   private final StatusPendingResult zahj;

   zaaz(zaaw var1, StatusPendingResult var2) {
      this.zahj = var2;
   }

   public final void onConnectionFailed(ConnectionResult var1) {
      this.zahj.setResult(new Status(8));
   }
}
