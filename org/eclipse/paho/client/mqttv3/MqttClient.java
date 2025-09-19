package org.eclipse.paho.client.mqttv3;

import java.util.concurrent.ScheduledExecutorService;
import org.eclipse.paho.client.mqttv3.persist.MqttDefaultFilePersistence;
import org.eclipse.paho.client.mqttv3.util.Debug;

public class MqttClient implements IMqttClient {
   protected MqttAsyncClient aClient;
   protected long timeToWait;

   public MqttClient(String var1, String var2) throws MqttException {
      this(var1, var2, new MqttDefaultFilePersistence());
   }

   public MqttClient(String var1, String var2, MqttClientPersistence var3) throws MqttException {
      this.aClient = null;
      this.timeToWait = -1L;
      this.aClient = new MqttAsyncClient(var1, var2, var3);
   }

   public MqttClient(String var1, String var2, MqttClientPersistence var3, ScheduledExecutorService var4) throws MqttException {
      this.aClient = null;
      this.timeToWait = -1L;
      this.aClient = new MqttAsyncClient(var1, var2, var3, new ScheduledExecutorPingSender(var4), var4);
   }

   public static String generateClientId() {
      return MqttAsyncClient.generateClientId();
   }

   public void close() throws MqttException {
      this.aClient.close(false);
   }

   public void close(boolean var1) throws MqttException {
      this.aClient.close(var1);
   }

   public void connect() throws MqttSecurityException, MqttException {
      this.connect(new MqttConnectOptions());
   }

   public void connect(MqttConnectOptions var1) throws MqttSecurityException, MqttException {
      this.aClient.connect(var1, (Object)null, (IMqttActionListener)null).waitForCompletion(this.getTimeToWait());
   }

   public IMqttToken connectWithResult(MqttConnectOptions var1) throws MqttSecurityException, MqttException {
      IMqttToken var2 = this.aClient.connect(var1, (Object)null, (IMqttActionListener)null);
      var2.waitForCompletion(this.getTimeToWait());
      return var2;
   }

   public void disconnect() throws MqttException {
      this.aClient.disconnect().waitForCompletion();
   }

   public void disconnect(long var1) throws MqttException {
      this.aClient.disconnect(var1, (Object)null, (IMqttActionListener)null).waitForCompletion();
   }

   public void disconnectForcibly() throws MqttException {
      this.aClient.disconnectForcibly();
   }

   public void disconnectForcibly(long var1) throws MqttException {
      this.aClient.disconnectForcibly(var1);
   }

   public void disconnectForcibly(long var1, long var3) throws MqttException {
      this.aClient.disconnectForcibly(var1, var3);
   }

   public void disconnectForcibly(long var1, long var3, boolean var5) throws MqttException {
      this.aClient.disconnectForcibly(var1, var3, var5);
   }

   public String getClientId() {
      return this.aClient.getClientId();
   }

   public String getCurrentServerURI() {
      return this.aClient.getCurrentServerURI();
   }

   public Debug getDebug() {
      return this.aClient.getDebug();
   }

   public IMqttDeliveryToken[] getPendingDeliveryTokens() {
      return this.aClient.getPendingDeliveryTokens();
   }

   public String getServerURI() {
      return this.aClient.getServerURI();
   }

   public long getTimeToWait() {
      return this.timeToWait;
   }

   public MqttTopic getTopic(String var1) {
      return this.aClient.getTopic(var1);
   }

   public boolean isConnected() {
      return this.aClient.isConnected();
   }

   public void messageArrivedComplete(int var1, int var2) throws MqttException {
      this.aClient.messageArrivedComplete(var1, var2);
   }

   public void publish(String var1, MqttMessage var2) throws MqttException, MqttPersistenceException {
      this.aClient.publish(var1, var2, (Object)null, (IMqttActionListener)null).waitForCompletion(this.getTimeToWait());
   }

   public void publish(String var1, byte[] var2, int var3, boolean var4) throws MqttException, MqttPersistenceException {
      MqttMessage var5 = new MqttMessage(var2);
      var5.setQos(var3);
      var5.setRetained(var4);
      this.publish(var1, var5);
   }

   public void reconnect() throws MqttException {
      this.aClient.reconnect();
   }

   public void setCallback(MqttCallback var1) {
      this.aClient.setCallback(var1);
   }

   public void setManualAcks(boolean var1) {
      this.aClient.setManualAcks(var1);
   }

   public void setTimeToWait(long var1) throws IllegalArgumentException {
      if (var1 >= -1L) {
         this.timeToWait = var1;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public void subscribe(String var1) throws MqttException {
      this.subscribe(new String[]{var1}, new int[]{1});
   }

   public void subscribe(String var1, int var2) throws MqttException {
      this.subscribe(new String[]{var1}, new int[]{var2});
   }

   public void subscribe(String var1, int var2, IMqttMessageListener var3) throws MqttException {
      this.subscribe(new String[]{var1}, new int[]{var2}, new IMqttMessageListener[]{var3});
   }

   public void subscribe(String var1, IMqttMessageListener var2) throws MqttException {
      this.subscribe(new String[]{var1}, new int[]{1}, new IMqttMessageListener[]{var2});
   }

   public void subscribe(String[] var1) throws MqttException {
      int var3 = var1.length;
      int[] var4 = new int[var3];

      for(int var2 = 0; var2 < var3; ++var2) {
         var4[var2] = 1;
      }

      this.subscribe(var1, var4);
   }

   public void subscribe(String[] var1, int[] var2) throws MqttException {
      IMqttToken var4 = this.aClient.subscribe(var1, var2, (Object)null, (IMqttActionListener)null);
      var4.waitForCompletion(this.getTimeToWait());
      int[] var5 = var4.getGrantedQos();

      for(int var3 = 0; var3 < var5.length; ++var3) {
         var2[var3] = var5[var3];
      }

      if (var5.length == 1 && var2[0] == 128) {
         throw new MqttException(128);
      }
   }

   public void subscribe(String[] var1, int[] var2, IMqttMessageListener[] var3) throws MqttException {
      this.subscribe(var1, var2);

      for(int var4 = 0; var4 < var1.length; ++var4) {
         this.aClient.comms.setMessageListener(var1[var4], var3[var4]);
      }

   }

   public void subscribe(String[] var1, IMqttMessageListener[] var2) throws MqttException {
      int var4 = var1.length;
      int[] var5 = new int[var4];

      for(int var3 = 0; var3 < var4; ++var3) {
         var5[var3] = 1;
      }

      this.subscribe(var1, var5, var2);
   }

   public IMqttToken subscribeWithResponse(String var1) throws MqttException {
      return this.subscribeWithResponse(new String[]{var1}, new int[]{1});
   }

   public IMqttToken subscribeWithResponse(String var1, int var2) throws MqttException {
      return this.subscribeWithResponse(new String[]{var1}, new int[]{var2});
   }

   public IMqttToken subscribeWithResponse(String var1, int var2, IMqttMessageListener var3) throws MqttException {
      return this.subscribeWithResponse(new String[]{var1}, new int[]{var2}, new IMqttMessageListener[]{var3});
   }

   public IMqttToken subscribeWithResponse(String var1, IMqttMessageListener var2) throws MqttException {
      return this.subscribeWithResponse(new String[]{var1}, new int[]{1}, new IMqttMessageListener[]{var2});
   }

   public IMqttToken subscribeWithResponse(String[] var1) throws MqttException {
      int var3 = var1.length;
      int[] var4 = new int[var3];

      for(int var2 = 0; var2 < var3; ++var2) {
         var4[var2] = 1;
      }

      return this.subscribeWithResponse(var1, var4);
   }

   public IMqttToken subscribeWithResponse(String[] var1, int[] var2) throws MqttException {
      IMqttToken var3 = this.aClient.subscribe(var1, var2, (Object)null, (IMqttActionListener)null);
      var3.waitForCompletion(this.getTimeToWait());
      return var3;
   }

   public IMqttToken subscribeWithResponse(String[] var1, int[] var2, IMqttMessageListener[] var3) throws MqttException {
      IMqttToken var5 = this.subscribeWithResponse(var1, var2);

      for(int var4 = 0; var4 < var1.length; ++var4) {
         this.aClient.comms.setMessageListener(var1[var4], var3[var4]);
      }

      return var5;
   }

   public IMqttToken subscribeWithResponse(String[] var1, IMqttMessageListener[] var2) throws MqttException {
      int var4 = var1.length;
      int[] var5 = new int[var4];

      for(int var3 = 0; var3 < var4; ++var3) {
         var5[var3] = 1;
      }

      return this.subscribeWithResponse(var1, var5, var2);
   }

   public void unsubscribe(String var1) throws MqttException {
      this.unsubscribe(new String[]{var1});
   }

   public void unsubscribe(String[] var1) throws MqttException {
      this.aClient.unsubscribe((String[])var1, (Object)null, (IMqttActionListener)null).waitForCompletion(this.getTimeToWait());
   }
}
