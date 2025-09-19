package com.bumptech.glide.load.resource;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ColorSpace.Named;
import android.os.Build.VERSION;
import android.util.Log;
import android.util.Size;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.load.resource.bitmap.HardwareConfigState;

public final class DefaultOnHeaderDecodedListener implements ImageDecoder.OnHeaderDecodedListener {
   private static final String TAG = "ImageDecoder";
   private final DecodeFormat decodeFormat;
   private final HardwareConfigState hardwareConfigState = HardwareConfigState.getInstance();
   private final boolean isHardwareConfigAllowed;
   private final PreferredColorSpace preferredColorSpace;
   private final int requestedHeight;
   private final int requestedWidth;
   private final DownsampleStrategy strategy;

   public DefaultOnHeaderDecodedListener(int var1, int var2, Options var3) {
      this.requestedWidth = var1;
      this.requestedHeight = var2;
      this.decodeFormat = (DecodeFormat)var3.get(Downsampler.DECODE_FORMAT);
      this.strategy = (DownsampleStrategy)var3.get(DownsampleStrategy.OPTION);
      boolean var4;
      if (var3.get(Downsampler.ALLOW_HARDWARE_CONFIG) != null && (Boolean)var3.get(Downsampler.ALLOW_HARDWARE_CONFIG)) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.isHardwareConfigAllowed = var4;
      this.preferredColorSpace = (PreferredColorSpace)var3.get(Downsampler.PREFERRED_COLOR_SPACE);
   }

   public void onHeaderDecoded(ImageDecoder var1, ImageDecoder.ImageInfo var2, ImageDecoder.Source var3) {
      HardwareConfigState var12 = this.hardwareConfigState;
      int var5 = this.requestedWidth;
      int var6 = this.requestedHeight;
      boolean var9 = this.isHardwareConfigAllowed;
      boolean var7 = false;
      if (var12.isHardwareConfigAllowed(var5, var6, var9, false)) {
         var1.setAllocator(3);
      } else {
         var1.setAllocator(1);
      }

      if (this.decodeFormat == DecodeFormat.PREFER_RGB_565) {
         var1.setMemorySizePolicy(0);
      }

      var1.setOnPartialImageListener(new ImageDecoder.OnPartialImageListener(this) {
         final DefaultOnHeaderDecodedListener this$0;

         {
            this.this$0 = var1;
         }

         public boolean onPartialImage(ImageDecoder.DecodeException var1) {
            return false;
         }
      });
      Size var13 = var2.getSize();
      var6 = this.requestedWidth;
      var5 = var6;
      if (var6 == Integer.MIN_VALUE) {
         var5 = var13.getWidth();
      }

      int var8 = this.requestedHeight;
      var6 = var8;
      if (var8 == Integer.MIN_VALUE) {
         var6 = var13.getHeight();
      }

      float var4 = this.strategy.getScaleFactor(var13.getWidth(), var13.getHeight(), var5, var6);
      var6 = Math.round((float)var13.getWidth() * var4);
      var5 = Math.round((float)var13.getHeight() * var4);
      if (Log.isLoggable("ImageDecoder", 2)) {
         StringBuilder var10 = new StringBuilder();
         var10.append("Resizing from [");
         var10.append(var13.getWidth());
         var10.append("x");
         var10.append(var13.getHeight());
         var10.append("] to [");
         var10.append(var6);
         var10.append("x");
         var10.append(var5);
         var10.append("] scaleFactor: ");
         var10.append(var4);
         Log.v("ImageDecoder", var10.toString());
      }

      var1.setTargetSize(var6, var5);
      if (this.preferredColorSpace != null) {
         if (VERSION.SDK_INT >= 28) {
            boolean var14 = var7;
            if (this.preferredColorSpace == PreferredColorSpace.DISPLAY_P3) {
               var14 = var7;
               if (var2.getColorSpace() != null) {
                  var14 = var7;
                  if (var2.getColorSpace().isWideGamut()) {
                     var14 = true;
                  }
               }
            }

            ColorSpace.Named var11;
            if (var14) {
               var11 = Named.DISPLAY_P3;
            } else {
               var11 = Named.SRGB;
            }

            var1.setTargetColorSpace(ColorSpace.get(var11));
         } else if (VERSION.SDK_INT >= 26) {
            var1.setTargetColorSpace(ColorSpace.get(Named.SRGB));
         }
      }

   }
}
