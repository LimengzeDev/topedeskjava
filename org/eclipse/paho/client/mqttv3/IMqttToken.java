package org.eclipse.paho.client.mqttv3;

import org.eclipse.paho.client.mqttv3.internal.wire.MqttWireMessage;

public interface IMqttToken {
   IMqttActionListener getActionCallback();

   IMqttAsyncClient getClient();

   MqttException getException();

   int[] getGrantedQos();

   int getMessageId();

   MqttWireMessage getResponse();

   boolean getSessionPresent();

   String[] getTopics();

   Object getUserContext();

   boolean isComplete();

   void setActionCallback(IMqttActionListener var1);

   void setUserContext(Object var1);

   void waitForCompletion() throws MqttException;

   void waitForCompletion(long var1) throws MqttException;
}
