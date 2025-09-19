package org.eclipse.paho.client.mqttv3.internal;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.Semaphore;
import org.eclipse.paho.client.mqttv3.IMqttActionListener;
import org.eclipse.paho.client.mqttv3.IMqttMessageListener;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttCallbackExtended;
import org.eclipse.paho.client.mqttv3.MqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.eclipse.paho.client.mqttv3.MqttToken;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttPubAck;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttPubComp;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttPublish;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;

public class CommsCallback implements Runnable {
   private static final String CLASS_NAME = "org.eclipse.paho.client.mqttv3.internal.CommsCallback";
   private static final int INBOUND_QUEUE_SIZE = 10;
   private static final Logger log = LoggerFactory.getLogger("org.eclipse.paho.client.mqttv3.internal.nls.logcat", CommsCallback.class.getName());
   private Future callbackFuture;
   private Thread callbackThread;
   private Hashtable callbacks;
   private ClientComms clientComms;
   private ClientState clientState;
   private Vector completeQueue;
   private Object lifecycle = new Object();
   private boolean manualAcks = false;
   private Vector messageQueue;
   private MqttCallback mqttCallback;
   private boolean quiescing = false;
   private MqttCallbackExtended reconnectInternalCallback;
   public boolean running = false;
   private final Semaphore runningSemaphore = new Semaphore(1);
   private Object spaceAvailable = new Object();
   private String threadName;
   private Object workAvailable = new Object();

   CommsCallback(ClientComms var1) {
      this.clientComms = var1;
      this.messageQueue = new Vector(10);
      this.completeQueue = new Vector(10);
      this.callbacks = new Hashtable();
      log.setResourceName(var1.getClient().getClientId());
   }

   private void handleActionComplete(MqttToken var1) throws MqttException {
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label567: {
         try {
            log.fine(CLASS_NAME, "handleActionComplete", "705", new Object[]{var1.internalTok.getKey()});
            if (var1.isComplete()) {
               this.clientState.notifyComplete(var1);
            }
         } catch (Throwable var58) {
            var10000 = var58;
            var10001 = false;
            break label567;
         }

         label559: {
            try {
               var1.internalTok.notifyComplete();
               if (var1.internalTok.isNotified()) {
                  break label559;
               }

               if (this.mqttCallback != null && var1 instanceof MqttDeliveryToken && var1.isComplete()) {
                  this.mqttCallback.deliveryComplete((MqttDeliveryToken)var1);
               }
            } catch (Throwable var57) {
               var10000 = var57;
               var10001 = false;
               break label567;
            }

            try {
               this.fireActionEvent(var1);
            } catch (Throwable var56) {
               var10000 = var56;
               var10001 = false;
               break label567;
            }
         }

         label551: {
            try {
               if (!var1.isComplete() || !(var1 instanceof MqttDeliveryToken) && !(var1.getActionCallback() instanceof IMqttActionListener)) {
                  break label551;
               }
            } catch (Throwable var55) {
               var10000 = var55;
               var10001 = false;
               break label567;
            }

            try {
               var1.internalTok.setNotified(true);
            } catch (Throwable var54) {
               var10000 = var54;
               var10001 = false;
               break label567;
            }
         }

         label540:
         try {
            return;
         } catch (Throwable var53) {
            var10000 = var53;
            var10001 = false;
            break label540;
         }
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var52) {
            var10000 = var52;
            var10001 = false;
            continue;
         }
      }
   }

   private void handleMessage(MqttPublish var1) throws MqttException, Exception {
      String var2 = var1.getTopicName();
      log.fine(CLASS_NAME, "handleMessage", "713", new Object[]{new Integer(var1.getMessageId()), var2});
      this.deliverMessage(var2, var1.getMessageId(), var1.getMessage());
      if (!this.manualAcks) {
         if (var1.getMessage().getQos() == 1) {
            this.clientComms.internalSend(new MqttPubAck(var1), new MqttToken(this.clientComms.getClient().getClientId()));
         } else if (var1.getMessage().getQos() == 2) {
            this.clientComms.deliveryComplete(var1);
            MqttPubComp var3 = new MqttPubComp(var1);
            this.clientComms.internalSend(var3, new MqttToken(this.clientComms.getClient().getClientId()));
         }
      }

   }

   public void asyncOperationComplete(MqttToken param1) {
      // $FF: Couldn't be decompiled
   }

   public void connectionLost(MqttException var1) {
      Throwable var10000;
      label191: {
         boolean var10001;
         label187: {
            try {
               if (this.mqttCallback == null) {
                  break label187;
               }
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label191;
            }

            if (var1 != null) {
               try {
                  log.fine(CLASS_NAME, "connectionLost", "708", new Object[]{var1});
                  this.mqttCallback.connectionLost(var1);
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label191;
               }
            }
         }

         MqttCallbackExtended var2;
         try {
            var2 = this.reconnectInternalCallback;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label191;
         }

         if (var2 == null || var1 == null) {
            return;
         }

         label176:
         try {
            var2.connectionLost(var1);
            return;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            break label176;
         }
      }

      Throwable var23 = var10000;
      log.fine(CLASS_NAME, "connectionLost", "720", new Object[]{var23});
   }

   protected boolean deliverMessage(String var1, int var2, MqttMessage var3) throws Exception {
      Enumeration var6 = this.callbacks.keys();
      boolean var5 = true;
      boolean var4 = false;

      while(var6.hasMoreElements()) {
         String var7 = (String)var6.nextElement();
         if (MqttTopic.isMatched(var7, var1)) {
            var3.setId(var2);
            ((IMqttMessageListener)this.callbacks.get(var7)).messageArrived(var1, var3);
            var4 = true;
         }
      }

      if (this.mqttCallback != null && !var4) {
         var3.setId(var2);
         this.mqttCallback.messageArrived(var1, var3);
         var4 = var5;
      }

      return var4;
   }

   public void fireActionEvent(MqttToken var1) {
      if (var1 != null) {
         IMqttActionListener var2 = var1.getActionCallback();
         if (var2 != null) {
            if (var1.getException() == null) {
               log.fine(CLASS_NAME, "fireActionEvent", "716", new Object[]{var1.internalTok.getKey()});
               var2.onSuccess(var1);
            } else {
               log.fine(CLASS_NAME, "fireActionEvent", "716", new Object[]{var1.internalTok.getKey()});
               var2.onFailure(var1, var1.getException());
            }
         }
      }

   }

   protected Thread getThread() {
      return this.callbackThread;
   }

   public boolean isQuiesced() {
      return this.quiescing && this.completeQueue.size() == 0 && this.messageQueue.size() == 0;
   }

   public void messageArrived(MqttPublish param1) {
      // $FF: Couldn't be decompiled
   }

   public void messageArrivedComplete(int var1, int var2) throws MqttException {
      if (var2 == 1) {
         this.clientComms.internalSend(new MqttPubAck(var1), new MqttToken(this.clientComms.getClient().getClientId()));
      } else if (var2 == 2) {
         this.clientComms.deliveryComplete(var1);
         MqttPubComp var3 = new MqttPubComp(var1);
         this.clientComms.internalSend(var3, new MqttToken(this.clientComms.getClient().getClientId()));
      }

   }

   public void quiesce() {
      // $FF: Couldn't be decompiled
   }

   public void removeMessageListener(String var1) {
      this.callbacks.remove(var1);
   }

   public void removeMessageListeners() {
      this.callbacks.clear();
   }

   public void run() {
      // $FF: Couldn't be decompiled
   }

   public void setCallback(MqttCallback var1) {
      this.mqttCallback = var1;
   }

   public void setClientState(ClientState var1) {
      this.clientState = var1;
   }

   public void setManualAcks(boolean var1) {
      this.manualAcks = var1;
   }

   public void setMessageListener(String var1, IMqttMessageListener var2) {
      this.callbacks.put(var1, var2);
   }

   public void setReconnectCallback(MqttCallbackExtended var1) {
      this.reconnectInternalCallback = var1;
   }

   public void start(String var1, ExecutorService var2) {
      this.threadName = var1;
      Object var15 = this.lifecycle;
      synchronized(var15){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (!this.running) {
               this.messageQueue.clear();
               this.completeQueue.clear();
               this.running = true;
               this.quiescing = false;
               this.callbackFuture = var2.submit(this);
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var16 = var10000;

         try {
            throw var16;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   public void stop() {
      // $FF: Couldn't be decompiled
   }
}
