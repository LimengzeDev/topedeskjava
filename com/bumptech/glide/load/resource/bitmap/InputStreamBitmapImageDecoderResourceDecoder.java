package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.IOException;
import java.io.InputStream;

public final class InputStreamBitmapImageDecoderResourceDecoder implements ResourceDecoder<InputStream, Bitmap> {
   private final BitmapImageDecoderResourceDecoder wrapped = new BitmapImageDecoderResourceDecoder();

   public Resource<Bitmap> decode(InputStream var1, int var2, int var3, Options var4) throws IOException {
      ImageDecoder.Source var5 = ImageDecoder.createSource(ByteBufferUtil.fromStream(var1));
      return this.wrapped.decode(var5, var2, var3, var4);
   }

   public boolean handles(InputStream var1, Options var2) throws IOException {
      return true;
   }
}
