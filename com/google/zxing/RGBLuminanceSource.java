package com.google.zxing;

public final class RGBLuminanceSource extends LuminanceSource {
   private final int dataHeight;
   private final int dataWidth;
   private final int left;
   private final byte[] luminances;
   private final int top;

   public RGBLuminanceSource(int var1, int var2, int[] var3) {
      super(var1, var2);
      this.dataWidth = var1;
      this.dataHeight = var2;
      int var4 = 0;
      this.left = 0;
      this.top = 0;
      var2 = var1 * var2;
      this.luminances = new byte[var2];

      for(var1 = var4; var1 < var2; ++var1) {
         var4 = var3[var1];
         this.luminances[var1] = (byte)(((var4 >> 16 & 255) + (var4 >> 7 & 510) + (var4 & 255)) / 4);
      }

   }

   private RGBLuminanceSource(byte[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      super(var6, var7);
      if (var6 + var4 <= var2 && var7 + var5 <= var3) {
         this.luminances = var1;
         this.dataWidth = var2;
         this.dataHeight = var3;
         this.left = var4;
         this.top = var5;
      } else {
         throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
      }
   }

   public LuminanceSource crop(int var1, int var2, int var3, int var4) {
      return new RGBLuminanceSource(this.luminances, this.dataWidth, this.dataHeight, this.left + var1, this.top + var2, var3, var4);
   }

   public byte[] getMatrix() {
      int var4 = this.getWidth();
      int var5 = this.getHeight();
      int var6 = this.dataWidth;
      if (var4 == var6 && var5 == this.dataHeight) {
         return this.luminances;
      } else {
         int var7 = var4 * var5;
         byte[] var8 = new byte[var7];
         int var3 = this.top * var6 + this.left;
         int var2 = 0;
         int var1 = var3;
         if (var4 == var6) {
            System.arraycopy(this.luminances, var3, var8, 0, var7);
            return var8;
         } else {
            while(var2 < var5) {
               System.arraycopy(this.luminances, var1, var8, var2 * var4, var4);
               var1 += this.dataWidth;
               ++var2;
            }

            return var8;
         }
      }
   }

   public byte[] getRow(int var1, byte[] var2) {
      if (var1 >= 0 && var1 < this.getHeight()) {
         int var4;
         byte[] var7;
         label14: {
            var4 = this.getWidth();
            if (var2 != null) {
               var7 = var2;
               if (var2.length >= var4) {
                  break label14;
               }
            }

            var7 = new byte[var4];
         }

         int var5 = this.top;
         int var6 = this.dataWidth;
         int var3 = this.left;
         System.arraycopy(this.luminances, (var1 + var5) * var6 + var3, var7, 0, var4);
         return var7;
      } else {
         throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(var1)));
      }
   }

   public boolean isCropSupported() {
      return true;
   }
}
