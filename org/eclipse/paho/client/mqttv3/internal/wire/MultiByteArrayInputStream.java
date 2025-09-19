package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.IOException;
import java.io.InputStream;

public class MultiByteArrayInputStream extends InputStream {
   private byte[] bytesA;
   private byte[] bytesB;
   private int lengthA;
   private int lengthB;
   private int offsetA;
   private int offsetB;
   private int pos = 0;

   public MultiByteArrayInputStream(byte[] var1, int var2, int var3, byte[] var4, int var5, int var6) {
      this.bytesA = var1;
      this.bytesB = var4;
      this.offsetA = var2;
      this.offsetB = var5;
      this.lengthA = var3;
      this.lengthB = var6;
   }

   public int read() throws IOException {
      int var3 = this.pos;
      int var1 = this.lengthA;
      byte var4;
      if (var3 < var1) {
         var4 = this.bytesA[this.offsetA + var3];
      } else {
         if (var3 >= this.lengthB + var1) {
            return -1;
         }

         var4 = this.bytesB[this.offsetB + var3 - var1];
      }

      int var2 = var4;
      if (var4 < 0) {
         var2 = var4 + 256;
      }

      this.pos = var3 + 1;
      return var2;
   }
}
