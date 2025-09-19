package com.tpln.webview;

import android.net.SSLCertificateSocketFactory;
import android.os.Build.VERSION;
import android.util.Log;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

public class TlsSniSocketFactory extends SSLSocketFactory {
   private final String TAG = "TlsSniSocketFactory";
   private HttpsURLConnection conn;
   HostnameVerifier hostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();

   public TlsSniSocketFactory(HttpsURLConnection var1) {
      this.conn = var1;
   }

   public Socket createSocket() throws IOException {
      return null;
   }

   public Socket createSocket(String var1, int var2) throws IOException, UnknownHostException {
      return null;
   }

   public Socket createSocket(String var1, int var2, InetAddress var3, int var4) throws IOException, UnknownHostException {
      return null;
   }

   public Socket createSocket(InetAddress var1, int var2) throws IOException {
      return null;
   }

   public Socket createSocket(InetAddress var1, int var2, InetAddress var3, int var4) throws IOException {
      return null;
   }

   public Socket createSocket(Socket var1, String var2, int var3, boolean var4) throws IOException {
      String var5 = this.conn.getRequestProperty("Host");
      if (var5 != null) {
         var2 = var5;
      }

      var5 = this.TAG;
      StringBuilder var6 = new StringBuilder();
      var6.append("customized createSocket. host: ");
      var6.append(var2);
      Log.i(var5, var6.toString());
      InetAddress var11 = var1.getInetAddress();
      if (var4) {
         var1.close();
      }

      SSLCertificateSocketFactory var13 = (SSLCertificateSocketFactory)SSLCertificateSocketFactory.getDefault(0);
      SSLSocket var8 = (SSLSocket)var13.createSocket(var11, var3);
      var8.setEnabledProtocols(var8.getSupportedProtocols());
      if (VERSION.SDK_INT >= 17) {
         Log.i(this.TAG, "Setting SNI hostname");
         var13.setHostname(var8, var2);
      } else {
         Log.d(this.TAG, "No documented SNI support on Android <4.2, trying with reflection");

         try {
            var8.getClass().getMethod("setHostname", String.class).invoke(var8, var2);
         } catch (Exception var7) {
            Log.w(this.TAG, "SNI not useable", var7);
         }
      }

      SSLSession var12 = var8.getSession();
      if (this.hostnameVerifier.verify(var2, var12)) {
         String var14 = this.TAG;
         StringBuilder var10 = new StringBuilder();
         var10.append("Established ");
         var10.append(var12.getProtocol());
         var10.append(" connection with ");
         var10.append(var12.getPeerHost());
         var10.append(" using ");
         var10.append(var12.getCipherSuite());
         Log.i(var14, var10.toString());
         return var8;
      } else {
         StringBuilder var9 = new StringBuilder();
         var9.append("Cannot verify hostname: ");
         var9.append(var2);
         throw new SSLPeerUnverifiedException(var9.toString());
      }
   }

   public String[] getDefaultCipherSuites() {
      return new String[0];
   }

   public String[] getSupportedCipherSuites() {
      return new String[0];
   }
}
