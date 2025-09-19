package org.eclipse.paho.client.mqttv3.internal;

import org.eclipse.paho.client.mqttv3.IMqttActionListener;
import org.eclipse.paho.client.mqttv3.IMqttToken;
import org.eclipse.paho.client.mqttv3.MqttAsyncClient;
import org.eclipse.paho.client.mqttv3.MqttCallbackExtended;
import org.eclipse.paho.client.mqttv3.MqttClientPersistence;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttPersistenceException;
import org.eclipse.paho.client.mqttv3.MqttToken;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttWireMessage;

public class ConnectActionListener implements IMqttActionListener {
   private MqttAsyncClient client;
   private ClientComms comms;
   private MqttCallbackExtended mqttCallbackExtended;
   private MqttConnectOptions options;
   private int originalMqttVersion;
   private MqttClientPersistence persistence;
   private boolean reconnect;
   private IMqttActionListener userCallback;
   private Object userContext;
   private MqttToken userToken;

   public ConnectActionListener(MqttAsyncClient var1, MqttClientPersistence var2, ClientComms var3, MqttConnectOptions var4, MqttToken var5, Object var6, IMqttActionListener var7, boolean var8) {
      this.persistence = var2;
      this.client = var1;
      this.comms = var3;
      this.options = var4;
      this.userToken = var5;
      this.userContext = var6;
      this.userCallback = var7;
      this.originalMqttVersion = var4.getMqttVersion();
      this.reconnect = var8;
   }

   public void connect() throws MqttPersistenceException {
      MqttToken var1 = new MqttToken(this.client.getClientId());
      var1.setActionCallback(this);
      var1.setUserContext(this);
      this.persistence.open(this.client.getClientId(), this.client.getServerURI());
      if (this.options.isCleanSession()) {
         this.persistence.clear();
      }

      if (this.options.getMqttVersion() == 0) {
         this.options.setMqttVersion(4);
      }

      try {
         this.comms.connect(this.options, var1);
      } catch (MqttException var3) {
         this.onFailure(var1, var3);
      }

   }

   public void onFailure(IMqttToken var1, Throwable var2) {
      int var4 = this.comms.getNetworkModules().length;
      int var3 = this.comms.getNetworkModuleIndex() + 1;
      if (var3 < var4 || this.originalMqttVersion == 0 && this.options.getMqttVersion() == 4) {
         if (this.originalMqttVersion == 0) {
            if (this.options.getMqttVersion() == 4) {
               this.options.setMqttVersion(3);
            } else {
               this.options.setMqttVersion(4);
               this.comms.setNetworkModuleIndex(var3);
            }
         } else {
            this.comms.setNetworkModuleIndex(var3);
         }

         try {
            this.connect();
         } catch (MqttPersistenceException var5) {
            this.onFailure(var1, var5);
         }
      } else {
         if (this.originalMqttVersion == 0) {
            this.options.setMqttVersion(0);
         }

         MqttException var6;
         if (var2 instanceof MqttException) {
            var6 = (MqttException)var2;
         } else {
            var6 = new MqttException(var2);
         }

         this.userToken.internalTok.markComplete((MqttWireMessage)null, var6);
         this.userToken.internalTok.notifyComplete();
         this.userToken.internalTok.setClient(this.client);
         if (this.userCallback != null) {
            this.userToken.setUserContext(this.userContext);
            this.userCallback.onFailure(this.userToken, var2);
         }
      }

   }

   public void onSuccess(IMqttToken var1) {
      if (this.originalMqttVersion == 0) {
         this.options.setMqttVersion(0);
      }

      this.userToken.internalTok.markComplete(var1.getResponse(), (MqttException)null);
      this.userToken.internalTok.notifyComplete();
      this.userToken.internalTok.setClient(this.client);
      this.comms.notifyConnect();
      if (this.userCallback != null) {
         this.userToken.setUserContext(this.userContext);
         this.userCallback.onSuccess(this.userToken);
      }

      if (this.mqttCallbackExtended != null) {
         String var2 = this.comms.getNetworkModules()[this.comms.getNetworkModuleIndex()].getServerURI();
         this.mqttCallbackExtended.connectComplete(this.reconnect, var2);
      }

   }

   public void setMqttCallbackExtended(MqttCallbackExtended var1) {
      this.mqttCallbackExtended = var1;
   }
}
