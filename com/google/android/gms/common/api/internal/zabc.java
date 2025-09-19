package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;

final class zabc extends zabr {
   private WeakReference<zaaw> zahm;

   zabc(zaaw var1) {
      this.zahm = new WeakReference(var1);
   }

   public final void zas() {
      zaaw var1 = (zaaw)this.zahm.get();
      if (var1 != null) {
         zaaw.zaa(var1);
      }
   }
}
