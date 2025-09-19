package com.bumptech.glide.load.data.dns;

import android.util.Log;
import com.bumptech.glide.integration.okhttp3.dns.GlideContextHelper;
import com.bumptech.glide.integration.okhttp3.dns.OkHttpDns;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.ProtocolException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

public class DnsHttpURLConnection extends HttpURLConnection {
   private static final String TAG = "DnsHttpURLConnection";
   private HttpURLConnection delegate;

   protected DnsHttpURLConnection(URL var1, String var2) throws IOException {
      super(var1);
      String var3 = var1.getHost();

      UnknownHostException var10000;
      label48: {
         List var4;
         StringBuilder var5;
         boolean var10001;
         Iterator var20;
         try {
            var4 = OkHttpDns.Companion.getInstance(GlideContextHelper.application.getApplicationContext()).lookup(var3);
            StringBuilder var6 = new StringBuilder();
            var6.append("解析到的主机 ");
            var6.append(var3);
            var6.append(" 的 IP 地址: ");
            var5 = new StringBuilder(var6.toString());
            var20 = var4.iterator();
         } catch (UnknownHostException var8) {
            var10000 = var8;
            var10001 = false;
            break label48;
         }

         while(true) {
            try {
               if (!var20.hasNext()) {
                  break;
               }

               var5.append(((InetAddress)var20.next()).getHostAddress());
               var5.append(", ");
            } catch (UnknownHostException var10) {
               var10000 = var10;
               var10001 = false;
               break label48;
            }
         }

         StringBuilder var12;
         try {
            Log.d("DnsHttpURLConnection", var5.toString());
            if (var4.size() > 0) {
               URL var19 = new URL(var1.getProtocol(), ((InetAddress)var4.get(0)).getHostAddress(), var1.getPort(), var1.getFile());
               var12 = new StringBuilder();
               var12.append("解析后的 URL: ");
               var12.append(var19);
               Log.d("DnsHttpURLConnection", var12.toString());
               HttpURLConnection var14 = (HttpURLConnection)var19.openConnection();
               this.delegate = var14;
               var14.setUseCaches(false);
               this.delegate.setDoInput(true);
               this.delegate.setInstanceFollowRedirects(false);
               this.delegate.setRequestProperty("Host", var2);
               this.delegate.setRequestProperty("X-Online-Host", var2);
               if (this.delegate instanceof HttpsURLConnection) {
                  TlsSniSocketFactory var15 = new TlsSniSocketFactory(var2);
                  ((HttpsURLConnection)this.delegate).setSSLSocketFactory(var15);
                  HttpsURLConnection var18 = (HttpsURLConnection)this.delegate;
                  HostnameVerifier var17 = new HostnameVerifier(this) {
                     final DnsHttpURLConnection this$0;

                     {
                        this.this$0 = var1;
                     }

                     public boolean verify(String var1, SSLSession var2) {
                        return true;
                     }
                  };
                  var18.setHostnameVerifier(var17);
               }

               return;
            }
         } catch (UnknownHostException var9) {
            var10000 = var9;
            var10001 = false;
            break label48;
         }

         try {
            var12 = new StringBuilder();
            var12.append("无法解析主机: ");
            var12.append(var3);
            UnknownHostException var16 = new UnknownHostException(var12.toString());
            throw var16;
         } catch (UnknownHostException var7) {
            var10000 = var7;
            var10001 = false;
         }
      }

      UnknownHostException var11 = var10000;
      StringBuilder var13 = new StringBuilder();
      var13.append("解析主机失败: ");
      var13.append(var3);
      Log.e("DnsHttpURLConnection", var13.toString(), var11);
      var13 = new StringBuilder();
      var13.append("解析主机失败: ");
      var13.append(var3);
      throw new IOException(var13.toString(), var11);
   }

   public void addRequestProperty(String var1, String var2) {
      HttpURLConnection var3 = this.delegate;
      if (var3 != null) {
         var3.addRequestProperty(var1, var2);
      }

   }

   public void connect() throws IOException {
      HttpURLConnection var1 = this.delegate;
      if (var1 != null) {
         var1.connect();
      }

   }

   public void disconnect() {
      HttpURLConnection var1 = this.delegate;
      if (var1 != null) {
         var1.disconnect();
      }

   }

   public boolean getAllowUserInteraction() {
      HttpURLConnection var2 = this.delegate;
      boolean var1;
      if (var2 != null && var2.getAllowUserInteraction()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public int getConnectTimeout() {
      HttpURLConnection var2 = this.delegate;
      int var1;
      if (var2 != null) {
         var1 = var2.getConnectTimeout();
      } else {
         var1 = -1;
      }

      return var1;
   }

   public boolean getDefaultUseCaches() {
      HttpURLConnection var2 = this.delegate;
      boolean var1;
      if (var2 != null && var2.getDefaultUseCaches()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean getDoInput() {
      HttpURLConnection var2 = this.delegate;
      boolean var1;
      if (var2 != null && var2.getDoInput()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean getDoOutput() {
      HttpURLConnection var2 = this.delegate;
      boolean var1;
      if (var2 != null && var2.getDoOutput()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public String getHeaderField(String var1) {
      HttpURLConnection var2 = this.delegate;
      if (var2 != null) {
         var1 = var2.getHeaderField(var1);
      } else {
         var1 = null;
      }

      return var1;
   }

   public Map<String, List<String>> getHeaderFields() {
      HttpURLConnection var1 = this.delegate;
      Map var2;
      if (var1 != null) {
         var2 = var1.getHeaderFields();
      } else {
         var2 = null;
      }

      return var2;
   }

   public long getIfModifiedSince() {
      HttpURLConnection var3 = this.delegate;
      long var1;
      if (var3 != null) {
         var1 = var3.getIfModifiedSince();
      } else {
         var1 = -1L;
      }

      return var1;
   }

   public InputStream getInputStream() throws IOException {
      HttpURLConnection var1 = this.delegate;
      InputStream var2;
      if (var1 != null) {
         var2 = var1.getInputStream();
      } else {
         var2 = null;
      }

      return var2;
   }

   public boolean getInstanceFollowRedirects() {
      HttpURLConnection var2 = this.delegate;
      boolean var1;
      if (var2 != null && var2.getInstanceFollowRedirects()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public OutputStream getOutputStream() throws IOException {
      HttpURLConnection var1 = this.delegate;
      OutputStream var2;
      if (var1 != null) {
         var2 = var1.getOutputStream();
      } else {
         var2 = null;
      }

      return var2;
   }

   public int getReadTimeout() {
      HttpURLConnection var2 = this.delegate;
      int var1;
      if (var2 != null) {
         var1 = var2.getReadTimeout();
      } else {
         var1 = -1;
      }

      return var1;
   }

   public String getRequestMethod() {
      HttpURLConnection var1 = this.delegate;
      String var2;
      if (var1 != null) {
         var2 = var1.getRequestMethod();
      } else {
         var2 = null;
      }

      return var2;
   }

   public Map<String, List<String>> getRequestProperties() {
      HttpURLConnection var1 = this.delegate;
      Map var2;
      if (var1 != null) {
         var2 = var1.getRequestProperties();
      } else {
         var2 = null;
      }

      return var2;
   }

   public String getRequestProperty(String var1) {
      HttpURLConnection var2 = this.delegate;
      if (var2 != null) {
         var1 = var2.getRequestProperty(var1);
      } else {
         var1 = null;
      }

      return var1;
   }

   public int getResponseCode() throws IOException {
      HttpURLConnection var2 = this.delegate;
      int var1;
      if (var2 != null) {
         var1 = var2.getResponseCode();
      } else {
         var1 = -1;
      }

      return var1;
   }

   public String getResponseMessage() throws IOException {
      HttpURLConnection var1 = this.delegate;
      String var2;
      if (var1 != null) {
         var2 = var1.getResponseMessage();
      } else {
         var2 = null;
      }

      return var2;
   }

   public boolean getUseCaches() {
      HttpURLConnection var2 = this.delegate;
      boolean var1;
      if (var2 != null && var2.getUseCaches()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void setAllowUserInteraction(boolean var1) {
      HttpURLConnection var2 = this.delegate;
      if (var2 != null) {
         var2.setAllowUserInteraction(var1);
      }

   }

   public void setChunkedStreamingMode(int var1) {
      HttpURLConnection var2 = this.delegate;
      if (var2 != null) {
         var2.setChunkedStreamingMode(var1);
      }

   }

   public void setConnectTimeout(int var1) {
      HttpURLConnection var2 = this.delegate;
      if (var2 != null) {
         var2.setConnectTimeout(var1);
      }

   }

   public void setDefaultUseCaches(boolean var1) {
      HttpURLConnection var2 = this.delegate;
      if (var2 != null) {
         var2.setDefaultUseCaches(var1);
      }

   }

   public void setDoInput(boolean var1) {
      HttpURLConnection var2 = this.delegate;
      if (var2 != null) {
         var2.setDoInput(var1);
      }

   }

   public void setDoOutput(boolean var1) {
      HttpURLConnection var2 = this.delegate;
      if (var2 != null) {
         var2.setDoOutput(var1);
      }

   }

   public void setFixedLengthStreamingMode(int var1) {
      HttpURLConnection var2 = this.delegate;
      if (var2 != null) {
         var2.setFixedLengthStreamingMode(var1);
      }

   }

   public void setFixedLengthStreamingMode(long var1) {
      HttpURLConnection var3 = this.delegate;
      if (var3 != null) {
         var3.setFixedLengthStreamingMode(var1);
      }

   }

   public void setIfModifiedSince(long var1) {
      HttpURLConnection var3 = this.delegate;
      if (var3 != null) {
         var3.setIfModifiedSince(var1);
      }

   }

   public void setInstanceFollowRedirects(boolean var1) {
      HttpURLConnection var2 = this.delegate;
      if (var2 != null) {
         var2.setInstanceFollowRedirects(var1);
      }

   }

   public void setReadTimeout(int var1) {
      HttpURLConnection var2 = this.delegate;
      if (var2 != null) {
         var2.setReadTimeout(var1);
      }

   }

   public void setRequestMethod(String var1) throws ProtocolException {
      HttpURLConnection var2 = this.delegate;
      if (var2 != null) {
         var2.setRequestMethod(var1);
      }

   }

   public void setRequestProperty(String var1, String var2) {
      HttpURLConnection var3 = this.delegate;
      if (var3 != null) {
         var3.setRequestProperty(var1, var2);
      }

   }

   public void setUseCaches(boolean var1) {
      HttpURLConnection var2 = this.delegate;
      if (var2 != null) {
         var2.setUseCaches(var1);
      }

   }

   public boolean usingProxy() {
      HttpURLConnection var2 = this.delegate;
      boolean var1;
      if (var2 != null && var2.usingProxy()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
