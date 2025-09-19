package org.eclipse.paho.client.mqttv3.internal.websocket;

import java.io.IOException;
import java.io.InputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;

public class WebSocketReceiver implements Runnable {
   private static final String CLASS_NAME = "org.eclipse.paho.client.mqttv3.internal.websocket.WebSocketReceiver";
   private static final Logger log = LoggerFactory.getLogger("org.eclipse.paho.client.mqttv3.internal.nls.logcat", WebSocketReceiver.class.getName());
   private InputStream input;
   private Object lifecycle = new Object();
   private PipedOutputStream pipedOutputStream;
   private Thread receiverThread = null;
   private volatile boolean receiving;
   private boolean running = false;
   private boolean stopping = false;

   public WebSocketReceiver(InputStream var1, PipedInputStream var2) throws IOException {
      this.input = var1;
      PipedOutputStream var3 = new PipedOutputStream();
      this.pipedOutputStream = var3;
      var2.connect(var3);
   }

   private void closeOutputStream() {
      try {
         this.pipedOutputStream.close();
      } catch (IOException var2) {
      }

   }

   public boolean isReceiving() {
      return this.receiving;
   }

   public boolean isRunning() {
      return this.running;
   }

   public void run() {
      while(this.running && this.input != null) {
         label79: {
            boolean var10001;
            boolean var2;
            label72: {
               label71: {
                  try {
                     log.fine(CLASS_NAME, "run", "852");
                     if (this.input.available() > 0) {
                        break label71;
                     }
                  } catch (IOException var10) {
                     var10001 = false;
                     break label79;
                  }

                  var2 = false;
                  break label72;
               }

               var2 = true;
            }

            label80: {
               label81: {
                  WebSocketFrame var3;
                  try {
                     this.receiving = var2;
                     var3 = new WebSocketFrame(this.input);
                     if (var3.isCloseFlag()) {
                        break label81;
                     }
                  } catch (IOException var9) {
                     var10001 = false;
                     break label79;
                  }

                  int var1 = 0;

                  while(true) {
                     try {
                        if (var1 >= var3.getPayload().length) {
                           this.pipedOutputStream.flush();
                           break label80;
                        }
                     } catch (IOException var7) {
                        var10001 = false;
                        break label79;
                     }

                     try {
                        this.pipedOutputStream.write(var3.getPayload()[var1]);
                     } catch (IOException var6) {
                        var10001 = false;
                        break label79;
                     }

                     ++var1;
                  }
               }

               try {
                  if (this.stopping) {
                     break label80;
                  }
               } catch (IOException var8) {
                  var10001 = false;
                  break label79;
               }

               try {
                  IOException var11 = new IOException("Server sent a WebSocket Frame with the Stop OpCode");
                  throw var11;
               } catch (IOException var5) {
                  var10001 = false;
                  break label79;
               }
            }

            try {
               this.receiving = false;
               continue;
            } catch (IOException var4) {
               var10001 = false;
            }
         }

         this.stop();
      }

   }

   public void start(String var1) {
      log.fine(CLASS_NAME, "start", "855");
      Object var2 = this.lifecycle;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (!this.running) {
               this.running = true;
               Thread var3 = new Thread(this, var1);
               this.receiverThread = var3;
               var3.start();
            }
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var16 = var10000;

         try {
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public void stop() {
      boolean var1 = true;
      this.stopping = true;
      Object var2 = this.lifecycle;
      synchronized(var2){}

      label193: {
         Throwable var10000;
         boolean var10001;
         label194: {
            label186: {
               try {
                  log.fine(CLASS_NAME, "stop", "850");
                  if (this.running) {
                     this.running = false;
                     this.receiving = false;
                     this.closeOutputStream();
                     break label186;
                  }
               } catch (Throwable var19) {
                  var10000 = var19;
                  var10001 = false;
                  break label194;
               }

               var1 = false;
            }

            label178:
            try {
               break label193;
            } catch (Throwable var18) {
               var10000 = var18;
               var10001 = false;
               break label178;
            }
         }

         while(true) {
            Throwable var3 = var10000;

            try {
               throw var3;
            } catch (Throwable var17) {
               var10000 = var17;
               var10001 = false;
               continue;
            }
         }
      }

      if (var1 && !Thread.currentThread().equals(this.receiverThread)) {
         try {
            this.receiverThread.join();
         } catch (InterruptedException var16) {
         }
      }

      this.receiverThread = null;
      log.fine(CLASS_NAME, "stop", "851");
   }
}
