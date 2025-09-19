package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import org.eclipse.paho.client.mqttv3.MqttException;

public class MqttUnsubAck extends MqttAck {
   public MqttUnsubAck(byte var1, byte[] var2) throws IOException {
      super((byte)11);
      DataInputStream var3 = new DataInputStream(new ByteArrayInputStream(var2));
      this.msgId = var3.readUnsignedShort();
      var3.close();
   }

   protected byte[] getVariableHeader() throws MqttException {
      return new byte[0];
   }
}
