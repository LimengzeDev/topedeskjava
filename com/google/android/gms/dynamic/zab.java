package com.google.android.gms.dynamic;

import android.app.Activity;
import android.os.Bundle;

final class zab implements DeferredLifecycleHelper.zaa {
   private final Activity val$activity;
   private final DeferredLifecycleHelper zarj;
   private final Bundle zark;
   private final Bundle zarl;

   zab(DeferredLifecycleHelper var1, Activity var2, Bundle var3, Bundle var4) {
      this.zarj = var1;
      this.val$activity = var2;
      this.zark = var3;
      this.zarl = var4;
   }

   public final int getState() {
      return 0;
   }

   public final void zaa(LifecycleDelegate var1) {
      DeferredLifecycleHelper.zab(this.zarj).onInflate(this.val$activity, this.zark, this.zarl);
   }
}
