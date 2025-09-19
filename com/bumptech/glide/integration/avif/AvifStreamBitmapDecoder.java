package com.bumptech.glide.integration.avif;

import android.graphics.Bitmap;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.util.ByteBufferUtil;
import com.bumptech.glide.util.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import javax.annotation.Nullable;

public final class AvifStreamBitmapDecoder implements ResourceDecoder<InputStream, Bitmap> {
   private static final String TAG = "AvifStreamBitmapDecoder";
   private final ArrayPool arrayPool;
   private final AvifByteBufferBitmapDecoder avifByteBufferDecoder;
   private final List<ImageHeaderParser> parsers;

   public AvifStreamBitmapDecoder(List<ImageHeaderParser> var1, AvifByteBufferBitmapDecoder var2, ArrayPool var3) {
      this.parsers = var1;
      this.avifByteBufferDecoder = (AvifByteBufferBitmapDecoder)Preconditions.checkNotNull(var2);
      this.arrayPool = (ArrayPool)Preconditions.checkNotNull(var3);
   }

   @Nullable
   public Resource<Bitmap> decode(InputStream var1, int var2, int var3, Options var4) throws IOException {
      return this.avifByteBufferDecoder.decode(ByteBufferUtil.fromStream(var1), var2, var3, var4);
   }

   public boolean handles(InputStream var1, Options var2) throws IOException {
      ImageHeaderParser.ImageType var4 = ImageHeaderParserUtils.getType(this.parsers, var1, this.arrayPool);
      boolean var3;
      if (!var4.equals(ImageHeaderParser.ImageType.AVIF) && !var4.equals(ImageHeaderParser.ImageType.ANIMATED_AVIF)) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }
}
