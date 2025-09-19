package org.eclipse.paho.client.mqttv3;

public interface MqttCallback {
   void connectionLost(Throwable var1);

   void deliveryComplete(IMqttDeliveryToken var1);

   void messageArrived(String var1, MqttMessage var2) throws Exception;
}
