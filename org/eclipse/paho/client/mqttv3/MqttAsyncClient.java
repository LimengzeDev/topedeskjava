package org.eclipse.paho.client.mqttv3;

import java.util.Hashtable;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import org.eclipse.paho.client.mqttv3.internal.ClientComms;
import org.eclipse.paho.client.mqttv3.internal.ConnectActionListener;
import org.eclipse.paho.client.mqttv3.internal.DisconnectedMessageBuffer;
import org.eclipse.paho.client.mqttv3.internal.ExceptionHelper;
import org.eclipse.paho.client.mqttv3.internal.NetworkModule;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttDisconnect;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttPublish;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttSubscribe;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttUnsubscribe;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;
import org.eclipse.paho.client.mqttv3.persist.MemoryPersistence;
import org.eclipse.paho.client.mqttv3.persist.MqttDefaultFilePersistence;
import org.eclipse.paho.client.mqttv3.util.Debug;

public class MqttAsyncClient implements IMqttAsyncClient {
   private static final String CLASS_NAME = "org.eclipse.paho.client.mqttv3.MqttAsyncClient";
   private static final String CLIENT_ID_PREFIX = "paho";
   private static final long DISCONNECT_TIMEOUT = 10000L;
   private static final char MAX_HIGH_SURROGATE = '\udbff';
   private static final char MIN_HIGH_SURROGATE = '\ud800';
   private static final long QUIESCE_TIMEOUT = 30000L;
   private static Object clientLock = new Object();
   private static final Logger log = LoggerFactory.getLogger("org.eclipse.paho.client.mqttv3.internal.nls.logcat", MqttAsyncClient.class.getName());
   private static int reconnectDelay = 1000;
   private String clientId;
   protected ClientComms comms;
   private MqttConnectOptions connOpts;
   private ScheduledExecutorService executorService;
   private MqttCallback mqttCallback;
   private MqttClientPersistence persistence;
   private Timer reconnectTimer;
   private boolean reconnecting;
   private String serverURI;
   private Hashtable topics;
   private Object userContext;

   public MqttAsyncClient(String var1, String var2) throws MqttException {
      this(var1, var2, new MqttDefaultFilePersistence());
   }

   public MqttAsyncClient(String var1, String var2, MqttClientPersistence var3) throws MqttException {
      this(var1, var2, var3, new TimerPingSender());
   }

   public MqttAsyncClient(String var1, String var2, MqttClientPersistence var3, MqttPingSender var4) throws MqttException {
      this(var1, var2, var3, var4, (ScheduledExecutorService)null);
   }

   public MqttAsyncClient(String var1, String var2, MqttClientPersistence var3, MqttPingSender var4, ScheduledExecutorService var5) throws MqttException {
      this.reconnecting = false;
      log.setResourceName(var2);
      if (var2 != null) {
         int var6 = 0;

         int var7;
         int var8;
         for(var7 = 0; var6 < var2.length() - 1; var6 = var8 + 1) {
            var8 = var6;
            if (Character_isHighSurrogate(var2.charAt(var6))) {
               var8 = var6 + 1;
            }

            ++var7;
         }

         if (var7 <= 65535) {
            MqttConnectOptions.validateURI(var1);
            this.serverURI = var1;
            this.clientId = var2;
            this.persistence = var3;
            if (var3 == null) {
               this.persistence = new MemoryPersistence();
            }

            this.executorService = var5;
            if (var5 == null) {
               this.executorService = Executors.newScheduledThreadPool(10);
            }

            log.fine(CLASS_NAME, "MqttAsyncClient", "101", new Object[]{var2, var1, var3});
            this.persistence.open(var2, var1);
            this.comms = new ClientComms(this, this.persistence, var4, this.executorService);
            this.persistence.close();
            this.topics = new Hashtable();
         } else {
            throw new IllegalArgumentException("ClientId longer than 65535 characters");
         }
      } else {
         throw new IllegalArgumentException("Null clientId");
      }
   }

   protected static boolean Character_isHighSurrogate(char var0) {
      return var0 >= '\ud800' && var0 <= '\udbff';
   }

   private void attemptReconnect() {
      log.fine(CLASS_NAME, "attemptReconnect", "500", new Object[]{this.clientId});

      try {
         MqttConnectOptions var2 = this.connOpts;
         Object var3 = this.userContext;
         MqttReconnectActionListener var1 = new MqttReconnectActionListener(this, "attemptReconnect");
         this.connect(var2, var3, var1);
      } catch (MqttSecurityException var4) {
         log.fine(CLASS_NAME, "attemptReconnect", "804", (Object[])null, var4);
      } catch (MqttException var5) {
         log.fine(CLASS_NAME, "attemptReconnect", "804", (Object[])null, var5);
      }

   }

   private NetworkModule createNetworkModule(String param1, MqttConnectOptions param2) throws MqttException, MqttSecurityException {
      // $FF: Couldn't be decompiled
   }

   public static String generateClientId() {
      StringBuilder var0 = new StringBuilder("paho");
      var0.append(System.nanoTime());
      return var0.toString();
   }

   private String getHostName(String var1) {
      int var3 = var1.indexOf(58);
      int var2 = var3;
      if (var3 == -1) {
         var2 = var1.indexOf(47);
      }

      var3 = var2;
      if (var2 == -1) {
         var3 = var1.length();
      }

      return var1.substring(0, var3);
   }

   private void startReconnectCycle() {
      log.fine(CLASS_NAME, "startReconnectCycle", "503", new Object[]{this.clientId, new Long((long)reconnectDelay)});
      StringBuilder var1 = new StringBuilder("MQTT Reconnect: ");
      var1.append(this.clientId);
      Timer var2 = new Timer(var1.toString());
      this.reconnectTimer = var2;
      var2.schedule(new ReconnectTask(this, (ReconnectTask)null), (long)reconnectDelay);
   }

   private void stopReconnectCycle() {
      log.fine(CLASS_NAME, "stopReconnectCycle", "504", new Object[]{this.clientId});
      Object var1 = clientLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label249: {
         label253: {
            Timer var2;
            try {
               if (!this.connOpts.isAutomaticReconnect()) {
                  break label253;
               }

               var2 = this.reconnectTimer;
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label249;
            }

            if (var2 != null) {
               try {
                  var2.cancel();
                  this.reconnectTimer = null;
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  break label249;
               }
            }

            try {
               reconnectDelay = 1000;
            } catch (Throwable var30) {
               var10000 = var30;
               var10001 = false;
               break label249;
            }
         }

         label238:
         try {
            return;
         } catch (Throwable var29) {
            var10000 = var29;
            var10001 = false;
            break label238;
         }
      }

      while(true) {
         Throwable var33 = var10000;

         try {
            throw var33;
         } catch (Throwable var28) {
            var10000 = var28;
            var10001 = false;
            continue;
         }
      }
   }

   public IMqttToken checkPing(Object var1, IMqttActionListener var2) throws MqttException {
      Logger var4 = log;
      String var3 = CLASS_NAME;
      var4.fine(var3, "ping", "117");
      MqttToken var5 = this.comms.checkForActivity();
      var4.fine(var3, "ping", "118");
      return var5;
   }

   public void close() throws MqttException {
      this.close(false);
   }

   public void close(boolean var1) throws MqttException {
      Logger var2 = log;
      String var3 = CLASS_NAME;
      var2.fine(var3, "close", "113");
      this.comms.close(var1);
      var2.fine(var3, "close", "114");
   }

   public IMqttToken connect() throws MqttException, MqttSecurityException {
      return this.connect((Object)null, (IMqttActionListener)null);
   }

   public IMqttToken connect(Object var1, IMqttActionListener var2) throws MqttException, MqttSecurityException {
      return this.connect(new MqttConnectOptions(), var1, var2);
   }

   public IMqttToken connect(MqttConnectOptions var1) throws MqttException, MqttSecurityException {
      return this.connect(var1, (Object)null, (IMqttActionListener)null);
   }

   public IMqttToken connect(MqttConnectOptions var1, Object var2, IMqttActionListener var3) throws MqttException, MqttSecurityException {
      if (!this.comms.isConnected()) {
         if (!this.comms.isConnecting()) {
            if (!this.comms.isDisconnecting()) {
               if (!this.comms.isClosed()) {
                  MqttConnectOptions var6 = var1;
                  if (var1 == null) {
                     var6 = new MqttConnectOptions();
                  }

                  this.connOpts = var6;
                  this.userContext = var2;
                  boolean var4 = var6.isAutomaticReconnect();
                  Logger var10 = log;
                  String var8 = CLASS_NAME;
                  boolean var5 = var6.isCleanSession();
                  Integer var11 = new Integer(var6.getConnectionTimeout());
                  Integer var9 = new Integer(var6.getKeepAliveInterval());
                  String var12 = var6.getUserName();
                  char[] var13 = var6.getPassword();
                  String var7 = "[null]";
                  String var14;
                  if (var13 == null) {
                     var14 = "[null]";
                  } else {
                     var14 = "[notnull]";
                  }

                  if (var6.getWillMessage() != null) {
                     var7 = "[notnull]";
                  }

                  var10.fine(var8, "connect", "103", new Object[]{var5, var11, var9, var12, var14, var7, var2, var3});
                  this.comms.setNetworkModules(this.createNetworkModules(this.serverURI, var6));
                  this.comms.setReconnectCallback(new MqttReconnectCallback(this, var4));
                  MqttToken var16 = new MqttToken(this.getClientId());
                  ConnectActionListener var17 = new ConnectActionListener(this, this.persistence, this.comms, var6, var16, var2, var3, this.reconnecting);
                  var16.setActionCallback(var17);
                  var16.setUserContext(this);
                  MqttCallback var15 = this.mqttCallback;
                  if (var15 instanceof MqttCallbackExtended) {
                     var17.setMqttCallbackExtended((MqttCallbackExtended)var15);
                  }

                  this.comms.setNetworkModuleIndex(0);
                  var17.connect();
                  return var16;
               } else {
                  throw new MqttException(32111);
               }
            } else {
               throw new MqttException(32102);
            }
         } else {
            throw new MqttException(32110);
         }
      } else {
         throw ExceptionHelper.createMqttException(32100);
      }
   }

   protected NetworkModule[] createNetworkModules(String var1, MqttConnectOptions var2) throws MqttException, MqttSecurityException {
      Logger var5 = log;
      String var4 = CLASS_NAME;
      int var3 = 0;
      var5.fine(var4, "createNetworkModules", "116", new Object[]{var1});
      String[] var8 = var2.getServerURIs();
      String[] var7;
      if (var8 == null) {
         var7 = new String[]{var1};
      } else {
         var7 = var8;
         if (var8.length == 0) {
            var7 = new String[]{var1};
         }
      }

      NetworkModule[] var6;
      for(var6 = new NetworkModule[var7.length]; var3 < var7.length; ++var3) {
         var6[var3] = this.createNetworkModule(var7[var3], var2);
      }

      log.fine(CLASS_NAME, "createNetworkModules", "108");
      return var6;
   }

   public void deleteBufferedMessage(int var1) {
      this.comms.deleteBufferedMessage(var1);
   }

   public IMqttToken disconnect() throws MqttException {
      return this.disconnect((Object)null, (IMqttActionListener)null);
   }

   public IMqttToken disconnect(long var1) throws MqttException {
      return this.disconnect(var1, (Object)null, (IMqttActionListener)null);
   }

   public IMqttToken disconnect(long var1, Object var3, IMqttActionListener var4) throws MqttException {
      Logger var5 = log;
      String var7 = CLASS_NAME;
      var5.fine(var7, "disconnect", "104", new Object[]{new Long(var1), var3, var4});
      MqttToken var6 = new MqttToken(this.getClientId());
      var6.setActionCallback(var4);
      var6.setUserContext(var3);
      MqttDisconnect var9 = new MqttDisconnect();

      try {
         this.comms.disconnect(var9, var1, var6);
      } catch (MqttException var8) {
         log.fine(CLASS_NAME, "disconnect", "105", (Object[])null, var8);
         throw var8;
      }

      var5.fine(var7, "disconnect", "108");
      return var6;
   }

   public IMqttToken disconnect(Object var1, IMqttActionListener var2) throws MqttException {
      return this.disconnect(30000L, var1, var2);
   }

   public void disconnectForcibly() throws MqttException {
      this.disconnectForcibly(30000L, 10000L);
   }

   public void disconnectForcibly(long var1) throws MqttException {
      this.disconnectForcibly(30000L, var1);
   }

   public void disconnectForcibly(long var1, long var3) throws MqttException {
      this.comms.disconnectForcibly(var1, var3);
   }

   public void disconnectForcibly(long var1, long var3, boolean var5) throws MqttException {
      this.comms.disconnectForcibly(var1, var3, var5);
   }

   public MqttMessage getBufferedMessage(int var1) {
      return this.comms.getBufferedMessage(var1);
   }

   public int getBufferedMessageCount() {
      return this.comms.getBufferedMessageCount();
   }

   public String getClientId() {
      return this.clientId;
   }

   public String getCurrentServerURI() {
      return this.comms.getNetworkModules()[this.comms.getNetworkModuleIndex()].getServerURI();
   }

   public Debug getDebug() {
      return new Debug(this.clientId, this.comms);
   }

   public int getInFlightMessageCount() {
      return this.comms.getActualInFlight();
   }

   public IMqttDeliveryToken[] getPendingDeliveryTokens() {
      return this.comms.getPendingDeliveryTokens();
   }

   public String getServerURI() {
      return this.serverURI;
   }

   protected MqttTopic getTopic(String var1) {
      MqttTopic.validate(var1, false);
      MqttTopic var3 = (MqttTopic)this.topics.get(var1);
      MqttTopic var2 = var3;
      if (var3 == null) {
         var2 = new MqttTopic(var1, this.comms);
         this.topics.put(var1, var2);
      }

      return var2;
   }

   public boolean isConnected() {
      return this.comms.isConnected();
   }

   public void messageArrivedComplete(int var1, int var2) throws MqttException {
      this.comms.messageArrivedComplete(var1, var2);
   }

   public IMqttDeliveryToken publish(String var1, MqttMessage var2) throws MqttException, MqttPersistenceException {
      return this.publish(var1, var2, (Object)null, (IMqttActionListener)null);
   }

   public IMqttDeliveryToken publish(String var1, MqttMessage var2, Object var3, IMqttActionListener var4) throws MqttException, MqttPersistenceException {
      Logger var6 = log;
      String var7 = CLASS_NAME;
      var6.fine(var7, "publish", "111", new Object[]{var1, var3, var4});
      MqttTopic.validate(var1, false);
      MqttDeliveryToken var5 = new MqttDeliveryToken(this.getClientId());
      var5.setActionCallback(var4);
      var5.setUserContext(var3);
      var5.setMessage(var2);
      var5.internalTok.setTopics(new String[]{var1});
      MqttPublish var8 = new MqttPublish(var1, var2);
      this.comms.sendNoWait(var8, var5);
      var6.fine(var7, "publish", "112");
      return var5;
   }

   public IMqttDeliveryToken publish(String var1, byte[] var2, int var3, boolean var4) throws MqttException, MqttPersistenceException {
      return this.publish(var1, var2, var3, var4, (Object)null, (IMqttActionListener)null);
   }

   public IMqttDeliveryToken publish(String var1, byte[] var2, int var3, boolean var4, Object var5, IMqttActionListener var6) throws MqttException, MqttPersistenceException {
      MqttMessage var7 = new MqttMessage(var2);
      var7.setQos(var3);
      var7.setRetained(var4);
      return this.publish(var1, var7, var5, var6);
   }

   public void reconnect() throws MqttException {
      log.fine(CLASS_NAME, "reconnect", "500", new Object[]{this.clientId});
      if (!this.comms.isConnected()) {
         if (!this.comms.isConnecting()) {
            if (!this.comms.isDisconnecting()) {
               if (!this.comms.isClosed()) {
                  this.stopReconnectCycle();
                  this.attemptReconnect();
               } else {
                  throw new MqttException(32111);
               }
            } else {
               throw new MqttException(32102);
            }
         } else {
            throw new MqttException(32110);
         }
      } else {
         throw ExceptionHelper.createMqttException(32100);
      }
   }

   public void setBufferOpts(DisconnectedBufferOptions var1) {
      this.comms.setDisconnectedMessageBuffer(new DisconnectedMessageBuffer(var1));
   }

   public void setCallback(MqttCallback var1) {
      this.mqttCallback = var1;
      this.comms.setCallback(var1);
   }

   public void setManualAcks(boolean var1) {
      this.comms.setManualAcks(var1);
   }

   public IMqttToken subscribe(String var1, int var2) throws MqttException {
      return this.subscribe(new String[]{var1}, new int[]{var2}, (Object)null, (IMqttActionListener)null);
   }

   public IMqttToken subscribe(String var1, int var2, Object var3, IMqttActionListener var4) throws MqttException {
      return this.subscribe(new String[]{var1}, new int[]{var2}, var3, var4);
   }

   public IMqttToken subscribe(String var1, int var2, Object var3, IMqttActionListener var4, IMqttMessageListener var5) throws MqttException {
      return this.subscribe(new String[]{var1}, new int[]{var2}, var3, var4, new IMqttMessageListener[]{var5});
   }

   public IMqttToken subscribe(String var1, int var2, IMqttMessageListener var3) throws MqttException {
      return this.subscribe(new String[]{var1}, new int[]{var2}, (Object)null, (IMqttActionListener)null, new IMqttMessageListener[]{var3});
   }

   public IMqttToken subscribe(String[] var1, int[] var2) throws MqttException {
      return this.subscribe(var1, var2, (Object)null, (IMqttActionListener)null);
   }

   public IMqttToken subscribe(String[] var1, int[] var2, Object var3, IMqttActionListener var4) throws MqttException {
      if (var1.length != var2.length) {
         throw new IllegalArgumentException();
      } else {
         int var5;
         for(var5 = 0; var5 < var1.length; ++var5) {
            this.comms.removeMessageListener(var1[var5]);
         }

         if (log.isLoggable(5)) {
            StringBuffer var6 = new StringBuffer();

            for(var5 = 0; var5 < var1.length; ++var5) {
               if (var5 > 0) {
                  var6.append(", ");
               }

               var6.append("topic=");
               var6.append(var1[var5]);
               var6.append(" qos=");
               var6.append(var2[var5]);
               MqttTopic.validate(var1[var5], true);
            }

            log.fine(CLASS_NAME, "subscribe", "106", new Object[]{var6.toString(), var3, var4});
         }

         MqttToken var8 = new MqttToken(this.getClientId());
         var8.setActionCallback(var4);
         var8.setUserContext(var3);
         var8.internalTok.setTopics(var1);
         MqttSubscribe var7 = new MqttSubscribe(var1, var2);
         this.comms.sendNoWait(var7, var8);
         log.fine(CLASS_NAME, "subscribe", "109");
         return var8;
      }
   }

   public IMqttToken subscribe(String[] var1, int[] var2, Object var3, IMqttActionListener var4, IMqttMessageListener[] var5) throws MqttException {
      if (var5.length == var2.length && var2.length == var1.length) {
         IMqttToken var7 = this.subscribe(var1, var2, var3, var4);

         for(int var6 = 0; var6 < var1.length; ++var6) {
            this.comms.setMessageListener(var1[var6], var5[var6]);
         }

         return var7;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public IMqttToken subscribe(String[] var1, int[] var2, IMqttMessageListener[] var3) throws MqttException {
      return this.subscribe(var1, var2, (Object)null, (IMqttActionListener)null, var3);
   }

   public IMqttToken unsubscribe(String var1) throws MqttException {
      return this.unsubscribe((String[])(new String[]{var1}), (Object)null, (IMqttActionListener)null);
   }

   public IMqttToken unsubscribe(String var1, Object var2, IMqttActionListener var3) throws MqttException {
      return this.unsubscribe(new String[]{var1}, var2, var3);
   }

   public IMqttToken unsubscribe(String[] var1) throws MqttException {
      return this.unsubscribe((String[])var1, (Object)null, (IMqttActionListener)null);
   }

   public IMqttToken unsubscribe(String[] var1, Object var2, IMqttActionListener var3) throws MqttException {
      boolean var6 = log.isLoggable(5);
      byte var5 = 0;
      int var4;
      if (var6) {
         String var7 = "";

         for(var4 = 0; var4 < var1.length; ++var4) {
            String var8 = var7;
            StringBuilder var10;
            if (var4 > 0) {
               var10 = new StringBuilder(String.valueOf(var7));
               var10.append(", ");
               var8 = var10.toString();
            }

            var10 = new StringBuilder(String.valueOf(var8));
            var10.append(var1[var4]);
            var7 = var10.toString();
         }

         log.fine(CLASS_NAME, "unsubscribe", "107", new Object[]{var7, var2, var3});
      }

      for(var4 = 0; var4 < var1.length; ++var4) {
         MqttTopic.validate(var1[var4], true);
      }

      for(var4 = var5; var4 < var1.length; ++var4) {
         this.comms.removeMessageListener(var1[var4]);
      }

      MqttToken var11 = new MqttToken(this.getClientId());
      var11.setActionCallback(var3);
      var11.setUserContext(var2);
      var11.internalTok.setTopics(var1);
      MqttUnsubscribe var9 = new MqttUnsubscribe(var1);
      this.comms.sendNoWait(var9, var11);
      log.fine(CLASS_NAME, "unsubscribe", "110");
      return var11;
   }

   class MqttReconnectActionListener implements IMqttActionListener {
      final String methodName;
      final MqttAsyncClient this$0;

      MqttReconnectActionListener(MqttAsyncClient var1, String var2) {
         this.this$0 = var1;
         this.methodName = var2;
      }

      private void rescheduleReconnectCycle(int var1) {
         StringBuilder var2 = new StringBuilder(String.valueOf(this.methodName));
         var2.append(":rescheduleReconnectCycle");
         String var25 = var2.toString();
         MqttAsyncClient.log.fine(MqttAsyncClient.CLASS_NAME, var25, "505", new Object[]{this.this$0.clientId, String.valueOf(MqttAsyncClient.reconnectDelay)});
         Object var26 = MqttAsyncClient.clientLock;
         synchronized(var26){}

         Throwable var10000;
         boolean var10001;
         label215: {
            label208: {
               try {
                  if (!this.this$0.connOpts.isAutomaticReconnect()) {
                     break label208;
                  }

                  if (this.this$0.reconnectTimer != null) {
                     Timer var4 = this.this$0.reconnectTimer;
                     ReconnectTask var3 = this.this$0.new ReconnectTask(this.this$0, (ReconnectTask)null);
                     var4.schedule(var3, (long)var1);
                     break label208;
                  }
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label215;
               }

               try {
                  MqttAsyncClient.reconnectDelay = var1;
                  this.this$0.startReconnectCycle();
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label215;
               }
            }

            label197:
            try {
               return;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label197;
            }
         }

         while(true) {
            Throwable var27 = var10000;

            try {
               throw var27;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               continue;
            }
         }
      }

      public void onFailure(IMqttToken var1, Throwable var2) {
         MqttAsyncClient.log.fine(MqttAsyncClient.CLASS_NAME, this.methodName, "502", new Object[]{var1.getClient().getClientId()});
         if (MqttAsyncClient.reconnectDelay < 128000) {
            MqttAsyncClient.reconnectDelay = MqttAsyncClient.reconnectDelay * 2;
         }

         this.rescheduleReconnectCycle(MqttAsyncClient.reconnectDelay);
      }

      public void onSuccess(IMqttToken var1) {
         MqttAsyncClient.log.fine(MqttAsyncClient.CLASS_NAME, this.methodName, "501", new Object[]{var1.getClient().getClientId()});
         this.this$0.comms.setRestingState(false);
         this.this$0.stopReconnectCycle();
      }
   }

   class MqttReconnectCallback implements MqttCallbackExtended {
      final boolean automaticReconnect;
      final MqttAsyncClient this$0;

      MqttReconnectCallback(MqttAsyncClient var1, boolean var2) {
         this.this$0 = var1;
         this.automaticReconnect = var2;
      }

      public void connectComplete(boolean var1, String var2) {
      }

      public void connectionLost(Throwable var1) {
         if (this.automaticReconnect) {
            this.this$0.comms.setRestingState(true);
            this.this$0.reconnecting = true;
            this.this$0.startReconnectCycle();
         }

      }

      public void deliveryComplete(IMqttDeliveryToken var1) {
      }

      public void messageArrived(String var1, MqttMessage var2) throws Exception {
      }
   }

   private class ReconnectTask extends TimerTask {
      private static final String methodName = "ReconnectTask.run";
      final MqttAsyncClient this$0;

      private ReconnectTask(MqttAsyncClient var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      ReconnectTask(MqttAsyncClient var1, ReconnectTask var2) {
         this(var1);
      }

      public void run() {
         MqttAsyncClient.log.fine(MqttAsyncClient.CLASS_NAME, "ReconnectTask.run", "506");
         this.this$0.attemptReconnect();
      }
   }
}
