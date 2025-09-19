package org.eclipse.paho.client.mqttv3.internal.wire;

import org.eclipse.paho.client.mqttv3.MqttException;

public class MqttPingResp extends MqttAck {
   public static final String KEY = "Ping";

   public MqttPingResp(byte var1, byte[] var2) {
      super((byte)13);
   }

   public String getKey() {
      return "Ping";
   }

   protected byte[] getVariableHeader() throws MqttException {
      return new byte[0];
   }

   public boolean isMessageIdRequired() {
      return false;
   }
}
