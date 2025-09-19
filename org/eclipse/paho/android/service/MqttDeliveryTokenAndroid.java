package org.eclipse.paho.android.service;

import org.eclipse.paho.client.mqttv3.IMqttActionListener;
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;

class MqttDeliveryTokenAndroid extends MqttTokenAndroid implements IMqttDeliveryToken {
   private MqttMessage message;

   MqttDeliveryTokenAndroid(MqttAndroidClient var1, Object var2, IMqttActionListener var3, MqttMessage var4) {
      super(var1, var2, var3);
      this.message = var4;
   }

   public MqttMessage getMessage() throws MqttException {
      return this.message;
   }

   void notifyDelivery(MqttMessage var1) {
      this.message = var1;
      super.notifyComplete();
   }

   void setMessage(MqttMessage var1) {
      this.message = var1;
   }
}
