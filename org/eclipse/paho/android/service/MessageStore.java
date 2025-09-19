package org.eclipse.paho.android.service;

import java.util.Iterator;
import org.eclipse.paho.client.mqttv3.MqttMessage;

interface MessageStore {
   void clearArrivedMessages(String var1);

   void close();

   boolean discardArrived(String var1, String var2);

   Iterator<StoredMessage> getAllArrivedMessages(String var1);

   String storeArrived(String var1, String var2, MqttMessage var3);

   public interface StoredMessage {
      String getClientHandle();

      MqttMessage getMessage();

      String getMessageId();

      String getTopic();
   }
}
