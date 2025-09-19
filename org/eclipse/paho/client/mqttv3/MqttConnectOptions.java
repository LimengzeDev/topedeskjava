package org.eclipse.paho.client.mqttv3;

import java.util.Properties;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import org.eclipse.paho.client.mqttv3.util.Debug;

public class MqttConnectOptions {
   public static final boolean CLEAN_SESSION_DEFAULT = true;
   public static final int CONNECTION_TIMEOUT_DEFAULT = 30;
   public static final int KEEP_ALIVE_INTERVAL_DEFAULT = 60;
   public static final int MAX_INFLIGHT_DEFAULT = 10;
   public static final int MQTT_VERSION_3_1 = 3;
   public static final int MQTT_VERSION_3_1_1 = 4;
   public static final int MQTT_VERSION_DEFAULT = 0;
   protected static final int URI_TYPE_LOCAL = 2;
   protected static final int URI_TYPE_SSL = 1;
   protected static final int URI_TYPE_TCP = 0;
   protected static final int URI_TYPE_WS = 3;
   protected static final int URI_TYPE_WSS = 4;
   private int MqttVersion = 0;
   private boolean automaticReconnect = false;
   private boolean cleanSession = true;
   private int connectionTimeout = 30;
   private int keepAliveInterval = 60;
   private int maxInflight = 10;
   private char[] password;
   private String[] serverURIs = null;
   private SocketFactory socketFactory;
   private Properties sslClientProps = null;
   private HostnameVerifier sslHostnameVerifier = null;
   private String userName;
   private String willDestination = null;
   private MqttMessage willMessage = null;

   public static int validateURI(String param0) {
      // $FF: Couldn't be decompiled
   }

   private void validateWill(String var1, Object var2) {
      if (var1 != null && var2 != null) {
         MqttTopic.validate(var1, false);
      } else {
         throw new IllegalArgumentException();
      }
   }

   public int getConnectionTimeout() {
      return this.connectionTimeout;
   }

   public Properties getDebug() {
      Properties var2 = new Properties();
      var2.put("MqttVersion", new Integer(this.getMqttVersion()));
      var2.put("CleanSession", this.isCleanSession());
      var2.put("ConTimeout", new Integer(this.getConnectionTimeout()));
      var2.put("KeepAliveInterval", new Integer(this.getKeepAliveInterval()));
      String var1;
      if (this.getUserName() == null) {
         var1 = "null";
      } else {
         var1 = this.getUserName();
      }

      var2.put("UserName", var1);
      if (this.getWillDestination() == null) {
         var1 = "null";
      } else {
         var1 = this.getWillDestination();
      }

      var2.put("WillDestination", var1);
      if (this.getSocketFactory() == null) {
         var2.put("SocketFactory", "null");
      } else {
         var2.put("SocketFactory", this.getSocketFactory());
      }

      if (this.getSSLProperties() == null) {
         var2.put("SSLProperties", "null");
      } else {
         var2.put("SSLProperties", this.getSSLProperties());
      }

      return var2;
   }

   public int getKeepAliveInterval() {
      return this.keepAliveInterval;
   }

   public int getMaxInflight() {
      return this.maxInflight;
   }

   public int getMqttVersion() {
      return this.MqttVersion;
   }

   public char[] getPassword() {
      return this.password;
   }

   public HostnameVerifier getSSLHostnameVerifier() {
      return this.sslHostnameVerifier;
   }

   public Properties getSSLProperties() {
      return this.sslClientProps;
   }

   public String[] getServerURIs() {
      return this.serverURIs;
   }

   public SocketFactory getSocketFactory() {
      return this.socketFactory;
   }

   public String getUserName() {
      return this.userName;
   }

   public String getWillDestination() {
      return this.willDestination;
   }

   public MqttMessage getWillMessage() {
      return this.willMessage;
   }

   public boolean isAutomaticReconnect() {
      return this.automaticReconnect;
   }

   public boolean isCleanSession() {
      return this.cleanSession;
   }

   public void setAutomaticReconnect(boolean var1) {
      this.automaticReconnect = var1;
   }

   public void setCleanSession(boolean var1) {
      this.cleanSession = var1;
   }

   public void setConnectionTimeout(int var1) {
      if (var1 >= 0) {
         this.connectionTimeout = var1;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public void setKeepAliveInterval(int var1) throws IllegalArgumentException {
      if (var1 >= 0) {
         this.keepAliveInterval = var1;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public void setMaxInflight(int var1) {
      if (var1 >= 0) {
         this.maxInflight = var1;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public void setMqttVersion(int var1) throws IllegalArgumentException {
      if (var1 != 0 && var1 != 3 && var1 != 4) {
         throw new IllegalArgumentException();
      } else {
         this.MqttVersion = var1;
      }
   }

   public void setPassword(char[] var1) {
      this.password = var1;
   }

   public void setSSLHostnameVerifier(HostnameVerifier var1) {
      this.sslHostnameVerifier = var1;
   }

   public void setSSLProperties(Properties var1) {
      this.sslClientProps = var1;
   }

   public void setServerURIs(String[] var1) {
      for(int var2 = 0; var2 < var1.length; ++var2) {
         validateURI(var1[var2]);
      }

      this.serverURIs = var1;
   }

   public void setSocketFactory(SocketFactory var1) {
      this.socketFactory = var1;
   }

   public void setUserName(String var1) {
      if (var1 != null && var1.trim().equals("")) {
         throw new IllegalArgumentException();
      } else {
         this.userName = var1;
      }
   }

   protected void setWill(String var1, MqttMessage var2, int var3, boolean var4) {
      this.willDestination = var1;
      this.willMessage = var2;
      var2.setQos(var3);
      this.willMessage.setRetained(var4);
      this.willMessage.setMutable(false);
   }

   public void setWill(String var1, byte[] var2, int var3, boolean var4) {
      this.validateWill(var1, var2);
      this.setWill(var1, new MqttMessage(var2), var3, var4);
   }

   public void setWill(MqttTopic var1, byte[] var2, int var3, boolean var4) {
      String var5 = var1.getName();
      this.validateWill(var5, var2);
      this.setWill(var5, new MqttMessage(var2), var3, var4);
   }

   public String toString() {
      return Debug.dumpProperties(this.getDebug(), "Connection options");
   }
}
