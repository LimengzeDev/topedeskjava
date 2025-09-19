package com.bumptech.glide.load;

import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public interface ImageHeaderParser {
   int UNKNOWN_ORIENTATION = -1;

   int getOrientation(InputStream var1, ArrayPool var2) throws IOException;

   int getOrientation(ByteBuffer var1, ArrayPool var2) throws IOException;

   ImageType getType(InputStream var1) throws IOException;

   ImageType getType(ByteBuffer var1) throws IOException;

   public static enum ImageType {
      private static final ImageType[] $VALUES;
      ANIMATED_AVIF,
      ANIMATED_WEBP,
      AVIF,
      GIF,
      JPEG,
      PNG,
      PNG_A,
      RAW,
      UNKNOWN,
      WEBP,
      WEBP_A;

      private final boolean hasAlpha;

      static {
         ImageType var4 = new ImageType("GIF", 0, true);
         GIF = var4;
         ImageType var2 = new ImageType("JPEG", 1, false);
         JPEG = var2;
         ImageType var9 = new ImageType("RAW", 2, false);
         RAW = var9;
         ImageType var7 = new ImageType("PNG_A", 3, true);
         PNG_A = var7;
         ImageType var0 = new ImageType("PNG", 4, false);
         PNG = var0;
         ImageType var3 = new ImageType("WEBP_A", 5, true);
         WEBP_A = var3;
         ImageType var8 = new ImageType("WEBP", 6, false);
         WEBP = var8;
         ImageType var1 = new ImageType("ANIMATED_WEBP", 7, true);
         ANIMATED_WEBP = var1;
         ImageType var10 = new ImageType("AVIF", 8, true);
         AVIF = var10;
         ImageType var5 = new ImageType("ANIMATED_AVIF", 9, true);
         ANIMATED_AVIF = var5;
         ImageType var6 = new ImageType("UNKNOWN", 10, false);
         UNKNOWN = var6;
         $VALUES = new ImageType[]{var4, var2, var9, var7, var0, var3, var8, var1, var10, var5, var6};
      }

      private ImageType(boolean var3) {
         this.hasAlpha = var3;
      }

      public boolean hasAlpha() {
         return this.hasAlpha;
      }

      public boolean isWebp() {
         int var1 = null.$SwitchMap$com$bumptech$glide$load$ImageHeaderParser$ImageType[this.ordinal()];
         return var1 == 1 || var1 == 2 || var1 == 3;
      }
   }
}
