package com.google.android.gms.internal.base;

import android.graphics.drawable.Drawable;

final class zai extends Drawable.ConstantState {
   int mChangingConfigurations;
   int zanw;

   zai(zai var1) {
      if (var1 != null) {
         this.mChangingConfigurations = var1.mChangingConfigurations;
         this.zanw = var1.zanw;
      }

   }

   public final int getChangingConfigurations() {
      return this.mChangingConfigurations;
   }

   public final Drawable newDrawable() {
      return new zae(this);
   }
}
