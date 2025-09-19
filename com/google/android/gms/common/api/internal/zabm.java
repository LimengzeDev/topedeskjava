package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.internal.BaseGmsClient;

final class zabm implements BaseGmsClient.SignOutCallbacks {
   final GoogleApiManager.zaa zaiy;

   zabm(GoogleApiManager.zaa var1) {
      this.zaiy = var1;
   }

   public final void onSignOutComplete() {
      GoogleApiManager.zaa(this.zaiy.zaim).post(new zabn(this));
   }
}
