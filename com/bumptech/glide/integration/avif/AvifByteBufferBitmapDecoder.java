package com.bumptech.glide.integration.avif;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.util.Preconditions;
import java.nio.ByteBuffer;
import javax.annotation.Nullable;
import org.aomedia.avif.android.AvifDecoder;

public final class AvifByteBufferBitmapDecoder implements ResourceDecoder<ByteBuffer, Bitmap> {
   private static final String TAG = "AvifBitmapDecoder";
   private final BitmapPool bitmapPool;

   public AvifByteBufferBitmapDecoder(BitmapPool var1) {
      this.bitmapPool = (BitmapPool)Preconditions.checkNotNull(var1);
   }

   private ByteBuffer maybeCopyBuffer(ByteBuffer var1) {
      if (var1.isDirect()) {
         return var1;
      } else {
         ByteBuffer var2 = ByteBuffer.allocateDirect(var1.remaining());
         var2.put(var1);
         var2.flip();
         return var2;
      }
   }

   @Nullable
   public Resource<Bitmap> decode(ByteBuffer var1, int var2, int var3, Options var4) {
      ByteBuffer var5 = this.maybeCopyBuffer(var1);
      AvifDecoder.Info var6 = new AvifDecoder.Info();
      if (!AvifDecoder.getInfo(var5, var5.remaining(), var6)) {
         if (Log.isLoggable("AvifBitmapDecoder", 6)) {
            Log.e("AvifBitmapDecoder", "Requested to decode byte buffer which cannot be handled by AvifDecoder");
         }

         return null;
      } else {
         Bitmap.Config var7;
         if (var4.get(Downsampler.DECODE_FORMAT) == DecodeFormat.PREFER_RGB_565) {
            var7 = Config.RGB_565;
         } else if (var6.depth == 8) {
            var7 = Config.ARGB_8888;
         } else {
            var7 = Config.RGBA_F16;
         }

         Bitmap var8 = this.bitmapPool.get(var6.width, var6.height, var7);
         if (!AvifDecoder.decode(var5, var5.remaining(), var8)) {
            if (Log.isLoggable("AvifBitmapDecoder", 6)) {
               Log.e("AvifBitmapDecoder", "Failed to decode ByteBuffer as Avif.");
            }

            this.bitmapPool.put(var8);
            return null;
         } else {
            return BitmapResource.obtain(var8, this.bitmapPool);
         }
      }
   }

   public boolean handles(ByteBuffer var1, Options var2) {
      return AvifDecoder.isAvifImage(this.maybeCopyBuffer(var1));
   }
}
