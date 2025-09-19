package org.eclipse.paho.client.mqttv3.internal;

import org.eclipse.paho.client.mqttv3.MqttPersistable;

public class MqttPersistentData implements MqttPersistable {
   private int hLength = 0;
   private int hOffset = 0;
   private byte[] header = null;
   private String key = null;
   private int pLength = 0;
   private int pOffset = 0;
   private byte[] payload = null;

   public MqttPersistentData(String var1, byte[] var2, int var3, int var4, byte[] var5, int var6, int var7) {
      this.key = var1;
      this.header = var2;
      this.hOffset = var3;
      this.hLength = var4;
      this.payload = var5;
      this.pOffset = var6;
      this.pLength = var7;
   }

   public byte[] getHeaderBytes() {
      return this.header;
   }

   public int getHeaderLength() {
      return this.hLength;
   }

   public int getHeaderOffset() {
      return this.hOffset;
   }

   public String getKey() {
      return this.key;
   }

   public byte[] getPayloadBytes() {
      return this.payload;
   }

   public int getPayloadLength() {
      return this.payload == null ? 0 : this.pLength;
   }

   public int getPayloadOffset() {
      return this.pOffset;
   }
}
