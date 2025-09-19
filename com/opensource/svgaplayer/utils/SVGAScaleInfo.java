package com.opensource.svgaplayer.utils;

import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J.\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\"J\b\u0010#\u001a\u00020\u001cH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\b¨\u0006$"},
   d2 = {"Lcom/opensource/svgaplayer/utils/SVGAScaleInfo;", "", "()V", "ratio", "", "getRatio", "()F", "setRatio", "(F)V", "ratioX", "", "getRatioX", "()Z", "setRatioX", "(Z)V", "scaleFx", "getScaleFx", "setScaleFx", "scaleFy", "getScaleFy", "setScaleFy", "tranFx", "getTranFx", "setTranFx", "tranFy", "getTranFy", "setTranFy", "performScaleType", "", "canvasWidth", "canvasHeight", "videoWidth", "videoHeight", "scaleType", "Landroid/widget/ImageView$ScaleType;", "resetVar", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SVGAScaleInfo {
   private float ratio = 1.0F;
   private boolean ratioX;
   private float scaleFx = 1.0F;
   private float scaleFy = 1.0F;
   private float tranFx;
   private float tranFy;

   private final void resetVar() {
      this.tranFx = 0.0F;
      this.tranFy = 0.0F;
      this.scaleFx = 1.0F;
      this.scaleFy = 1.0F;
      this.ratio = 1.0F;
      this.ratioX = false;
   }

   public final float getRatio() {
      return this.ratio;
   }

   public final boolean getRatioX() {
      return this.ratioX;
   }

   public final float getScaleFx() {
      return this.scaleFx;
   }

   public final float getScaleFy() {
      return this.scaleFy;
   }

   public final float getTranFx() {
      return this.tranFx;
   }

   public final float getTranFy() {
      return this.tranFy;
   }

   public final void performScaleType(float var1, float var2, float var3, float var4, ImageView.ScaleType var5) {
      Intrinsics.checkNotNullParameter(var5, "scaleType");
      boolean var13 = false;
      boolean var12;
      if (var1 == 0.0F) {
         var12 = true;
      } else {
         var12 = false;
      }

      if (!var12) {
         if (var2 == 0.0F) {
            var12 = true;
         } else {
            var12 = false;
         }

         if (!var12) {
            if (var3 == 0.0F) {
               var12 = true;
            } else {
               var12 = false;
            }

            if (!var12) {
               if (var4 == 0.0F) {
                  var12 = true;
               } else {
                  var12 = false;
               }

               if (!var12) {
                  this.resetVar();
                  float var10 = (var1 - var3) / 2.0F;
                  float var8 = (var2 - var4) / 2.0F;
                  float var9 = var3 / var4;
                  float var6 = var1 / var2;
                  float var11 = var2 / var4;
                  float var7 = var1 / var3;
                  switch (SVGAScaleInfo.WhenMappings.$EnumSwitchMapping$0[var5.ordinal()]) {
                     case 1:
                        this.tranFx = var10;
                        this.tranFy = var8;
                        break;
                     case 2:
                        if (var9 > var6) {
                           this.ratio = var11;
                           this.ratioX = false;
                           this.scaleFx = var11;
                           this.scaleFy = var11;
                           this.tranFx = (var1 - var3 * var11) / 2.0F;
                        } else {
                           this.ratio = var7;
                           this.ratioX = true;
                           this.scaleFx = var7;
                           this.scaleFy = var7;
                           this.tranFy = (var2 - var4 * var7) / 2.0F;
                        }
                        break;
                     case 3:
                        if (var3 < var1 && var4 < var2) {
                           this.tranFx = var10;
                           this.tranFy = var8;
                        } else if (var9 > var6) {
                           this.ratio = var7;
                           this.ratioX = true;
                           this.scaleFx = var7;
                           this.scaleFy = var7;
                           this.tranFy = (var2 - var4 * var7) / 2.0F;
                        } else {
                           this.ratio = var11;
                           this.ratioX = false;
                           this.scaleFx = var11;
                           this.scaleFy = var11;
                           this.tranFx = (var1 - var3 * var11) / 2.0F;
                        }
                        break;
                     case 4:
                        if (var9 > var6) {
                           this.ratio = var7;
                           this.ratioX = true;
                           this.scaleFx = var7;
                           this.scaleFy = var7;
                           this.tranFy = (var2 - var4 * var7) / 2.0F;
                        } else {
                           this.ratio = var11;
                           this.ratioX = false;
                           this.scaleFx = var11;
                           this.scaleFy = var11;
                           this.tranFx = (var1 - var3 * var11) / 2.0F;
                        }
                        break;
                     case 5:
                        if (var9 > var6) {
                           this.ratio = var7;
                           this.ratioX = true;
                           this.scaleFx = var7;
                           this.scaleFy = var7;
                        } else {
                           this.ratio = var11;
                           this.ratioX = false;
                           this.scaleFx = var11;
                           this.scaleFy = var11;
                        }
                        break;
                     case 6:
                        if (var9 > var6) {
                           this.ratio = var7;
                           this.ratioX = true;
                           this.scaleFx = var7;
                           this.scaleFy = var7;
                           this.tranFy = var2 - var4 * var7;
                        } else {
                           this.ratio = var11;
                           this.ratioX = false;
                           this.scaleFx = var11;
                           this.scaleFy = var11;
                           this.tranFx = var1 - var3 * var11;
                        }
                        break;
                     case 7:
                        this.ratio = Math.max(var7, var11);
                        if (var7 > var11) {
                           var13 = true;
                        }

                        this.ratioX = var13;
                        this.scaleFx = var7;
                        this.scaleFy = var11;
                        break;
                     default:
                        this.ratio = var7;
                        this.ratioX = true;
                        this.scaleFx = var7;
                        this.scaleFy = var7;
                  }
               }
            }
         }
      }

   }

   public final void setRatio(float var1) {
      this.ratio = var1;
   }

   public final void setRatioX(boolean var1) {
      this.ratioX = var1;
   }

   public final void setScaleFx(float var1) {
      this.scaleFx = var1;
   }

   public final void setScaleFy(float var1) {
      this.scaleFy = var1;
   }

   public final void setTranFx(float var1) {
      this.tranFx = var1;
   }

   public final void setTranFy(float var1) {
      this.tranFy = var1;
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[ScaleType.values().length];
         var0[ScaleType.CENTER.ordinal()] = 1;
         var0[ScaleType.CENTER_CROP.ordinal()] = 2;
         var0[ScaleType.CENTER_INSIDE.ordinal()] = 3;
         var0[ScaleType.FIT_CENTER.ordinal()] = 4;
         var0[ScaleType.FIT_START.ordinal()] = 5;
         var0[ScaleType.FIT_END.ordinal()] = 6;
         var0[ScaleType.FIT_XY.ordinal()] = 7;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
