package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import org.eclipse.paho.client.mqttv3.MqttException;

public class MqttPubRel extends MqttPersistableWireMessage {
   public MqttPubRel(byte var1, byte[] var2) throws IOException {
      super((byte)6);
      DataInputStream var3 = new DataInputStream(new ByteArrayInputStream(var2));
      this.msgId = var3.readUnsignedShort();
      var3.close();
   }

   public MqttPubRel(MqttPubRec var1) {
      super((byte)6);
      this.setMessageId(var1.getMessageId());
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

   protected byte[] getVariableHeader() throws MqttException {
      return this.encodeMessageId();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(String.valueOf(super.toString()));
      var1.append(" msgId ");
      var1.append(this.msgId);
      return var1.toString();
   }
}
