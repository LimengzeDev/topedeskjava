package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.internal.ClientState;
import org.eclipse.paho.client.mqttv3.internal.ExceptionHelper;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;

public class MqttInputStream extends InputStream {
   private static final String CLASS_NAME = "org.eclipse.paho.client.mqttv3.internal.wire.MqttInputStream";
   private static final Logger log = LoggerFactory.getLogger("org.eclipse.paho.client.mqttv3.internal.nls.logcat", MqttInputStream.class.getName());
   private ByteArrayOutputStream bais;
   private ClientState clientState = null;
   private DataInputStream in;
   private byte[] packet;
   private long packetLen;
   private long remLen;

   public MqttInputStream(ClientState var1, InputStream var2) {
      this.clientState = var1;
      this.in = new DataInputStream(var2);
      this.bais = new ByteArrayOutputStream();
      this.remLen = -1L;
   }

   private void readFully() throws IOException {
      int var4 = this.bais.size();
      long var6 = this.packetLen;
      int var2 = (int)var6;
      int var3 = (int)(this.remLen - var6);
      if (var3 < 0) {
         throw new IndexOutOfBoundsException();
      } else {
         int var5;
         for(int var1 = 0; var1 < var3; var1 += var5) {
            try {
               var5 = this.in.read(this.packet, var4 + var2 + var1, var3 - var1);
            } catch (SocketTimeoutException var9) {
               this.packetLen += (long)var1;
               throw var9;
            }

            this.clientState.notifyReceivedBytes(var5);
            if (var5 < 0) {
               throw new EOFException();
            }
         }

      }
   }

   public int available() throws IOException {
      return this.in.available();
   }

   public void close() throws IOException {
      this.in.close();
   }

   public int read() throws IOException {
      return this.in.read();
   }

   public MqttWireMessage readMqttWireMessage() throws IOException, MqttException {
      Object var5 = null;
      MqttWireMessage var4 = null;
      MqttWireMessage var3 = (MqttWireMessage)var5;

      label151: {
         boolean var10001;
         label152: {
            try {
               if (this.remLen >= 0L) {
                  break label152;
               }
            } catch (SocketTimeoutException var22) {
               var10001 = false;
               break label151;
            }

            var3 = (MqttWireMessage)var5;

            try {
               this.bais.reset();
            } catch (SocketTimeoutException var21) {
               var10001 = false;
               break label151;
            }

            var3 = (MqttWireMessage)var5;

            byte var2;
            try {
               var2 = this.in.readByte();
            } catch (SocketTimeoutException var20) {
               var10001 = false;
               break label151;
            }

            var3 = (MqttWireMessage)var5;

            try {
               this.clientState.notifyReceivedBytes(1);
            } catch (SocketTimeoutException var19) {
               var10001 = false;
               break label151;
            }

            byte var1 = (byte)(var2 >>> 4 & 15);
            if (var1 < 1 || var1 > 14) {
               var3 = (MqttWireMessage)var5;

               try {
                  throw ExceptionHelper.createMqttException(32108);
               } catch (SocketTimeoutException var6) {
                  var10001 = false;
                  break label151;
               }
            }

            var3 = (MqttWireMessage)var5;

            try {
               this.remLen = MqttWireMessage.readMBI(this.in).getValue();
            } catch (SocketTimeoutException var18) {
               var10001 = false;
               break label151;
            }

            var3 = (MqttWireMessage)var5;

            try {
               this.bais.write(var2);
            } catch (SocketTimeoutException var17) {
               var10001 = false;
               break label151;
            }

            var3 = (MqttWireMessage)var5;

            try {
               this.bais.write(MqttWireMessage.encodeMBI(this.remLen));
            } catch (SocketTimeoutException var16) {
               var10001 = false;
               break label151;
            }

            var3 = (MqttWireMessage)var5;

            try {
               this.packet = new byte[(int)((long)this.bais.size() + this.remLen)];
            } catch (SocketTimeoutException var15) {
               var10001 = false;
               break label151;
            }

            var3 = (MqttWireMessage)var5;

            try {
               this.packetLen = 0L;
            } catch (SocketTimeoutException var14) {
               var10001 = false;
               break label151;
            }
         }

         var3 = (MqttWireMessage)var5;

         try {
            if (this.remLen < 0L) {
               return var4;
            }
         } catch (SocketTimeoutException var13) {
            var10001 = false;
            break label151;
         }

         var3 = (MqttWireMessage)var5;

         try {
            this.readFully();
         } catch (SocketTimeoutException var12) {
            var10001 = false;
            break label151;
         }

         var3 = (MqttWireMessage)var5;

         try {
            this.remLen = -1L;
         } catch (SocketTimeoutException var11) {
            var10001 = false;
            break label151;
         }

         var3 = (MqttWireMessage)var5;

         byte[] var23;
         try {
            var23 = this.bais.toByteArray();
         } catch (SocketTimeoutException var10) {
            var10001 = false;
            break label151;
         }

         var3 = (MqttWireMessage)var5;

         try {
            System.arraycopy(var23, 0, this.packet, 0, var23.length);
         } catch (SocketTimeoutException var9) {
            var10001 = false;
            break label151;
         }

         var3 = (MqttWireMessage)var5;

         try {
            var4 = MqttWireMessage.createWireMessage(this.packet);
         } catch (SocketTimeoutException var8) {
            var10001 = false;
            break label151;
         }

         var3 = var4;

         try {
            log.fine(CLASS_NAME, "readMqttWireMessage", "501", new Object[]{var4});
            return var4;
         } catch (SocketTimeoutException var7) {
            var10001 = false;
         }
      }

      var4 = var3;
      return var4;
   }
}
