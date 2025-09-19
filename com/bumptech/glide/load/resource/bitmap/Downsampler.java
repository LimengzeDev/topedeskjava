package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Bitmap.Config;
import android.graphics.ColorSpace.Named;
import android.os.ParcelFileDescriptor;
import android.os.Build.VERSION;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public final class Downsampler {
   public static final Option<Boolean> ALLOW_HARDWARE_CONFIG;
   public static final Option<DecodeFormat> DECODE_FORMAT;
   @Deprecated
   public static final Option<DownsampleStrategy> DOWNSAMPLE_STRATEGY;
   private static final DecodeCallbacks EMPTY_CALLBACKS;
   public static final Option<Boolean> FIX_BITMAP_SIZE_TO_REQUESTED_DIMENSIONS;
   private static final String ICO_MIME_TYPE = "image/x-ico";
   private static final Set<String> NO_DOWNSAMPLE_PRE_N_MIME_TYPES;
   private static final Queue<BitmapFactory.Options> OPTIONS_QUEUE;
   public static final Option<PreferredColorSpace> PREFERRED_COLOR_SPACE;
   static final String TAG = "Downsampler";
   private static final Set<ImageHeaderParser.ImageType> TYPES_THAT_USE_POOL_PRE_KITKAT;
   private static final String WBMP_MIME_TYPE = "image/vnd.wap.wbmp";
   private final BitmapPool bitmapPool;
   private final ArrayPool byteArrayPool;
   private final DisplayMetrics displayMetrics;
   private final HardwareConfigState hardwareConfigState = HardwareConfigState.getInstance();
   private final List<ImageHeaderParser> parsers;

   static {
      DECODE_FORMAT = Option.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.DEFAULT);
      PREFERRED_COLOR_SPACE = Option.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");
      DOWNSAMPLE_STRATEGY = DownsampleStrategy.OPTION;
      Boolean var0 = false;
      FIX_BITMAP_SIZE_TO_REQUESTED_DIMENSIONS = Option.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", var0);
      ALLOW_HARDWARE_CONFIG = Option.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", var0);
      NO_DOWNSAMPLE_PRE_N_MIME_TYPES = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
      EMPTY_CALLBACKS = new DecodeCallbacks() {
         public void onDecodeComplete(BitmapPool var1, Bitmap var2) {
         }

         public void onObtainBounds() {
         }
      };
      TYPES_THAT_USE_POOL_PRE_KITKAT = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
      OPTIONS_QUEUE = Util.createQueue(0);
   }

   public Downsampler(List<ImageHeaderParser> var1, DisplayMetrics var2, BitmapPool var3, ArrayPool var4) {
      this.parsers = var1;
      this.displayMetrics = (DisplayMetrics)Preconditions.checkNotNull(var2);
      this.bitmapPool = (BitmapPool)Preconditions.checkNotNull(var3);
      this.byteArrayPool = (ArrayPool)Preconditions.checkNotNull(var4);
   }

   private static int adjustTargetDensityForError(double var0) {
      int var3 = getDensityMultiplier(var0);
      int var2 = round((double)var3 * var0);
      return round(var0 / (double)((float)var2 / (float)var3) * (double)var2);
   }

   private void calculateConfig(ImageReader var1, DecodeFormat var2, boolean var3, boolean var4, BitmapFactory.Options var5, int var6, int var7) {
      if (!this.hardwareConfigState.setHardwareConfigIfAllowed(var6, var7, var5, var3, var4)) {
         if (var2 != DecodeFormat.PREFER_ARGB_8888 && VERSION.SDK_INT != 16) {
            var4 = false;

            try {
               var3 = var1.getImageType().hasAlpha();
            } catch (IOException var9) {
               var3 = var4;
               if (Log.isLoggable("Downsampler", 3)) {
                  StringBuilder var8 = new StringBuilder();
                  var8.append("Cannot determine whether the image has alpha or not from header, format ");
                  var8.append(var2);
                  Log.d("Downsampler", var8.toString(), var9);
                  var3 = var4;
               }
            }

            Bitmap.Config var10;
            if (var3) {
               var10 = Config.ARGB_8888;
            } else {
               var10 = Config.RGB_565;
            }

            var5.inPreferredConfig = var10;
            if (var5.inPreferredConfig == Config.RGB_565) {
               var5.inDither = true;
            }

         } else {
            var5.inPreferredConfig = Config.ARGB_8888;
         }
      }
   }

   private static void calculateScaling(ImageHeaderParser.ImageType var0, ImageReader var1, DecodeCallbacks var2, BitmapPool var3, DownsampleStrategy var4, int var5, int var6, int var7, int var8, int var9, BitmapFactory.Options var10) throws IOException {
      if (var6 > 0 && var7 > 0) {
         int var17;
         int var18;
         if (isRotationRequired(var5)) {
            var17 = var6;
            var18 = var7;
         } else {
            var18 = var6;
            var17 = var7;
         }

         float var15 = var4.getScaleFactor(var18, var17, var8, var9);
         StringBuilder var25;
         if (var15 <= 0.0F) {
            var25 = new StringBuilder();
            var25.append("Cannot scale with factor: ");
            var25.append(var15);
            var25.append(" from: ");
            var25.append(var4);
            var25.append(", source: [");
            var25.append(var6);
            var25.append("x");
            var25.append(var7);
            var25.append("], target: [");
            var25.append(var8);
            var25.append("x");
            var25.append(var9);
            var25.append("]");
            throw new IllegalArgumentException(var25.toString());
         } else {
            DownsampleStrategy.SampleSizeRounding var23 = var4.getSampleSizeRounding(var18, var17, var8, var9);
            if (var23 != null) {
               float var13 = (float)var18;
               int var19 = round((double)(var15 * var13));
               float var14 = (float)var17;
               int var20 = round((double)(var15 * var14));
               var19 = var18 / var19;
               var20 = var17 / var20;
               if (var23 == DownsampleStrategy.SampleSizeRounding.MEMORY) {
                  var19 = Math.max(var19, var20);
               } else {
                  var19 = Math.min(var19, var20);
               }

               if (VERSION.SDK_INT <= 23 && NO_DOWNSAMPLE_PRE_N_MIME_TYPES.contains(var10.outMimeType)) {
                  var19 = 1;
               } else {
                  var20 = Math.max(1, Integer.highestOneBit(var19));
                  var19 = var20;
                  if (var23 == DownsampleStrategy.SampleSizeRounding.MEMORY) {
                     var19 = var20;
                     if ((float)var20 < 1.0F / var15) {
                        var19 = var20 << 1;
                     }
                  }
               }

               var10.inSampleSize = var19;
               double var11;
               float var16;
               if (var0 == ImageHeaderParser.ImageType.JPEG) {
                  var16 = (float)Math.min(var19, 8);
                  int var21 = (int)Math.ceil((double)(var13 / var16));
                  var20 = (int)Math.ceil((double)(var14 / var16));
                  int var22 = var19 / 8;
                  var17 = var20;
                  var18 = var21;
                  if (var22 > 0) {
                     var18 = var21 / var22;
                     var17 = var20 / var22;
                  }
               } else {
                  label101: {
                     if (var0 != ImageHeaderParser.ImageType.PNG && var0 != ImageHeaderParser.ImageType.PNG_A) {
                        if (!var0.isWebp()) {
                           if (var18 % var19 == 0 && var17 % var19 == 0) {
                              var18 /= var19;
                              var17 /= var19;
                           } else {
                              int[] var24 = getDimensions(var1, var10, var2, var3);
                              var18 = var24[0];
                              var17 = var24[1];
                           }
                           break label101;
                        }

                        if (VERSION.SDK_INT >= 24) {
                           var16 = (float)var19;
                           var18 = Math.round(var13 / var16);
                           var17 = Math.round(var14 / var16);
                           break label101;
                        }

                        var16 = (float)var19;
                        var18 = (int)Math.floor((double)(var13 / var16));
                        var11 = Math.floor((double)(var14 / var16));
                     } else {
                        var16 = (float)var19;
                        var18 = (int)Math.floor((double)(var13 / var16));
                        var11 = Math.floor((double)(var14 / var16));
                     }

                     var17 = (int)var11;
                  }
               }

               var11 = (double)var4.getScaleFactor(var18, var17, var8, var9);
               if (VERSION.SDK_INT >= 19) {
                  var10.inTargetDensity = adjustTargetDensityForError(var11);
                  var10.inDensity = getDensityMultiplier(var11);
               }

               if (isScaling(var10)) {
                  var10.inScaled = true;
               } else {
                  var10.inTargetDensity = 0;
                  var10.inDensity = 0;
               }

               if (Log.isLoggable("Downsampler", 2)) {
                  var25 = new StringBuilder();
                  var25.append("Calculate scaling, source: [");
                  var25.append(var6);
                  var25.append("x");
                  var25.append(var7);
                  var25.append("], degreesToRotate: ");
                  var25.append(var5);
                  var25.append(", target: [");
                  var25.append(var8);
                  var25.append("x");
                  var25.append(var9);
                  var25.append("], power of two scaled: [");
                  var25.append(var18);
                  var25.append("x");
                  var25.append(var17);
                  var25.append("], exact scale factor: ");
                  var25.append(var15);
                  var25.append(", power of 2 sample size: ");
                  var25.append(var19);
                  var25.append(", adjusted scale factor: ");
                  var25.append(var11);
                  var25.append(", target density: ");
                  var25.append(var10.inTargetDensity);
                  var25.append(", density: ");
                  var25.append(var10.inDensity);
                  Log.v("Downsampler", var25.toString());
               }

            } else {
               throw new IllegalArgumentException("Cannot round with null rounding");
            }
         }
      } else {
         if (Log.isLoggable("Downsampler", 3)) {
            StringBuilder var26 = new StringBuilder();
            var26.append("Unable to determine dimensions for: ");
            var26.append(var0);
            var26.append(" with target [");
            var26.append(var8);
            var26.append("x");
            var26.append(var9);
            var26.append("]");
            Log.d("Downsampler", var26.toString());
         }

      }
   }

   private Resource<Bitmap> decode(ImageReader var1, int var2, int var3, Options var4, DecodeCallbacks var5) throws IOException {
      byte[] var8 = (byte[])this.byteArrayPool.get(65536, byte[].class);
      BitmapFactory.Options var9 = getDefaultOptions();
      var9.inTempStorage = var8;
      DecodeFormat var10 = (DecodeFormat)var4.get(DECODE_FORMAT);
      PreferredColorSpace var12 = (PreferredColorSpace)var4.get(PREFERRED_COLOR_SPACE);
      DownsampleStrategy var13 = (DownsampleStrategy)var4.get(DownsampleStrategy.OPTION);
      boolean var7 = (Boolean)var4.get(FIX_BITMAP_SIZE_TO_REQUESTED_DIMENSIONS);
      Option var11 = ALLOW_HARDWARE_CONFIG;
      boolean var6;
      if (var4.get(var11) != null && (Boolean)var4.get(var11)) {
         var6 = true;
      } else {
         var6 = false;
      }

      BitmapResource var16;
      try {
         var16 = BitmapResource.obtain(this.decodeFromWrappedStreams(var1, var9, var13, var10, var12, var6, var2, var3, var7, var5), this.bitmapPool);
      } finally {
         releaseOptions(var9);
         this.byteArrayPool.put(var8);
      }

      return var16;
   }

   private Bitmap decodeFromWrappedStreams(ImageReader var1, BitmapFactory.Options var2, DownsampleStrategy var3, DecodeFormat var4, PreferredColorSpace var5, boolean var6, int var7, int var8, boolean var9, DecodeCallbacks var10) throws IOException {
      long var24 = LogTime.getLogTime();
      int[] var26 = getDimensions(var1, var2, var10, this.bitmapPool);
      boolean var19 = false;
      int var16 = var26[0];
      int var17 = var26[1];
      String var35 = var2.outMimeType;
      if (var16 == -1 || var17 == -1) {
         var6 = false;
      }

      int var21 = var1.getImageOrientation();
      int var18 = TransformationUtils.getExifOrientationDegrees(var21);
      boolean var23 = TransformationUtils.isExifOrientationRequired(var21);
      int var14;
      if (var7 == Integer.MIN_VALUE) {
         if (isRotationRequired(var18)) {
            var14 = var17;
         } else {
            var14 = var16;
         }
      } else {
         var14 = var7;
      }

      int var15;
      if (var8 == Integer.MIN_VALUE) {
         if (isRotationRequired(var18)) {
            var15 = var16;
         } else {
            var15 = var17;
         }
      } else {
         var15 = var8;
      }

      ImageHeaderParser.ImageType var27 = var1.getImageType();
      calculateScaling(var27, var1, var10, this.bitmapPool, var3, var18, var16, var17, var14, var15, var2);
      this.calculateConfig(var1, var4, var6, var23, var2, var14, var15);
      boolean var34;
      if (VERSION.SDK_INT >= 19) {
         var34 = true;
      } else {
         var34 = false;
      }

      if ((var2.inSampleSize == 1 || var34) && this.shouldUsePool(var27)) {
         if (var16 < 0 || var17 < 0 || !var9 || !var34) {
            float var11;
            if (isScaling(var2)) {
               var11 = (float)var2.inTargetDensity / (float)var2.inDensity;
            } else {
               var11 = 1.0F;
            }

            int var22 = var2.inSampleSize;
            float var12 = (float)var16;
            float var13 = (float)var22;
            var15 = (int)Math.ceil((double)(var12 / var13));
            var14 = (int)Math.ceil((double)((float)var17 / var13));
            var18 = Math.round((float)var15 * var11);
            int var20 = Math.round((float)var14 * var11);
            var14 = var18;
            var15 = var20;
            if (Log.isLoggable("Downsampler", 2)) {
               StringBuilder var30 = new StringBuilder();
               var30.append("Calculated target [");
               var30.append(var18);
               var30.append("x");
               var30.append(var20);
               var30.append("] for source [");
               var30.append(var16);
               var30.append("x");
               var30.append(var17);
               var30.append("], sampleSize: ");
               var30.append(var22);
               var30.append(", targetDensity: ");
               var30.append(var2.inTargetDensity);
               var30.append(", density: ");
               var30.append(var2.inDensity);
               var30.append(", density multiplier: ");
               var30.append(var11);
               Log.v("Downsampler", var30.toString());
               var15 = var20;
               var14 = var18;
            }
         }

         if (var14 > 0 && var15 > 0) {
            setInBitmap(var2, this.bitmapPool, var14, var15);
         }
      }

      if (var5 != null) {
         if (VERSION.SDK_INT >= 28) {
            boolean var33 = var19;
            if (var5 == PreferredColorSpace.DISPLAY_P3) {
               var33 = var19;
               if (var2.outColorSpace != null) {
                  var33 = var19;
                  if (var2.outColorSpace.isWideGamut()) {
                     var33 = true;
                  }
               }
            }

            ColorSpace.Named var31;
            if (var33) {
               var31 = Named.DISPLAY_P3;
            } else {
               var31 = Named.SRGB;
            }

            var2.inPreferredColorSpace = ColorSpace.get(var31);
         } else if (VERSION.SDK_INT >= 26) {
            var2.inPreferredColorSpace = ColorSpace.get(Named.SRGB);
         }
      }

      Bitmap var32 = decodeStream(var1, var2, var10, this.bitmapPool);
      var10.onDecodeComplete(this.bitmapPool, var32);
      if (Log.isLoggable("Downsampler", 2)) {
         logDecode(var16, var17, var35, var2, var32, var7, var8, var24);
      }

      Bitmap var28 = null;
      if (var32 != null) {
         var32.setDensity(this.displayMetrics.densityDpi);
         Bitmap var29 = TransformationUtils.rotateImageExif(this.bitmapPool, var32, var21);
         var28 = var29;
         if (!var32.equals(var29)) {
            this.bitmapPool.put(var32);
            var28 = var29;
         }
      }

      return var28;
   }

   private static Bitmap decodeStream(ImageReader param0, BitmapFactory.Options param1, DecodeCallbacks param2, BitmapPool param3) throws IOException {
      // $FF: Couldn't be decompiled
   }

   private static String getBitmapString(Bitmap var0) {
      if (var0 == null) {
         return null;
      } else {
         String var3;
         if (VERSION.SDK_INT >= 19) {
            StringBuilder var1 = new StringBuilder();
            var1.append(" (");
            var1.append(var0.getAllocationByteCount());
            var1.append(")");
            var3 = var1.toString();
         } else {
            var3 = "";
         }

         StringBuilder var2 = new StringBuilder();
         var2.append("[");
         var2.append(var0.getWidth());
         var2.append("x");
         var2.append(var0.getHeight());
         var2.append("] ");
         var2.append(var0.getConfig());
         var2.append(var3);
         return var2.toString();
      }
   }

   private static BitmapFactory.Options getDefaultOptions() {
      // $FF: Couldn't be decompiled
   }

   private static int getDensityMultiplier(double var0) {
      if (!(var0 <= 1.0)) {
         var0 = 1.0 / var0;
      }

      return (int)Math.round(var0 * 2.147483647E9);
   }

   private static int[] getDimensions(ImageReader var0, BitmapFactory.Options var1, DecodeCallbacks var2, BitmapPool var3) throws IOException {
      var1.inJustDecodeBounds = true;
      decodeStream(var0, var1, var2, var3);
      var1.inJustDecodeBounds = false;
      return new int[]{var1.outWidth, var1.outHeight};
   }

   private static String getInBitmapString(BitmapFactory.Options var0) {
      return getBitmapString(var0.inBitmap);
   }

   private static boolean isRotationRequired(int var0) {
      boolean var1;
      if (var0 != 90 && var0 != 270) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean isScaling(BitmapFactory.Options var0) {
      boolean var1;
      if (var0.inTargetDensity > 0 && var0.inDensity > 0 && var0.inTargetDensity != var0.inDensity) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static void logDecode(int var0, int var1, String var2, BitmapFactory.Options var3, Bitmap var4, int var5, int var6, long var7) {
      StringBuilder var9 = new StringBuilder();
      var9.append("Decoded ");
      var9.append(getBitmapString(var4));
      var9.append(" from [");
      var9.append(var0);
      var9.append("x");
      var9.append(var1);
      var9.append("] ");
      var9.append(var2);
      var9.append(" with inBitmap ");
      var9.append(getInBitmapString(var3));
      var9.append(" for [");
      var9.append(var5);
      var9.append("x");
      var9.append(var6);
      var9.append("], sample size: ");
      var9.append(var3.inSampleSize);
      var9.append(", density: ");
      var9.append(var3.inDensity);
      var9.append(", target density: ");
      var9.append(var3.inTargetDensity);
      var9.append(", thread: ");
      var9.append(Thread.currentThread().getName());
      var9.append(", duration: ");
      var9.append(LogTime.getElapsedMillis(var7));
      Log.v("Downsampler", var9.toString());
   }

   private static IOException newIoExceptionForInBitmapAssertion(IllegalArgumentException var0, int var1, int var2, String var3, BitmapFactory.Options var4) {
      StringBuilder var5 = new StringBuilder();
      var5.append("Exception decoding bitmap, outWidth: ");
      var5.append(var1);
      var5.append(", outHeight: ");
      var5.append(var2);
      var5.append(", outMimeType: ");
      var5.append(var3);
      var5.append(", inBitmap: ");
      var5.append(getInBitmapString(var4));
      return new IOException(var5.toString(), var0);
   }

   private static void releaseOptions(BitmapFactory.Options param0) {
      // $FF: Couldn't be decompiled
   }

   private static void resetOptions(BitmapFactory.Options var0) {
      var0.inTempStorage = null;
      var0.inDither = false;
      var0.inScaled = false;
      var0.inSampleSize = 1;
      var0.inPreferredConfig = null;
      var0.inJustDecodeBounds = false;
      var0.inDensity = 0;
      var0.inTargetDensity = 0;
      if (VERSION.SDK_INT >= 26) {
         var0.inPreferredColorSpace = null;
         var0.outColorSpace = null;
         var0.outConfig = null;
      }

      var0.outWidth = 0;
      var0.outHeight = 0;
      var0.outMimeType = null;
      var0.inBitmap = null;
      var0.inMutable = true;
   }

   private static int round(double var0) {
      return (int)(var0 + 0.5);
   }

   private static void setInBitmap(BitmapFactory.Options var0, BitmapPool var1, int var2, int var3) {
      Bitmap.Config var4;
      if (VERSION.SDK_INT >= 26) {
         if (var0.inPreferredConfig == Config.HARDWARE) {
            return;
         }

         var4 = var0.outConfig;
      } else {
         var4 = null;
      }

      Bitmap.Config var5 = var4;
      if (var4 == null) {
         var5 = var0.inPreferredConfig;
      }

      var0.inBitmap = var1.getDirty(var2, var3, var5);
   }

   private boolean shouldUsePool(ImageHeaderParser.ImageType var1) {
      return VERSION.SDK_INT >= 19 ? true : TYPES_THAT_USE_POOL_PRE_KITKAT.contains(var1);
   }

   public Resource<Bitmap> decode(ParcelFileDescriptor var1, int var2, int var3, Options var4) throws IOException {
      return this.decode((ImageReader)(new ImageReader.ParcelFileDescriptorImageReader(var1, this.parsers, this.byteArrayPool)), var2, var3, var4, EMPTY_CALLBACKS);
   }

   public Resource<Bitmap> decode(InputStream var1, int var2, int var3, Options var4) throws IOException {
      return this.decode(var1, var2, var3, var4, EMPTY_CALLBACKS);
   }

   public Resource<Bitmap> decode(InputStream var1, int var2, int var3, Options var4, DecodeCallbacks var5) throws IOException {
      return this.decode((ImageReader)(new ImageReader.InputStreamImageReader(var1, this.parsers, this.byteArrayPool)), var2, var3, var4, var5);
   }

   public Resource<Bitmap> decode(ByteBuffer var1, int var2, int var3, Options var4) throws IOException {
      return this.decode((ImageReader)(new ImageReader.ByteBufferReader(var1, this.parsers, this.byteArrayPool)), var2, var3, var4, EMPTY_CALLBACKS);
   }

   void decode(File var1, int var2, int var3, Options var4) throws IOException {
      this.decode((ImageReader)(new ImageReader.FileReader(var1, this.parsers, this.byteArrayPool)), var2, var3, var4, EMPTY_CALLBACKS);
   }

   void decode(byte[] var1, int var2, int var3, Options var4) throws IOException {
      this.decode((ImageReader)(new ImageReader.ByteArrayReader(var1, this.parsers, this.byteArrayPool)), var2, var3, var4, EMPTY_CALLBACKS);
   }

   public boolean handles(ParcelFileDescriptor var1) {
      return ParcelFileDescriptorRewinder.isSupported();
   }

   public boolean handles(InputStream var1) {
      return true;
   }

   public boolean handles(ByteBuffer var1) {
      return true;
   }

   public interface DecodeCallbacks {
      void onDecodeComplete(BitmapPool var1, Bitmap var2) throws IOException;

      void onObtainBounds();
   }
}
