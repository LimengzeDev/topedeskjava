package org.eclipse.paho.client.mqttv3.internal;

import java.io.OutputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.Semaphore;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttToken;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttOutputStream;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttWireMessage;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;

public class CommsSender implements Runnable {
   private static final String CLASS_NAME = "org.eclipse.paho.client.mqttv3.internal.CommsSender";
   private static final Logger log = LoggerFactory.getLogger("org.eclipse.paho.client.mqttv3.internal.nls.logcat", CommsSender.class.getName());
   private ClientComms clientComms = null;
   private ClientState clientState = null;
   private Object lifecycle = new Object();
   private MqttOutputStream out;
   private boolean running = false;
   private final Semaphore runningSemaphore = new Semaphore(1);
   private Thread sendThread = null;
   private Future senderFuture;
   private String threadName;
   private CommsTokenStore tokenStore = null;

   public CommsSender(ClientComms var1, ClientState var2, CommsTokenStore var3, OutputStream var4) {
      this.out = new MqttOutputStream(var2, var4);
      this.clientComms = var1;
      this.clientState = var2;
      this.tokenStore = var3;
      log.setResourceName(var1.getClient().getClientId());
   }

   private void handleRunException(MqttWireMessage var1, Exception var2) {
      log.fine(CLASS_NAME, "handleRunException", "804", (Object[])null, var2);
      MqttException var3;
      if (!(var2 instanceof MqttException)) {
         var3 = new MqttException(32109, var2);
      } else {
         var3 = (MqttException)var2;
      }

      this.running = false;
      this.clientComms.shutdownConnection((MqttToken)null, var3);
   }

   public void run() {
      // $FF: Couldn't be decompiled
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
               this.running = true;
               this.senderFuture = var2.submit(this);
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
