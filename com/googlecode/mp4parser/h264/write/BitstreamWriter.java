package com.googlecode.mp4parser.h264.write;

import com.googlecode.mp4parser.h264.Debug;
import java.io.IOException;
import java.io.OutputStream;

public class BitstreamWriter {
   private int curBit;
   private int[] curByte = new int[8];
   private final OutputStream os;

   public BitstreamWriter(OutputStream var1) {
      this.os = var1;
   }

   private void writeCurByte() throws IOException {
      int[] var9 = this.curByte;
      int var5 = var9[0];
      int var3 = var9[1];
      int var1 = var9[2];
      int var2 = var9[3];
      int var4 = var9[4];
      int var8 = var9[5];
      int var6 = var9[6];
      int var7 = var9[7];
      this.os.write(var7 | var5 << 7 | var3 << 6 | var1 << 5 | var2 << 4 | var4 << 3 | var8 << 2 | var6 << 1);
   }

   public void flush() throws IOException {
      for(int var1 = this.curBit; var1 < 8; ++var1) {
         this.curByte[var1] = 0;
      }

      this.curBit = 0;
      this.writeCurByte();
   }

   public void write1Bit(int var1) throws IOException {
      Debug.print(var1);
      if (this.curBit == 8) {
         this.curBit = 0;
         this.writeCurByte();
      }

      int[] var3 = this.curByte;
      int var2 = this.curBit++;
      var3[var2] = var1;
   }

   public void writeByte(int var1) throws IOException {
      this.os.write(var1);
   }

   public void writeNBit(long var1, int var3) throws IOException {
      for(int var4 = 0; var4 < var3; ++var4) {
         this.write1Bit((int)(var1 >> var3 - var4 - 1) & 1);
      }

   }

   public void writeRemainingZero() throws IOException {
      this.writeNBit(0L, 8 - this.curBit);
   }
}
