package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Gainmap;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Bitmap.Config;
import android.os.Build.VERSION;
import android.util.Log;
import com.bumptech.glide.util.GlideSuppliers;
import com.bumptech.glide.util.Preconditions;
import java.io.FileDescriptor;
import java.io.InputStream;

final class GlideBitmapFactory {
   private GlideBitmapFactory() {
   }

   public static Bitmap decodeByteArray(byte[] var0, BitmapFactory.Options var1) {
      return VERSION.SDK_INT == 34 && GlideBitmapFactory.GainmapDecoderWorkaroundStateCalculator.needsGainmapDecodeWorkaround(var1) ? safeDecodeHardwareBitmapWithGainmap(var0, var1) : BitmapFactory.decodeByteArray(var0, 0, var0.length, var1);
   }

   public static Bitmap decodeFileDescriptor(FileDescriptor var0, BitmapFactory.Options var1) {
      return VERSION.SDK_INT == 34 && GlideBitmapFactory.GainmapDecoderWorkaroundStateCalculator.needsGainmapDecodeWorkaround(var1) ? safeDecodeHardwareBitmapWithGainmap(var0, var1) : BitmapFactory.decodeFileDescriptor(var0, (Rect)null, var1);
   }

   public static Bitmap decodeStream(InputStream var0, BitmapFactory.Options var1) {
      return VERSION.SDK_INT == 34 && GlideBitmapFactory.GainmapDecoderWorkaroundStateCalculator.needsGainmapDecodeWorkaround(var1) ? safeDecodeHardwareBitmapWithGainmap(var0, var1) : BitmapFactory.decodeStream(var0, (Rect)null, var1);
   }

   private static Bitmap safeDecodeBitmapWithGainmap(Bitmap var0) {
      Bitmap var15;
      label110: {
         Throwable var10000;
         label112: {
            Gainmap var1;
            boolean var10001;
            try {
               var1 = var0.getGainmap();
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label112;
            }

            if (var1 != null) {
               try {
                  if (var1.getGainmapContents().getConfig() == Config.ALPHA_8) {
                     var0.setGainmap(GlideBitmapFactory.GainmapCopier.convertSingleChannelGainmapToTripleChannelGainmap(var1));
                  }
               } catch (Throwable var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label112;
               }
            }

            label102:
            try {
               var15 = var0.copy(Config.HARDWARE, false);
               break label110;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               break label102;
            }
         }

         Throwable var14 = var10000;
         var0.recycle();
         throw var14;
      }

      var0.recycle();
      return var15;
   }

   private static Bitmap safeDecodeHardwareBitmapWithGainmap(FileDescriptor var0, BitmapFactory.Options var1) {
      boolean var2;
      if (var1.inPreferredConfig == Config.HARDWARE) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2);
      var1.inPreferredConfig = Config.ARGB_8888;
      Object var5 = null;
      Bitmap var3 = null;
      boolean var10 = false;

      Bitmap var4;
      try {
         var10 = true;
         var4 = BitmapFactory.decodeFileDescriptor(var0, (Rect)null, var1);
         var10 = false;
      } finally {
         if (var10) {
            var3 = null;
            if (var3 != null) {
               var3.recycle();
            }

            var1.inPreferredConfig = Config.HARDWARE;
         }
      }

      Bitmap var13;
      label128: {
         if (var4 == null) {
            var13 = (Bitmap)var5;
            if (var4 == null) {
               break label128;
            }

            var13 = var3;
         } else {
            try {
               var3 = safeDecodeBitmapWithGainmap(var4);
            } finally {
               ;
            }

            var13 = var3;
            if (var4 == null) {
               break label128;
            }

            var13 = var3;
         }

         var4.recycle();
      }

      var1.inPreferredConfig = Config.HARDWARE;
      return var13;
   }

   private static Bitmap safeDecodeHardwareBitmapWithGainmap(InputStream var0, BitmapFactory.Options var1) {
      boolean var2;
      if (var1.inPreferredConfig == Config.HARDWARE) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2);
      var1.inPreferredConfig = Config.ARGB_8888;
      Object var5 = null;
      Bitmap var3 = null;
      boolean var10 = false;

      Bitmap var4;
      try {
         var10 = true;
         var4 = BitmapFactory.decodeStream(var0, (Rect)null, var1);
         var10 = false;
      } finally {
         if (var10) {
            var0 = null;
            if (var0 != null) {
               var0.recycle();
            }

            var1.inPreferredConfig = Config.HARDWARE;
         }
      }

      Bitmap var13;
      label128: {
         if (var4 == null) {
            var13 = (Bitmap)var5;
            if (var4 == null) {
               break label128;
            }

            var13 = var3;
         } else {
            try {
               var3 = safeDecodeBitmapWithGainmap(var4);
            } finally {
               ;
            }

            var13 = var3;
            if (var4 == null) {
               break label128;
            }

            var13 = var3;
         }

         var4.recycle();
      }

      var1.inPreferredConfig = Config.HARDWARE;
      return var13;
   }

   private static Bitmap safeDecodeHardwareBitmapWithGainmap(byte[] var0, BitmapFactory.Options var1) {
      boolean var2;
      if (var1.inPreferredConfig == Config.HARDWARE) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2);
      var1.inPreferredConfig = Config.ARGB_8888;
      Object var5 = null;
      Bitmap var3 = null;
      boolean var10 = false;

      Bitmap var4;
      Bitmap var13;
      try {
         var10 = true;
         var4 = BitmapFactory.decodeByteArray(var0, 0, var0.length, var1);
         var10 = false;
      } finally {
         if (var10) {
            var13 = null;
            if (var13 != null) {
               var13.recycle();
            }

            var1.inPreferredConfig = Config.HARDWARE;
         }
      }

      label128: {
         if (var4 == null) {
            var13 = (Bitmap)var5;
            if (var4 == null) {
               break label128;
            }

            var13 = var3;
         } else {
            try {
               var3 = safeDecodeBitmapWithGainmap(var4);
            } finally {
               ;
            }

            var13 = var3;
            if (var4 == null) {
               break label128;
            }

            var13 = var3;
         }

         var4.recycle();
      }

      var1.inPreferredConfig = Config.HARDWARE;
      return var13;
   }

   private static final class GainmapCopier {
      private static final ColorMatrixColorFilter OPAQUE_FILTER = new ColorMatrixColorFilter(new float[]{0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 255.0F});

      public static Gainmap convertSingleChannelGainmapToTripleChannelGainmap(Gainmap var0) {
         Bitmap var1 = var0.getGainmapContents();
         if (var1.getConfig() != Config.ALPHA_8) {
            return var0;
         } else {
            Gainmap var3 = new Gainmap(copyAlpha8ToOpaqueArgb888(var1));
            float[] var2 = var0.getRatioMin();
            var3.setRatioMin(var2[0], var2[1], var2[2]);
            var2 = var0.getRatioMax();
            var3.setRatioMax(var2[0], var2[1], var2[2]);
            var2 = var0.getGamma();
            var3.setGamma(var2[0], var2[1], var2[2]);
            var2 = var0.getEpsilonSdr();
            var3.setEpsilonSdr(var2[0], var2[1], var2[2]);
            var2 = var0.getEpsilonHdr();
            var3.setEpsilonHdr(var2[0], var2[1], var2[2]);
            var3.setDisplayRatioForFullHdr(var0.getDisplayRatioForFullHdr());
            var3.setMinDisplayRatioForHdrTransition(var0.getMinDisplayRatioForHdrTransition());
            return var3;
         }
      }

      private static Bitmap copyAlpha8ToOpaqueArgb888(Bitmap var0) {
         boolean var1;
         if (var0.getConfig() == Config.ALPHA_8) {
            var1 = true;
         } else {
            var1 = false;
         }

         Preconditions.checkArgument(var1);
         Bitmap var2 = Bitmap.createBitmap(var0.getWidth(), var0.getHeight(), Config.ARGB_8888);
         Canvas var3 = new Canvas(var2);
         Paint var4 = new Paint();
         var4.setColorFilter(OPAQUE_FILTER);
         var3.drawBitmap(var0, 0.0F, 0.0F, var4);
         var3.setBitmap((Bitmap)null);
         return var2;
      }
   }

   public static final class GainmapDecoderWorkaroundStateCalculator {
      private static final GlideSuppliers.GlideSupplier<Boolean> REQUIRES_GAIN_MAP_FIX;
      private static final String TAG = "GainmapWorkaroundCalc";

      static {
         REQUIRES_GAIN_MAP_FIX = GlideSuppliers.memorize(GlideBitmapFactory$GainmapDecoderWorkaroundStateCalculator$$ExternalSyntheticLambda0.INSTANCE);
      }

      private GainmapDecoderWorkaroundStateCalculator() {
      }

      private static boolean calculateNeedsGainmapDecodeWorkaround() {
         int var0 = VERSION.SDK_INT;
         boolean var1 = false;
         if (var0 != 34) {
            return false;
         } else {
            Bitmap var3 = Bitmap.createBitmap(1, 1, Config.ALPHA_8);
            Bitmap var2 = var3.copy(Config.HARDWARE, false);
            var3.recycle();
            if (var2 == null) {
               var1 = true;
            }

            if (Log.isLoggable("GainmapWorkaroundCalc", 3)) {
               StringBuilder var4 = new StringBuilder();
               var4.append("calculateNeedsGainmapDecodeWorkaround=");
               var4.append(var1);
               Log.d("GainmapWorkaroundCalc", var4.toString());
            }

            if (var2 != null) {
               var2.recycle();
            }

            return var1;
         }
      }

      // $FF: synthetic method
      static Boolean lambda$static$0() {
         return calculateNeedsGainmapDecodeWorkaround();
      }

      private static boolean needsGainmapDecodeWorkaround(BitmapFactory.Options var0) {
         if (VERSION.SDK_INT != 34) {
            return false;
         } else {
            return var0.inPreferredConfig != Config.HARDWARE ? false : (Boolean)REQUIRES_GAIN_MAP_FIX.get();
         }
      }
   }
}
