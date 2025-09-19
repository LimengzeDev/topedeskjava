package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.internal.ClientState;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;

public class MqttOutputStream extends OutputStream {
   private static final String CLASS_NAME = "org.eclipse.paho.client.mqttv3.internal.wire.MqttOutputStream";
   private static final Logger log = LoggerFactory.getLogger("org.eclipse.paho.client.mqttv3.internal.nls.logcat", MqttOutputStream.class.getName());
   private ClientState clientState = null;
   private BufferedOutputStream out;

   public MqttOutputStream(ClientState var1, OutputStream var2) {
      this.clientState = var1;
      this.out = new BufferedOutputStream(var2);
   }

   public void close() throws IOException {
      this.out.close();
   }

   public void flush() throws IOException {
      this.out.flush();
   }

   public void write(int var1) throws IOException {
      this.out.write(var1);
   }

   public void write(MqttWireMessage var1) throws IOException, MqttException {
      byte[] var5 = var1.getHeader();
      byte[] var4 = var1.getPayload();
      this.out.write(var5, 0, var5.length);
      this.clientState.notifySentBytes(var5.length);
      int var2 = 0;

      while(var2 < var4.length) {
         int var3 = Math.min(1024, var4.length - var2);
         this.out.write(var4, var2, var3);
         var2 += 1024;
         this.clientState.notifySentBytes(var3);
      }

      log.fine(CLASS_NAME, "write", "529", new Object[]{var1});
   }

   public void write(byte[] var1) throws IOException {
      this.out.write(var1);
      this.clientState.notifySentBytes(var1.length);
   }

   public void write(byte[] var1, int var2, int var3) throws IOException {
      this.out.write(var1, var2, var3);
      this.clientState.notifySentBytes(var3);
   }
}
