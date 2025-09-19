package com.google.zxing;

public final class PlanarYUVLuminanceSource extends LuminanceSource {
   private static final int THUMBNAIL_SCALE_FACTOR = 2;
   private final int dataHeight;
   private final int dataWidth;
   private final int left;
   private final int top;
   private final byte[] yuvData;

   public PlanarYUVLuminanceSource(byte[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
      super(var6, var7);
      if (var4 + var6 <= var2 && var5 + var7 <= var3) {
         this.yuvData = var1;
         this.dataWidth = var2;
         this.dataHeight = var3;
         this.left = var4;
         this.top = var5;
         if (var8) {
            this.reverseHorizontal(var6, var7);
         }

      } else {
         throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
      }
   }

   private void reverseHorizontal(int var1, int var2) {
      byte[] var9 = this.yuvData;
      int var4 = this.top * this.dataWidth + this.left;

      for(int var5 = 0; var5 < var2; var4 += this.dataWidth) {
         int var8 = var1 / 2;
         int var6 = var4 + var1 - 1;

         for(int var7 = var4; var7 < var8 + var4; --var6) {
            byte var3 = var9[var7];
            var9[var7] = var9[var6];
            var9[var6] = var3;
            ++var7;
         }

         ++var5;
      }

   }

   public LuminanceSource crop(int var1, int var2, int var3, int var4) {
      return new PlanarYUVLuminanceSource(this.yuvData, this.dataWidth, this.dataHeight, this.left + var1, this.top + var2, var3, var4, false);
   }

   public byte[] getMatrix() {
      int var4 = this.getWidth();
      int var5 = this.getHeight();
      int var6 = this.dataWidth;
      if (var4 == var6 && var5 == this.dataHeight) {
         return this.yuvData;
      } else {
         int var7 = var4 * var5;
         byte[] var8 = new byte[var7];
         int var3 = this.top * var6 + this.left;
         int var2 = 0;
         int var1 = var3;
         if (var4 == var6) {
            System.arraycopy(this.yuvData, var3, var8, 0, var7);
            return var8;
         } else {
            while(var2 < var5) {
               System.arraycopy(this.yuvData, var1, var8, var2 * var4, var4);
               var1 += this.dataWidth;
               ++var2;
            }

            return var8;
         }
      }
   }

   public byte[] getRow(int var1, byte[] var2) {
      if (var1 >= 0 && var1 < this.getHeight()) {
         int var6;
         byte[] var7;
         label14: {
            var6 = this.getWidth();
            if (var2 != null) {
               var7 = var2;
               if (var2.length >= var6) {
                  break label14;
               }
            }

            var7 = new byte[var6];
         }

         int var4 = this.top;
         int var5 = this.dataWidth;
         int var3 = this.left;
         System.arraycopy(this.yuvData, (var1 + var4) * var5 + var3, var7, 0, var6);
         return var7;
      } else {
         throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(var1)));
      }
   }

   public int getThumbnailHeight() {
      return this.getHeight() / 2;
   }

   public int getThumbnailWidth() {
      return this.getWidth() / 2;
   }

   public boolean isCropSupported() {
      return true;
   }

   public int[] renderThumbnail() {
      int var5 = this.getWidth() / 2;
      int var4 = this.getHeight() / 2;
      int[] var7 = new int[var5 * var4];
      byte[] var6 = this.yuvData;
      int var2 = this.top * this.dataWidth + this.left;

      for(int var1 = 0; var1 < var4; ++var1) {
         for(int var3 = 0; var3 < var5; ++var3) {
            var7[var1 * var5 + var3] = (var6[(var3 << 1) + var2] & 255) * 65793 | -16777216;
         }

         var2 += this.dataWidth << 1;
      }

      return var7;
   }
}
