package okhttp3.internal.cache;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;

@Metadata(
   d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000b2\u00020\u0001:\u0002\u000b\fB\u001b\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\r"},
   d2 = {"Lokhttp3/internal/cache/CacheStrategy;", "", "networkRequest", "Lokhttp3/Request;", "cacheResponse", "Lokhttp3/Response;", "(Lokhttp3/Request;Lokhttp3/Response;)V", "getCacheResponse", "()Lokhttp3/Response;", "getNetworkRequest", "()Lokhttp3/Request;", "Companion", "Factory", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class CacheStrategy {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final Response cacheResponse;
   private final Request networkRequest;

   public CacheStrategy(Request var1, Response var2) {
      this.networkRequest = var1;
      this.cacheResponse = var2;
   }

   public final Response getCacheResponse() {
      return this.cacheResponse;
   }

   public final Request getNetworkRequest() {
      return this.networkRequest;
   }

   @Metadata(
      d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"},
      d2 = {"Lokhttp3/internal/cache/CacheStrategy$Companion;", "", "()V", "isCacheable", "", "response", "Lokhttp3/Response;", "request", "Lokhttp3/Request;", "okhttp"},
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

      public final boolean isCacheable(Response var1, Request var2) {
         Intrinsics.checkNotNullParameter(var1, "response");
         Intrinsics.checkNotNullParameter(var2, "request");
         int var3 = var1.code();
         boolean var5 = false;
         if (var3 != 200 && var3 != 410 && var3 != 414 && var3 != 501 && var3 != 203 && var3 != 204) {
            label67: {
               if (var3 != 307) {
                  if (var3 == 308 || var3 == 404 || var3 == 405) {
                     break label67;
                  }

                  switch (var3) {
                     case 300:
                     case 301:
                        break label67;
                     case 302:
                        break;
                     default:
                        return false;
                  }
               }

               if (Response.header$default(var1, "Expires", (String)null, 2, (Object)null) == null && var1.cacheControl().maxAgeSeconds() == -1 && !var1.cacheControl().isPublic() && !var1.cacheControl().isPrivate()) {
                  return false;
               }
            }
         }

         boolean var4 = var5;
         if (!var1.cacheControl().noStore()) {
            var4 = var5;
            if (!var2.cacheControl().noStore()) {
               var4 = true;
            }
         }

         return var4;
      }
   }

   @Metadata(
      d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0017\u001a\u00020\u0003H\u0002J\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010\u001a\u001a\u00020\u0019H\u0002J\b\u0010\u001b\u001a\u00020\u0003H\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"},
      d2 = {"Lokhttp3/internal/cache/CacheStrategy$Factory;", "", "nowMillis", "", "request", "Lokhttp3/Request;", "cacheResponse", "Lokhttp3/Response;", "(JLokhttp3/Request;Lokhttp3/Response;)V", "ageSeconds", "", "etag", "", "expires", "Ljava/util/Date;", "lastModified", "lastModifiedString", "receivedResponseMillis", "getRequest$okhttp", "()Lokhttp3/Request;", "sentRequestMillis", "servedDate", "servedDateString", "cacheResponseAge", "compute", "Lokhttp3/internal/cache/CacheStrategy;", "computeCandidate", "computeFreshnessLifetime", "hasConditions", "", "isFreshnessLifetimeHeuristic", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Factory {
      private int ageSeconds;
      private final Response cacheResponse;
      private String etag;
      private Date expires;
      private Date lastModified;
      private String lastModifiedString;
      private final long nowMillis;
      private long receivedResponseMillis;
      private final Request request;
      private long sentRequestMillis;
      private Date servedDate;
      private String servedDateString;

      public Factory(long var1, Request var3, Response var4) {
         Intrinsics.checkNotNullParameter(var3, "request");
         super();
         this.nowMillis = var1;
         this.request = var3;
         this.cacheResponse = var4;
         this.ageSeconds = -1;
         if (var4 != null) {
            this.sentRequestMillis = var4.sentRequestAtMillis();
            this.receivedResponseMillis = var4.receivedResponseAtMillis();
            Headers var8 = var4.headers();
            int var5 = 0;

            for(int var6 = var8.size(); var5 < var6; ++var5) {
               String var7 = var8.name(var5);
               String var9 = var8.value(var5);
               if (StringsKt.equals(var7, "Date", true)) {
                  this.servedDate = DatesKt.toHttpDateOrNull(var9);
                  this.servedDateString = var9;
               } else if (StringsKt.equals(var7, "Expires", true)) {
                  this.expires = DatesKt.toHttpDateOrNull(var9);
               } else if (StringsKt.equals(var7, "Last-Modified", true)) {
                  this.lastModified = DatesKt.toHttpDateOrNull(var9);
                  this.lastModifiedString = var9;
               } else if (StringsKt.equals(var7, "ETag", true)) {
                  this.etag = var9;
               } else if (StringsKt.equals(var7, "Age", true)) {
                  this.ageSeconds = Util.toNonNegativeInt(var9, -1);
               }
            }
         }

      }

      private final long cacheResponseAge() {
         Date var5 = this.servedDate;
         long var1 = 0L;
         if (var5 != null) {
            var1 = Math.max(0L, this.receivedResponseMillis - var5.getTime());
         }

         long var3 = var1;
         if (this.ageSeconds != -1) {
            var3 = Math.max(var1, TimeUnit.SECONDS.toMillis((long)this.ageSeconds));
         }

         var1 = this.receivedResponseMillis;
         return var3 + (var1 - this.sentRequestMillis) + (this.nowMillis - var1);
      }

      private final CacheStrategy computeCandidate() {
         if (this.cacheResponse == null) {
            return new CacheStrategy(this.request, (Response)null);
         } else if (this.request.isHttps() && this.cacheResponse.handshake() == null) {
            return new CacheStrategy(this.request, (Response)null);
         } else if (!CacheStrategy.Companion.isCacheable(this.cacheResponse, this.request)) {
            return new CacheStrategy(this.request, (Response)null);
         } else {
            CacheControl var13 = this.request.cacheControl();
            if (!var13.noCache() && !this.hasConditions(this.request)) {
               CacheControl var12 = this.cacheResponse.cacheControl();
               long var10 = this.cacheResponseAge();
               long var4 = this.computeFreshnessLifetime();
               long var2 = var4;
               if (var13.maxAgeSeconds() != -1) {
                  var2 = Math.min(var4, TimeUnit.SECONDS.toMillis((long)var13.maxAgeSeconds()));
               }

               int var1 = var13.minFreshSeconds();
               long var8 = 0L;
               long var6;
               if (var1 != -1) {
                  var6 = TimeUnit.SECONDS.toMillis((long)var13.minFreshSeconds());
               } else {
                  var6 = 0L;
               }

               var4 = var8;
               if (!var12.mustRevalidate()) {
                  var4 = var8;
                  if (var13.maxStaleSeconds() != -1) {
                     var4 = TimeUnit.SECONDS.toMillis((long)var13.maxStaleSeconds());
                  }
               }

               if (!var12.noCache()) {
                  var6 += var10;
                  if (var6 < var4 + var2) {
                     Response.Builder var17 = this.cacheResponse.newBuilder();
                     if (var6 >= var2) {
                        var17.addHeader("Warning", "110 HttpURLConnection \"Response is stale\"");
                     }

                     if (var10 > 86400000L && this.isFreshnessLifetimeHeuristic()) {
                        var17.addHeader("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                     }

                     return new CacheStrategy((Request)null, var17.build());
                  }
               }

               String var15 = this.etag;
               String var16 = "If-Modified-Since";
               if (var15 != null) {
                  var16 = "If-None-Match";
               } else if (this.lastModified != null) {
                  var15 = this.lastModifiedString;
               } else {
                  if (this.servedDate == null) {
                     return new CacheStrategy(this.request, (Response)null);
                  }

                  var15 = this.servedDateString;
               }

               Headers.Builder var14 = this.request.headers().newBuilder();
               Intrinsics.checkNotNull(var15);
               var14.addLenient$okhttp(var16, var15);
               return new CacheStrategy(this.request.newBuilder().headers(var14.build()).build(), this.cacheResponse);
            } else {
               return new CacheStrategy(this.request, (Response)null);
            }
         }
      }

      private final long computeFreshnessLifetime() {
         Response var7 = this.cacheResponse;
         Intrinsics.checkNotNull(var7);
         CacheControl var10 = var7.cacheControl();
         if (var10.maxAgeSeconds() != -1) {
            return TimeUnit.SECONDS.toMillis((long)var10.maxAgeSeconds());
         } else {
            Date var9 = this.expires;
            Date var8 = null;
            Long var11 = null;
            long var1 = 0L;
            long var3;
            if (var9 != null) {
               var8 = this.servedDate;
               if (var8 != null) {
                  var11 = var8.getTime();
               }

               if (var11 == null) {
                  var3 = this.receivedResponseMillis;
               } else {
                  var3 = var11;
               }

               var3 = var9.getTime() - var3;
               if (var3 > 0L) {
                  var1 = var3;
               }

               return var1;
            } else {
               var3 = var1;
               if (this.lastModified != null) {
                  var3 = var1;
                  if (this.cacheResponse.request().url().query() == null) {
                     Date var12 = this.servedDate;
                     if (var12 == null) {
                        var11 = var8;
                     } else {
                        var11 = var12.getTime();
                     }

                     if (var11 == null) {
                        var3 = this.sentRequestMillis;
                     } else {
                        var3 = var11;
                     }

                     var12 = this.lastModified;
                     Intrinsics.checkNotNull(var12);
                     long var5 = var3 - var12.getTime();
                     var3 = var1;
                     if (var5 > 0L) {
                        var3 = var5 / (long)10;
                     }
                  }
               }

               return var3;
            }
         }
      }

      private final boolean hasConditions(Request var1) {
         boolean var2;
         if (var1.header("If-Modified-Since") == null && var1.header("If-None-Match") == null) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      private final boolean isFreshnessLifetimeHeuristic() {
         Response var2 = this.cacheResponse;
         Intrinsics.checkNotNull(var2);
         boolean var1;
         if (var2.cacheControl().maxAgeSeconds() == -1 && this.expires == null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final CacheStrategy compute() {
         CacheStrategy var2 = this.computeCandidate();
         CacheStrategy var1 = var2;
         if (var2.getNetworkRequest() != null) {
            var1 = var2;
            if (this.request.cacheControl().onlyIfCached()) {
               var1 = new CacheStrategy((Request)null, (Response)null);
            }
         }

         return var1;
      }

      public final Request getRequest$okhttp() {
         return this.request;
      }
   }
}
