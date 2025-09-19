package com.bumptech.glide.load.resource.gif;

import android.util.Log;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.File;
import java.io.IOException;

public class GifDrawableEncoder implements ResourceEncoder<GifDrawable> {
   private static final String TAG = "GifEncoder";

   public boolean encode(Resource<GifDrawable> var1, File var2, Options var3) {
      GifDrawable var6 = (GifDrawable)var1.get();

      boolean var4;
      try {
         ByteBufferUtil.toFile(var6.getBuffer(), var2);
      } catch (IOException var5) {
         if (Log.isLoggable("GifEncoder", 5)) {
            Log.w("GifEncoder", "Failed to encode GIF drawable data", var5);
         }

         var4 = false;
         return var4;
      }

      var4 = true;
      return var4;
   }

   public EncodeStrategy getEncodeStrategy(Options var1) {
      return EncodeStrategy.SOURCE;
   }
}
