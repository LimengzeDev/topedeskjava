package com.bumptech.glide.integration.okhttp3;

import android.util.Log;
import com.bumptech.glide.integration.okhttp3.dns.GlideContextHelper;
import com.bumptech.glide.integration.okhttp3.dns.OkHttpDns;
import com.bumptech.glide.integration.okhttp3.dns.TrustAllManager;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import java.io.InputStream;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import okhttp3.Call;
import okhttp3.ConnectionSpec;
import okhttp3.OkHttpClient;

public class OkHttpUrlLoader implements ModelLoader<GlideUrl, InputStream> {
   private final Call.Factory client;

   public OkHttpUrlLoader(Call.Factory var1) {
      this.client = var1;
   }

   public ModelLoader.LoadData<InputStream> buildLoadData(GlideUrl var1, int var2, int var3, Options var4) {
      return new ModelLoader.LoadData(var1, new OkHttpStreamFetcher(this.client, var1));
   }

   public boolean handles(GlideUrl var1) {
      return true;
   }

   public static class Factory implements ModelLoaderFactory<GlideUrl, InputStream> {
      private static volatile Call.Factory internalClient;
      private final Call.Factory client;

      public Factory() {
         this(getInternalClient());
      }

      public Factory(Call.Factory var1) {
         this.client = var1;
      }

      private static SSLSocketFactory createTrustAllSSLFactory(TrustManager var0) {
         Object var1 = null;

         SSLSocketFactory var5;
         try {
            SSLContext var3 = SSLContext.getInstance("TLS");
            SecureRandom var2 = new SecureRandom();
            var3.init((KeyManager[])null, new TrustManager[]{var0}, var2);
            var5 = var3.getSocketFactory();
         } catch (Exception var4) {
            var4.printStackTrace();
            var5 = (SSLSocketFactory)var1;
         }

         return var5;
      }

      private static Call.Factory getInternalClient() {
         if (internalClient == null) {
            Class var0 = Factory.class;
            synchronized(var0){}

            Throwable var10000;
            boolean var10001;
            label144: {
               try {
                  Log.d("tp-glide", "OkHttpUrlLoader - getInternalClient");
                  if (internalClient == null) {
                     TrustAllManager var2 = new TrustAllManager();
                     OkHttpClient var1 = new OkHttpClient();
                     internalClient = var1.newBuilder().dns(OkHttpDns.Companion.getInstance(GlideContextHelper.application.getApplicationContext())).hostnameVerifier(OkHttpUrlLoader$Factory$$ExternalSyntheticLambda0.INSTANCE).sslSocketFactory(createTrustAllSSLFactory(var2), var2).connectTimeout(15L, TimeUnit.SECONDS).readTimeout(15L, TimeUnit.SECONDS).writeTimeout(15L, TimeUnit.SECONDS).connectionSpecs(Arrays.asList(ConnectionSpec.MODERN_TLS, ConnectionSpec.CLEARTEXT)).retryOnConnectionFailure(true).build();
                  }
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label144;
               }

               label141:
               try {
                  return internalClient;
               } catch (Throwable var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label141;
               }
            }

            while(true) {
               Throwable var15 = var10000;

               try {
                  throw var15;
               } catch (Throwable var12) {
                  var10000 = var12;
                  var10001 = false;
                  continue;
               }
            }
         } else {
            return internalClient;
         }
      }

      // $FF: synthetic method
      static boolean lambda$getInternalClient$0(String var0, SSLSession var1) {
         return true;
      }

      public ModelLoader<GlideUrl, InputStream> build(MultiModelLoaderFactory var1) {
         return new OkHttpUrlLoader(this.client);
      }

      public void teardown() {
      }
   }
}
