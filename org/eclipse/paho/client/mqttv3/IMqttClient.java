package org.eclipse.paho.client.mqttv3;

public interface IMqttClient {
   void close() throws MqttException;

   void connect() throws MqttSecurityException, MqttException;

   void connect(MqttConnectOptions var1) throws MqttSecurityException, MqttException;

   IMqttToken connectWithResult(MqttConnectOptions var1) throws MqttSecurityException, MqttException;

   void disconnect() throws MqttException;

   void disconnect(long var1) throws MqttException;

   void disconnectForcibly() throws MqttException;

   void disconnectForcibly(long var1) throws MqttException;

   void disconnectForcibly(long var1, long var3) throws MqttException;

   String getClientId();

   IMqttDeliveryToken[] getPendingDeliveryTokens();

   String getServerURI();

   MqttTopic getTopic(String var1);

   boolean isConnected();

   void messageArrivedComplete(int var1, int var2) throws MqttException;

   void publish(String var1, MqttMessage var2) throws MqttException, MqttPersistenceException;

   void publish(String var1, byte[] var2, int var3, boolean var4) throws MqttException, MqttPersistenceException;

   void setCallback(MqttCallback var1);

   void setManualAcks(boolean var1);

   void subscribe(String var1) throws MqttException, MqttSecurityException;

   void subscribe(String var1, int var2) throws MqttException;

   void subscribe(String var1, int var2, IMqttMessageListener var3) throws MqttException;

   void subscribe(String var1, IMqttMessageListener var2) throws MqttException, MqttSecurityException;

   void subscribe(String[] var1) throws MqttException;

   void subscribe(String[] var1, int[] var2) throws MqttException;

   void subscribe(String[] var1, int[] var2, IMqttMessageListener[] var3) throws MqttException;

   void subscribe(String[] var1, IMqttMessageListener[] var2) throws MqttException;

   IMqttToken subscribeWithResponse(String var1) throws MqttException;

   IMqttToken subscribeWithResponse(String var1, int var2) throws MqttException;

   IMqttToken subscribeWithResponse(String var1, int var2, IMqttMessageListener var3) throws MqttException;

   IMqttToken subscribeWithResponse(String var1, IMqttMessageListener var2) throws MqttException;

   IMqttToken subscribeWithResponse(String[] var1) throws MqttException;

   IMqttToken subscribeWithResponse(String[] var1, int[] var2) throws MqttException;

   IMqttToken subscribeWithResponse(String[] var1, int[] var2, IMqttMessageListener[] var3) throws MqttException;

   IMqttToken subscribeWithResponse(String[] var1, IMqttMessageListener[] var2) throws MqttException;

   void unsubscribe(String var1) throws MqttException;

   void unsubscribe(String[] var1) throws MqttException;
}
