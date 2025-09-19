package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import org.eclipse.paho.client.mqttv3.MqttException;

public class MqttPubComp extends MqttAck {
   public MqttPubComp(byte var1, byte[] var2) throws IOException {
      super((byte)7);
      DataInputStream var3 = new DataInputStream(new ByteArrayInputStream(var2));
      this.msgId = var3.readUnsignedShort();
      var3.close();
   }

   public MqttPubComp(int var1) {
      super((byte)7);
      this.msgId = var1;
   }

   public MqttPubComp(MqttPublish var1) {
      super((byte)7);
      this.msgId = var1.getMessageId();
   }

   protected byte[] getVariableHeader() throws MqttException {
      return this.encodeMessageId();
   }
}
