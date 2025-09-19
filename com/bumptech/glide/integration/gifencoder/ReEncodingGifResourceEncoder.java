package com.bumptech.glide.integration.gifencoder;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.gifdecoder.GifHeader;
import com.bumptech.glide.gifdecoder.GifHeaderParser;
import com.bumptech.glide.gifdecoder.StandardGifDecoder;
import com.bumptech.glide.gifencoder.AnimatedGifEncoder;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.UnitTransformation;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.load.resource.gif.GifBitmapProvider;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

public class ReEncodingGifResourceEncoder implements ResourceEncoder<GifDrawable> {
   public static final Option<Boolean> ENCODE_TRANSFORMATION = Option.disk("com.bumptech.glide.load.resource.gif.GifResourceEncoder.EncodeTransformation", false, new Option.CacheKeyUpdater<Boolean>() {
      public void update(byte[] var1, Boolean var2, MessageDigest var3) {
         if (var2) {
            var3.update(var1);
         }

      }
   });
   private static final Factory FACTORY = new Factory();
   private static final String KEY_ENCODE_TRANSFORMATION = "com.bumptech.glide.load.resource.gif.GifResourceEncoder.EncodeTransformation";
   private static final String TAG = "GifEncoder";
   private final BitmapPool bitmapPool;
   private final Context context;
   private final Factory factory;
   private final GifDecoder.BitmapProvider provider;

   public ReEncodingGifResourceEncoder(Context var1, BitmapPool var2) {
      this(var1, var2, FACTORY);
   }

   ReEncodingGifResourceEncoder(Context var1, BitmapPool var2, Factory var3) {
      this.context = var1;
      this.bitmapPool = var2;
      this.provider = new GifBitmapProvider(var2);
      this.factory = var3;
   }

   private GifDecoder decodeHeaders(ByteBuffer var1) {
      GifHeaderParser var2 = this.factory.buildParser();
      var2.setData(var1);
      GifHeader var4 = var2.parseHeader();
      GifDecoder var3 = this.factory.buildDecoder(this.provider);
      var3.setData(var4, var1);
      var3.advance();
      return var3;
   }

   private boolean encodeTransformedToFile(GifDrawable param1, File param2) {
      // $FF: Couldn't be decompiled
   }

   private boolean encodeTransformedToStream(GifDrawable var1, OutputStream var2) {
      Transformation var6 = var1.getFrameTransformation();
      GifDecoder var5 = this.decodeHeaders(var1.getBuffer());
      AnimatedGifEncoder var7 = this.factory.buildEncoder();
      if (!var7.start(var2)) {
         return false;
      } else {
         int var3 = 0;

         while(true) {
            if (var3 < var5.getFrameCount()) {
               Resource var15 = this.getTransformedFrame(var5.getNextFrame(), var6, var1);

               Throwable var10000;
               label117: {
                  boolean var4;
                  boolean var10001;
                  try {
                     var4 = var7.addFrame((Bitmap)var15.get());
                  } catch (Throwable var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label117;
                  }

                  if (!var4) {
                     var15.recycle();
                     return false;
                  }

                  try {
                     var7.setDelay(var5.getDelay(var5.getCurrentFrameIndex()));
                     var5.advance();
                  } catch (Throwable var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label117;
                  }

                  var15.recycle();
                  ++var3;
                  continue;
               }

               Throwable var14 = var10000;
               var15.recycle();
               throw var14;
            }

            return var7.finish();
         }
      }
   }

   private Resource<Bitmap> getTransformedFrame(Bitmap var1, Transformation<Bitmap> var2, GifDrawable var3) {
      Resource var4 = this.factory.buildFrameResource(var1, this.bitmapPool);
      Resource var5 = var2.transform(this.context, var4, var3.getIntrinsicWidth(), var3.getIntrinsicHeight());
      if (!var4.equals(var5)) {
         var4.recycle();
      }

      return var5;
   }

   private boolean writeDataDirect(ByteBuffer var1, File var2) {
      try {
         ByteBufferUtil.toFile(var1, var2);
         return true;
      } catch (IOException var3) {
         if (Log.isLoggable("GifEncoder", 5)) {
            Log.w("GifEncoder", "Failed to write GIF data", var3);
         }

         return false;
      }
   }

   public boolean encode(Resource<GifDrawable> var1, File var2, Options var3) {
      GifDrawable var4 = (GifDrawable)var1.get();
      return var4.getFrameTransformation() instanceof UnitTransformation ^ true && (Boolean)var3.get(ENCODE_TRANSFORMATION) ? this.encodeTransformedToFile(var4, var2) : this.writeDataDirect(var4.getBuffer(), var2);
   }

   public EncodeStrategy getEncodeStrategy(Options var1) {
      Boolean var2 = (Boolean)var1.get(ENCODE_TRANSFORMATION);
      EncodeStrategy var3;
      if (var2 != null && var2) {
         var3 = EncodeStrategy.TRANSFORMED;
      } else {
         var3 = EncodeStrategy.SOURCE;
      }

      return var3;
   }

   static class Factory {
      GifDecoder buildDecoder(GifDecoder.BitmapProvider var1) {
         return new StandardGifDecoder(var1);
      }

      AnimatedGifEncoder buildEncoder() {
         return new AnimatedGifEncoder();
      }

      Resource<Bitmap> buildFrameResource(Bitmap var1, BitmapPool var2) {
         return new BitmapResource(var1, var2);
      }

      GifHeaderParser buildParser() {
         return new GifHeaderParser();
      }
   }
}
