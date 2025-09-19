package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import org.eclipse.paho.client.mqttv3.MqttException;

public class MqttUnsubscribe extends MqttWireMessage {
   private int count;
   private String[] names;

   public MqttUnsubscribe(byte var1, byte[] var2) throws IOException {
      super((byte)10);
      DataInputStream var3 = new DataInputStream(new ByteArrayInputStream(var2));
      this.msgId = var3.readUnsignedShort();
      boolean var5 = false;
      this.count = 0;
      this.names = new String[10];

      while(!var5) {
         try {
            this.names[this.count] = this.decodeUTF8(var3);
         } catch (Exception var4) {
            var5 = true;
         }
      }

      var3.close();
   }

   public MqttUnsubscribe(String[] var1) {
      super((byte)10);
      this.names = var1;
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

      for(int var1 = 0; var1 < this.count; ++var1) {
         if (var1 > 0) {
            var3.append(", ");
         }

         StringBuilder var2 = new StringBuilder("\"");
         var2.append(this.names[var1]);
         var2.append("\"");
         var3.append(var2.toString());
      }

      var3.append("]");
      return var3.toString();
   }
}
