package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;

public class MqttPublish extends MqttPersistableWireMessage {
   private byte[] encodedPayload = null;
   private MqttMessage message;
   private String topicName;

   public MqttPublish(byte var1, byte[] var2) throws MqttException, IOException {
      super((byte)3);
      MqttReceivedMessage var3 = new MqttReceivedMessage();
      this.message = var3;
      var3.setQos(3 & var1 >> 1);
      if ((var1 & 1) == 1) {
         this.message.setRetained(true);
      }

      if ((var1 & 8) == 8) {
         ((MqttReceivedMessage)this.message).setDuplicate(true);
      }

      CountingInputStream var4 = new CountingInputStream(new ByteArrayInputStream(var2));
      DataInputStream var5 = new DataInputStream(var4);
      this.topicName = this.decodeUTF8(var5);
      if (this.message.getQos() > 0) {
         this.msgId = var5.readUnsignedShort();
      }

      var2 = new byte[var2.length - var4.getCounter()];
      var5.readFully(var2);
      var5.close();
      this.message.setPayload(var2);
   }

   public MqttPublish(String var1, MqttMessage var2) {
      super((byte)3);
      this.topicName = var1;
      this.message = var2;
   }

   protected static byte[] encodePayload(MqttMessage var0) {
      return var0.getPayload();
   }

   public MqttMessage getMessage() {
      return this.message;
   }

   protected byte getMessageInfo() {
      byte var2 = (byte)(this.message.getQos() << 1);
      byte var1 = var2;
      if (this.message.isRetained()) {
         var1 = (byte)(var2 | 1);
      }

      if (!this.message.isDuplicate()) {
         var2 = var1;
         if (!this.duplicate) {
            return var2;
         }
      }

      var2 = (byte)(var1 | 8);
      return var2;
   }

   public byte[] getPayload() throws MqttException {
      if (this.encodedPayload == null) {
         this.encodedPayload = encodePayload(this.message);
      }

      return this.encodedPayload;
   }

   public int getPayloadLength() {
      int var1;
      try {
         var1 = this.getPayload().length;
      } catch (MqttException var3) {
         var1 = 0;
      }

      return var1;
   }

   public String getTopicName() {
      return this.topicName;
   }

   protected byte[] getVariableHeader() throws MqttException {
      try {
         ByteArrayOutputStream var1 = new ByteArrayOutputStream();
         DataOutputStream var2 = new DataOutputStream(var1);
         this.encodeUTF8(var2, this.topicName);
         if (this.message.getQos() > 0) {
            var2.writeShort(this.msgId);
         }

         var2.flush();
         byte[] var4 = var1.toByteArray();
         return var4;
      } catch (IOException var3) {
         throw new MqttException(var3);
      }
   }

   public boolean isMessageIdRequired() {
      return true;
   }

   public void setMessageId(int var1) {
      super.setMessageId(var1);
      MqttMessage var2 = this.message;
      if (var2 instanceof MqttReceivedMessage) {
         ((MqttReceivedMessage)var2).setMessageId(var1);
      }

   }

   public String toString() {
      StringBuffer var6 = new StringBuffer();
      byte[] var5 = this.message.getPayload();
      int var2 = Math.min(var5.length, 20);

      String var3;
      for(int var1 = 0; var1 < var2; ++var1) {
         String var4 = Integer.toHexString(var5[var1]);
         var3 = var4;
         if (var4.length() == 1) {
            StringBuilder var8 = new StringBuilder("0");
            var8.append(var4);
            var3 = var8.toString();
         }

         var6.append(var3);
      }

      try {
         var3 = new String(var5, 0, var2, "UTF-8");
      } catch (Exception var7) {
         var3 = "?";
      }

      StringBuffer var9 = new StringBuffer();
      var9.append(super.toString());
      var9.append(" qos:");
      var9.append(this.message.getQos());
      if (this.message.getQos() > 0) {
         var9.append(" msgId:");
         var9.append(this.msgId);
      }

      var9.append(" retained:");
      var9.append(this.message.isRetained());
      var9.append(" dup:");
      var9.append(this.duplicate);
      var9.append(" topic:\"");
      var9.append(this.topicName);
      var9.append("\"");
      var9.append(" payload:[hex:");
      var9.append(var6);
      var9.append(" utf8:\"");
      var9.append(var3);
      var9.append("\"");
      var9.append(" length:");
      var9.append(var5.length);
      var9.append("]");
      return var9.toString();
   }
}
