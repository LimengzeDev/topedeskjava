package com.bumptech.glide.load.resource.drawable;

import android.graphics.ImageDecoder;
import android.graphics.Bitmap.Config;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.resource.DefaultOnHeaderDecodedListener;
import com.bumptech.glide.util.ByteBufferUtil;
import com.bumptech.glide.util.Util;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

@Deprecated
public final class AnimatedWebpDecoder {
   private final ArrayPool arrayPool;
   private final List<ImageHeaderParser> imageHeaderParsers;

   private AnimatedWebpDecoder(List<ImageHeaderParser> var1, ArrayPool var2) {
      this.imageHeaderParsers = var1;
      this.arrayPool = var2;
   }

   public static ResourceDecoder<ByteBuffer, Drawable> byteBufferDecoder(List<ImageHeaderParser> var0, ArrayPool var1) {
      return new ByteBufferAnimatedWebpDecoder(new AnimatedWebpDecoder(var0, var1));
   }

   private boolean isHandled(ImageHeaderParser.ImageType var1) {
      boolean var2;
      if (var1 == ImageHeaderParser.ImageType.ANIMATED_WEBP) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static ResourceDecoder<InputStream, Drawable> streamDecoder(List<ImageHeaderParser> var0, ArrayPool var1) {
      return new StreamAnimatedWebpDecoder(new AnimatedWebpDecoder(var0, var1));
   }

   Resource<Drawable> decode(ImageDecoder.Source var1, int var2, int var3, Options var4) throws IOException {
      Drawable var6 = ImageDecoder.decodeDrawable(var1, new DefaultOnHeaderDecodedListener(var2, var3, var4));
      if (var6 instanceof AnimatedImageDrawable) {
         return new AnimatedImageDrawableResource((AnimatedImageDrawable)var6);
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("Received unexpected drawable type for animated webp, failing: ");
         var5.append(var6);
         throw new IOException(var5.toString());
      }
   }

   boolean handles(InputStream var1) throws IOException {
      return this.isHandled(ImageHeaderParserUtils.getType(this.imageHeaderParsers, var1, this.arrayPool));
   }

   boolean handles(ByteBuffer var1) throws IOException {
      return this.isHandled(ImageHeaderParserUtils.getType(this.imageHeaderParsers, var1));
   }

   private static final class AnimatedImageDrawableResource implements Resource<Drawable> {
      private static final int ESTIMATED_NUMBER_OF_FRAMES = 2;
      private final AnimatedImageDrawable imageDrawable;

      AnimatedImageDrawableResource(AnimatedImageDrawable var1) {
         this.imageDrawable = var1;
      }

      public AnimatedImageDrawable get() {
         return this.imageDrawable;
      }

      public Class<Drawable> getResourceClass() {
         return Drawable.class;
      }

      public int getSize() {
         return this.imageDrawable.getIntrinsicWidth() * this.imageDrawable.getIntrinsicHeight() * Util.getBytesPerPixel(Config.ARGB_8888) * 2;
      }

      public void recycle() {
         this.imageDrawable.stop();
         this.imageDrawable.clearAnimationCallbacks();
      }
   }

   private static final class ByteBufferAnimatedWebpDecoder implements ResourceDecoder<ByteBuffer, Drawable> {
      private final AnimatedWebpDecoder delegate;

      ByteBufferAnimatedWebpDecoder(AnimatedWebpDecoder var1) {
         this.delegate = var1;
      }

      public Resource<Drawable> decode(ByteBuffer var1, int var2, int var3, Options var4) throws IOException {
         ImageDecoder.Source var5 = ImageDecoder.createSource(var1);
         return this.delegate.decode(var5, var2, var3, var4);
      }

      public boolean handles(ByteBuffer var1, Options var2) throws IOException {
         return this.delegate.handles(var1);
      }
   }

   private static final class StreamAnimatedWebpDecoder implements ResourceDecoder<InputStream, Drawable> {
      private final AnimatedWebpDecoder delegate;

      StreamAnimatedWebpDecoder(AnimatedWebpDecoder var1) {
         this.delegate = var1;
      }

      public Resource<Drawable> decode(InputStream var1, int var2, int var3, Options var4) throws IOException {
         ImageDecoder.Source var5 = ImageDecoder.createSource(ByteBufferUtil.fromStream(var1));
         return this.delegate.decode(var5, var2, var3, var4);
      }

      public boolean handles(InputStream var1, Options var2) throws IOException {
         return this.delegate.handles(var1);
      }
   }
}
