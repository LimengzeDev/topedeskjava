package org.eclipse.paho.client.mqttv3.internal;

import java.io.InputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.Semaphore;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttInputStream;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;

public class CommsReceiver implements Runnable {
   private static final String CLASS_NAME = "org.eclipse.paho.client.mqttv3.internal.CommsReceiver";
   private static final Logger log = LoggerFactory.getLogger("org.eclipse.paho.client.mqttv3.internal.nls.logcat", CommsReceiver.class.getName());
   private ClientComms clientComms = null;
   private ClientState clientState = null;
   private MqttInputStream in;
   private Object lifecycle = new Object();
   private Thread recThread = null;
   private Future receiverFuture;
   private volatile boolean receiving;
   private boolean running = false;
   private final Semaphore runningSemaphore = new Semaphore(1);
   private String threadName;
   private CommsTokenStore tokenStore = null;

   public CommsReceiver(ClientComms var1, ClientState var2, CommsTokenStore var3, InputStream var4) {
      this.in = new MqttInputStream(var2, var4);
      this.clientComms = var1;
      this.clientState = var2;
      this.tokenStore = var3;
      log.setResourceName(var1.getClient().getClientId());
   }

   public boolean isReceiving() {
      return this.receiving;
   }

   public boolean isRunning() {
      return this.running;
   }

   public void run() {
      // $FF: Couldn't be decompiled
   }

   public void start(String var1, ExecutorService var2) {
      this.threadName = var1;
      log.fine(CLASS_NAME, "start", "855");
      Object var15 = this.lifecycle;
      synchronized(var15){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (!this.running) {
               this.running = true;
               this.receiverFuture = var2.submit(this);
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
      Object var3 = this.lifecycle;
      synchronized(var3){}

      label878: {
         Throwable var10000;
         boolean var10001;
         label879: {
            Future var2;
            try {
               var2 = this.receiverFuture;
            } catch (Throwable var125) {
               var10000 = var125;
               var10001 = false;
               break label879;
            }

            if (var2 != null) {
               try {
                  var2.cancel(true);
               } catch (Throwable var124) {
                  var10000 = var124;
                  var10001 = false;
                  break label879;
               }
            }

            label865: {
               boolean var1;
               try {
                  log.fine(CLASS_NAME, "stop", "850");
                  if (!this.running) {
                     break label865;
                  }

                  this.running = false;
                  this.receiving = false;
                  var1 = Thread.currentThread().equals(this.recThread);
               } catch (Throwable var123) {
                  var10000 = var123;
                  var10001 = false;
                  break label879;
               }

               if (!var1) {
                  boolean var81 = false;

                  Semaphore var126;
                  label857: {
                     label856: {
                        try {
                           var81 = true;
                           this.runningSemaphore.acquire();
                           var81 = false;
                           break label856;
                        } catch (InterruptedException var121) {
                           var81 = false;
                        } finally {
                           if (var81) {
                              try {
                                 this.runningSemaphore.release();
                              } catch (Throwable var116) {
                                 var10000 = var116;
                                 var10001 = false;
                                 break label879;
                              }
                           }
                        }

                        try {
                           var126 = this.runningSemaphore;
                           break label857;
                        } catch (Throwable var119) {
                           var10000 = var119;
                           var10001 = false;
                           break label879;
                        }
                     }

                     try {
                        var126 = this.runningSemaphore;
                     } catch (Throwable var120) {
                        var10000 = var120;
                        var10001 = false;
                        break label879;
                     }
                  }

                  try {
                     var126.release();
                  } catch (Throwable var118) {
                     var10000 = var118;
                     var10001 = false;
                     break label879;
                  }
               }
            }

            label846:
            try {
               break label878;
            } catch (Throwable var117) {
               var10000 = var117;
               var10001 = false;
               break label846;
            }
         }

         while(true) {
            Throwable var127 = var10000;

            try {
               throw var127;
            } catch (Throwable var115) {
               var10000 = var115;
               var10001 = false;
               continue;
            }
         }
      }

      this.recThread = null;
      log.fine(CLASS_NAME, "stop", "851");
   }
}
