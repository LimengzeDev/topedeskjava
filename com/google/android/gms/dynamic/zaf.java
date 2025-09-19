package com.google.android.gms.dynamic;

final class zaf implements DeferredLifecycleHelper.zaa {
   private final DeferredLifecycleHelper zarj;

   zaf(DeferredLifecycleHelper var1) {
      this.zarj = var1;
   }

   public final int getState() {
      return 4;
   }

   public final void zaa(LifecycleDelegate var1) {
      DeferredLifecycleHelper.zab(this.zarj).onStart();
   }
}
