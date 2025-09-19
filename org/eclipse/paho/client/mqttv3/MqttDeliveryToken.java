package org.eclipse.paho.client.mqttv3;

public class MqttDeliveryToken extends MqttToken implements IMqttDeliveryToken {
   public MqttDeliveryToken() {
   }

   public MqttDeliveryToken(String var1) {
      super(var1);
   }

   public MqttMessage getMessage() throws MqttException {
      return this.internalTok.getMessage();
   }

   protected void setMessage(MqttMessage var1) {
      this.internalTok.setMessage(var1);
   }
}
