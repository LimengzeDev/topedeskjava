package org.eclipse.paho.client.mqttv3;

import org.eclipse.paho.client.mqttv3.internal.ClientComms;

public interface MqttPingSender {
   void init(ClientComms var1);

   void schedule(long var1);

   void start();

   void stop();
}
