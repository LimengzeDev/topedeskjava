package com.android.volley;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

public abstract class Request<T> implements Comparable<Request<T>> {
   private static final String DEFAULT_PARAMS_ENCODING = "UTF-8";
   private Cache.Entry mCacheEntry;
   private boolean mCanceled;
   private final int mDefaultTrafficStatsTag;
   private Response.ErrorListener mErrorListener;
   private final VolleyLog.MarkerLog mEventLog;
   private final Object mLock;
   private final int mMethod;
   private NetworkRequestCompleteListener mRequestCompleteListener;
   private RequestQueue mRequestQueue;
   private boolean mResponseDelivered;
   private RetryPolicy mRetryPolicy;
   private Integer mSequence;
   private boolean mShouldCache;
   private boolean mShouldRetryConnectionErrors;
   private boolean mShouldRetryServerErrors;
   private Object mTag;
   private final String mUrl;

   public Request(int var1, String var2, Response.ErrorListener var3) {
      VolleyLog.MarkerLog var4;
      if (VolleyLog.MarkerLog.ENABLED) {
         var4 = new VolleyLog.MarkerLog();
      } else {
         var4 = null;
      }

      this.mEventLog = var4;
      this.mLock = new Object();
      this.mShouldCache = true;
      this.mCanceled = false;
      this.mResponseDelivered = false;
      this.mShouldRetryServerErrors = false;
      this.mShouldRetryConnectionErrors = false;
      this.mCacheEntry = null;
      this.mMethod = var1;
      this.mUrl = var2;
      this.mErrorListener = var3;
      this.setRetryPolicy(new DefaultRetryPolicy());
      this.mDefaultTrafficStatsTag = findDefaultTrafficStatsTag(var2);
   }

   @Deprecated
   public Request(String var1, Response.ErrorListener var2) {
      this(-1, var1, var2);
   }

   private byte[] encodeParameters(Map<String, String> var1, String var2) {
      StringBuilder var3 = new StringBuilder();

      UnsupportedEncodingException var10000;
      label46: {
         Iterator var4;
         boolean var10001;
         try {
            var4 = var1.entrySet().iterator();
         } catch (UnsupportedEncodingException var7) {
            var10000 = var7;
            var10001 = false;
            break label46;
         }

         while(true) {
            Map.Entry var10;
            label42: {
               try {
                  if (var4.hasNext()) {
                     var10 = (Map.Entry)var4.next();
                     if (var10.getKey() != null && var10.getValue() != null) {
                        var3.append(URLEncoder.encode((String)var10.getKey(), var2));
                        var3.append('=');
                        var3.append(URLEncoder.encode((String)var10.getValue(), var2));
                        var3.append('&');
                        continue;
                     }
                     break label42;
                  }
               } catch (UnsupportedEncodingException var8) {
                  var10000 = var8;
                  var10001 = false;
                  break;
               }

               try {
                  byte[] var9 = var3.toString().getBytes(var2);
                  return var9;
               } catch (UnsupportedEncodingException var6) {
                  var10000 = var6;
                  var10001 = false;
                  break;
               }
            }

            try {
               IllegalArgumentException var12 = new IllegalArgumentException(String.format("Request#getParams() or Request#getPostParams() returned a map containing a null key or value: (%s, %s). All keys and values must be non-null.", var10.getKey(), var10.getValue()));
               throw var12;
            } catch (UnsupportedEncodingException var5) {
               var10000 = var5;
               var10001 = false;
               break;
            }
         }
      }

      UnsupportedEncodingException var11 = var10000;
      var3 = new StringBuilder();
      var3.append("Encoding not supported: ");
      var3.append(var2);
      throw new RuntimeException(var3.toString(), var11);
   }

   private static int findDefaultTrafficStatsTag(String var0) {
      if (!TextUtils.isEmpty(var0)) {
         Uri var1 = Uri.parse(var0);
         if (var1 != null) {
            var0 = var1.getHost();
            if (var0 != null) {
               return var0.hashCode();
            }
         }
      }

      return 0;
   }

   public void addMarker(String var1) {
      if (VolleyLog.MarkerLog.ENABLED) {
         this.mEventLog.add(var1, Thread.currentThread().getId());
      }

   }

   public void cancel() {
      // $FF: Couldn't be decompiled
   }

   public int compareTo(Request<T> var1) {
      Priority var3 = this.getPriority();
      Priority var4 = var1.getPriority();
      int var2;
      if (var3 == var4) {
         var2 = this.mSequence - var1.mSequence;
      } else {
         var2 = var4.ordinal() - var3.ordinal();
      }

      return var2;
   }

   public void deliverError(VolleyError param1) {
      // $FF: Couldn't be decompiled
   }

   protected abstract void deliverResponse(T var1);

   void finish(String var1) {
      RequestQueue var4 = this.mRequestQueue;
      if (var4 != null) {
         var4.finish(this);
      }

      if (VolleyLog.MarkerLog.ENABLED) {
         long var2 = Thread.currentThread().getId();
         if (Looper.myLooper() != Looper.getMainLooper()) {
            (new Handler(Looper.getMainLooper())).post(new Runnable(this, var1, var2) {
               final Request this$0;
               final String val$tag;
               final long val$threadId;

               {
                  this.this$0 = var1;
                  this.val$tag = var2;
                  this.val$threadId = var3;
               }

               public void run() {
                  this.this$0.mEventLog.add(this.val$tag, this.val$threadId);
                  this.this$0.mEventLog.finish(this.this$0.toString());
               }
            });
            return;
         }

         this.mEventLog.add(var1, var2);
         this.mEventLog.finish(this.toString());
      }

   }

   public byte[] getBody() throws AuthFailureError {
      Map var1 = this.getParams();
      return var1 != null && var1.size() > 0 ? this.encodeParameters(var1, this.getParamsEncoding()) : null;
   }

   public String getBodyContentType() {
      StringBuilder var1 = new StringBuilder();
      var1.append("application/x-www-form-urlencoded; charset=");
      var1.append(this.getParamsEncoding());
      return var1.toString();
   }

   public Cache.Entry getCacheEntry() {
      return this.mCacheEntry;
   }

   public String getCacheKey() {
      String var3 = this.getUrl();
      int var1 = this.getMethod();
      String var2 = var3;
      if (var1 != 0) {
         if (var1 == -1) {
            var2 = var3;
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append(Integer.toString(var1));
            var4.append('-');
            var4.append(var3);
            var2 = var4.toString();
         }
      }

      return var2;
   }

   public Response.ErrorListener getErrorListener() {
      // $FF: Couldn't be decompiled
   }

   public Map<String, String> getHeaders() throws AuthFailureError {
      return Collections.emptyMap();
   }

   public int getMethod() {
      return this.mMethod;
   }

   protected Map<String, String> getParams() throws AuthFailureError {
      return null;
   }

   protected String getParamsEncoding() {
      return "UTF-8";
   }

   @Deprecated
   public byte[] getPostBody() throws AuthFailureError {
      Map var1 = this.getPostParams();
      return var1 != null && var1.size() > 0 ? this.encodeParameters(var1, this.getPostParamsEncoding()) : null;
   }

   @Deprecated
   public String getPostBodyContentType() {
      return this.getBodyContentType();
   }

   @Deprecated
   protected Map<String, String> getPostParams() throws AuthFailureError {
      return this.getParams();
   }

   @Deprecated
   protected String getPostParamsEncoding() {
      return this.getParamsEncoding();
   }

   public Priority getPriority() {
      return Request.Priority.NORMAL;
   }

   public RetryPolicy getRetryPolicy() {
      return this.mRetryPolicy;
   }

   public final int getSequence() {
      Integer var1 = this.mSequence;
      if (var1 != null) {
         return var1;
      } else {
         throw new IllegalStateException("getSequence called before setSequence");
      }
   }

   public Object getTag() {
      return this.mTag;
   }

   public final int getTimeoutMs() {
      return this.getRetryPolicy().getCurrentTimeout();
   }

   public int getTrafficStatsTag() {
      return this.mDefaultTrafficStatsTag;
   }

   public String getUrl() {
      return this.mUrl;
   }

   public boolean hasHadResponseDelivered() {
      // $FF: Couldn't be decompiled
   }

   public boolean isCanceled() {
      // $FF: Couldn't be decompiled
   }

   public void markDelivered() {
      // $FF: Couldn't be decompiled
   }

   void notifyListenerResponseNotUsable() {
      // $FF: Couldn't be decompiled
   }

   void notifyListenerResponseReceived(Response<?> param1) {
      // $FF: Couldn't be decompiled
   }

   protected VolleyError parseNetworkError(VolleyError var1) {
      return var1;
   }

   protected abstract Response<T> parseNetworkResponse(NetworkResponse var1);

   void sendEvent(int var1) {
      RequestQueue var2 = this.mRequestQueue;
      if (var2 != null) {
         var2.sendRequestEvent(this, var1);
      }

   }

   public Request<?> setCacheEntry(Cache.Entry var1) {
      this.mCacheEntry = var1;
      return this;
   }

   void setNetworkRequestCompleteListener(NetworkRequestCompleteListener param1) {
      // $FF: Couldn't be decompiled
   }

   public Request<?> setRequestQueue(RequestQueue var1) {
      this.mRequestQueue = var1;
      return this;
   }

   public Request<?> setRetryPolicy(RetryPolicy var1) {
      this.mRetryPolicy = var1;
      return this;
   }

   public final Request<?> setSequence(int var1) {
      this.mSequence = var1;
      return this;
   }

   public final Request<?> setShouldCache(boolean var1) {
      this.mShouldCache = var1;
      return this;
   }

   public final Request<?> setShouldRetryConnectionErrors(boolean var1) {
      this.mShouldRetryConnectionErrors = var1;
      return this;
   }

   public final Request<?> setShouldRetryServerErrors(boolean var1) {
      this.mShouldRetryServerErrors = var1;
      return this;
   }

   public Request<?> setTag(Object var1) {
      this.mTag = var1;
      return this;
   }

   public final boolean shouldCache() {
      return this.mShouldCache;
   }

   public final boolean shouldRetryConnectionErrors() {
      return this.mShouldRetryConnectionErrors;
   }

   public final boolean shouldRetryServerErrors() {
      return this.mShouldRetryServerErrors;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("0x");
      var1.append(Integer.toHexString(this.getTrafficStatsTag()));
      String var3 = var1.toString();
      StringBuilder var2 = new StringBuilder();
      String var4;
      if (this.isCanceled()) {
         var4 = "[X] ";
      } else {
         var4 = "[ ] ";
      }

      var2.append(var4);
      var2.append(this.getUrl());
      var2.append(" ");
      var2.append(var3);
      var2.append(" ");
      var2.append(this.getPriority());
      var2.append(" ");
      var2.append(this.mSequence);
      return var2.toString();
   }

   public interface Method {
      int DELETE = 3;
      int DEPRECATED_GET_OR_POST = -1;
      int GET = 0;
      int HEAD = 4;
      int OPTIONS = 5;
      int PATCH = 7;
      int POST = 1;
      int PUT = 2;
      int TRACE = 6;
   }

   interface NetworkRequestCompleteListener {
      void onNoUsableResponseReceived(Request<?> var1);

      void onResponseReceived(Request<?> var1, Response<?> var2);
   }

   public static enum Priority {
      private static final Priority[] $VALUES;
      HIGH,
      IMMEDIATE,
      LOW,
      NORMAL;

      static {
         Priority var1 = new Priority("LOW", 0);
         LOW = var1;
         Priority var2 = new Priority("NORMAL", 1);
         NORMAL = var2;
         Priority var0 = new Priority("HIGH", 2);
         HIGH = var0;
         Priority var3 = new Priority("IMMEDIATE", 3);
         IMMEDIATE = var3;
         $VALUES = new Priority[]{var1, var2, var0, var3};
      }
   }
}
