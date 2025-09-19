package com.googlecode.mp4parser.h264.read;

import com.googlecode.mp4parser.h264.BTree;
import com.googlecode.mp4parser.h264.Debug;
import java.io.IOException;
import java.io.InputStream;

public class CAVLCReader extends BitstreamReader {
   public CAVLCReader(InputStream var1) throws IOException {
      super(var1);
   }

   private int readUE() throws IOException {
      int var2 = 0;

      int var1;
      for(var1 = 0; this.read1Bit() == 0; ++var1) {
      }

      if (var1 > 0) {
         long var3 = this.readNBit(var1);
         var2 = (int)((long)((1 << var1) - 1) + var3);
      }

      return var2;
   }

   private void trace(String var1, String var2) {
      StringBuilder var7 = new StringBuilder();
      String var9 = String.valueOf(BitstreamReader.bitsRead - this.debugBits.length());
      int var5 = var9.length();
      StringBuilder var8 = new StringBuilder("@");
      var8.append(var9);
      var7.append(var8.toString());
      byte var4 = 0;

      int var3;
      for(var3 = 0; var3 < 8 - var5; ++var3) {
         var7.append(' ');
      }

      var7.append(var1);
      var5 = var7.length();
      int var6 = this.debugBits.length();

      for(var3 = var4; var3 < 100 - var5 - var6; ++var3) {
         var7.append(' ');
      }

      var7.append(this.debugBits);
      StringBuilder var10 = new StringBuilder(" (");
      var10.append(var2);
      var10.append(")");
      var7.append(var10.toString());
      this.debugBits.clear();
      Debug.println(var7.toString());
   }

   public byte[] read(int var1) throws IOException {
      byte[] var3 = new byte[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         var3[var2] = (byte)this.readByte();
      }

      return var3;
   }

   public boolean readAE() {
      throw new UnsupportedOperationException("Stan");
   }

   public int readAEI() {
      throw new UnsupportedOperationException("Stan");
   }

   public boolean readBool(String var1) throws IOException {
      boolean var2;
      if (this.read1Bit() == 0) {
         var2 = false;
      } else {
         var2 = true;
      }

      String var3;
      if (var2) {
         var3 = "1";
      } else {
         var3 = "0";
      }

      this.trace(var1, var3);
      return var2;
   }

   public Object readCE(BTree var1, String var2) throws IOException {
      while(true) {
         var1 = var1.down(this.read1Bit());
         if (var1 != null) {
            Object var3 = var1.getValue();
            if (var3 == null) {
               continue;
            }

            this.trace(var2, var3.toString());
            return var3;
         }

         throw new RuntimeException("Illegal code");
      }
   }

   public int readME(String var1) throws IOException {
      return this.readUE(var1);
   }

   public long readNBit(int var1, String var2) throws IOException {
      long var3 = this.readNBit(var1);
      this.trace(var2, String.valueOf(var3));
      return var3;
   }

   public int readSE(String var1) throws IOException {
      int var2 = this.readUE();
      int var3 = var2 & 1;
      var2 = ((var2 >> 1) + var3) * ((var3 << 1) - 1);
      this.trace(var1, String.valueOf(var2));
      return var2;
   }

   public int readTE(int var1) throws IOException {
      return var1 > 1 ? this.readUE() : ~this.read1Bit() & 1;
   }

   public void readTrailingBits() throws IOException {
      this.read1Bit();
      this.readRemainingByte();
   }

   public int readU(int var1, String var2) throws IOException {
      return (int)this.readNBit(var1, var2);
   }

   public int readUE(String var1) throws IOException {
      int var2 = this.readUE();
      this.trace(var1, String.valueOf(var2));
      return var2;
   }

   public int readZeroBitCount(String var1) throws IOException {
      int var2;
      for(var2 = 0; this.read1Bit() == 0; ++var2) {
      }

      this.trace(var1, String.valueOf(var2));
      return var2;
   }
}
