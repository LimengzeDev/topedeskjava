package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import java.io.IOException;

public final class ParcelFileDescriptorBitmapDecoder implements ResourceDecoder<ParcelFileDescriptor, Bitmap> {
   private static final int MAXIMUM_FILE_BYTE_SIZE_FOR_FILE_DESCRIPTOR_DECODER = 536870912;
   private final Downsampler downsampler;

   public ParcelFileDescriptorBitmapDecoder(Downsampler var1) {
      this.downsampler = var1;
   }

   private boolean isSafeToTryDecoding(ParcelFileDescriptor var1) {
      boolean var3 = "HUAWEI".equalsIgnoreCase(Build.MANUFACTURER);
      boolean var2 = true;
      if (!var3 && !"HONOR".equalsIgnoreCase(Build.MANUFACTURER)) {
         return true;
      } else {
         if (var1.getStatSize() > 536870912L) {
            var2 = false;
         }

         return var2;
      }
   }

   public Resource<Bitmap> decode(ParcelFileDescriptor var1, int var2, int var3, Options var4) throws IOException {
      return this.downsampler.decode(var1, var2, var3, var4);
   }

   public boolean handles(ParcelFileDescriptor var1, Options var2) {
      boolean var3;
      if (this.isSafeToTryDecoding(var1) && this.downsampler.handles(var1)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }
}
