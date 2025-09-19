package com.bumptech.glide.integration.avif;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.resource.bitmap.BitmapDrawableDecoder;
import com.bumptech.glide.module.LibraryGlideModule;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class AvifGlideModule extends LibraryGlideModule {
   public void registerComponents(Context var1, Glide var2, Registry var3) {
      AvifByteBufferBitmapDecoder var4 = new AvifByteBufferBitmapDecoder(var2.getBitmapPool());
      var3.prepend("Bitmap", ByteBuffer.class, Bitmap.class, var4);
      var3.prepend("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new BitmapDrawableDecoder(var1.getResources(), var4));
      AvifStreamBitmapDecoder var5 = new AvifStreamBitmapDecoder(var3.getImageHeaderParsers(), var4, var2.getArrayPool());
      var3.prepend("Bitmap", InputStream.class, Bitmap.class, var5);
      var3.prepend("BitmapDrawable", InputStream.class, BitmapDrawable.class, new BitmapDrawableDecoder(var1.getResources(), var5));
   }
}
