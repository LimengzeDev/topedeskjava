package com.google.zxing.pdf417.encoder;

final class BarcodeRow {
   private int currentLocation;
   private final byte[] row;

   BarcodeRow(int var1) {
      this.row = new byte[var1];
      this.currentLocation = 0;
   }

   private void set(int var1, boolean var2) {
      this.row[var1] = (byte)var2;
   }

   void addBar(boolean var1, int var2) {
      for(int var3 = 0; var3 < var2; ++var3) {
         int var4 = this.currentLocation++;
         this.set(var4, var1);
      }

   }

   byte[] getScaledRow(int var1) {
      int var3 = this.row.length * var1;
      byte[] var4 = new byte[var3];

      for(int var2 = 0; var2 < var3; ++var2) {
         var4[var2] = this.row[var2 / var1];
      }

      return var4;
   }

   void set(int var1, byte var2) {
      this.row[var1] = var2;
   }
}
