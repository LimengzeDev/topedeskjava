package com.google.zxing.qrcode.encoder;

import java.util.Arrays;

public final class ByteMatrix {
   private final byte[][] bytes;
   private final int height;
   private final int width;

   public ByteMatrix(int var1, int var2) {
      this.bytes = new byte[var2][var1];
      this.width = var1;
      this.height = var2;
   }

   public void clear(byte var1) {
      byte[][] var4 = this.bytes;
      int var3 = var4.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Arrays.fill(var4[var2], var1);
      }

   }

   public byte get(int var1, int var2) {
      return this.bytes[var2][var1];
   }

   public byte[][] getArray() {
      return this.bytes;
   }

   public int getHeight() {
      return this.height;
   }

   public int getWidth() {
      return this.width;
   }

   public void set(int var1, int var2, byte var3) {
      this.bytes[var2][var1] = var3;
   }

   public void set(int var1, int var2, int var3) {
      this.bytes[var2][var1] = (byte)var3;
   }

   public void set(int var1, int var2, boolean var3) {
      this.bytes[var2][var1] = (byte)var3;
   }

   public String toString() {
      StringBuilder var4 = new StringBuilder(this.width * 2 * this.height + 2);

      for(int var1 = 0; var1 < this.height; ++var1) {
         byte[] var5 = this.bytes[var1];

         for(int var2 = 0; var2 < this.width; ++var2) {
            byte var3 = var5[var2];
            if (var3 != 0) {
               if (var3 != 1) {
                  var4.append("  ");
               } else {
                  var4.append(" 1");
               }
            } else {
               var4.append(" 0");
            }
         }

         var4.append('\n');
      }

      return var4.toString();
   }
}
