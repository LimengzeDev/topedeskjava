package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPoolAdapter;
import com.bumptech.glide.load.resource.DefaultOnHeaderDecodedListener;
import java.io.IOException;

public final class BitmapImageDecoderResourceDecoder implements ResourceDecoder<ImageDecoder.Source, Bitmap> {
   private static final String TAG = "BitmapImageDecoder";
   private final BitmapPool bitmapPool = new BitmapPoolAdapter();

   public Resource<Bitmap> decode(ImageDecoder.Source var1, int var2, int var3, Options var4) throws IOException {
      Bitmap var5 = ImageDecoder.decodeBitmap(var1, new DefaultOnHeaderDecodedListener(var2, var3, var4));
      if (Log.isLoggable("BitmapImageDecoder", 2)) {
         StringBuilder var6 = new StringBuilder();
         var6.append("Decoded [");
         var6.append(var5.getWidth());
         var6.append("x");
         var6.append(var5.getHeight());
         var6.append("] for [");
         var6.append(var2);
         var6.append("x");
         var6.append(var3);
         var6.append("]");
         Log.v("BitmapImageDecoder", var6.toString());
      }

      return new BitmapResource(var5, this.bitmapPool);
   }

   public boolean handles(ImageDecoder.Source var1, Options var2) throws IOException {
      return true;
   }
}
