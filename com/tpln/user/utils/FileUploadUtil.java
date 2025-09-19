package com.tpln.user.utils;

import com.tpln.core.utils.AppManagerKt;
import java.io.File;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.apache.http.conn.ssl.AllowAllHostnameVerifier;

@Metadata(
   d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001 B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\n\u001a\u00020\u000bH\u0002J2\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u001d2\u0006\u0010\u001e\u001a\u00020\u001fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000¨\u0006!"},
   d2 = {"Lcom/tpln/user/utils/FileUploadUtil;", "", "()V", "client", "Lokhttp3/OkHttpClient;", "connectTimeout", "", "logEnable", "", "readTimeout", "trustAllManager", "Lcom/tpln/user/utils/FileUploadUtil$TrustAllManager;", "getTrustAllManager", "()Lcom/tpln/user/utils/FileUploadUtil$TrustAllManager;", "uploadQaUrl", "", "getUploadQaUrl", "()Ljava/lang/String;", "uploadUrl", "getUploadUrl", "writeTimeout", "createTrustAllSSLFactory", "Ljavax/net/ssl/SSLSocketFactory;", "uploadFileWithParams", "", "url", "file", "Ljava/io/File;", "params", "", "callback", "Lokhttp3/Callback;", "TrustAllManager", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class FileUploadUtil {
   public static final FileUploadUtil INSTANCE;
   private static final OkHttpClient client;
   private static final long connectTimeout;
   private static final boolean logEnable;
   private static final long readTimeout;
   private static final TrustAllManager trustAllManager;
   private static final String uploadQaUrl;
   private static final String uploadUrl;
   private static final long writeTimeout;

   static {
      FileUploadUtil var4 = new FileUploadUtil();
      INSTANCE = var4;
      uploadUrl = "https://g-gateway.tope365.com/tope-jacoco/cov/upload/file";
      uploadQaUrl = "http://qa-g-gateway.tope365.com/tope-jacoco/cov/upload/file";
      connectTimeout = 300L;
      readTimeout = 300L;
      writeTimeout = 300L;
      int var0 = AppManagerKt.getMetaDataByInt("LOG_ENABLE");
      boolean var1 = true;
      if (var0 != 1) {
         var1 = false;
      }

      logEnable = var1;
      TrustAllManager var2 = new TrustAllManager();
      trustAllManager = var2;
      OkHttpClient.Builder var3 = (new OkHttpClient.Builder()).hostnameVerifier((HostnameVerifier)(new AllowAllHostnameVerifier()));
      SSLSocketFactory var5 = var4.createTrustAllSSLFactory(var2);
      Intrinsics.checkNotNull(var5);
      client = var3.sslSocketFactory(var5, (X509TrustManager)var2).connectTimeout(300L, TimeUnit.SECONDS).readTimeout(300L, TimeUnit.SECONDS).writeTimeout(300L, TimeUnit.SECONDS).build();
   }

   private FileUploadUtil() {
   }

   private final SSLSocketFactory createTrustAllSSLFactory(TrustAllManager var1) {
      Object var3 = null;

      Exception var10000;
      SSLSocketFactory var2;
      label28: {
         boolean var10001;
         SSLContext var4;
         try {
            var4 = SSLContext.getInstance("SSL");
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label28;
         }

         var2 = (SSLSocketFactory)var3;
         if (var4 == null) {
            return var2;
         }

         try {
            TrustManager var8 = (TrustManager)var1;
            SecureRandom var9 = new SecureRandom();
            var4.init((KeyManager[])null, new TrustManager[]{var8}, var9);
            var2 = var4.getSocketFactory();
            return var2;
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
         }
      }

      Exception var7 = var10000;
      var7.printStackTrace();
      var2 = (SSLSocketFactory)var3;
      return var2;
   }

   public final TrustAllManager getTrustAllManager() {
      return trustAllManager;
   }

   public final String getUploadQaUrl() {
      return uploadQaUrl;
   }

   public final String getUploadUrl() {
      return uploadUrl;
   }

   public final void uploadFileWithParams(String var1, File var2, Map<String, String> var3, Callback var4) {
      Intrinsics.checkNotNullParameter(var1, "url");
      Intrinsics.checkNotNullParameter(var2, "file");
      Intrinsics.checkNotNullParameter(var3, "params");
      Intrinsics.checkNotNullParameter(var4, "callback");
      MediaType var5 = MediaType.Companion.parse("application/octet-stream");
      MultipartBody.Builder var8 = (new MultipartBody.Builder((String)null, 1, (DefaultConstructorMarker)null)).setType(MultipartBody.FORM).addFormDataPart("file", var2.getName(), RequestBody.Companion.create(var5, var2));
      Iterator var6 = var3.entrySet().iterator();

      while(var6.hasNext()) {
         Map.Entry var9 = (Map.Entry)var6.next();
         var8.addFormDataPart((String)var9.getKey(), (String)var9.getValue());
      }

      Request var7 = (new Request.Builder()).url(var1).header("Content-Type", "application/x-www-form-urlencoded").post((RequestBody)var8.build()).build();
      client.newCall(var7).enqueue(var4);
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J#\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0017¢\u0006\u0002\u0010\nJ#\u0010\u000b\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0017¢\u0006\u0002\u0010\nJ\u0015\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0016¢\u0006\u0002\u0010\r¨\u0006\u000e"},
      d2 = {"Lcom/tpln/user/utils/FileUploadUtil$TrustAllManager;", "Ljavax/net/ssl/X509TrustManager;", "()V", "checkClientTrusted", "", "chain", "", "Ljava/security/cert/X509Certificate;", "authType", "", "([Ljava/security/cert/X509Certificate;Ljava/lang/String;)V", "checkServerTrusted", "getAcceptedIssuers", "()[Ljava/security/cert/X509Certificate;", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class TrustAllManager implements X509TrustManager {
      public void checkClientTrusted(X509Certificate[] var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "chain");
         Intrinsics.checkNotNullParameter(var2, "authType");
      }

      public void checkServerTrusted(X509Certificate[] var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "chain");
         Intrinsics.checkNotNullParameter(var2, "authType");
      }

      public X509Certificate[] getAcceptedIssuers() {
         return new X509Certificate[0];
      }
   }
}
