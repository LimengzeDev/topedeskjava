package org.eclipse.paho.client.mqttv3.internal;

import java.io.IOException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;

public class SSLNetworkModule extends TCPNetworkModule {
   private static final String CLASS_NAME = "org.eclipse.paho.client.mqttv3.internal.SSLNetworkModule";
   private static final Logger log = LoggerFactory.getLogger("org.eclipse.paho.client.mqttv3.internal.nls.logcat", SSLNetworkModule.class.getName());
   private String[] enabledCiphers;
   private int handshakeTimeoutSecs;
   private String host;
   private HostnameVerifier hostnameVerifier;
   private int port;

   public SSLNetworkModule(SSLSocketFactory var1, String var2, int var3, String var4) {
      super(var1, var2, var3, var4);
      this.host = var2;
      this.port = var3;
      log.setResourceName(var4);
   }

   public String[] getEnabledCiphers() {
      return this.enabledCiphers;
   }

   public HostnameVerifier getSSLHostnameVerifier() {
      return this.hostnameVerifier;
   }

   public String getServerURI() {
      StringBuilder var1 = new StringBuilder("ssl://");
      var1.append(this.host);
      var1.append(":");
      var1.append(this.port);
      return var1.toString();
   }

   public void setEnabledCiphers(String[] var1) {
      this.enabledCiphers = var1;
      if (this.socket != null && var1 != null) {
         if (log.isLoggable(5)) {
            String var3 = "";

            for(int var2 = 0; var2 < var1.length; ++var2) {
               String var4 = var3;
               StringBuilder var5;
               if (var2 > 0) {
                  var5 = new StringBuilder(String.valueOf(var3));
                  var5.append(",");
                  var4 = var5.toString();
               }

               var5 = new StringBuilder(String.valueOf(var4));
               var5.append(var1[var2]);
               var3 = var5.toString();
            }

            log.fine(CLASS_NAME, "setEnabledCiphers", "260", new Object[]{var3});
         }

         ((SSLSocket)this.socket).setEnabledCipherSuites(var1);
      }

   }

   public void setSSLHostnameVerifier(HostnameVerifier var1) {
      this.hostnameVerifier = var1;
   }

   public void setSSLhandshakeTimeout(int var1) {
      super.setConnectTimeout(var1);
      this.handshakeTimeoutSecs = var1;
   }

   public void start() throws IOException, MqttException {
      super.start();
      this.setEnabledCiphers(this.enabledCiphers);
      int var1 = this.socket.getSoTimeout();
      this.socket.setSoTimeout(this.handshakeTimeoutSecs * 1000);
      ((SSLSocket)this.socket).startHandshake();
      if (this.hostnameVerifier != null) {
         SSLSession var2 = ((SSLSocket)this.socket).getSession();
         this.hostnameVerifier.verify(this.host, var2);
      }

      this.socket.setSoTimeout(var1);
   }
}
