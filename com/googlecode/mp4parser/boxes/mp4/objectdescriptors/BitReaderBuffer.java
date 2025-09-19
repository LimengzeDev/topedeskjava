package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import java.nio.ByteBuffer;

public class BitReaderBuffer {
   private ByteBuffer buffer;
   int initialPos;
   int position;

   public BitReaderBuffer(ByteBuffer var1) {
      this.buffer = var1;
      this.initialPos = var1.position();
   }

   public int byteSync() {
      int var2 = 8 - this.position % 8;
      int var1 = var2;
      if (var2 == 8) {
         var1 = 0;
      }

      this.readBits(var1);
      return var1;
   }

   public int getPosition() {
      return this.position;
   }

   public int readBits(int var1) {
      int var3 = this.buffer.get(this.initialPos + this.position / 8);
      int var2 = var3;
      if (var3 < 0) {
         var2 = var3 + 256;
      }

      var3 = this.position;
      int var4 = 8 - var3 % 8;
      if (var1 <= var4) {
         var2 = (var2 << var3 % 8 & 255) >> var3 % 8 + (var4 - var1);
         this.position = var3 + var1;
         var1 = var2;
      } else {
         var1 -= var4;
         var1 = (this.readBits(var4) << var1) + this.readBits(var1);
      }

      this.buffer.position(this.initialPos + (int)Math.ceil((double)this.position / 8.0));
      return var1;
   }

   public boolean readBool() {
      return this.readBits(1) == 1;
   }

   public int remainingBits() {
      return this.buffer.limit() * 8 - this.position;
   }
}
