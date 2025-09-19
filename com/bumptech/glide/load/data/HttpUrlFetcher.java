package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.dns.DnsHttpUrlConnectionFactory;
import com.bumptech.glide.load.data.dns.HttpUrlConnectionFactory;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.bumptech.glide.util.LogTime;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import java.util.Map;

public class HttpUrlFetcher implements DataFetcher<InputStream> {
   private static final HttpUrlConnectionFactory DEFAULT_CONNECTION_FACTORY = new DnsHttpUrlConnectionFactory();
   static final int INVALID_STATUS_CODE = -1;
   private static final int MAXIMUM_REDIRECTS = 5;
   static final String REDIRECT_HEADER_FIELD = "Location";
   private static final String TAG = "HttpUrlFetcher";
   private final HttpUrlConnectionFactory connectionFactory;
   private final GlideUrl glideUrl;
   private volatile boolean isCancelled;
   private InputStream stream;
   private final int timeout;
   private HttpURLConnection urlConnection;

   public HttpUrlFetcher(GlideUrl var1, int var2) {
      this(var1, var2, DEFAULT_CONNECTION_FACTORY);
   }

   HttpUrlFetcher(GlideUrl var1, int var2, HttpUrlConnectionFactory var3) {
      this.glideUrl = var1;
      this.timeout = var2;
      this.connectionFactory = var3;
   }

   private HttpURLConnection buildAndConfigureConnection(URL var1, String var2, Map<String, String> var3) throws HttpException {
      HttpURLConnection var5;
      try {
         var5 = (HttpURLConnection)var1.openConnection();
      } catch (IOException var4) {
         throw new HttpException("URL.openConnection threw", 0, var4);
      }

      Iterator var7 = var3.entrySet().iterator();

      while(var7.hasNext()) {
         Map.Entry var6 = (Map.Entry)var7.next();
         var5.addRequestProperty((String)var6.getKey(), (String)var6.getValue());
      }

      var5.setConnectTimeout(this.timeout);
      var5.setReadTimeout(this.timeout);
      var5.setUseCaches(false);
      var5.setDoInput(true);
      var5.setInstanceFollowRedirects(false);
      return var5;
   }

   private static int getHttpStatusCodeOrInvalid(HttpURLConnection var0) {
      try {
         int var1 = var0.getResponseCode();
         return var1;
      } catch (IOException var2) {
         Log.e("HttpUrlFetcher", "Failed to get a response code", var2);
         return -1;
      }
   }

   private InputStream getStreamForSuccessfulRequest(HttpURLConnection var1) throws HttpException {
      try {
         if (TextUtils.isEmpty(var1.getContentEncoding())) {
            int var2 = var1.getContentLength();
            this.stream = ContentLengthInputStream.obtain(var1.getInputStream(), (long)var2);
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("Got non empty content encoding: ");
            var3.append(var1.getContentEncoding());
            Log.e("HttpUrlFetcher", var3.toString());
            this.stream = var1.getInputStream();
         }
      } catch (IOException var4) {
         throw new HttpException("Failed to obtain InputStream", getHttpStatusCodeOrInvalid(var1), var4);
      }

      return this.stream;
   }

   private static boolean isHttpOk(int var0) {
      boolean var1;
      if (var0 / 100 == 2) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean isHttpRedirect(int var0) {
      boolean var1;
      if (var0 / 100 == 3) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private InputStream loadDataWithRedirects(URL param1, int param2, URL param3, Map<String, String> param4) throws HttpException {
      // $FF: Couldn't be decompiled
   }

   public void cancel() {
      this.isCancelled = true;
   }

   public void cleanup() {
      InputStream var1 = this.stream;
      if (var1 != null) {
         try {
            var1.close();
         } catch (IOException var2) {
         }
      }

      HttpURLConnection var3 = this.urlConnection;
      if (var3 != null) {
         var3.disconnect();
      }

      this.urlConnection = null;
   }

   public Class<InputStream> getDataClass() {
      return InputStream.class;
   }

   public DataSource getDataSource() {
      return DataSource.REMOTE;
   }

   public void loadData(Priority var1, DataFetcher.DataCallback<? super InputStream> var2) {
      long var3 = LogTime.getLogTime();
      boolean var7 = false;

      StringBuilder var10;
      label46: {
         label45: {
            try {
               var7 = true;
               var2.onDataReady(this.loadDataWithRedirects(this.glideUrl.toURL(), 0, (URL)null, this.glideUrl.getHeaders()));
               var7 = false;
               break label45;
            } catch (IOException var8) {
               Log.e("HttpUrlFetcher", "Failed to load data for url", var8);
               var2.onLoadFailed(var8);
               var7 = false;
            } finally {
               if (var7) {
                  StringBuilder var11 = new StringBuilder();
                  var11.append("Finished http url fetcher fetch in ");
                  var11.append(LogTime.getElapsedMillis(var3));
                  Log.v("HttpUrlFetcher", var11.toString());
               }
            }

            var10 = new StringBuilder();
            break label46;
         }

         var10 = new StringBuilder();
      }

      var10.append("Finished http url fetcher fetch in ");
      var10.append(LogTime.getElapsedMillis(var3));
      Log.v("HttpUrlFetcher", var10.toString());
   }
}
