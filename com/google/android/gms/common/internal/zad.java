package com.google.android.gms.common.internal;

import android.content.Intent;
import androidx.fragment.app.Fragment;

final class zad extends DialogRedirect {
   private final Fragment val$fragment;
   private final int val$requestCode;
   private final Intent zaoh;

   zad(Intent var1, Fragment var2, int var3) {
      this.zaoh = var1;
      this.val$fragment = var2;
      this.val$requestCode = var3;
   }

   public final void redirect() {
      Intent var1 = this.zaoh;
      if (var1 != null) {
         this.val$fragment.startActivityForResult(var1, this.val$requestCode);
      }

   }
}
