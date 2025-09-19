package org.eclipse.paho.client.mqttv3.internal.wire;

import org.eclipse.paho.client.mqttv3.MqttMessage;

public class MqttReceivedMessage extends MqttMessage {
   public int getMessageId() {
      return super.getId();
   }

   public void setDuplicate(boolean var1) {
      super.setDuplicate(var1);
   }

   public void setMessageId(int var1) {
      super.setId(var1);
   }
}
