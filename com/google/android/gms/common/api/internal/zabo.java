package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Collections;

final class zabo implements Runnable {
   private final ConnectionResult zaiz;
   private final GoogleApiManager.zac zajg;

   zabo(GoogleApiManager.zac var1, ConnectionResult var2) {
      this.zajg = var1;
      this.zaiz = var2;
   }

   public final void run() {
      if (this.zaiz.isSuccess()) {
         GoogleApiManager.zac.zaa(this.zajg, true);
         if (GoogleApiManager.zac.zaa(this.zajg).requiresSignIn()) {
            GoogleApiManager.zac.zab(this.zajg);
         } else {
            try {
               GoogleApiManager.zac.zaa(this.zajg).getRemoteService((IAccountAccessor)null, Collections.emptySet());
            } catch (SecurityException var2) {
               Log.e("GoogleApiManager", "Failed to get service from broker. ", var2);
               ((GoogleApiManager.zaa)GoogleApiManager.zaj(this.zajg.zaim).get(GoogleApiManager.zac.zac(this.zajg))).onConnectionFailed(new ConnectionResult(10));
            }
         }
      } else {
         ((GoogleApiManager.zaa)GoogleApiManager.zaj(this.zajg.zaim).get(GoogleApiManager.zac.zac(this.zajg))).onConnectionFailed(this.zaiz);
      }
   }
}
