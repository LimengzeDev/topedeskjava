package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApiActivity;

final class zan implements Runnable {
   private final zam zadj;
   final zal zadk;

   zan(zal var1, zam var2) {
      this.zadk = var1;
      this.zadj = var2;
   }

   public final void run() {
      if (this.zadk.mStarted) {
         ConnectionResult var1 = this.zadj.getConnectionResult();
         if (var1.hasResolution()) {
            this.zadk.mLifecycleFragment.startActivityForResult(GoogleApiActivity.zaa(this.zadk.getActivity(), var1.getResolution(), this.zadj.zar(), false), 1);
         } else if (this.zadk.zacd.isUserResolvableError(var1.getErrorCode())) {
            this.zadk.zacd.zaa(this.zadk.getActivity(), this.zadk.mLifecycleFragment, var1.getErrorCode(), 2, this.zadk);
         } else if (var1.getErrorCode() == 18) {
            Dialog var2 = GoogleApiAvailability.zaa((Activity)this.zadk.getActivity(), (DialogInterface.OnCancelListener)this.zadk);
            this.zadk.zacd.zaa((Context)this.zadk.getActivity().getApplicationContext(), (zabr)(new zao(this, var2)));
         } else {
            this.zadk.zaa(var1, this.zadj.zar());
         }
      }
   }
}
