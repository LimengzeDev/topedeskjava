package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.IOException;
import org.eclipse.paho.client.mqttv3.MqttException;

public class MqttDisconnect extends MqttWireMessage {
   public static final String KEY = "Disc";

   public MqttDisconnect() {
      super((byte)14);
   }

   public MqttDisconnect(byte var1, byte[] var2) throws IOException {
      super((byte)14);
   }

   public String getKey() {
      return "Disc";
   }

   protected byte getMessageInfo() {
      return 0;
   }

   protected byte[] getVariableHeader() throws MqttException {
      return new byte[0];
   }

   public boolean isMessageIdRequired() {
      return false;
   }
}
