package net.bytebuddy.jar.asm;

public class ByteVector {
   byte[] data;
   int length;

   public ByteVector() {
      this.data = new byte[64];
   }

   public ByteVector(int var1) {
      this.data = new byte[var1];
   }

   ByteVector(byte[] var1) {
      this.data = var1;
      this.length = var1.length;
   }

   private void enlarge(int var1) {
      int var3 = this.length;
      byte[] var4 = this.data;
      if (var3 <= var4.length) {
         int var2 = var4.length * 2;
         var1 += var3;
         if (var2 > var1) {
            var1 = var2;
         }

         byte[] var5 = new byte[var1];
         System.arraycopy(var4, 0, var5, 0, var3);
         this.data = var5;
      } else {
         throw new AssertionError("Internal error");
      }
   }

   final ByteVector encodeUtf8(String var1, int var2, int var3) {
      int var7 = var1.length();
      int var6 = var2;

      int var4;
      for(int var5 = var2; var5 < var7; var6 = var4) {
         var4 = var1.charAt(var5);
         if (var4 >= 1 && var4 <= 127) {
            var4 = var6 + 1;
         } else if (var4 <= 2047) {
            var4 = var6 + 2;
         } else {
            var4 = var6 + 3;
         }

         ++var5;
      }

      if (var6 > var3) {
         throw new IllegalArgumentException("UTF8 string too large");
      } else {
         var3 = this.length;
         var4 = var3 - var2 - 2;
         byte[] var8;
         if (var4 >= 0) {
            var8 = this.data;
            var8[var4] = (byte)(var6 >>> 8);
            var8[var4 + 1] = (byte)var6;
         }

         if (var3 + var6 - var2 > this.data.length) {
            this.enlarge(var6 - var2);
         }

         var4 = this.length;

         for(var3 = var2; var3 < var7; var4 = var2) {
            char var9 = var1.charAt(var3);
            if (var9 >= 1 && var9 <= 127) {
               var8 = this.data;
               var2 = var4 + 1;
               var8[var4] = (byte)var9;
            } else if (var9 <= 2047) {
               var8 = this.data;
               var6 = var4 + 1;
               var8[var4] = (byte)(var9 >> 6 & 31 | 192);
               var2 = var6 + 1;
               var8[var6] = (byte)(var9 & 63 | 128);
            } else {
               var8 = this.data;
               var2 = var4 + 1;
               var8[var4] = (byte)(var9 >> 12 & 15 | 224);
               var4 = var2 + 1;
               var8[var2] = (byte)(var9 >> 6 & 63 | 128);
               var2 = var4 + 1;
               var8[var4] = (byte)(var9 & 63 | 128);
            }

            ++var3;
         }

         this.length = var4;
         return this;
      }
   }

   final ByteVector put11(int var1, int var2) {
      int var3 = this.length;
      if (var3 + 2 > this.data.length) {
         this.enlarge(2);
      }

      byte[] var5 = this.data;
      int var4 = var3 + 1;
      var5[var3] = (byte)var1;
      var5[var4] = (byte)var2;
      this.length = var4 + 1;
      return this;
   }

   final ByteVector put112(int var1, int var2, int var3) {
      int var5 = this.length;
      if (var5 + 4 > this.data.length) {
         this.enlarge(4);
      }

      byte[] var6 = this.data;
      int var4 = var5 + 1;
      var6[var5] = (byte)var1;
      var1 = var4 + 1;
      var6[var4] = (byte)var2;
      var2 = var1 + 1;
      var6[var1] = (byte)(var3 >>> 8);
      var6[var2] = (byte)var3;
      this.length = var2 + 1;
      return this;
   }

   final ByteVector put12(int var1, int var2) {
      int var4 = this.length;
      if (var4 + 3 > this.data.length) {
         this.enlarge(3);
      }

      byte[] var5 = this.data;
      int var3 = var4 + 1;
      var5[var4] = (byte)var1;
      var1 = var3 + 1;
      var5[var3] = (byte)(var2 >>> 8);
      var5[var1] = (byte)var2;
      this.length = var1 + 1;
      return this;
   }

   final ByteVector put122(int var1, int var2, int var3) {
      int var5 = this.length;
      if (var5 + 5 > this.data.length) {
         this.enlarge(5);
      }

      byte[] var6 = this.data;
      int var4 = var5 + 1;
      var6[var5] = (byte)var1;
      var1 = var4 + 1;
      var6[var4] = (byte)(var2 >>> 8);
      var4 = var1 + 1;
      var6[var1] = (byte)var2;
      var1 = var4 + 1;
      var6[var4] = (byte)(var3 >>> 8);
      var6[var1] = (byte)var3;
      this.length = var1 + 1;
      return this;
   }

   public ByteVector putByte(int var1) {
      int var2 = this.length;
      int var3 = var2 + 1;
      if (var3 > this.data.length) {
         this.enlarge(1);
      }

      this.data[var2] = (byte)var1;
      this.length = var3;
      return this;
   }

   public ByteVector putByteArray(byte[] var1, int var2, int var3) {
      if (this.length + var3 > this.data.length) {
         this.enlarge(var3);
      }

      if (var1 != null) {
         System.arraycopy(var1, var2, this.data, this.length, var3);
      }

      this.length += var3;
      return this;
   }

   public ByteVector putInt(int var1) {
      int var3 = this.length;
      if (var3 + 4 > this.data.length) {
         this.enlarge(4);
      }

      byte[] var4 = this.data;
      int var2 = var3 + 1;
      var4[var3] = (byte)(var1 >>> 24);
      var3 = var2 + 1;
      var4[var2] = (byte)(var1 >>> 16);
      var2 = var3 + 1;
      var4[var3] = (byte)(var1 >>> 8);
      var4[var2] = (byte)var1;
      this.length = var2 + 1;
      return this;
   }

   public ByteVector putLong(long var1) {
      int var5 = this.length;
      if (var5 + 8 > this.data.length) {
         this.enlarge(8);
      }

      byte[] var7 = this.data;
      int var3 = (int)(var1 >>> 32);
      int var4 = var5 + 1;
      var7[var5] = (byte)(var3 >>> 24);
      var5 = var4 + 1;
      var7[var4] = (byte)(var3 >>> 16);
      int var6 = var5 + 1;
      var7[var5] = (byte)(var3 >>> 8);
      var4 = var6 + 1;
      var7[var6] = (byte)var3;
      var3 = (int)var1;
      var5 = var4 + 1;
      var7[var4] = (byte)(var3 >>> 24);
      var4 = var5 + 1;
      var7[var5] = (byte)(var3 >>> 16);
      var5 = var4 + 1;
      var7[var4] = (byte)(var3 >>> 8);
      var7[var5] = (byte)var3;
      this.length = var5 + 1;
      return this;
   }

   public ByteVector putShort(int var1) {
      int var3 = this.length;
      if (var3 + 2 > this.data.length) {
         this.enlarge(2);
      }

      byte[] var4 = this.data;
      int var2 = var3 + 1;
      var4[var3] = (byte)(var1 >>> 8);
      var4[var2] = (byte)var1;
      this.length = var2 + 1;
      return this;
   }

   public ByteVector putUTF8(String var1) {
      int var4 = var1.length();
      if (var4 > 65535) {
         throw new IllegalArgumentException("UTF8 string too large");
      } else {
         int var2 = this.length;
         if (var2 + 2 + var4 > this.data.length) {
            this.enlarge(var4 + 2);
         }

         byte[] var6 = this.data;
         int var3 = var2 + 1;
         var6[var2] = (byte)(var4 >>> 8);
         var2 = var3 + 1;
         var6[var3] = (byte)var4;

         for(var3 = 0; var3 < var4; ++var2) {
            char var5 = var1.charAt(var3);
            if (var5 < 1 || var5 > 127) {
               this.length = var2;
               return this.encodeUtf8(var1, var3, 65535);
            }

            var6[var2] = (byte)var5;
            ++var3;
         }

         this.length = var2;
         return this;
      }
   }

   public int size() {
      return this.length;
   }
}
