package com.bumptech.glide.integration.volley;

import android.util.Log;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.GlideUrl;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

public class VolleyStreamFetcher implements DataFetcher<InputStream> {
   public static final VolleyRequestFactory DEFAULT_REQUEST_FACTORY = new VolleyRequestFactory() {
      public Request<byte[]> create(String var1, DataFetcher.DataCallback<? super InputStream> var2, Request.Priority var3, Map<String, String> var4) {
         return new GlideRequest(var1, var2, var3, var4);
      }
   };
   private static final String TAG = "VolleyStreamFetcher";
   private volatile Request<byte[]> request;
   private final VolleyRequestFactory requestFactory;
   private final RequestQueue requestQueue;
   private final GlideUrl url;

   public VolleyStreamFetcher(RequestQueue var1, GlideUrl var2) {
      this(var1, var2, DEFAULT_REQUEST_FACTORY);
   }

   public VolleyStreamFetcher(RequestQueue var1, GlideUrl var2, VolleyRequestFactory var3) {
      this.requestQueue = var1;
      this.url = var2;
      this.requestFactory = var3;
   }

   private static Request.Priority glideToVolleyPriority(Priority var0) {
      int var1 = null.$SwitchMap$com$bumptech$glide$Priority[var0.ordinal()];
      if (var1 != 1) {
         if (var1 != 2) {
            return var1 != 3 ? Request.Priority.NORMAL : Request.Priority.IMMEDIATE;
         } else {
            return Request.Priority.HIGH;
         }
      } else {
         return Request.Priority.LOW;
      }
   }

   public void cancel() {
      Request var1 = this.request;
      if (var1 != null) {
         var1.cancel();
      }

   }

   public void cleanup() {
   }

   public Class<InputStream> getDataClass() {
      return InputStream.class;
   }

   public DataSource getDataSource() {
      return DataSource.REMOTE;
   }

   public void loadData(Priority var1, DataFetcher.DataCallback<? super InputStream> var2) {
      this.request = this.requestFactory.create(this.url.toStringUrl(), var2, glideToVolleyPriority(var1), this.url.getHeaders());
      this.requestQueue.add(this.request);
   }

   public static class GlideRequest extends Request<byte[]> {
      private final DataFetcher.DataCallback<? super InputStream> callback;
      private final Map<String, String> headers;
      private final Request.Priority priority;

      public GlideRequest(String var1, DataFetcher.DataCallback<? super InputStream> var2, Request.Priority var3) {
         this(var1, var2, var3, Collections.emptyMap());
      }

      public GlideRequest(String var1, DataFetcher.DataCallback<? super InputStream> var2, Request.Priority var3, Map<String, String> var4) {
         super(0, var1, (Response.ErrorListener)null);
         this.callback = var2;
         this.priority = var3;
         this.headers = var4;
      }

      protected void deliverResponse(byte[] var1) {
      }

      public Map<String, String> getHeaders() {
         return this.headers;
      }

      public Request.Priority getPriority() {
         return this.priority;
      }

      protected VolleyError parseNetworkError(VolleyError var1) {
         if (Log.isLoggable("VolleyStreamFetcher", 3)) {
            Log.d("VolleyStreamFetcher", "Volley failed to retrieve response", var1);
         }

         if (!this.isCanceled()) {
            this.callback.onLoadFailed(var1);
         }

         return super.parseNetworkError(var1);
      }

      protected Response<byte[]> parseNetworkResponse(NetworkResponse var1) {
         if (!this.isCanceled()) {
            this.callback.onDataReady(new ByteArrayInputStream(var1.data));
         }

         return Response.success(var1.data, HttpHeaderParser.parseCacheHeaders(var1));
      }
   }
}
