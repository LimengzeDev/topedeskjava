package com.google.android.gms.dynamic;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;

final class zad implements DeferredLifecycleHelper.zaa {
   private final ViewGroup val$container;
   private final DeferredLifecycleHelper zarj;
   private final Bundle zarl;
   private final FrameLayout zarm;
   private final LayoutInflater zarn;

   zad(DeferredLifecycleHelper var1, FrameLayout var2, LayoutInflater var3, ViewGroup var4, Bundle var5) {
      this.zarj = var1;
      this.zarm = var2;
      this.zarn = var3;
      this.val$container = var4;
      this.zarl = var5;
   }

   public final int getState() {
      return 2;
   }

   public final void zaa(LifecycleDelegate var1) {
      this.zarm.removeAllViews();
      this.zarm.addView(DeferredLifecycleHelper.zab(this.zarj).onCreateView(this.zarn, this.val$container, this.zarl));
   }
}
