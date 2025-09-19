package org.eclipse.paho.client.mqttv3.internal.wire;

public class MultiByteInteger {
   private int length;
   private long value;

   public MultiByteInteger(long var1) {
      this(var1, -1);
   }

   public MultiByteInteger(long var1, int var3) {
      this.value = var1;
      this.length = var3;
   }

   public int getEncodedLength() {
      return this.length;
   }

   public long getValue() {
      return this.value;
   }
}
