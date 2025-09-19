package org.eclipse.paho.client.mqttv3.internal;

import java.util.ArrayList;
import org.eclipse.paho.client.mqttv3.BufferedMessage;
import org.eclipse.paho.client.mqttv3.DisconnectedBufferOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttToken;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttWireMessage;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;

public class DisconnectedMessageBuffer implements Runnable {
   private static final String CLASS_NAME = "DisconnectedMessageBuffer";
   private static final Logger log = LoggerFactory.getLogger("org.eclipse.paho.client.mqttv3.internal.nls.logcat", "DisconnectedMessageBuffer");
   private Object bufLock = new Object();
   private ArrayList buffer;
   private DisconnectedBufferOptions bufferOpts;
   private IDisconnectedBufferCallback callback;

   public DisconnectedMessageBuffer(DisconnectedBufferOptions var1) {
      this.bufferOpts = var1;
      this.buffer = new ArrayList();
   }

   public void deleteMessage(int param1) {
      // $FF: Couldn't be decompiled
   }

   public BufferedMessage getMessage(int param1) {
      // $FF: Couldn't be decompiled
   }

   public int getMessageCount() {
      // $FF: Couldn't be decompiled
   }

   public boolean isPersistBuffer() {
      return this.bufferOpts.isPersistBuffer();
   }

   public void putMessage(MqttWireMessage var1, MqttToken var2) throws MqttException {
      BufferedMessage var34 = new BufferedMessage(var1, var2);
      Object var33 = this.bufLock;
      synchronized(var33){}

      Throwable var10000;
      boolean var10001;
      label295: {
         label300: {
            try {
               if (this.buffer.size() < this.bufferOpts.getBufferSize()) {
                  this.buffer.add(var34);
                  break label300;
               }
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label295;
            }

            try {
               if (this.bufferOpts.isDeleteOldestMessages()) {
                  this.buffer.remove(0);
                  this.buffer.add(var34);
                  break label300;
               }
            } catch (Throwable var31) {
               var10000 = var31;
               var10001 = false;
               break label295;
            }

            try {
               MqttException var35 = new MqttException(32203);
               throw var35;
            } catch (Throwable var30) {
               var10000 = var30;
               var10001 = false;
               break label295;
            }
         }

         label278:
         try {
            return;
         } catch (Throwable var29) {
            var10000 = var29;
            var10001 = false;
            break label278;
         }
      }

      while(true) {
         Throwable var36 = var10000;

         try {
            throw var36;
         } catch (Throwable var28) {
            var10000 = var28;
            var10001 = false;
            continue;
         }
      }
   }

   public void run() {
      log.fine("DisconnectedMessageBuffer", "run", "516");

      while(this.getMessageCount() > 0) {
         try {
            BufferedMessage var1 = this.getMessage(0);
            this.callback.publishBufferedMessage(var1);
            this.deleteMessage(0);
         } catch (MqttException var2) {
            log.warning("DisconnectedMessageBuffer", "run", "517");
            break;
         }
      }

   }

   public void setPublishCallback(IDisconnectedBufferCallback var1) {
      this.callback = var1;
   }
}
