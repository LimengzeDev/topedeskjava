package com.google.zxing;

public abstract class LuminanceSource {
   private final int height;
   private final int width;

   protected LuminanceSource(int var1, int var2) {
      this.width = var1;
      this.height = var2;
   }

   public LuminanceSource crop(int var1, int var2, int var3, int var4) {
      throw new UnsupportedOperationException("This luminance source does not support cropping.");
   }

   public final int getHeight() {
      return this.height;
   }

   public abstract byte[] getMatrix();

   public abstract byte[] getRow(int var1, byte[] var2);

   public final int getWidth() {
      return this.width;
   }

   public LuminanceSource invert() {
      return new InvertedLuminanceSource(this);
   }

   public boolean isCropSupported() {
      return false;
   }

   public boolean isRotateSupported() {
      return false;
   }

   public LuminanceSource rotateCounterClockwise() {
      throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
   }

   public LuminanceSource rotateCounterClockwise45() {
      throw new UnsupportedOperationException("This luminance source does not support rotation by 45 degrees.");
   }

   public final String toString() {
      int var2 = this.width;
      byte[] var5 = new byte[var2];
      StringBuilder var6 = new StringBuilder(this.height * (var2 + 1));

      for(var2 = 0; var2 < this.height; ++var2) {
         var5 = this.getRow(var2, var5);

         for(int var3 = 0; var3 < this.width; ++var3) {
            int var4 = var5[var3] & 255;
            char var1;
            if (var4 < 64) {
               var1 = '#';
            } else if (var4 < 128) {
               var1 = '+';
            } else if (var4 < 192) {
               var1 = '.';
            } else {
               var1 = ' ';
            }

            var6.append(var1);
         }

         var6.append('\n');
      }

      return var6.toString();
   }
}
