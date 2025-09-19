package okhttp3.internal.connection;

import java.io.IOException;
import java.net.Socket;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;

@Metadata(
   d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ0\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020$H\u0002J8\u0010%\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020$2\u0006\u0010&\u001a\u00020$H\u0002J\u0006\u0010'\u001a\u00020$J\n\u0010(\u001a\u0004\u0018\u00010\u0010H\u0002J\u000e\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020+J\u000e\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"},
   d2 = {"Lokhttp3/internal/connection/ExchangeFinder;", "", "connectionPool", "Lokhttp3/internal/connection/RealConnectionPool;", "address", "Lokhttp3/Address;", "call", "Lokhttp3/internal/connection/RealCall;", "eventListener", "Lokhttp3/EventListener;", "(Lokhttp3/internal/connection/RealConnectionPool;Lokhttp3/Address;Lokhttp3/internal/connection/RealCall;Lokhttp3/EventListener;)V", "getAddress$okhttp", "()Lokhttp3/Address;", "connectionShutdownCount", "", "nextRouteToTry", "Lokhttp3/Route;", "otherFailureCount", "refusedStreamCount", "routeSelection", "Lokhttp3/internal/connection/RouteSelector$Selection;", "routeSelector", "Lokhttp3/internal/connection/RouteSelector;", "find", "Lokhttp3/internal/http/ExchangeCodec;", "client", "Lokhttp3/OkHttpClient;", "chain", "Lokhttp3/internal/http/RealInterceptorChain;", "findConnection", "Lokhttp3/internal/connection/RealConnection;", "connectTimeout", "readTimeout", "writeTimeout", "pingIntervalMillis", "connectionRetryEnabled", "", "findHealthyConnection", "doExtensiveHealthChecks", "retryAfterFailure", "retryRoute", "sameHostAndPort", "url", "Lokhttp3/HttpUrl;", "trackFailure", "", "e", "Ljava/io/IOException;", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ExchangeFinder {
   private final Address address;
   private final RealCall call;
   private final RealConnectionPool connectionPool;
   private int connectionShutdownCount;
   private final EventListener eventListener;
   private Route nextRouteToTry;
   private int otherFailureCount;
   private int refusedStreamCount;
   private RouteSelector.Selection routeSelection;
   private RouteSelector routeSelector;

   public ExchangeFinder(RealConnectionPool var1, Address var2, RealCall var3, EventListener var4) {
      Intrinsics.checkNotNullParameter(var1, "connectionPool");
      Intrinsics.checkNotNullParameter(var2, "address");
      Intrinsics.checkNotNullParameter(var3, "call");
      Intrinsics.checkNotNullParameter(var4, "eventListener");
      super();
      this.connectionPool = var1;
      this.address = var2;
      this.call = var3;
      this.eventListener = var4;
   }

   private final RealConnection findConnection(int var1, int var2, int var3, int var4, boolean var5) throws IOException {
      if (this.call.isCanceled()) {
         throw new IOException("Canceled");
      } else {
         RealConnection var8 = this.call.getConnection();
         boolean var6 = true;
         if (var8 != null) {
            synchronized(var8){}

            Socket var7;
            label666: {
               Throwable var10000;
               label665: {
                  boolean var10001;
                  label664: {
                     label663: {
                        try {
                           if (var8.getNoNewExchanges() || !this.sameHostAndPort(var8.route().address().url())) {
                              break label663;
                           }
                        } catch (Throwable var39) {
                           var10000 = var39;
                           var10001 = false;
                           break label665;
                        }

                        var7 = null;
                        break label664;
                     }

                     try {
                        var7 = this.call.releaseConnectionNoEvents$okhttp();
                     } catch (Throwable var38) {
                        var10000 = var38;
                        var10001 = false;
                        break label665;
                     }
                  }

                  label654:
                  try {
                     Unit var9 = Unit.INSTANCE;
                     break label666;
                  } catch (Throwable var37) {
                     var10000 = var37;
                     var10001 = false;
                     break label654;
                  }
               }

               Throwable var41 = var10000;
               throw var41;
            }

            if (this.call.getConnection() != null) {
               boolean var40;
               if (var7 == null) {
                  var40 = var6;
               } else {
                  var40 = false;
               }

               if (var40) {
                  return var8;
               }

               throw new IllegalStateException("Check failed.".toString());
            }

            if (var7 != null) {
               Util.closeQuietly(var7);
            }

            this.eventListener.connectionReleased((Call)this.call, (Connection)var8);
         }

         this.refusedStreamCount = 0;
         this.connectionShutdownCount = 0;
         this.otherFailureCount = 0;
         RealConnection var49;
         if (this.connectionPool.callAcquirePooledConnection(this.address, this.call, (List)null, false)) {
            var49 = this.call.getConnection();
            Intrinsics.checkNotNull(var49);
            this.eventListener.connectionAcquired((Call)this.call, (Connection)var49);
            return var49;
         } else {
            Route var42;
            List var43;
            label675: {
               RouteSelector.Selection var44;
               label646: {
                  var42 = this.nextRouteToTry;
                  if (var42 != null) {
                     Intrinsics.checkNotNull(var42);
                     this.nextRouteToTry = null;
                  } else {
                     var44 = this.routeSelection;
                     if (var44 == null) {
                        break label646;
                     }

                     Intrinsics.checkNotNull(var44);
                     if (!var44.hasNext()) {
                        break label646;
                     }

                     var44 = this.routeSelection;
                     Intrinsics.checkNotNull(var44);
                     var42 = var44.next();
                  }

                  var43 = null;
                  break label675;
               }

               RouteSelector var45 = this.routeSelector;
               RouteSelector var47 = var45;
               if (var45 == null) {
                  var47 = new RouteSelector(this.address, this.call.getClient().getRouteDatabase(), (Call)this.call, this.eventListener);
                  this.routeSelector = var47;
               }

               var44 = var47.next();
               this.routeSelection = var44;
               var43 = var44.getRoutes();
               if (this.call.isCanceled()) {
                  throw new IOException("Canceled");
               }

               if (this.connectionPool.callAcquirePooledConnection(this.address, this.call, var43, false)) {
                  var49 = this.call.getConnection();
                  Intrinsics.checkNotNull(var49);
                  this.eventListener.connectionAcquired((Call)this.call, (Connection)var49);
                  return var49;
               }

               var42 = var44.next();
            }

            RealConnection var46 = new RealConnection(this.connectionPool, var42);
            this.call.setConnectionToCancel(var46);

            try {
               var46.connect(var1, var2, var3, var4, var5, (Call)this.call, this.eventListener);
            } finally {
               this.call.setConnectionToCancel((RealConnection)null);
            }

            this.call.getClient().getRouteDatabase().connected(var46.route());
            if (this.connectionPool.callAcquirePooledConnection(this.address, this.call, var43, true)) {
               var8 = this.call.getConnection();
               Intrinsics.checkNotNull(var8);
               this.nextRouteToTry = var42;
               Util.closeQuietly(var46.socket());
               this.eventListener.connectionAcquired((Call)this.call, (Connection)var8);
               return var8;
            } else {
               synchronized(var46){}

               try {
                  this.connectionPool.put(var46);
                  this.call.acquireConnectionNoEvents(var46);
                  Unit var48 = Unit.INSTANCE;
               } finally {
                  ;
               }

               this.eventListener.connectionAcquired((Call)this.call, (Connection)var46);
               return var46;
            }
         }
      }
   }

   private final RealConnection findHealthyConnection(int var1, int var2, int var3, int var4, boolean var5, boolean var6) throws IOException {
      while(true) {
         RealConnection var9 = this.findConnection(var1, var2, var3, var4, var5);
         if (var9.isHealthy(var6)) {
            return var9;
         }

         var9.noNewExchanges$okhttp();
         if (this.nextRouteToTry == null) {
            RouteSelector.Selection var10 = this.routeSelection;
            boolean var8 = true;
            boolean var7;
            if (var10 == null) {
               var7 = true;
            } else {
               var7 = var10.hasNext();
            }

            if (!var7) {
               RouteSelector var11 = this.routeSelector;
               if (var11 == null) {
                  var7 = var8;
               } else {
                  var7 = var11.hasNext();
               }

               if (!var7) {
                  throw new IOException("exhausted all routes");
               }
            }
         }
      }
   }

   private final Route retryRoute() {
      if (this.refusedStreamCount <= 1 && this.connectionShutdownCount <= 1 && this.otherFailureCount <= 0) {
         RealConnection var3 = this.call.getConnection();
         if (var3 == null) {
            return null;
         } else {
            synchronized(var3){}

            Throwable var10000;
            label189: {
               int var1;
               boolean var10001;
               try {
                  var1 = var3.getRouteFailureCount$okhttp();
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label189;
               }

               if (var1 != 0) {
                  return null;
               }

               boolean var2;
               try {
                  var2 = Util.canReuseConnectionFor(var3.route().address().url(), this.getAddress$okhttp().url());
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label189;
               }

               if (!var2) {
                  return null;
               }

               Route var17;
               try {
                  var17 = var3.route();
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label189;
               }

               return var17;
            }

            Throwable var4 = var10000;
            throw var4;
         }
      } else {
         return null;
      }
   }

   public final ExchangeCodec find(OkHttpClient var1, RealInterceptorChain var2) {
      Intrinsics.checkNotNullParameter(var1, "client");
      Intrinsics.checkNotNullParameter(var2, "chain");

      RouteException var16;
      label33: {
         IOException var10000;
         label32: {
            int var3;
            int var4;
            int var5;
            int var6;
            boolean var7;
            boolean var8;
            boolean var10001;
            label31: {
               label30: {
                  try {
                     var3 = var2.getConnectTimeoutMillis$okhttp();
                     var6 = var2.getReadTimeoutMillis$okhttp();
                     var4 = var2.getWriteTimeoutMillis$okhttp();
                     var5 = var1.pingIntervalMillis();
                     var8 = var1.retryOnConnectionFailure();
                     if (!Intrinsics.areEqual(var2.getRequest$okhttp().method(), "GET")) {
                        break label30;
                     }
                  } catch (RouteException var11) {
                     var16 = var11;
                     var10001 = false;
                     break label33;
                  } catch (IOException var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label32;
                  }

                  var7 = false;
                  break label31;
               }

               var7 = true;
            }

            try {
               ExchangeCodec var15 = this.findHealthyConnection(var3, var6, var4, var5, var8, var7).newCodec$okhttp(var1, var2);
               return var15;
            } catch (RouteException var9) {
               var16 = var9;
               var10001 = false;
               break label33;
            } catch (IOException var10) {
               var10000 = var10;
               var10001 = false;
            }
         }

         IOException var13 = var10000;
         this.trackFailure(var13);
         throw new RouteException(var13);
      }

      RouteException var14 = var16;
      this.trackFailure(var14.getLastConnectException());
      throw var14;
   }

   public final Address getAddress$okhttp() {
      return this.address;
   }

   public final boolean retryAfterFailure() {
      int var2 = this.refusedStreamCount;
      boolean var1 = false;
      if (var2 == 0 && this.connectionShutdownCount == 0 && this.otherFailureCount == 0) {
         return false;
      } else if (this.nextRouteToTry != null) {
         return true;
      } else {
         Route var3 = this.retryRoute();
         if (var3 != null) {
            this.nextRouteToTry = var3;
            return true;
         } else {
            RouteSelector.Selection var4 = this.routeSelection;
            if (var4 != null && var4.hasNext()) {
               var1 = true;
            }

            if (var1) {
               return true;
            } else {
               RouteSelector var5 = this.routeSelector;
               return var5 == null ? true : var5.hasNext();
            }
         }
      }
   }

   public final boolean sameHostAndPort(HttpUrl var1) {
      Intrinsics.checkNotNullParameter(var1, "url");
      HttpUrl var3 = this.address.url();
      boolean var2;
      if (var1.port() == var3.port() && Intrinsics.areEqual(var1.host(), var3.host())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public final void trackFailure(IOException var1) {
      Intrinsics.checkNotNullParameter(var1, "e");
      this.nextRouteToTry = null;
      if (var1 instanceof StreamResetException && ((StreamResetException)var1).errorCode == ErrorCode.REFUSED_STREAM) {
         ++this.refusedStreamCount;
      } else if (var1 instanceof ConnectionShutdownException) {
         ++this.connectionShutdownCount;
      } else {
         ++this.otherFailureCount;
      }

   }
}
