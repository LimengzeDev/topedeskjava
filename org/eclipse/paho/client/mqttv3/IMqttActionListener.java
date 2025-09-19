package org.eclipse.paho.client.mqttv3;

public interface IMqttActionListener {
   void onFailure(IMqttToken var1, Throwable var2);

   void onSuccess(IMqttToken var1);
}
