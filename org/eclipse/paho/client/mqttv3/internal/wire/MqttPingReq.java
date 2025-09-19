package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.IOException;
import org.eclipse.paho.client.mqttv3.MqttException;

public class MqttPingReq extends MqttWireMessage {
   public static final String KEY = "Ping";

   public MqttPingReq() {
      super((byte)12);
   }

   public MqttPingReq(byte var1, byte[] var2) throws IOException {
      super((byte)12);
   }

   public String getKey() {
      return "Ping";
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
