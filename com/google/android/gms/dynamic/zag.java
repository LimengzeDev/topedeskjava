package com.google.android.gms.dynamic;

final class zag implements DeferredLifecycleHelper.zaa {
   private final DeferredLifecycleHelper zarj;

   zag(DeferredLifecycleHelper var1) {
      this.zarj = var1;
   }

   public final int getState() {
      return 5;
   }

   public final void zaa(LifecycleDelegate var1) {
      DeferredLifecycleHelper.zab(this.zarj).onResume();
   }
}
