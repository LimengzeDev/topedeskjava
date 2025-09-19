package org.eclipse.paho.client.mqttv3;

public interface IMqttMessageListener {
   void messageArrived(String var1, MqttMessage var2) throws Exception;
}
