package com.bumptech.glide.load.resource.bitmap;

import android.os.Build.VERSION;
import com.bumptech.glide.load.Option;

public abstract class DownsampleStrategy {
   public static final DownsampleStrategy AT_LEAST = new AtLeast();
   public static final DownsampleStrategy AT_MOST = new AtMost();
   public static final DownsampleStrategy CENTER_INSIDE = new CenterInside();
   public static final DownsampleStrategy CENTER_OUTSIDE;
   public static final DownsampleStrategy DEFAULT;
   public static final DownsampleStrategy FIT_CENTER = new FitCenter();
   static final boolean IS_BITMAP_FACTORY_SCALING_SUPPORTED;
   public static final DownsampleStrategy NONE;
   public static final Option<DownsampleStrategy> OPTION;

   static {
      CenterOutside var1 = new CenterOutside();
      CENTER_OUTSIDE = var1;
      NONE = new None();
      DEFAULT = var1;
      OPTION = Option.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", var1);
      boolean var0;
      if (VERSION.SDK_INT >= 19) {
         var0 = true;
      } else {
         var0 = false;
      }

      IS_BITMAP_FACTORY_SCALING_SUPPORTED = var0;
   }

   public abstract SampleSizeRounding getSampleSizeRounding(int var1, int var2, int var3, int var4);

   public abstract float getScaleFactor(int var1, int var2, int var3, int var4);

   private static class AtLeast extends DownsampleStrategy {
      AtLeast() {
      }

      public SampleSizeRounding getSampleSizeRounding(int var1, int var2, int var3, int var4) {
         return DownsampleStrategy.SampleSizeRounding.QUALITY;
      }

      public float getScaleFactor(int var1, int var2, int var3, int var4) {
         var1 = Math.min(var2 / var4, var1 / var3);
         float var5 = 1.0F;
         if (var1 != 0) {
            var5 = 1.0F / (float)Integer.highestOneBit(var1);
         }

         return var5;
      }
   }

   private static class AtMost extends DownsampleStrategy {
      AtMost() {
      }

      public SampleSizeRounding getSampleSizeRounding(int var1, int var2, int var3, int var4) {
         return DownsampleStrategy.SampleSizeRounding.MEMORY;
      }

      public float getScaleFactor(int var1, int var2, int var3, int var4) {
         var3 = (int)Math.ceil((double)Math.max((float)var2 / (float)var4, (float)var1 / (float)var3));
         var2 = Integer.highestOneBit(var3);
         byte var5 = 1;
         var2 = Math.max(1, var2);
         if (var2 >= var3) {
            var5 = 0;
         }

         return 1.0F / (float)(var2 << var5);
      }
   }

   private static class CenterInside extends DownsampleStrategy {
      CenterInside() {
      }

      public SampleSizeRounding getSampleSizeRounding(int var1, int var2, int var3, int var4) {
         SampleSizeRounding var5;
         if (this.getScaleFactor(var1, var2, var3, var4) == 1.0F) {
            var5 = DownsampleStrategy.SampleSizeRounding.QUALITY;
         } else {
            var5 = FIT_CENTER.getSampleSizeRounding(var1, var2, var3, var4);
         }

         return var5;
      }

      public float getScaleFactor(int var1, int var2, int var3, int var4) {
         return Math.min(1.0F, FIT_CENTER.getScaleFactor(var1, var2, var3, var4));
      }
   }

   private static class CenterOutside extends DownsampleStrategy {
      CenterOutside() {
      }

      public SampleSizeRounding getSampleSizeRounding(int var1, int var2, int var3, int var4) {
         return DownsampleStrategy.SampleSizeRounding.QUALITY;
      }

      public float getScaleFactor(int var1, int var2, int var3, int var4) {
         return Math.max((float)var3 / (float)var1, (float)var4 / (float)var2);
      }
   }

   private static class FitCenter extends DownsampleStrategy {
      FitCenter() {
      }

      public SampleSizeRounding getSampleSizeRounding(int var1, int var2, int var3, int var4) {
         return IS_BITMAP_FACTORY_SCALING_SUPPORTED ? DownsampleStrategy.SampleSizeRounding.QUALITY : DownsampleStrategy.SampleSizeRounding.MEMORY;
      }

      public float getScaleFactor(int var1, int var2, int var3, int var4) {
         if (IS_BITMAP_FACTORY_SCALING_SUPPORTED) {
            return Math.min((float)var3 / (float)var1, (float)var4 / (float)var2);
         } else {
            var1 = Math.max(var2 / var4, var1 / var3);
            float var5 = 1.0F;
            if (var1 != 0) {
               var5 = 1.0F / (float)Integer.highestOneBit(var1);
            }

            return var5;
         }
      }
   }

   private static class None extends DownsampleStrategy {
      None() {
      }

      public SampleSizeRounding getSampleSizeRounding(int var1, int var2, int var3, int var4) {
         return DownsampleStrategy.SampleSizeRounding.QUALITY;
      }

      public float getScaleFactor(int var1, int var2, int var3, int var4) {
         return 1.0F;
      }
   }

   public static enum SampleSizeRounding {
      private static final SampleSizeRounding[] $VALUES;
      MEMORY,
      QUALITY;

      static {
         SampleSizeRounding var1 = new SampleSizeRounding("MEMORY", 0);
         MEMORY = var1;
         SampleSizeRounding var0 = new SampleSizeRounding("QUALITY", 1);
         QUALITY = var0;
         $VALUES = new SampleSizeRounding[]{var1, var0};
      }
   }
}
