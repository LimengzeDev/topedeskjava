package org.eclipse.paho.client.mqttv3;

import org.eclipse.paho.client.mqttv3.internal.wire.MqttWireMessage;

public class BufferedMessage {
   private MqttWireMessage message;
   private MqttToken token;

   public BufferedMessage(MqttWireMessage var1, MqttToken var2) {
      this.message = var1;
      this.token = var2;
   }

   public MqttWireMessage getMessage() {
      return this.message;
   }

   public MqttToken getToken() {
      return this.token;
   }
}
