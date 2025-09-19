package com.googlecode.mp4parser.h264.write;

import com.googlecode.mp4parser.h264.Debug;
import java.io.IOException;
import java.io.OutputStream;

public class CAVLCWriter extends BitstreamWriter {
   public CAVLCWriter(OutputStream var1) {
      super(var1);
   }

   public void writeBool(boolean var1, String var2) throws IOException {
      StringBuilder var3 = new StringBuilder(String.valueOf(var2));
      var3.append("\t");
      Debug.print(var3.toString());
      this.write1Bit(var1);
      var3 = new StringBuilder("\t");
      var3.append((boolean)var1);
      Debug.println(var3.toString());
   }

   public void writeNBit(long var1, int var3, String var4) throws IOException {
      StringBuilder var6 = new StringBuilder(String.valueOf(var4));
      var6.append("\t");
      Debug.print(var6.toString());

      for(int var5 = 0; var5 < var3; ++var5) {
         this.write1Bit((int)(var1 >> var3 - var5 - 1) & 1);
      }

      var6 = new StringBuilder("\t");
      var6.append(var1);
      Debug.println(var6.toString());
   }

   public void writeSE(int var1, String var2) throws IOException {
      StringBuilder var5 = new StringBuilder(String.valueOf(var2));
      var5.append("\t");
      Debug.print(var5.toString());
      byte var4 = 1;
      byte var3;
      if (var1 < 0) {
         var3 = -1;
      } else {
         var3 = 1;
      }

      if (var1 <= 0) {
         var4 = 0;
      }

      this.writeUE((var1 << 1) * var3 + var4);
      var5 = new StringBuilder("\t");
      var5.append(var1);
      Debug.println(var5.toString());
   }

   public void writeSliceTrailingBits() {
      throw new IllegalStateException("todo");
   }

   public void writeTrailingBits() throws IOException {
      this.write1Bit(1);
      this.writeRemainingZero();
      this.flush();
   }

   public void writeU(int var1, int var2) throws IOException {
      this.writeNBit((long)var1, var2);
   }

   public void writeU(int var1, int var2, String var3) throws IOException {
      StringBuilder var4 = new StringBuilder(String.valueOf(var3));
      var4.append("\t");
      Debug.print(var4.toString());
      this.writeNBit((long)var1, var2);
      var4 = new StringBuilder("\t");
      var4.append(var1);
      Debug.println(var4.toString());
   }

   public void writeUE(int var1) throws IOException {
      byte var4 = 0;
      int var2 = 0;
      int var3 = 0;

      while(true) {
         if (var2 >= 15) {
            var2 = var4;
            break;
         }

         int var5 = (1 << var2) + var3;
         if (var1 < var5) {
            break;
         }

         ++var2;
         var3 = var5;
      }

      this.writeNBit(0L, var2);
      this.write1Bit(1);
      this.writeNBit((long)(var1 - var3), var2);
   }

   public void writeUE(int var1, String var2) throws IOException {
      StringBuilder var3 = new StringBuilder(String.valueOf(var2));
      var3.append("\t");
      Debug.print(var3.toString());
      this.writeUE(var1);
      var3 = new StringBuilder("\t");
      var3.append(var1);
      Debug.println(var3.toString());
   }
}
