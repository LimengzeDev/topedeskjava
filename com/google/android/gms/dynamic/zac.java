package com.google.android.gms.dynamic;

import android.os.Bundle;

final class zac implements DeferredLifecycleHelper.zaa {
   private final DeferredLifecycleHelper zarj;
   private final Bundle zarl;

   zac(DeferredLifecycleHelper var1, Bundle var2) {
      this.zarj = var1;
      this.zarl = var2;
   }

   public final int getState() {
      return 1;
   }

   public final void zaa(LifecycleDelegate var1) {
      DeferredLifecycleHelper.zab(this.zarj).onCreate(this.zarl);
   }
}
