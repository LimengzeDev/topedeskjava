package com.google.android.gms.internal.base;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

public final class zae extends Drawable implements Drawable.Callback {
   private int mAlpha;
   private int mFrom;
   private boolean zamz;
   private int zanh;
   private long zani;
   private int zanj;
   private int zank;
   private int zanl;
   private boolean zanm;
   private zai zann;
   private Drawable zano;
   private Drawable zanp;
   private boolean zanq;
   private boolean zanr;
   private boolean zans;
   private int zant;

   public zae(Drawable var1, Drawable var2) {
      this((zai)null);
      Object var4 = var1;
      if (var1 == null) {
         var4 = zag.zacg();
      }

      this.zano = (Drawable)var4;
      ((Drawable)var4).setCallback(this);
      zai var5 = this.zann;
      int var3 = var5.zanw;
      var5.zanw = ((Drawable)var4).getChangingConfigurations() | var3;
      Object var6 = var2;
      if (var2 == null) {
         var6 = zag.zacg();
      }

      this.zanp = (Drawable)var6;
      ((Drawable)var6).setCallback(this);
      zai var7 = this.zann;
      var3 = var7.zanw;
      var7.zanw = ((Drawable)var6).getChangingConfigurations() | var3;
   }

   zae(zai var1) {
      this.zanh = 0;
      this.zank = 255;
      this.mAlpha = 0;
      this.zamz = true;
      this.zann = new zai(var1);
   }

   private final boolean canConstantState() {
      if (!this.zanq) {
         boolean var1;
         if (this.zano.getConstantState() != null && this.zanp.getConstantState() != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         this.zanr = var1;
         this.zanq = true;
      }

      return this.zanr;
   }

   public final void draw(Canvas var1) {
      int var5 = this.zanh;
      boolean var4 = false;
      boolean var3 = true;
      if (var5 != 1) {
         if (var5 == 2 && this.zani >= 0L) {
            float var2 = (float)(SystemClock.uptimeMillis() - this.zani) / (float)this.zanl;
            if (!(var2 >= 1.0F)) {
               var3 = false;
            }

            if (var3) {
               this.zanh = 0;
            }

            var2 = Math.min(var2, 1.0F);
            this.mAlpha = (int)((float)this.zanj * var2 + 0.0F);
         } else {
            var3 = true;
         }
      } else {
         this.zani = SystemClock.uptimeMillis();
         this.zanh = 2;
         var3 = var4;
      }

      int var9 = this.mAlpha;
      boolean var6 = this.zamz;
      Drawable var7 = this.zano;
      Drawable var8 = this.zanp;
      if (!var3) {
         if (var6) {
            var7.setAlpha(this.zank - var9);
         }

         var7.draw(var1);
         if (var6) {
            var7.setAlpha(this.zank);
         }

         if (var9 > 0) {
            var8.setAlpha(var9);
            var8.draw(var1);
            var8.setAlpha(this.zank);
         }

         this.invalidateSelf();
      } else {
         if (!var6 || var9 == 0) {
            var7.draw(var1);
         }

         int var10 = this.zank;
         if (var9 == var10) {
            var8.setAlpha(var10);
            var8.draw(var1);
         }

      }
   }

   public final int getChangingConfigurations() {
      return super.getChangingConfigurations() | this.zann.mChangingConfigurations | this.zann.zanw;
   }

   public final Drawable.ConstantState getConstantState() {
      if (this.canConstantState()) {
         this.zann.mChangingConfigurations = this.getChangingConfigurations();
         return this.zann;
      } else {
         return null;
      }
   }

   public final int getIntrinsicHeight() {
      return Math.max(this.zano.getIntrinsicHeight(), this.zanp.getIntrinsicHeight());
   }

   public final int getIntrinsicWidth() {
      return Math.max(this.zano.getIntrinsicWidth(), this.zanp.getIntrinsicWidth());
   }

   public final int getOpacity() {
      if (!this.zans) {
         this.zant = Drawable.resolveOpacity(this.zano.getOpacity(), this.zanp.getOpacity());
         this.zans = true;
      }

      return this.zant;
   }

   public final void invalidateDrawable(Drawable var1) {
      Drawable.Callback var2 = this.getCallback();
      if (var2 != null) {
         var2.invalidateDrawable(this);
      }

   }

   public final Drawable mutate() {
      if (!this.zanm && super.mutate() == this) {
         if (!this.canConstantState()) {
            throw new IllegalStateException("One or more children of this LayerDrawable does not have constant state; this drawable cannot be mutated.");
         }

         this.zano.mutate();
         this.zanp.mutate();
         this.zanm = true;
      }

      return this;
   }

   protected final void onBoundsChange(Rect var1) {
      this.zano.setBounds(var1);
      this.zanp.setBounds(var1);
   }

   public final void scheduleDrawable(Drawable var1, Runnable var2, long var3) {
      Drawable.Callback var5 = this.getCallback();
      if (var5 != null) {
         var5.scheduleDrawable(this, var2, var3);
      }

   }

   public final void setAlpha(int var1) {
      if (this.mAlpha == this.zank) {
         this.mAlpha = var1;
      }

      this.zank = var1;
      this.invalidateSelf();
   }

   public final void setColorFilter(ColorFilter var1) {
      this.zano.setColorFilter(var1);
      this.zanp.setColorFilter(var1);
   }

   public final void startTransition(int var1) {
      this.mFrom = 0;
      this.zanj = this.zank;
      this.mAlpha = 0;
      this.zanl = 250;
      this.zanh = 1;
      this.invalidateSelf();
   }

   public final void unscheduleDrawable(Drawable var1, Runnable var2) {
      Drawable.Callback var3 = this.getCallback();
      if (var3 != null) {
         var3.unscheduleDrawable(this, var2);
      }

   }

   public final Drawable zacf() {
      return this.zanp;
   }
}
