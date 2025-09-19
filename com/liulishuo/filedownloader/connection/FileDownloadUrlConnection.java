package com.liulishuo.filedownloader.connection;

import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.httpdns.HTTPDNSResult;
import com.alibaba.sdk.android.httpdns.HttpDns;
import com.alibaba.sdk.android.httpdns.HttpDnsService;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.liulishuo.filedownloader.KeysConfig;
import com.liulishuo.filedownloader.util.DownloadHelper;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import com.liulishuo.filedownloader.util.TlsSniSocketFactory;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

public class FileDownloadUrlConnection implements FileDownloadConnection {
   private HttpDnsService httpDnsService;
   protected URLConnection mConnection;

   public FileDownloadUrlConnection(String var1) throws IOException {
      this((String)var1, (Configuration)null);
   }

   public FileDownloadUrlConnection(String var1, Configuration var2) throws IOException {
      this(new URL(var1), var2);
   }

   public FileDownloadUrlConnection(URL var1, Configuration var2) throws IOException {
      HttpDnsService var3 = HttpDns.getService(DownloadHelper.application, KeysConfig.HTTP_DNS_APP_ID, KeysConfig.SECRET_KEY);
      ArrayList var4 = new ArrayList(Arrays.asList(var1.getHost()));
      if (var3 != null) {
         var3.setPreResolveHosts(var4);
      }

      String var7 = getHttpDnsIP(var3, var1, 0);
      StringBuilder var5 = new StringBuilder();
      var5.append("IP: ");
      var5.append(var7);
      var5.append("\t\thost: ");
      var5.append(var1.getHost());
      var5.append("\t\turl: ");
      var5.append(var1);
      Log.e("ContentValues", var5.toString());
      var5 = new StringBuilder();
      var5.append(var1.getProtocol());
      var5.append("://");
      var5.append(var1.getHost());
      var5.append(var1.getPath());
      String var6 = var5.toString();
      if (!TextUtils.isEmpty(var7)) {
         var5 = new StringBuilder();
         var5.append(var1.getProtocol());
         var5.append("://");
         var5.append(var7);
         var5.append(var1.getPath());
         var6 = var5.toString();
      }

      if (var2 != null && var2.proxy != null) {
         this.mConnection = (new URL(var6)).openConnection(var2.proxy);
      } else {
         this.mConnection = (new URL(var6)).openConnection();
      }

      URLConnection var8 = this.mConnection;
      if (var8 instanceof HttpURLConnection) {
         ((HttpURLConnection)var8).setInstanceFollowRedirects(false);
      }

      if (var2 != null) {
         if (var2.readTimeout != null) {
            this.mConnection.setReadTimeout(var2.readTimeout);
         }

         if (var2.connectTimeout != null) {
            this.mConnection.setConnectTimeout(var2.connectTimeout);
         }
      }

      this.mConnection.setRequestProperty("Host", var1.getHost());
      this.mConnection.setRequestProperty("X-Online-Host", var1.getHost());
      if (this.mConnection instanceof HttpsURLConnection) {
         this.mConnection = this.getHttpsURLConnection(var1.getHost(), var7);
      }

   }

   private static String getHttpDnsIP(HttpDnsService var0, URL var1, int var2) {
      if (HttpDnsCacheManager.getInstance().getCachedIp(var1.getHost()) != null) {
         return HttpDnsCacheManager.getInstance().getCachedIp(var1.getHost());
      } else {
         HTTPDNSResult var5 = var0.getHttpDnsResultForHostSync(var1.getHost(), RequestIpType.auto);
         Object var4 = null;
         String var3 = (String)var4;
         if (var5 != null) {
            var3 = (String)var4;
            if (var5.getIps() != null) {
               var3 = (String)var4;
               if (var5.getIps().length > 0) {
                  var3 = var5.getIps()[(new Random()).nextInt(var5.getIps().length)];
               }
            }
         }

         if (var3 != null) {
            HttpDnsCacheManager.getInstance().cacheHttpDnsIp(var1.getHost(), var3);
         }

         return var3 == null && var2 < 3 ? getHttpDnsIP(var0, var1, var2 + 1) : var3;
      }
   }

   private HttpsURLConnection getHttpsURLConnection(String var1, String var2) {
      HttpsURLConnection var3 = (HttpsURLConnection)this.mConnection;
      var3.setInstanceFollowRedirects(false);
      var3.setSSLSocketFactory(new TlsSniSocketFactory(var3));
      var3.setHostnameVerifier(new HostnameVerifier(this) {
         final FileDownloadUrlConnection this$0;

         {
            this.this$0 = var1;
         }

         public boolean verify(String var1, SSLSession var2) {
            return true;
         }
      });
      return var3;
   }

   public void addHeader(String var1, String var2) {
      this.mConnection.addRequestProperty(var1, var2);
   }

   public boolean dispatchAddResumeOffset(String var1, long var2) {
      return false;
   }

   public void ending() {
      try {
         this.mConnection.getInputStream().close();
      } catch (IOException var2) {
      }

   }

   public void execute() throws IOException {
      this.mConnection.connect();
   }

   public InputStream getInputStream() throws IOException {
      return this.mConnection.getInputStream();
   }

   public Map<String, List<String>> getRequestHeaderFields() {
      return this.mConnection.getRequestProperties();
   }

   public int getResponseCode() throws IOException {
      URLConnection var1 = this.mConnection;
      return var1 instanceof HttpURLConnection ? ((HttpURLConnection)var1).getResponseCode() : 0;
   }

   public String getResponseHeaderField(String var1) {
      return this.mConnection.getHeaderField(var1);
   }

   public Map<String, List<String>> getResponseHeaderFields() {
      return this.mConnection.getHeaderFields();
   }

   public boolean setRequestMethod(String var1) throws ProtocolException {
      URLConnection var2 = this.mConnection;
      if (var2 instanceof HttpURLConnection) {
         ((HttpURLConnection)var2).setRequestMethod(var1);
         return true;
      } else {
         return false;
      }
   }

   public static class Configuration {
      private Integer connectTimeout;
      private Proxy proxy;
      private Integer readTimeout;

      public Configuration connectTimeout(int var1) {
         this.connectTimeout = var1;
         return this;
      }

      public Configuration proxy(Proxy var1) {
         this.proxy = var1;
         return this;
      }

      public Configuration readTimeout(int var1) {
         this.readTimeout = var1;
         return this;
      }
   }

   public static class Creator implements FileDownloadHelper.ConnectionCreator {
      private final Configuration mConfiguration;

      public Creator() {
         this((Configuration)null);
      }

      public Creator(Configuration var1) {
         this.mConfiguration = var1;
      }

      public FileDownloadConnection create(String var1) throws IOException {
         return new FileDownloadUrlConnection(var1, this.mConfiguration);
      }

      FileDownloadConnection create(URL var1) throws IOException {
         return new FileDownloadUrlConnection(var1, this.mConfiguration);
      }
   }

   class InsecureHostnameVerifier implements HostnameVerifier {
      final FileDownloadUrlConnection this$0;

      InsecureHostnameVerifier(FileDownloadUrlConnection var1) {
         this.this$0 = var1;
      }

      public boolean verify(String var1, SSLSession var2) {
         return false;
      }
   }
}
