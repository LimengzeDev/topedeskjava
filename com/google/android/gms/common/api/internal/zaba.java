package com.google.android.gms.common.api.internal;

import com.google.android.gms.auth.api.signin.internal.Storage;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;

final class zaba implements ResultCallback<Status> {
   private final zaaw zahh;
   private final StatusPendingResult zahj;
   private final boolean zahk;
   private final GoogleApiClient zahl;

   zaba(zaaw var1, StatusPendingResult var2, boolean var3, GoogleApiClient var4) {
      this.zahh = var1;
      this.zahj = var2;
      this.zahk = var3;
      this.zahl = var4;
   }

   // $FF: synthetic method
   public final void onResult(Result var1) {
      Status var2 = (Status)var1;
      Storage.getInstance(zaaw.zac(this.zahh)).zaf();
      if (var2.isSuccess() && this.zahh.isConnected()) {
         this.zahh.reconnect();
      }

      this.zahj.setResult(var2);
      if (this.zahk) {
         this.zahl.disconnect();
      }

   }
}
