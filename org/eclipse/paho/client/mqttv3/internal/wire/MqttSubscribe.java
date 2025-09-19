package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;

public class MqttSubscribe extends MqttWireMessage {
   private int count;
   private String[] names;
   private int[] qos;

   public MqttSubscribe(byte var1, byte[] var2) throws IOException {
      super((byte)8);
      DataInputStream var7 = new DataInputStream(new ByteArrayInputStream(var2));
      this.msgId = var7.readUnsignedShort();
      boolean var6 = false;
      this.count = 0;
      this.names = new String[10];
      this.qos = new int[10];

      while(!var6) {
         try {
            this.names[this.count] = this.decodeUTF8(var7);
            int[] var4 = this.qos;
            int var3 = this.count++;
            var4[var3] = var7.readByte();
         } catch (Exception var5) {
            var6 = true;
         }
      }

      var7.close();
   }

   public MqttSubscribe(String[] var1, int[] var2) {
      super((byte)8);
      this.names = var1;
      this.qos = var2;
      if (var1.length != var2.length) {
         throw new IllegalArgumentException();
      } else {
         this.count = var1.length;

         for(int var3 = 0; var3 < var2.length; ++var3) {
            MqttMessage.validateQos(var2[var3]);
         }

      }
   }

   protected byte getMessageInfo() {
      byte var1;
      if (this.duplicate) {
         var1 = 8;
      } else {
         var1 = 0;
      }

      return (byte)(var1 | 2);
   }

   public byte[] getPayload() throws MqttException {
      // $FF: Couldn't be decompiled
   }

   protected byte[] getVariableHeader() throws MqttException {
      try {
         ByteArrayOutputStream var1 = new ByteArrayOutputStream();
         DataOutputStream var2 = new DataOutputStream(var1);
         var2.writeShort(this.msgId);
         var2.flush();
         byte[] var4 = var1.toByteArray();
         return var4;
      } catch (IOException var3) {
         throw new MqttException(var3);
      }
   }

   public boolean isRetryable() {
      return true;
   }

   public String toString() {
      StringBuffer var3 = new StringBuffer();
      var3.append(super.toString());
      var3.append(" names:[");
      byte var2 = 0;

      int var1;
      for(var1 = 0; var1 < this.count; ++var1) {
         if (var1 > 0) {
            var3.append(", ");
         }

         var3.append("\"");
         var3.append(this.names[var1]);
         var3.append("\"");
      }

      var3.append("] qos:[");

      for(var1 = var2; var1 < this.count; ++var1) {
         if (var1 > 0) {
            var3.append(", ");
         }

         var3.append(this.qos[var1]);
      }

      var3.append("]");
      return var3.toString();
   }
}
