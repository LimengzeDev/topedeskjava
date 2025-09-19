package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.api.GoogleApiClient;
import java.util.concurrent.atomic.AtomicReference;

final class zaay implements GoogleApiClient.ConnectionCallbacks {
   private final zaaw zahh;
   private final AtomicReference zahi;
   private final StatusPendingResult zahj;

   zaay(zaaw var1, AtomicReference var2, StatusPendingResult var3) {
      this.zahh = var1;
      this.zahi = var2;
      this.zahj = var3;
   }

   public final void onConnected(Bundle var1) {
      zaaw.zaa(this.zahh, (GoogleApiClient)this.zahi.get(), this.zahj, true);
   }

   public final void onConnectionSuspended(int var1) {
   }
}
