package org.eclipse.paho.client.mqttv3;

public interface IMqttAsyncClient {
   void close() throws MqttException;

   IMqttToken connect() throws MqttException, MqttSecurityException;

   IMqttToken connect(Object var1, IMqttActionListener var2) throws MqttException, MqttSecurityException;

   IMqttToken connect(MqttConnectOptions var1) throws MqttException, MqttSecurityException;

   IMqttToken connect(MqttConnectOptions var1, Object var2, IMqttActionListener var3) throws MqttException, MqttSecurityException;

   IMqttToken disconnect() throws MqttException;

   IMqttToken disconnect(long var1) throws MqttException;

   IMqttToken disconnect(long var1, Object var3, IMqttActionListener var4) throws MqttException;

   IMqttToken disconnect(Object var1, IMqttActionListener var2) throws MqttException;

   void disconnectForcibly() throws MqttException;

   void disconnectForcibly(long var1) throws MqttException;

   void disconnectForcibly(long var1, long var3) throws MqttException;

   String getClientId();

   IMqttDeliveryToken[] getPendingDeliveryTokens();

   String getServerURI();

   boolean isConnected();

   void messageArrivedComplete(int var1, int var2) throws MqttException;

   IMqttDeliveryToken publish(String var1, MqttMessage var2) throws MqttException, MqttPersistenceException;

   IMqttDeliveryToken publish(String var1, MqttMessage var2, Object var3, IMqttActionListener var4) throws MqttException, MqttPersistenceException;

   IMqttDeliveryToken publish(String var1, byte[] var2, int var3, boolean var4) throws MqttException, MqttPersistenceException;

   IMqttDeliveryToken publish(String var1, byte[] var2, int var3, boolean var4, Object var5, IMqttActionListener var6) throws MqttException, MqttPersistenceException;

   void setCallback(MqttCallback var1);

   void setManualAcks(boolean var1);

   IMqttToken subscribe(String var1, int var2) throws MqttException;

   IMqttToken subscribe(String var1, int var2, Object var3, IMqttActionListener var4) throws MqttException;

   IMqttToken subscribe(String var1, int var2, Object var3, IMqttActionListener var4, IMqttMessageListener var5) throws MqttException;

   IMqttToken subscribe(String var1, int var2, IMqttMessageListener var3) throws MqttException;

   IMqttToken subscribe(String[] var1, int[] var2) throws MqttException;

   IMqttToken subscribe(String[] var1, int[] var2, Object var3, IMqttActionListener var4) throws MqttException;

   IMqttToken subscribe(String[] var1, int[] var2, Object var3, IMqttActionListener var4, IMqttMessageListener[] var5) throws MqttException;

   IMqttToken subscribe(String[] var1, int[] var2, IMqttMessageListener[] var3) throws MqttException;

   IMqttToken unsubscribe(String var1) throws MqttException;

   IMqttToken unsubscribe(String var1, Object var2, IMqttActionListener var3) throws MqttException;

   IMqttToken unsubscribe(String[] var1) throws MqttException;

   IMqttToken unsubscribe(String[] var1, Object var2, IMqttActionListener var3) throws MqttException;
}
