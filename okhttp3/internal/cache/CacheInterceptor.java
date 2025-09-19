package okhttp3.internal.cache;

import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.RealResponseBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;
import okio.Source;
import okio.Timeout;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\bH\u0002J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"},
   d2 = {"Lokhttp3/internal/cache/CacheInterceptor;", "Lokhttp3/Interceptor;", "cache", "Lokhttp3/Cache;", "(Lokhttp3/Cache;)V", "getCache$okhttp", "()Lokhttp3/Cache;", "cacheWritingResponse", "Lokhttp3/Response;", "cacheRequest", "Lokhttp3/internal/cache/CacheRequest;", "response", "intercept", "chain", "Lokhttp3/Interceptor$Chain;", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class CacheInterceptor implements Interceptor {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final Cache cache;

   public CacheInterceptor(Cache var1) {
      this.cache = var1;
   }

   private final Response cacheWritingResponse(CacheRequest var1, Response var2) throws IOException {
      if (var1 == null) {
         return var2;
      } else {
         Sink var5 = var1.body();
         ResponseBody var6 = var2.body();
         Intrinsics.checkNotNull(var6);
         Source var8 = new Source(var6.source(), var1, Okio.buffer(var5)) {
            final BufferedSink $cacheBody;
            final CacheRequest $cacheRequest;
            final BufferedSource $source;
            private boolean cacheRequestClosed;

            {
               this.$source = var1;
               this.$cacheRequest = var2;
               this.$cacheBody = var3;
            }

            public void close() throws IOException {
               if (!this.cacheRequestClosed && !Util.discard((Source)this, 100, TimeUnit.MILLISECONDS)) {
                  this.cacheRequestClosed = true;
                  this.$cacheRequest.abort();
               }

               this.$source.close();
            }

            public long read(Buffer var1, long var2) throws IOException {
               Intrinsics.checkNotNullParameter(var1, "sink");

               try {
                  var2 = this.$source.read(var1, var2);
               } catch (IOException var4) {
                  if (!this.cacheRequestClosed) {
                     this.cacheRequestClosed = true;
                     this.$cacheRequest.abort();
                  }

                  throw var4;
               }

               if (var2 == -1L) {
                  if (!this.cacheRequestClosed) {
                     this.cacheRequestClosed = true;
                     this.$cacheBody.close();
                  }

                  return -1L;
               } else {
                  var1.copyTo(this.$cacheBody.getBuffer(), var1.size() - var2, var2);
                  this.$cacheBody.emitCompleteSegments();
                  return var2;
               }
            }

            public Timeout timeout() {
               return this.$source.timeout();
            }
         };
         String var7 = Response.header$default(var2, "Content-Type", (String)null, 2, (Object)null);
         long var3 = var2.body().contentLength();
         return var2.newBuilder().body((ResponseBody)(new RealResponseBody(var7, var3, Okio.buffer((Source)var8)))).build();
      }
   }

   public final Cache getCache$okhttp() {
      return this.cache;
   }

   public Response intercept(Interceptor.Chain var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "chain");
      Call var6 = var1.call();
      Cache var3 = this.cache;
      EventListener var4 = null;
      Response var5;
      if (var3 == null) {
         var5 = null;
      } else {
         var5 = var3.get$okhttp(var1.request());
      }

      CacheStrategy var18 = (new CacheStrategy.Factory(System.currentTimeMillis(), var1.request(), var5)).compute();
      Request var8 = var18.getNetworkRequest();
      Response var7 = var18.getCacheResponse();
      Cache var9 = this.cache;
      if (var9 != null) {
         var9.trackResponse$okhttp(var18);
      }

      RealCall var19;
      if (var6 instanceof RealCall) {
         var19 = (RealCall)var6;
      } else {
         var19 = null;
      }

      EventListener var20;
      if (var19 == null) {
         var20 = var4;
      } else {
         var20 = var19.getEventListener$okhttp();
      }

      var4 = var20;
      if (var20 == null) {
         var4 = EventListener.NONE;
      }

      ResponseBody var21;
      if (var5 != null && var7 == null) {
         var21 = var5.body();
         if (var21 != null) {
            Util.closeQuietly((Closeable)var21);
         }
      }

      Response var15;
      if (var8 == null && var7 == null) {
         var15 = (new Response.Builder()).request(var1.request()).protocol(Protocol.HTTP_1_1).code(504).message("Unsatisfiable Request (only-if-cached)").body(Util.EMPTY_RESPONSE).sentRequestAtMillis(-1L).receivedResponseAtMillis(System.currentTimeMillis()).build();
         var4.satisfactionFailure(var6, var15);
         return var15;
      } else if (var8 == null) {
         Intrinsics.checkNotNull(var7);
         var15 = var7.newBuilder().cacheResponse(Companion.stripBody(var7)).build();
         var4.cacheHit(var6, var15);
         return var15;
      } else {
         if (var7 != null) {
            var4.cacheConditionalHit(var6, var7);
         } else if (this.cache != null) {
            var4.cacheMiss(var6);
         }

         boolean var12 = false;

         try {
            var12 = true;
            var15 = var1.proceed(var8);
            var12 = false;
         } finally {
            if (var12) {
               if (var5 != null) {
                  var21 = var5.body();
                  if (var21 != null) {
                     Util.closeQuietly((Closeable)var21);
                  }
               }

            }
         }

         if (var15 == null && var5 != null) {
            var21 = var5.body();
            if (var21 != null) {
               Util.closeQuietly((Closeable)var21);
            }
         }

         Companion var22;
         Response.Builder var23;
         if (var7 != null) {
            boolean var2 = false;
            if (var15 != null && var15.code() == 304) {
               var2 = true;
            }

            if (var2) {
               var23 = var7.newBuilder();
               var22 = Companion;
               Response var24 = var23.headers(var22.combine(var7.headers(), var15.headers())).sentRequestAtMillis(var15.sentRequestAtMillis()).receivedResponseAtMillis(var15.receivedResponseAtMillis()).cacheResponse(var22.stripBody(var7)).networkResponse(var22.stripBody(var15)).build();
               ResponseBody var16 = var15.body();
               Intrinsics.checkNotNull(var16);
               var16.close();
               Cache var17 = this.cache;
               Intrinsics.checkNotNull(var17);
               var17.trackConditionalCacheHit$okhttp();
               this.cache.update$okhttp(var7, var24);
               var4.cacheHit(var6, var24);
               return var24;
            }

            var21 = var7.body();
            if (var21 != null) {
               Util.closeQuietly((Closeable)var21);
            }
         }

         Intrinsics.checkNotNull(var15);
         var23 = var15.newBuilder();
         var22 = Companion;
         var15 = var23.cacheResponse(var22.stripBody(var7)).networkResponse(var22.stripBody(var15)).build();
         if (this.cache != null) {
            if (HttpHeaders.promisesBody(var15) && CacheStrategy.Companion.isCacheable(var15, var8)) {
               var15 = this.cacheWritingResponse(this.cache.put$okhttp(var15), var15);
               if (var7 != null) {
                  var4.cacheMiss(var6);
               }

               return var15;
            }

            if (HttpMethod.INSTANCE.invalidatesCache(var8.method())) {
               try {
                  this.cache.remove$okhttp(var8);
               } catch (IOException var13) {
               }
            }
         }

         return var15;
      }
   }

   @Metadata(
      d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0014\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¨\u0006\u000f"},
      d2 = {"Lokhttp3/internal/cache/CacheInterceptor$Companion;", "", "()V", "combine", "Lokhttp3/Headers;", "cachedHeaders", "networkHeaders", "isContentSpecificHeader", "", "fieldName", "", "isEndToEnd", "stripBody", "Lokhttp3/Response;", "response", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      private final Headers combine(Headers var1, Headers var2) {
         Headers.Builder var6 = new Headers.Builder();
         int var5 = var1.size();
         byte var4 = 0;

         int var3;
         for(var3 = 0; var3 < var5; ++var3) {
            String var7 = var1.name(var3);
            String var8 = var1.value(var3);
            if ((!StringsKt.equals("Warning", var7, true) || !StringsKt.startsWith$default(var8, "1", false, 2, (Object)null)) && (this.isContentSpecificHeader(var7) || !this.isEndToEnd(var7) || var2.get(var7) == null)) {
               var6.addLenient$okhttp(var7, var8);
            }
         }

         var5 = var2.size();

         for(var3 = var4; var3 < var5; ++var3) {
            String var9 = var2.name(var3);
            if (!this.isContentSpecificHeader(var9) && this.isEndToEnd(var9)) {
               var6.addLenient$okhttp(var9, var2.value(var3));
            }
         }

         return var6.build();
      }

      private final boolean isContentSpecificHeader(String var1) {
         boolean var3 = true;
         boolean var2 = var3;
         if (!StringsKt.equals("Content-Length", var1, true)) {
            var2 = var3;
            if (!StringsKt.equals("Content-Encoding", var1, true)) {
               if (StringsKt.equals("Content-Type", var1, true)) {
                  var2 = var3;
               } else {
                  var2 = false;
               }
            }
         }

         return var2;
      }

      private final boolean isEndToEnd(String var1) {
         boolean var2 = true;
         if (StringsKt.equals("Connection", var1, true) || StringsKt.equals("Keep-Alive", var1, true) || StringsKt.equals("Proxy-Authenticate", var1, true) || StringsKt.equals("Proxy-Authorization", var1, true) || StringsKt.equals("TE", var1, true) || StringsKt.equals("Trailers", var1, true) || StringsKt.equals("Transfer-Encoding", var1, true) || StringsKt.equals("Upgrade", var1, true)) {
            var2 = false;
         }

         return var2;
      }

      private final Response stripBody(Response var1) {
         ResponseBody var2;
         if (var1 == null) {
            var2 = null;
         } else {
            var2 = var1.body();
         }

         Response var3 = var1;
         if (var2 != null) {
            var3 = var1.newBuilder().body((ResponseBody)null).build();
         }

         return var3;
      }
   }
}
