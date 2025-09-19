package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import java.io.IOException;
import java.nio.ByteBuffer;

public final class ByteBufferBitmapImageDecoderResourceDecoder implements ResourceDecoder<ByteBuffer, Bitmap> {
   private final BitmapImageDecoderResourceDecoder wrapped = new BitmapImageDecoderResourceDecoder();

   public Resource<Bitmap> decode(ByteBuffer var1, int var2, int var3, Options var4) throws IOException {
      ImageDecoder.Source var5 = ImageDecoder.createSource(var1);
      return this.wrapped.decode(var5, var2, var3, var4);
   }

   public boolean handles(ByteBuffer var1, Options var2) throws IOException {
      return true;
   }
}
