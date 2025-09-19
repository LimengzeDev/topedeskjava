package io.netty.handler.codec.compression;

final class Bzip2BlockDecompressor {
   private final int blockCRC;
   private final boolean blockRandomised;
   private final byte[] bwtBlock;
   private int bwtBlockLength;
   private final int[] bwtByteCounts = new int[256];
   private int bwtBytesDecoded;
   private int bwtCurrentMergedPointer;
   private int[] bwtMergedPointers;
   private final int bwtStartPointer;
   private final Crc32 crc = new Crc32();
   int huffmanEndOfBlockSymbol;
   int huffmanInUse16;
   final byte[] huffmanSymbolMap = new byte[256];
   private int mtfValue;
   private int randomCount = Bzip2Rand.rNums(0) - 1;
   private int randomIndex;
   private final Bzip2BitReader reader;
   private int repeatCount;
   private int repeatIncrement = 1;
   private int rleAccumulator;
   private int rleLastDecodedByte = -1;
   private int rleRepeat;
   private final Bzip2MoveToFrontTable symbolMTF = new Bzip2MoveToFrontTable();

   Bzip2BlockDecompressor(int var1, int var2, boolean var3, int var4, Bzip2BitReader var5) {
      this.bwtBlock = new byte[var1];
      this.blockCRC = var2;
      this.blockRandomised = var3;
      this.bwtStartPointer = var4;
      this.reader = var5;
   }

   private int decodeNextBWTByte() {
      int var1 = this.bwtCurrentMergedPointer;
      int var2 = var1 & 255;
      this.bwtCurrentMergedPointer = this.bwtMergedPointers[var1 >>> 8];
      var1 = var2;
      if (this.blockRandomised) {
         int var3 = this.randomCount - 1;
         this.randomCount = var3;
         var1 = var2;
         if (var3 == 0) {
            var1 = var2 ^ 1;
            var2 = (this.randomIndex + 1) % 512;
            this.randomIndex = var2;
            this.randomCount = Bzip2Rand.rNums(var2);
         }
      }

      ++this.bwtBytesDecoded;
      return var1;
   }

   private void initialiseInverseBWT() {
      int var4 = this.bwtStartPointer;
      byte[] var7 = this.bwtBlock;
      int var1 = this.bwtBlockLength;
      int[] var8 = new int[var1];
      int[] var6 = new int[256];
      if (var4 >= 0 && var4 < var1) {
         int[] var5 = this.bwtByteCounts;
         int var3 = 0;
         System.arraycopy(var5, 0, var6, 1, 255);
         int var2 = 2;

         while(true) {
            var1 = var3;
            if (var2 > 255) {
               while(var1 < this.bwtBlockLength) {
                  var3 = var7[var1] & 255;
                  var2 = var6[var3]++;
                  var8[var2] = (var1 << 8) + var3;
                  ++var1;
               }

               this.bwtMergedPointers = var8;
               this.bwtCurrentMergedPointer = var8[var4];
               return;
            }

            var6[var2] += var6[var2 - 1];
            ++var2;
         }
      } else {
         throw new DecompressionException("start pointer invalid");
      }
   }

   public int blockLength() {
      return this.bwtBlockLength;
   }

   int checkCRC() {
      int var1 = this.crc.getCRC();
      if (this.blockCRC == var1) {
         return var1;
      } else {
         throw new DecompressionException("block CRC error");
      }
   }

   boolean decodeHuffmanData(Bzip2HuffmanStageDecoder var1) {
      Bzip2BitReader var15 = this.reader;
      byte[] var14 = this.bwtBlock;
      byte[] var12 = this.huffmanSymbolMap;
      int var9 = var14.length;
      int var10 = this.huffmanEndOfBlockSymbol;
      int[] var13 = this.bwtByteCounts;
      Bzip2MoveToFrontTable var16 = this.symbolMTF;
      int var4 = this.bwtBlockLength;
      int var3 = this.repeatCount;
      int var5 = this.repeatIncrement;
      int var6 = this.mtfValue;

      while(true) {
         while(var15.hasReadableBits(23)) {
            int var11 = var1.nextSymbol();
            if (var11 == 0) {
               var3 += var5;
               var5 <<= 1;
            } else if (var11 == 1) {
               var5 <<= 1;
               var3 += var5;
            } else {
               int var7 = var4;
               int var8 = var3;
               byte var2;
               if (var3 > 0) {
                  if (var4 + var3 > var9) {
                     throw new DecompressionException("block exceeds declared block size");
                  }

                  var2 = var12[var6];
                  var5 = var2 & 255;
                  var13[var5] += var3;

                  while(true) {
                     --var3;
                     if (var3 < 0) {
                        var8 = 0;
                        var5 = 1;
                        var7 = var4;
                        break;
                     }

                     var14[var4] = var2;
                     ++var4;
                  }
               }

               if (var11 == var10) {
                  this.bwtBlockLength = var7;
                  this.initialiseInverseBWT();
                  return true;
               }

               if (var7 >= var9) {
                  throw new DecompressionException("block exceeds declared block size");
               }

               var6 = var16.indexToFront(var11 - 1) & 255;
               var2 = var12[var6];
               var3 = var2 & 255;
               int var10002 = var13[var3]++;
               var14[var7] = var2;
               var4 = var7 + 1;
               var3 = var8;
            }
         }

         this.bwtBlockLength = var4;
         this.repeatCount = var3;
         this.repeatIncrement = var5;
         this.mtfValue = var6;
         return false;
      }
   }

   public int read() {
      while(true) {
         int var1 = this.rleRepeat;
         if (var1 >= 1) {
            this.rleRepeat = var1 - 1;
            return this.rleLastDecodedByte;
         }

         if (this.bwtBytesDecoded == this.bwtBlockLength) {
            return -1;
         }

         var1 = this.decodeNextBWTByte();
         if (var1 != this.rleLastDecodedByte) {
            this.rleLastDecodedByte = var1;
            this.rleRepeat = 1;
            this.rleAccumulator = 1;
            this.crc.updateCRC(var1);
         } else {
            int var2 = this.rleAccumulator + 1;
            this.rleAccumulator = var2;
            if (var2 == 4) {
               var2 = this.decodeNextBWTByte() + 1;
               this.rleRepeat = var2;
               this.rleAccumulator = 0;
               this.crc.updateCRC(var1, var2);
            } else {
               this.rleRepeat = 1;
               this.crc.updateCRC(var1);
            }
         }
      }
   }
}
