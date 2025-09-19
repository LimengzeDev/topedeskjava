package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.Intent;

final class zac extends DialogRedirect {
   private final Activity val$activity;
   private final int val$requestCode;
   private final Intent zaoh;

   zac(Intent var1, Activity var2, int var3) {
      this.zaoh = var1;
      this.val$activity = var2;
      this.val$requestCode = var3;
   }

   public final void redirect() {
      Intent var1 = this.zaoh;
      if (var1 != null) {
         this.val$activity.startActivityForResult(var1, this.val$requestCode);
      }

   }
}
