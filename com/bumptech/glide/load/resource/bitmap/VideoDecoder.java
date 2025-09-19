package com.bumptech.glide.load.resource.bitmap;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaDataSource;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.Build.VERSION;
import android.util.Log;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class VideoDecoder<T> implements ResourceDecoder<T, Bitmap> {
   private static final MediaMetadataRetrieverFactory DEFAULT_FACTORY = new MediaMetadataRetrieverFactory();
   public static final long DEFAULT_FRAME = -1L;
   static final int DEFAULT_FRAME_OPTION = 2;
   public static final Option<Integer> FRAME_OPTION = Option.disk("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new Option.CacheKeyUpdater<Integer>() {
      private final ByteBuffer buffer = ByteBuffer.allocate(4);

      public void update(byte[] param1, Integer param2, MessageDigest param3) {
         // $FF: Couldn't be decompiled
      }
   });
   private static final List<String> PIXEL_T_BUILD_ID_PREFIXES_REQUIRING_HDR_180_ROTATION_FIX = Collections.unmodifiableList(Arrays.asList("TP1A", "TD1A.220804.031"));
   private static final String TAG = "VideoDecoder";
   public static final Option<Long> TARGET_FRAME = Option.disk("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new Option.CacheKeyUpdater<Long>() {
      private final ByteBuffer buffer = ByteBuffer.allocate(8);

      public void update(byte[] param1, Long param2, MessageDigest param3) {
         // $FF: Couldn't be decompiled
      }
   });
   private static final String WEBM_MIME_TYPE = "video/webm";
   private final BitmapPool bitmapPool;
   private final MediaMetadataRetrieverFactory factory;
   private final MediaInitializer<T> initializer;

   VideoDecoder(BitmapPool var1, MediaInitializer<T> var2) {
      this(var1, var2, DEFAULT_FACTORY);
   }

   VideoDecoder(BitmapPool var1, MediaInitializer<T> var2, MediaMetadataRetrieverFactory var3) {
      this.bitmapPool = var1;
      this.initializer = var2;
      this.factory = var3;
   }

   public static ResourceDecoder<AssetFileDescriptor, Bitmap> asset(BitmapPool var0) {
      return new VideoDecoder(var0, new AssetFileDescriptorInitializer());
   }

   public static ResourceDecoder<ByteBuffer, Bitmap> byteBuffer(BitmapPool var0) {
      return new VideoDecoder(var0, new ByteBufferInitializer());
   }

   private static Bitmap correctHdr180DegVideoFrameOrientation(MediaMetadataRetriever var0, Bitmap var1) {
      if (!isHdr180RotationFixRequired()) {
         return var1;
      } else {
         boolean var3 = false;
         boolean var2 = var3;

         label32: {
            int var4;
            try {
               if (!isHDR(var0)) {
                  break label32;
               }

               var4 = Math.abs(Integer.parseInt(var0.extractMetadata(24)));
            } catch (NumberFormatException var5) {
               var2 = var3;
               if (Log.isLoggable("VideoDecoder", 3)) {
                  Log.d("VideoDecoder", "Exception trying to extract HDR transfer function or rotation");
                  var2 = var3;
               }
               break label32;
            }

            var2 = var3;
            if (var4 == 180) {
               var2 = true;
            }
         }

         if (!var2) {
            return var1;
         } else {
            if (Log.isLoggable("VideoDecoder", 3)) {
               Log.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
            }

            Matrix var6 = new Matrix();
            var6.postRotate(180.0F, (float)var1.getWidth() / 2.0F, (float)var1.getHeight() / 2.0F);
            return Bitmap.createBitmap(var1, 0, 0, var1.getWidth(), var1.getHeight(), var6, true);
         }
      }
   }

   private Bitmap decodeFrame(T var1, MediaMetadataRetriever var2, long var3, int var5, int var6, int var7, DownsampleStrategy var8) {
      if (!this.isUnsupportedFormat(var1, var2)) {
         Object var9 = null;
         Bitmap var10 = (Bitmap)var9;
         if (VERSION.SDK_INT >= 27) {
            var10 = (Bitmap)var9;
            if (var6 != Integer.MIN_VALUE) {
               var10 = (Bitmap)var9;
               if (var7 != Integer.MIN_VALUE) {
                  var10 = (Bitmap)var9;
                  if (var8 != DownsampleStrategy.NONE) {
                     var10 = decodeScaledFrame(var2, var3, var5, var6, var7, var8);
                  }
               }
            }
         }

         Bitmap var11 = var10;
         if (var10 == null) {
            var11 = decodeOriginalFrame(var2, var3, var5);
         }

         var10 = correctHdr180DegVideoFrameOrientation(var2, var11);
         if (var10 != null) {
            return var10;
         } else {
            throw new VideoDecoderException();
         }
      } else {
         throw new IllegalStateException("Cannot decode VP8 video on CrOS.");
      }
   }

   private static Bitmap decodeOriginalFrame(MediaMetadataRetriever var0, long var1, int var3) {
      return var0.getFrameAtTime(var1, var3);
   }

   private static Bitmap decodeScaledFrame(MediaMetadataRetriever param0, long param1, int param3, int param4, int param5, DownsampleStrategy param6) {
      // $FF: Couldn't be decompiled
   }

   private static boolean isHDR(MediaMetadataRetriever var0) throws NumberFormatException {
      String var4 = var0.extractMetadata(36);
      String var5 = var0.extractMetadata(35);
      int var1 = Integer.parseInt(var4);
      int var2 = Integer.parseInt(var5);
      boolean var3;
      if ((var1 == 7 || var1 == 6) && var2 == 6) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   static boolean isHdr180RotationFixRequired() {
      if (Build.MODEL.startsWith("Pixel") && VERSION.SDK_INT == 33) {
         return isTBuildRequiringRotationFix();
      } else {
         boolean var0;
         if (VERSION.SDK_INT >= 30 && VERSION.SDK_INT < 33) {
            var0 = true;
         } else {
            var0 = false;
         }

         return var0;
      }
   }

   private static boolean isTBuildRequiringRotationFix() {
      Iterator var0 = PIXEL_T_BUILD_ID_PREFIXES_REQUIRING_HDR_180_ROTATION_FIX.iterator();

      String var1;
      do {
         if (!var0.hasNext()) {
            return false;
         }

         var1 = (String)var0.next();
      } while(!Build.ID.startsWith(var1));

      return true;
   }

   private boolean isUnsupportedFormat(T var1, MediaMetadataRetriever var2) {
      if (VERSION.SDK_INT < 16) {
         return false;
      } else {
         boolean var3;
         if (Build.DEVICE != null && Build.DEVICE.matches(".+_cheets|cheets_.+")) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (!var3) {
            return false;
         } else {
            Object var6 = null;

            MediaExtractor var38;
            Throwable var39;
            label528: {
               MediaExtractor var7;
               Throwable var10000;
               boolean var10001;
               label514: {
                  label513: {
                     try {
                        if (!"video/webm".equals(var2.extractMetadata(12))) {
                           return false;
                        }
                     } catch (Throwable var37) {
                        var10000 = var37;
                        var10001 = false;
                        break label513;
                     }

                     label510:
                     try {
                        var7 = new MediaExtractor();
                        break label514;
                     } catch (Throwable var36) {
                        var10000 = var36;
                        var10001 = false;
                        break label510;
                     }
                  }

                  var39 = var10000;
                  var38 = (MediaExtractor)var6;
                  break label528;
               }

               label529: {
                  int var4;
                  try {
                     this.initializer.initializeExtractor(var7, var1);
                     var4 = var7.getTrackCount();
                  } catch (Throwable var35) {
                     var10000 = var35;
                     var10001 = false;
                     break label529;
                  }

                  int var40 = 0;

                  while(true) {
                     if (var40 >= var4) {
                        var7.release();
                        return false;
                     }

                     boolean var5;
                     try {
                        var5 = "video/x-vnd.on2.vp8".equals(var7.getTrackFormat(var40).getString("mime"));
                     } catch (Throwable var34) {
                        var10000 = var34;
                        var10001 = false;
                        break;
                     }

                     if (var5) {
                        var7.release();
                        return true;
                     }

                     ++var40;
                  }
               }

               var39 = var10000;
               var38 = var7;
            }

            try {
               if (Log.isLoggable("VideoDecoder", 3)) {
                  Log.d("VideoDecoder", "Exception trying to extract track info for a webm video on CrOS.", var39);
               }
            } finally {
               if (var38 != null) {
                  var38.release();
               }

            }

            return false;
         }
      }
   }

   public static ResourceDecoder<ParcelFileDescriptor, Bitmap> parcel(BitmapPool var0) {
      return new VideoDecoder(var0, new ParcelFileDescriptorInitializer());
   }

   public Resource<Bitmap> decode(T var1, int var2, int var3, Options var4) throws IOException {
      long var5 = (Long)var4.get(TARGET_FRAME);
      if (var5 < 0L && var5 != -1L) {
         StringBuilder var12 = new StringBuilder();
         var12.append("Requested frame must be non-negative, or DEFAULT_FRAME, given: ");
         var12.append(var5);
         throw new IllegalArgumentException(var12.toString());
      } else {
         Integer var8 = (Integer)var4.get(FRAME_OPTION);
         Integer var7 = var8;
         if (var8 == null) {
            var7 = 2;
         }

         DownsampleStrategy var14 = (DownsampleStrategy)var4.get(DownsampleStrategy.OPTION);
         DownsampleStrategy var13 = var14;
         if (var14 == null) {
            var13 = DownsampleStrategy.DEFAULT;
         }

         MediaMetadataRetriever var15 = this.factory.build();

         Bitmap var11;
         try {
            this.initializer.initializeRetriever(var15, var1);
            var11 = this.decodeFrame(var1, var15, var5, var7, var2, var3, var13);
         } finally {
            if (VERSION.SDK_INT >= 29) {
               var15.close();
            } else {
               var15.release();
            }

         }

         return BitmapResource.obtain(var11, this.bitmapPool);
      }
   }

   public boolean handles(T var1, Options var2) {
      return true;
   }

   private static final class AssetFileDescriptorInitializer implements MediaInitializer<AssetFileDescriptor> {
      private AssetFileDescriptorInitializer() {
      }

      // $FF: synthetic method
      AssetFileDescriptorInitializer(Object var1) {
         this();
      }

      public void initializeExtractor(MediaExtractor var1, AssetFileDescriptor var2) throws IOException {
         var1.setDataSource(var2.getFileDescriptor(), var2.getStartOffset(), var2.getLength());
      }

      public void initializeRetriever(MediaMetadataRetriever var1, AssetFileDescriptor var2) {
         var1.setDataSource(var2.getFileDescriptor(), var2.getStartOffset(), var2.getLength());
      }
   }

   static final class ByteBufferInitializer implements MediaInitializer<ByteBuffer> {
      private MediaDataSource getMediaDataSource(ByteBuffer var1) {
         return new MediaDataSource(this, var1) {
            final ByteBufferInitializer this$0;
            final ByteBuffer val$data;

            {
               this.this$0 = var1;
               this.val$data = var2;
            }

            public void close() {
            }

            public long getSize() {
               return (long)this.val$data.limit();
            }

            public int readAt(long var1, byte[] var3, int var4, int var5) {
               if (var1 >= (long)this.val$data.limit()) {
                  return -1;
               } else {
                  this.val$data.position((int)var1);
                  var5 = Math.min(var5, this.val$data.remaining());
                  this.val$data.get(var3, var4, var5);
                  return var5;
               }
            }
         };
      }

      public void initializeExtractor(MediaExtractor var1, ByteBuffer var2) throws IOException {
         var1.setDataSource(this.getMediaDataSource(var2));
      }

      public void initializeRetriever(MediaMetadataRetriever var1, ByteBuffer var2) {
         var1.setDataSource(this.getMediaDataSource(var2));
      }
   }

   interface MediaInitializer<T> {
      void initializeExtractor(MediaExtractor var1, T var2) throws IOException;

      void initializeRetriever(MediaMetadataRetriever var1, T var2);
   }

   static class MediaMetadataRetrieverFactory {
      public MediaMetadataRetriever build() {
         return new MediaMetadataRetriever();
      }
   }

   static final class ParcelFileDescriptorInitializer implements MediaInitializer<ParcelFileDescriptor> {
      public void initializeExtractor(MediaExtractor var1, ParcelFileDescriptor var2) throws IOException {
         var1.setDataSource(var2.getFileDescriptor());
      }

      public void initializeRetriever(MediaMetadataRetriever var1, ParcelFileDescriptor var2) {
         var1.setDataSource(var2.getFileDescriptor());
      }
   }

   private static final class VideoDecoderException extends RuntimeException {
      private static final long serialVersionUID = -2556382523004027815L;

      VideoDecoderException() {
         super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
      }
   }
}
