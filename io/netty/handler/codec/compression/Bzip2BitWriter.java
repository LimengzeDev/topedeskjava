package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;

final class Bzip2BitWriter {
   private long bitBuffer;
   private int bitCount;

   void flush(ByteBuf var1) {
      int var3 = this.bitCount;
      if (var3 > 0) {
         long var4 = this.bitBuffer;
         int var2 = 64 - var3;
         if (var3 <= 8) {
            var1.writeByte((int)(var4 >>> var2 << 8 - var3));
         } else if (var3 <= 16) {
            var1.writeShort((int)(var4 >>> var2 << 16 - var3));
         } else if (var3 <= 24) {
            var1.writeMedium((int)(var4 >>> var2 << 24 - var3));
         } else {
            var1.writeInt((int)(var4 >>> var2 << 32 - var3));
         }
      }

   }

   void writeBits(ByteBuf var1, int var2, long var3) {
      if (var2 >= 0 && var2 <= 32) {
         int var5 = this.bitCount;
         long var6 = var3 << 64 - var2 >>> var5 | this.bitBuffer;
         var5 += var2;
         var2 = var5;
         var3 = var6;
         if (var5 >= 32) {
            var1.writeInt((int)(var6 >>> 32));
            var3 = var6 << 32;
            var2 = var5 - 32;
         }

         this.bitBuffer = var3;
         this.bitCount = var2;
      } else {
         StringBuilder var8 = new StringBuilder();
         var8.append("count: ");
         var8.append(var2);
         var8.append(" (expected: 0-32)");
         throw new IllegalArgumentException(var8.toString());
      }
   }

   void writeBoolean(ByteBuf var1, boolean var2) {
      int var3 = this.bitCount + 1;
      long var8 = this.bitBuffer;
      long var6 = 0L;
      long var4;
      if (var2) {
         var4 = 1L << 64 - var3;
      } else {
         var4 = 0L;
      }

      var4 |= var8;
      if (var3 == 32) {
         var1.writeInt((int)(var4 >>> 32));
         var3 = 0;
         var4 = var6;
      }

      this.bitBuffer = var4;
      this.bitCount = var3;
   }

   void writeInt(ByteBuf var1, int var2) {
      this.writeBits(var1, 32, (long)var2);
   }

   void writeUnary(ByteBuf var1, int var2) {
      if (var2 < 0) {
         StringBuilder var3 = new StringBuilder();
         var3.append("value: ");
         var3.append(var2);
         var3.append(" (expected 0 or more)");
         throw new IllegalArgumentException(var3.toString());
      } else {
         while(var2 > 0) {
            this.writeBoolean(var1, true);
            --var2;
         }

         this.writeBoolean(var1, false);
      }
   }
}
