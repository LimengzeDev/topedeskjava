package com.hjq.permissions;

import android.app.Activity;
import java.util.ArrayList;

// $FF: synthetic class
public final class PermissionFragment$2$$ExternalSyntheticLambda0 implements Runnable {
   public final <undefinedtype> f$0;
   public final Activity f$1;
   public final ArrayList f$2;
   public final ArrayList f$3;
   public final int f$4;

   // $FF: synthetic method
   public PermissionFragment$2$$ExternalSyntheticLambda0(Object var1, Activity var2, ArrayList var3, ArrayList var4, int var5) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
      this.f$3 = var4;
      this.f$4 = var5;
   }

   public final void run() {
      this.f$0.lambda$onGranted$0$com-hjq-permissions-PermissionFragment$2(this.f$1, this.f$2, this.f$3, this.f$4);
   }
}
