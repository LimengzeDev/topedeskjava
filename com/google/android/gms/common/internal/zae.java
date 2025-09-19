package com.google.android.gms.common.internal;

import android.content.Intent;
import com.google.android.gms.common.api.internal.LifecycleFragment;

final class zae extends DialogRedirect {
   private final int val$requestCode;
   private final Intent zaoh;
   private final LifecycleFragment zaoi;

   zae(Intent var1, LifecycleFragment var2, int var3) {
      this.zaoh = var1;
      this.zaoi = var2;
      this.val$requestCode = var3;
   }

   public final void redirect() {
      Intent var1 = this.zaoh;
      if (var1 != null) {
         this.zaoi.startActivityForResult(var1, this.val$requestCode);
      }

   }
}
