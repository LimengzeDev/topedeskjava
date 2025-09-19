package org.eclipse.paho.client.mqttv3.internal;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Socket;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;

public class TCPNetworkModule implements NetworkModule {
   private static final String CLASS_NAME = "org.eclipse.paho.client.mqttv3.internal.TCPNetworkModule";
   private static final Logger log = LoggerFactory.getLogger("org.eclipse.paho.client.mqttv3.internal.nls.logcat", TCPNetworkModule.class.getName());
   private int conTimeout;
   private SocketFactory factory;
   private String host;
   private int port;
   protected Socket socket;

   public TCPNetworkModule(SocketFactory var1, String var2, int var3, String var4) {
      log.setResourceName(var4);
      this.factory = var1;
      this.host = var2;
      this.port = var3;
   }

   public InputStream getInputStream() throws IOException {
      return this.socket.getInputStream();
   }

   public OutputStream getOutputStream() throws IOException {
      return this.socket.getOutputStream();
   }

   public String getServerURI() {
      StringBuilder var1 = new StringBuilder("tcp://");
      var1.append(this.host);
      var1.append(":");
      var1.append(this.port);
      return var1.toString();
   }

   public void setConnectTimeout(int var1) {
      this.conTimeout = var1;
   }

   public void start() throws IOException, MqttException {
      try {
         Logger var4 = log;
         String var1 = CLASS_NAME;
         String var3 = this.host;
         Integer var5 = new Integer(this.port);
         Long var2 = new Long((long)(this.conTimeout * 1000));
         var4.fine(var1, "start", "252", new Object[]{var3, var5, var2});
         InetSocketAddress var7 = new InetSocketAddress(this.host, this.port);
         SocketFactory var8 = this.factory;
         Socket var9;
         if (var8 instanceof SSLSocketFactory) {
            var9 = new Socket();
            var9.connect(var7, this.conTimeout * 1000);
            this.socket = ((SSLSocketFactory)this.factory).createSocket(var9, this.host, this.port, true);
         } else {
            var9 = var8.createSocket();
            this.socket = var9;
            var9.connect(var7, this.conTimeout * 1000);
         }

      } catch (ConnectException var6) {
         log.fine(CLASS_NAME, "start", "250", (Object[])null, var6);
         throw new MqttException(32103, var6);
      }
   }

   public void stop() throws IOException {
      Socket var1 = this.socket;
      if (var1 != null) {
         var1.shutdownInput();
         this.socket.close();
      }

   }
}
