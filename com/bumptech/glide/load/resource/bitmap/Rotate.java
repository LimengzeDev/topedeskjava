package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

public class Rotate extends BitmapTransformation {
   private static final String ID = "com.bumptech.glide.load.resource.bitmap.Rotate";
   private static final byte[] ID_BYTES;
   private final int degreesToRotate;

   static {
      ID_BYTES = "com.bumptech.glide.load.resource.bitmap.Rotate".getBytes(CHARSET);
   }

   public Rotate(int var1) {
      this.degreesToRotate = var1;
   }

   public boolean equals(Object var1) {
      boolean var4 = var1 instanceof Rotate;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         Rotate var5 = (Rotate)var1;
         var2 = var3;
         if (this.degreesToRotate == var5.degreesToRotate) {
            var2 = true;
         }
      }

      return var2;
   }

   public int hashCode() {
      return Util.hashCode(-950519196, Util.hashCode(this.degreesToRotate));
   }

   protected Bitmap transform(BitmapPool var1, Bitmap var2, int var3, int var4) {
      return TransformationUtils.rotateImage(var2, this.degreesToRotate);
   }

   public void updateDiskCacheKey(MessageDigest var1) {
      var1.update(ID_BYTES);
      var1.update(ByteBuffer.allocate(4).putInt(this.degreesToRotate).array());
   }
}
