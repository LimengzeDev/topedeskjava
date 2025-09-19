package com.googlecode.mp4parser.h264.read;

import com.googlecode.mp4parser.h264.CharCache;
import java.io.IOException;
import java.io.InputStream;

public class BitstreamReader {
   protected static int bitsRead;
   private int curByte;
   protected CharCache debugBits = new CharCache(50);
   private InputStream is;
   int nBit;
   private int nextByte;

   public BitstreamReader(InputStream var1) throws IOException {
      this.is = var1;
      this.curByte = var1.read();
      this.nextByte = var1.read();
   }

   private void advance() throws IOException {
      this.curByte = this.nextByte;
      this.nextByte = this.is.read();
      this.nBit = 0;
   }

   public void close() throws IOException {
   }

   public long getBitPosition() {
      return (long)(bitsRead * 8 + this.nBit % 8);
   }

   public int getCurBit() {
      return this.nBit;
   }

   public boolean isByteAligned() {
      return this.nBit % 8 == 0;
   }

   public boolean moreRBSPData() throws IOException {
      if (this.nBit == 8) {
         this.advance();
      }

      int var1 = this.nBit;
      boolean var4 = true;
      var1 = 1 << 8 - var1 - 1;
      int var2 = this.curByte;
      boolean var5;
      if (((var1 << 1) - 1 & var2) == var1) {
         var5 = true;
      } else {
         var5 = false;
      }

      boolean var3;
      if (var2 != -1) {
         var3 = var4;
         if (this.nextByte != -1) {
            return var3;
         }

         var3 = var4;
         if (!var5) {
            return var3;
         }
      }

      var3 = false;
      return var3;
   }

   public int peakNextBits(int var1) throws IOException {
      if (var1 > 8) {
         throw new IllegalArgumentException("N should be less then 8");
      } else {
         if (this.nBit == 8) {
            this.advance();
            if (this.curByte == -1) {
               return -1;
            }
         }

         int var3 = this.nBit;
         int[] var5 = new int[16 - var3];
         byte var4 = 0;

         int var2;
         for(var2 = 0; var3 < 8; ++var2) {
            var5[var2] = this.curByte >> 7 - var3 & 1;
            ++var3;
         }

         for(var3 = 0; var3 < 8; ++var2) {
            var5[var2] = this.nextByte >> 7 - var3 & 1;
            ++var3;
         }

         var3 = 0;

         for(var2 = var4; var2 < var1; ++var2) {
            var3 = var3 << 1 | var5[var2];
         }

         return var3;
      }
   }

   public int read1Bit() throws IOException {
      if (this.nBit == 8) {
         this.advance();
         if (this.curByte == -1) {
            return -1;
         }
      }

      int var3 = this.curByte;
      int var2 = this.nBit;
      var3 = var3 >> 7 - var2 & 1;
      this.nBit = var2 + 1;
      CharCache var4 = this.debugBits;
      char var1;
      if (var3 == 0) {
         var1 = '0';
      } else {
         var1 = '1';
      }

      var4.append(var1);
      ++bitsRead;
      return var3;
   }

   public boolean readBool() throws IOException {
      return this.read1Bit() == 1;
   }

   public int readByte() throws IOException {
      if (this.nBit > 0) {
         this.advance();
      }

      int var1 = this.curByte;
      this.advance();
      return var1;
   }

   public long readNBit(int var1) throws IOException {
      if (var1 > 64) {
         throw new IllegalArgumentException("Can not readByte more then 64 bit");
      } else {
         long var3 = 0L;

         for(int var2 = 0; var2 < var1; ++var2) {
            var3 = var3 << 1 | (long)this.read1Bit();
         }

         return var3;
      }
   }

   public long readRemainingByte() throws IOException {
      return this.readNBit(8 - this.nBit);
   }
}
