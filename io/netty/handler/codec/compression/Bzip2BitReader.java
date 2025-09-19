package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;

class Bzip2BitReader {
   private static final int MAX_COUNT_OF_READABLE_BYTES = 268435455;
   private long bitBuffer;
   private int bitCount;
   private ByteBuf in;

   boolean hasReadableBits(int var1) {
      if (var1 < 0) {
         StringBuilder var3 = new StringBuilder();
         var3.append("count: ");
         var3.append(var1);
         var3.append(" (expected value greater than 0)");
         throw new IllegalArgumentException(var3.toString());
      } else {
         boolean var2;
         if (this.bitCount < var1 && (this.in.readableBytes() << 3 & Integer.MAX_VALUE) < var1 - this.bitCount) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }
   }

   boolean hasReadableBytes(int var1) {
      if (var1 >= 0 && var1 <= 268435455) {
         return this.hasReadableBits(var1 << 3);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("count: ");
         var2.append(var1);
         var2.append(" (expected: 0-");
         var2.append(268435455);
         var2.append(')');
         throw new IllegalArgumentException(var2.toString());
      }
   }

   boolean isReadable() {
      boolean var1;
      if (this.bitCount <= 0 && !this.in.isReadable()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   int readBits(int var1) {
      if (var1 >= 0 && var1 <= 32) {
         int var3 = this.bitCount;
         long var6 = this.bitBuffer;
         int var2 = var3;
         long var4 = var6;
         if (var3 < var1) {
            var2 = this.in.readableBytes();
            byte var9;
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     var4 = this.in.readUnsignedInt();
                     var9 = 32;
                  } else {
                     var4 = (long)this.in.readUnsignedMedium();
                     var9 = 24;
                  }
               } else {
                  var4 = (long)this.in.readUnsignedShort();
                  var9 = 16;
               }
            } else {
               var4 = (long)this.in.readUnsignedByte();
               var9 = 8;
            }

            var4 |= var6 << var9;
            var2 = var3 + var9;
            this.bitBuffer = var4;
         }

         var2 -= var1;
         this.bitCount = var2;
         if (var1 != 32) {
            var6 = (long)((1 << var1) - 1);
         } else {
            var6 = 4294967295L;
         }

         return (int)(var4 >>> var2 & var6);
      } else {
         StringBuilder var8 = new StringBuilder();
         var8.append("count: ");
         var8.append(var1);
         var8.append(" (expected: 0-32 )");
         throw new IllegalArgumentException(var8.toString());
      }
   }

   boolean readBoolean() {
      boolean var1 = true;
      if (this.readBits(1) == 0) {
         var1 = false;
      }

      return var1;
   }

   int readInt() {
      return this.readBits(32);
   }

   void refill() {
      short var1 = this.in.readUnsignedByte();
      this.bitBuffer = this.bitBuffer << 8 | (long)var1;
      this.bitCount += 8;
   }

   void setByteBuf(ByteBuf var1) {
      this.in = var1;
   }
}
