package com.google.android.gms.common.api.internal;

import android.app.Dialog;

final class zao extends zabr {
   private final Dialog zadl;
   private final zan zadm;

   zao(zan var1, Dialog var2) {
      this.zadm = var1;
      this.zadl = var2;
   }

   public final void zas() {
      this.zadm.zadk.zaq();
      if (this.zadl.isShowing()) {
         this.zadl.dismiss();
      }

   }
}
