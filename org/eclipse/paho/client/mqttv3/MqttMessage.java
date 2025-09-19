package org.eclipse.paho.client.mqttv3;

import java.util.Objects;

public class MqttMessage {
   private boolean dup = false;
   private int messageId;
   private boolean mutable = true;
   private byte[] payload;
   private int qos = 1;
   private boolean retained = false;

   public MqttMessage() {
      this.setPayload(new byte[0]);
   }

   public MqttMessage(byte[] var1) {
      this.setPayload(var1);
   }

   public static void validateQos(int var0) {
      if (var0 < 0 || var0 > 2) {
         throw new IllegalArgumentException();
      }
   }

   protected void checkMutable() throws IllegalStateException {
      if (!this.mutable) {
         throw new IllegalStateException();
      }
   }

   public void clearPayload() {
      this.checkMutable();
      this.payload = new byte[0];
   }

   public int getId() {
      return this.messageId;
   }

   public byte[] getPayload() {
      return this.payload;
   }

   public int getQos() {
      return this.qos;
   }

   public boolean isDuplicate() {
      return this.dup;
   }

   public boolean isRetained() {
      return this.retained;
   }

   protected void setDuplicate(boolean var1) {
      this.dup = var1;
   }

   public void setId(int var1) {
      this.messageId = var1;
   }

   protected void setMutable(boolean var1) {
      this.mutable = var1;
   }

   public void setPayload(byte[] var1) {
      this.checkMutable();
      Objects.requireNonNull(var1);
      this.payload = var1;
   }

   public void setQos(int var1) {
      this.checkMutable();
      validateQos(var1);
      this.qos = var1;
   }

   public void setRetained(boolean var1) {
      this.checkMutable();
      this.retained = var1;
   }

   public String toString() {
      return new String(this.payload);
   }
}
