package org.eclipse.paho.client.mqttv3.internal.websocket;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PipedInputStream;
import java.nio.ByteBuffer;
import javax.net.ssl.SSLSocketFactory;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.internal.SSLNetworkModule;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;

public class WebSocketSecureNetworkModule extends SSLNetworkModule {
   private static final String CLASS_NAME = "org.eclipse.paho.client.mqttv3.internal.websocket.WebSocketSecureNetworkModule";
   private static final Logger log = LoggerFactory.getLogger("org.eclipse.paho.client.mqttv3.internal.nls.logcat", WebSocketSecureNetworkModule.class.getName());
   private String host;
   private ByteArrayOutputStream outputStream = new ExtendedByteArrayOutputStream(this);
   private PipedInputStream pipedInputStream;
   private int port;
   ByteBuffer recievedPayload;
   private String uri;
   private WebSocketReceiver webSocketReceiver;

   public WebSocketSecureNetworkModule(SSLSocketFactory var1, String var2, String var3, int var4, String var5) {
      super(var1, var3, var4, var5);
      this.uri = var2;
      this.host = var3;
      this.port = var4;
      this.pipedInputStream = new PipedInputStream();
      log.setResourceName(var5);
   }

   public InputStream getInputStream() throws IOException {
      return this.pipedInputStream;
   }

   public OutputStream getOutputStream() throws IOException {
      return this.outputStream;
   }

   public String getServerURI() {
      StringBuilder var1 = new StringBuilder("wss://");
      var1.append(this.host);
      var1.append(":");
      var1.append(this.port);
      return var1.toString();
   }

   InputStream getSocketInputStream() throws IOException {
      return super.getInputStream();
   }

   OutputStream getSocketOutputStream() throws IOException {
      return super.getOutputStream();
   }

   public void start() throws IOException, MqttException {
      super.start();
      (new WebSocketHandshake(super.getInputStream(), super.getOutputStream(), this.uri, this.host, this.port)).execute();
      WebSocketReceiver var1 = new WebSocketReceiver(this.getSocketInputStream(), this.pipedInputStream);
      this.webSocketReceiver = var1;
      var1.start("WssSocketReceiver");
   }

   public void stop() throws IOException {
      byte[] var1 = (new WebSocketFrame((byte)8, true, "1000".getBytes())).encodeFrame();
      this.getSocketOutputStream().write(var1);
      this.getSocketOutputStream().flush();
      WebSocketReceiver var2 = this.webSocketReceiver;
      if (var2 != null) {
         var2.stop();
      }

      super.stop();
   }
}
