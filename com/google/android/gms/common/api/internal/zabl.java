package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;

final class zabl implements Runnable {
   private final GoogleApiManager.zaa zaiy;
   private final ConnectionResult zaiz;

   zabl(GoogleApiManager.zaa var1, ConnectionResult var2) {
      this.zaiy = var1;
      this.zaiz = var2;
   }

   public final void run() {
      this.zaiy.onConnectionFailed(this.zaiz);
   }
}
