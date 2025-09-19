package com.android.volley.toolbox;

import android.os.SystemClock;
import com.android.volley.AuthFailureError;
import com.android.volley.Cache;
import com.android.volley.ClientError;
import com.android.volley.Header;
import com.android.volley.NetworkError;
import com.android.volley.NetworkResponse;
import com.android.volley.NoConnectionError;
import com.android.volley.Request;
import com.android.volley.RetryPolicy;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.List;

final class NetworkUtility {
   private static final int SLOW_REQUEST_THRESHOLD_MS = 3000;

   private NetworkUtility() {
   }

   static void attemptRetryOnException(Request<?> var0, RetryInfo var1) throws VolleyError {
      RetryPolicy var3 = var0.getRetryPolicy();
      int var2 = var0.getTimeoutMs();

      try {
         var3.retry(var1.errorToRetry);
      } catch (VolleyError var4) {
         var0.addMarker(String.format("%s-timeout-giveup [timeout=%s]", var1.logPrefix, var2));
         throw var4;
      }

      var0.addMarker(String.format("%s-retry [timeout=%s]", var1.logPrefix, var2));
   }

   static NetworkResponse getNotModifiedNetworkResponse(Request<?> var0, long var1, List<Header> var3) {
      Cache.Entry var4 = var0.getCacheEntry();
      if (var4 == null) {
         return new NetworkResponse(304, (byte[])null, true, var1, var3);
      } else {
         var3 = HttpHeaderParser.combineHeaders(var3, var4);
         return new NetworkResponse(304, var4.data, true, var1, var3);
      }
   }

   static byte[] inputStreamToBytes(InputStream var0, int var1, ByteArrayPool var2) throws IOException {
      PoolingByteArrayOutputStream var5 = new PoolingByteArrayOutputStream(var2, var1);

      byte[] var3;
      try {
         var3 = var2.getBuf(1024);
      } finally {
         ;
      }

      byte[] var36;
      label259: {
         Throwable var10000;
         while(true) {
            boolean var10001;
            try {
               var1 = var0.read(var3);
            } catch (Throwable var35) {
               var10000 = var35;
               var10001 = false;
               break;
            }

            if (var1 != -1) {
               try {
                  var5.write(var3, 0, var1);
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break;
               }
            } else {
               try {
                  var36 = var5.toByteArray();
                  break label259;
               } catch (Throwable var34) {
                  var10000 = var34;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var4 = var10000;
         if (var0 != null) {
            try {
               var0.close();
            } catch (IOException var30) {
               VolleyLog.v("Error occurred when closing InputStream");
            }
         }

         var2.returnBuf(var3);
         var5.close();
         throw var4;
      }

      if (var0 != null) {
         try {
            var0.close();
         } catch (IOException var31) {
            VolleyLog.v("Error occurred when closing InputStream");
         }
      }

      var2.returnBuf(var3);
      var5.close();
      return var36;
   }

   static void logSlowRequests(long var0, Request<?> var2, byte[] var3, int var4) {
      if (VolleyLog.DEBUG || var0 > 3000L) {
         Object var5;
         if (var3 != null) {
            var5 = var3.length;
         } else {
            var5 = "null";
         }

         VolleyLog.d("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", var2, var0, var5, var4, var2.getRetryPolicy().getCurrentRetryCount());
      }

   }

   static RetryInfo shouldRetryException(Request<?> var0, IOException var1, long var2, HttpResponse var4, byte[] var5) throws VolleyError {
      if (var1 instanceof SocketTimeoutException) {
         return new RetryInfo("socket", new TimeoutError());
      } else if (!(var1 instanceof MalformedURLException)) {
         if (var4 != null) {
            int var6 = var4.getStatusCode();
            VolleyLog.e("Unexpected response code %d for %s", var6, var0.getUrl());
            if (var5 != null) {
               List var7 = var4.getHeaders();
               NetworkResponse var8 = new NetworkResponse(var6, var5, false, SystemClock.elapsedRealtime() - var2, var7);
               if (var6 != 401 && var6 != 403) {
                  if (var6 >= 400 && var6 <= 499) {
                     throw new ClientError(var8);
                  } else if (var6 >= 500 && var6 <= 599 && var0.shouldRetryServerErrors()) {
                     return new RetryInfo("server", new ServerError(var8));
                  } else {
                     throw new ServerError(var8);
                  }
               } else {
                  return new RetryInfo("auth", new AuthFailureError(var8));
               }
            } else {
               return new RetryInfo("network", new NetworkError());
            }
         } else if (var0.shouldRetryConnectionErrors()) {
            return new RetryInfo("connection", new NoConnectionError());
         } else {
            throw new NoConnectionError(var1);
         }
      } else {
         StringBuilder var9 = new StringBuilder();
         var9.append("Bad URL ");
         var9.append(var0.getUrl());
         throw new RuntimeException(var9.toString(), var1);
      }
   }

   static class RetryInfo {
      private final VolleyError errorToRetry;
      private final String logPrefix;

      private RetryInfo(String var1, VolleyError var2) {
         this.logPrefix = var1;
         this.errorToRetry = var2;
      }

      // $FF: synthetic method
      RetryInfo(String var1, VolleyError var2, Object var3) {
         this(var1, var2);
      }
   }
}
