package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.util.ByteProcessor;

final class Bzip2BlockCompressor {
   private final byte[] block;
   private int blockLength;
   private final int blockLengthLimit;
   private final boolean[] blockValuesPresent = new boolean[256];
   private final int[] bwtBlock;
   private final Crc32 crc = new Crc32();
   private int rleCurrentValue = -1;
   private int rleLength;
   private final ByteProcessor writeProcessor = new ByteProcessor(this) {
      final Bzip2BlockCompressor this$0;

      {
         this.this$0 = var1;
      }

      public boolean process(byte var1) throws Exception {
         return this.this$0.write(var1);
      }
   };
   private final Bzip2BitWriter writer;

   Bzip2BlockCompressor(Bzip2BitWriter var1, int var2) {
      this.writer = var1;
      int var3 = var2 + 1;
      this.block = new byte[var3];
      this.bwtBlock = new int[var3];
      this.blockLengthLimit = var2 - 6;
   }

   private void writeRun(int var1, int var2) {
      int var4 = this.blockLength;
      byte[] var5 = this.block;
      this.blockValuesPresent[var1] = true;
      this.crc.updateCRC(var1, var2);
      byte var3 = (byte)var1;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               var1 = var2 - 4;
               this.blockValuesPresent[var1] = true;
               var5[var4] = var3;
               var5[var4 + 1] = var3;
               var5[var4 + 2] = var3;
               var5[var4 + 3] = var3;
               var5[var4 + 4] = (byte)var1;
               this.blockLength = var4 + 5;
            } else {
               var5[var4] = var3;
               var5[var4 + 1] = var3;
               var5[var4 + 2] = var3;
               this.blockLength = var4 + 3;
            }
         } else {
            var5[var4] = var3;
            var5[var4 + 1] = var3;
            this.blockLength = var4 + 2;
         }
      } else {
         var5[var4] = var3;
         this.blockLength = var4 + 1;
      }

   }

   private void writeSymbolMap(ByteBuf var1) {
      Bzip2BitWriter var7 = this.writer;
      boolean[] var5 = this.blockValuesPresent;
      boolean[] var6 = new boolean[16];

      int var2;
      int var3;
      int var4;
      for(var2 = 0; var2 < 16; ++var2) {
         var3 = var2 << 4;

         for(var4 = 0; var4 < 16; ++var3) {
            if (var5[var3]) {
               var6[var2] = true;
            }

            ++var4;
         }
      }

      for(var2 = 0; var2 < 16; ++var2) {
         var7.writeBoolean(var1, var6[var2]);
      }

      for(var2 = 0; var2 < 16; ++var2) {
         if (var6[var2]) {
            var3 = var2 << 4;

            for(var4 = 0; var4 < 16; ++var3) {
               var7.writeBoolean(var1, var5[var3]);
               ++var4;
            }
         }
      }

   }

   int availableSize() {
      int var1 = this.blockLength;
      return var1 == 0 ? this.blockLengthLimit + 2 : this.blockLengthLimit - var1 + 1;
   }

   void close(ByteBuf var1) {
      int var2 = this.rleLength;
      if (var2 > 0) {
         this.writeRun(this.rleCurrentValue & 255, var2);
      }

      byte[] var3 = this.block;
      var3[this.blockLength] = var3[0];
      var2 = (new Bzip2DivSufSort(this.block, this.bwtBlock, this.blockLength)).bwt();
      Bzip2BitWriter var4 = this.writer;
      var4.writeBits(var1, 24, 3227993L);
      var4.writeBits(var1, 24, 2511705L);
      var4.writeInt(var1, this.crc.getCRC());
      var4.writeBoolean(var1, false);
      var4.writeBits(var1, 24, (long)var2);
      this.writeSymbolMap(var1);
      Bzip2MTFAndRLE2StageEncoder var5 = new Bzip2MTFAndRLE2StageEncoder(this.bwtBlock, this.blockLength, this.blockValuesPresent);
      var5.encode();
      (new Bzip2HuffmanStageEncoder(var4, var5.mtfBlock(), var5.mtfLength(), var5.mtfAlphabetSize(), var5.mtfSymbolFrequencies())).encode(var1);
   }

   int crc() {
      return this.crc.getCRC();
   }

   boolean isEmpty() {
      boolean var1;
      if (this.blockLength == 0 && this.rleLength == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   boolean isFull() {
      boolean var1;
      if (this.blockLength > this.blockLengthLimit) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   int write(ByteBuf var1, int var2, int var3) {
      int var4 = var1.forEachByte(var2, var3, this.writeProcessor);
      if (var4 != -1) {
         var3 = var4 - var2;
      }

      return var3;
   }

   boolean write(int var1) {
      if (this.blockLength > this.blockLengthLimit) {
         return false;
      } else {
         int var2 = this.rleCurrentValue;
         int var3 = this.rleLength;
         if (var3 == 0) {
            this.rleCurrentValue = var1;
            this.rleLength = 1;
         } else if (var2 != var1) {
            this.writeRun(var2 & 255, var3);
            this.rleCurrentValue = var1;
            this.rleLength = 1;
         } else if (var3 == 254) {
            this.writeRun(var2 & 255, 255);
            this.rleLength = 0;
         } else {
            this.rleLength = var3 + 1;
         }

         return true;
      }
   }
}
