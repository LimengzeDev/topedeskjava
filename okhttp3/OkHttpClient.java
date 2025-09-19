package okhttp3;

import java.net.Proxy;
import java.net.ProxySelector;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.proxy.NullProxySelector;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.OkHostnameVerifier;
import okhttp3.internal.ws.RealWebSocket;
import okhttp3.internal.ws.WebSocketExtensions;

@Metadata(
   d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 y2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002xyB\u0007\b\u0016¢\u0006\u0002\u0010\u0004B\u000f\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\r\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\bSJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0002\bTJ\r\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0002\bUJ\r\u0010\u0014\u001a\u00020\u0015H\u0007¢\u0006\u0002\bVJ\r\u0010\u0017\u001a\u00020\u000fH\u0007¢\u0006\u0002\bWJ\r\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0002\bXJ\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0007¢\u0006\u0002\bYJ\r\u0010\u001f\u001a\u00020 H\u0007¢\u0006\u0002\bZJ\r\u0010\"\u001a\u00020#H\u0007¢\u0006\u0002\b[J\r\u0010%\u001a\u00020&H\u0007¢\u0006\u0002\b\\J\r\u0010(\u001a\u00020)H\u0007¢\u0006\u0002\b]J\r\u0010+\u001a\u00020,H\u0007¢\u0006\u0002\b^J\r\u0010.\u001a\u00020,H\u0007¢\u0006\u0002\b_J\r\u0010/\u001a\u000200H\u0007¢\u0006\u0002\b`J\u0013\u00102\u001a\b\u0012\u0004\u0012\u0002030\u001cH\u0007¢\u0006\u0002\baJ\u0013\u00107\u001a\b\u0012\u0004\u0012\u0002030\u001cH\u0007¢\u0006\u0002\bbJ\b\u0010c\u001a\u00020\u0006H\u0016J\u0010\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020gH\u0016J\u0018\u0010h\u001a\u00020i2\u0006\u0010f\u001a\u00020g2\u0006\u0010j\u001a\u00020kH\u0016J\r\u00108\u001a\u00020\u000fH\u0007¢\u0006\u0002\blJ\u0013\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u001cH\u0007¢\u0006\u0002\bmJ\u000f\u0010;\u001a\u0004\u0018\u00010<H\u0007¢\u0006\u0002\bnJ\r\u0010>\u001a\u00020\tH\u0007¢\u0006\u0002\boJ\r\u0010?\u001a\u00020@H\u0007¢\u0006\u0002\bpJ\r\u0010B\u001a\u00020\u000fH\u0007¢\u0006\u0002\bqJ\r\u0010C\u001a\u00020,H\u0007¢\u0006\u0002\brJ\r\u0010H\u001a\u00020IH\u0007¢\u0006\u0002\bsJ\r\u0010K\u001a\u00020LH\u0007¢\u0006\u0002\btJ\b\u0010u\u001a\u00020vH\u0002J\r\u0010O\u001a\u00020\u000fH\u0007¢\u0006\u0002\bwR\u0013\u0010\b\u001a\u00020\t8G¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\nR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f8G¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\rR\u0013\u0010\u000e\u001a\u00020\u000f8G¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0010R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u00128G¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0013R\u0013\u0010\u0014\u001a\u00020\u00158G¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0016R\u0013\u0010\u0017\u001a\u00020\u000f8G¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u0018\u001a\u00020\u00198G¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8G¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001eR\u0013\u0010\u001f\u001a\u00020 8G¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010!R\u0013\u0010\"\u001a\u00020#8G¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010$R\u0013\u0010%\u001a\u00020&8G¢\u0006\b\n\u0000\u001a\u0004\b%\u0010'R\u0013\u0010(\u001a\u00020)8G¢\u0006\b\n\u0000\u001a\u0004\b(\u0010*R\u0013\u0010+\u001a\u00020,8G¢\u0006\b\n\u0000\u001a\u0004\b+\u0010-R\u0013\u0010.\u001a\u00020,8G¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0013\u0010/\u001a\u0002008G¢\u0006\b\n\u0000\u001a\u0004\b/\u00101R\u0019\u00102\u001a\b\u0012\u0004\u0012\u0002030\u001c8G¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001eR\u0013\u00104\u001a\u0002058G¢\u0006\b\n\u0000\u001a\u0004\b4\u00106R\u0019\u00107\u001a\b\u0012\u0004\u0012\u0002030\u001c8G¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u001eR\u0013\u00108\u001a\u00020\u000f8G¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0010R\u0019\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u001c8G¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u001eR\u0015\u0010;\u001a\u0004\u0018\u00010<8G¢\u0006\b\n\u0000\u001a\u0004\b;\u0010=R\u0013\u0010>\u001a\u00020\t8G¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\nR\u0013\u0010?\u001a\u00020@8G¢\u0006\b\n\u0000\u001a\u0004\b?\u0010AR\u0013\u0010B\u001a\u00020\u000f8G¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\u0010R\u0013\u0010C\u001a\u00020,8G¢\u0006\b\n\u0000\u001a\u0004\bC\u0010-R\u0011\u0010D\u001a\u00020E¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010H\u001a\u00020I8G¢\u0006\b\n\u0000\u001a\u0004\bH\u0010JR\u0011\u0010K\u001a\u00020L8G¢\u0006\u0006\u001a\u0004\bK\u0010MR\u0010\u0010N\u001a\u0004\u0018\u00010LX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010O\u001a\u00020\u000f8G¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\u0010R\u0015\u0010P\u001a\u0004\u0018\u00010Q8G¢\u0006\b\n\u0000\u001a\u0004\bP\u0010R¨\u0006z"},
   d2 = {"Lokhttp3/OkHttpClient;", "", "Lokhttp3/Call$Factory;", "Lokhttp3/WebSocket$Factory;", "()V", "builder", "Lokhttp3/OkHttpClient$Builder;", "(Lokhttp3/OkHttpClient$Builder;)V", "authenticator", "Lokhttp3/Authenticator;", "()Lokhttp3/Authenticator;", "cache", "Lokhttp3/Cache;", "()Lokhttp3/Cache;", "callTimeoutMillis", "", "()I", "certificateChainCleaner", "Lokhttp3/internal/tls/CertificateChainCleaner;", "()Lokhttp3/internal/tls/CertificateChainCleaner;", "certificatePinner", "Lokhttp3/CertificatePinner;", "()Lokhttp3/CertificatePinner;", "connectTimeoutMillis", "connectionPool", "Lokhttp3/ConnectionPool;", "()Lokhttp3/ConnectionPool;", "connectionSpecs", "", "Lokhttp3/ConnectionSpec;", "()Ljava/util/List;", "cookieJar", "Lokhttp3/CookieJar;", "()Lokhttp3/CookieJar;", "dispatcher", "Lokhttp3/Dispatcher;", "()Lokhttp3/Dispatcher;", "dns", "Lokhttp3/Dns;", "()Lokhttp3/Dns;", "eventListenerFactory", "Lokhttp3/EventListener$Factory;", "()Lokhttp3/EventListener$Factory;", "followRedirects", "", "()Z", "followSslRedirects", "hostnameVerifier", "Ljavax/net/ssl/HostnameVerifier;", "()Ljavax/net/ssl/HostnameVerifier;", "interceptors", "Lokhttp3/Interceptor;", "minWebSocketMessageToCompress", "", "()J", "networkInterceptors", "pingIntervalMillis", "protocols", "Lokhttp3/Protocol;", "proxy", "Ljava/net/Proxy;", "()Ljava/net/Proxy;", "proxyAuthenticator", "proxySelector", "Ljava/net/ProxySelector;", "()Ljava/net/ProxySelector;", "readTimeoutMillis", "retryOnConnectionFailure", "routeDatabase", "Lokhttp3/internal/connection/RouteDatabase;", "getRouteDatabase", "()Lokhttp3/internal/connection/RouteDatabase;", "socketFactory", "Ljavax/net/SocketFactory;", "()Ljavax/net/SocketFactory;", "sslSocketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "()Ljavax/net/ssl/SSLSocketFactory;", "sslSocketFactoryOrNull", "writeTimeoutMillis", "x509TrustManager", "Ljavax/net/ssl/X509TrustManager;", "()Ljavax/net/ssl/X509TrustManager;", "-deprecated_authenticator", "-deprecated_cache", "-deprecated_callTimeoutMillis", "-deprecated_certificatePinner", "-deprecated_connectTimeoutMillis", "-deprecated_connectionPool", "-deprecated_connectionSpecs", "-deprecated_cookieJar", "-deprecated_dispatcher", "-deprecated_dns", "-deprecated_eventListenerFactory", "-deprecated_followRedirects", "-deprecated_followSslRedirects", "-deprecated_hostnameVerifier", "-deprecated_interceptors", "-deprecated_networkInterceptors", "newBuilder", "newCall", "Lokhttp3/Call;", "request", "Lokhttp3/Request;", "newWebSocket", "Lokhttp3/WebSocket;", "listener", "Lokhttp3/WebSocketListener;", "-deprecated_pingIntervalMillis", "-deprecated_protocols", "-deprecated_proxy", "-deprecated_proxyAuthenticator", "-deprecated_proxySelector", "-deprecated_readTimeoutMillis", "-deprecated_retryOnConnectionFailure", "-deprecated_socketFactory", "-deprecated_sslSocketFactory", "verifyClientState", "", "-deprecated_writeTimeoutMillis", "Builder", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class OkHttpClient implements Cloneable, Call.Factory, WebSocket.Factory {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final List<ConnectionSpec> DEFAULT_CONNECTION_SPECS;
   private static final List<Protocol> DEFAULT_PROTOCOLS;
   private final Authenticator authenticator;
   private final Cache cache;
   private final int callTimeoutMillis;
   private final CertificateChainCleaner certificateChainCleaner;
   private final CertificatePinner certificatePinner;
   private final int connectTimeoutMillis;
   private final ConnectionPool connectionPool;
   private final List<ConnectionSpec> connectionSpecs;
   private final CookieJar cookieJar;
   private final Dispatcher dispatcher;
   private final Dns dns;
   private final EventListener.Factory eventListenerFactory;
   private final boolean followRedirects;
   private final boolean followSslRedirects;
   private final HostnameVerifier hostnameVerifier;
   private final List<Interceptor> interceptors;
   private final long minWebSocketMessageToCompress;
   private final List<Interceptor> networkInterceptors;
   private final int pingIntervalMillis;
   private final List<Protocol> protocols;
   private final Proxy proxy;
   private final Authenticator proxyAuthenticator;
   private final ProxySelector proxySelector;
   private final int readTimeoutMillis;
   private final boolean retryOnConnectionFailure;
   private final RouteDatabase routeDatabase;
   private final SocketFactory socketFactory;
   private final SSLSocketFactory sslSocketFactoryOrNull;
   private final int writeTimeoutMillis;
   private final X509TrustManager x509TrustManager;

   static {
      DEFAULT_PROTOCOLS = Util.immutableListOf(Protocol.HTTP_2, Protocol.HTTP_1_1);
      DEFAULT_CONNECTION_SPECS = Util.immutableListOf(ConnectionSpec.MODERN_TLS, ConnectionSpec.CLEARTEXT);
   }

   public OkHttpClient() {
      this(new Builder());
   }

   public OkHttpClient(Builder var1) {
      Intrinsics.checkNotNullParameter(var1, "builder");
      super();
      this.dispatcher = var1.getDispatcher$okhttp();
      this.connectionPool = var1.getConnectionPool$okhttp();
      this.interceptors = Util.toImmutableList(var1.getInterceptors$okhttp());
      this.networkInterceptors = Util.toImmutableList(var1.getNetworkInterceptors$okhttp());
      this.eventListenerFactory = var1.getEventListenerFactory$okhttp();
      this.retryOnConnectionFailure = var1.getRetryOnConnectionFailure$okhttp();
      this.authenticator = var1.getAuthenticator$okhttp();
      this.followRedirects = var1.getFollowRedirects$okhttp();
      this.followSslRedirects = var1.getFollowSslRedirects$okhttp();
      this.cookieJar = var1.getCookieJar$okhttp();
      this.cache = var1.getCache$okhttp();
      this.dns = var1.getDns$okhttp();
      this.proxy = var1.getProxy$okhttp();
      ProxySelector var6;
      if (var1.getProxy$okhttp() != null) {
         var6 = (ProxySelector)NullProxySelector.INSTANCE;
      } else {
         var6 = var1.getProxySelector$okhttp();
         ProxySelector var5 = var6;
         if (var6 == null) {
            var5 = ProxySelector.getDefault();
         }

         var6 = var5;
         if (var5 == null) {
            var6 = (ProxySelector)NullProxySelector.INSTANCE;
         }
      }

      this.proxySelector = var6;
      this.proxyAuthenticator = var1.getProxyAuthenticator$okhttp();
      this.socketFactory = var1.getSocketFactory$okhttp();
      List var7 = var1.getConnectionSpecs$okhttp();
      this.connectionSpecs = var7;
      this.protocols = var1.getProtocols$okhttp();
      this.hostnameVerifier = var1.getHostnameVerifier$okhttp();
      this.callTimeoutMillis = var1.getCallTimeout$okhttp();
      this.connectTimeoutMillis = var1.getConnectTimeout$okhttp();
      this.readTimeoutMillis = var1.getReadTimeout$okhttp();
      this.writeTimeoutMillis = var1.getWriteTimeout$okhttp();
      this.pingIntervalMillis = var1.getPingInterval$okhttp();
      this.minWebSocketMessageToCompress = var1.getMinWebSocketMessageToCompress$okhttp();
      RouteDatabase var12 = var1.getRouteDatabase$okhttp();
      RouteDatabase var9 = var12;
      if (var12 == null) {
         var9 = new RouteDatabase();
      }

      this.routeDatabase = var9;
      Iterable var10 = (Iterable)var7;
      boolean var4 = var10 instanceof Collection;
      boolean var3 = true;
      boolean var2;
      if (var4 && ((Collection)var10).isEmpty()) {
         var2 = var3;
      } else {
         Iterator var11 = var10.iterator();

         while(true) {
            var2 = var3;
            if (!var11.hasNext()) {
               break;
            }

            if (((ConnectionSpec)var11.next()).isTls()) {
               var2 = false;
               break;
            }
         }
      }

      if (var2) {
         this.sslSocketFactoryOrNull = null;
         this.certificateChainCleaner = null;
         this.x509TrustManager = null;
         this.certificatePinner = CertificatePinner.DEFAULT;
      } else {
         CertificatePinner var8;
         CertificateChainCleaner var13;
         if (var1.getSslSocketFactoryOrNull$okhttp() != null) {
            this.sslSocketFactoryOrNull = var1.getSslSocketFactoryOrNull$okhttp();
            var13 = var1.getCertificateChainCleaner$okhttp();
            Intrinsics.checkNotNull(var13);
            this.certificateChainCleaner = var13;
            X509TrustManager var15 = var1.getX509TrustManagerOrNull$okhttp();
            Intrinsics.checkNotNull(var15);
            this.x509TrustManager = var15;
            var8 = var1.getCertificatePinner$okhttp();
            Intrinsics.checkNotNull(var13);
            this.certificatePinner = var8.withCertificateChainCleaner$okhttp(var13);
         } else {
            X509TrustManager var14 = Platform.Companion.get().platformTrustManager();
            this.x509TrustManager = var14;
            Platform var16 = Platform.Companion.get();
            Intrinsics.checkNotNull(var14);
            this.sslSocketFactoryOrNull = var16.newSslSocketFactory(var14);
            CertificateChainCleaner.Companion var17 = CertificateChainCleaner.Companion;
            Intrinsics.checkNotNull(var14);
            var13 = var17.get(var14);
            this.certificateChainCleaner = var13;
            var8 = var1.getCertificatePinner$okhttp();
            Intrinsics.checkNotNull(var13);
            this.certificatePinner = var8.withCertificateChainCleaner$okhttp(var13);
         }
      }

      this.verifyClientState();
   }

   private final void verifyClientState() {
      boolean var3 = this.interceptors.contains((Object)null);
      boolean var2 = true;
      if (var3 ^ true) {
         if (!(this.networkInterceptors.contains((Object)null) ^ true)) {
            throw new IllegalStateException(Intrinsics.stringPlus("Null network interceptor: ", this.networkInterceptors()).toString());
         } else {
            boolean var1;
            label84: {
               Iterable var4 = (Iterable)this.connectionSpecs;
               if (!(var4 instanceof Collection) || !((Collection)var4).isEmpty()) {
                  Iterator var5 = var4.iterator();

                  while(var5.hasNext()) {
                     if (((ConnectionSpec)var5.next()).isTls()) {
                        var1 = false;
                        break label84;
                     }
                  }
               }

               var1 = true;
            }

            if (var1) {
               if (this.sslSocketFactoryOrNull == null) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               if (!var1) {
                  throw new IllegalStateException("Check failed.".toString());
               }

               if (this.certificateChainCleaner == null) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               if (!var1) {
                  throw new IllegalStateException("Check failed.".toString());
               }

               if (this.x509TrustManager == null) {
                  var1 = var2;
               } else {
                  var1 = false;
               }

               if (!var1) {
                  throw new IllegalStateException("Check failed.".toString());
               }

               if (!Intrinsics.areEqual(this.certificatePinner, CertificatePinner.DEFAULT)) {
                  throw new IllegalStateException("Check failed.".toString());
               }
            } else {
               if (this.sslSocketFactoryOrNull == null) {
                  throw new IllegalStateException("sslSocketFactory == null".toString());
               }

               if (this.certificateChainCleaner == null) {
                  throw new IllegalStateException("certificateChainCleaner == null".toString());
               }

               if (this.x509TrustManager == null) {
                  throw new IllegalStateException("x509TrustManager == null".toString());
               }
            }

         }
      } else {
         throw new IllegalStateException(Intrinsics.stringPlus("Null interceptor: ", this.interceptors()).toString());
      }
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "authenticator",
   imports = {}
)
   )
   public final Authenticator _deprecated_authenticator/* $FF was: -deprecated_authenticator*/() {
      return this.authenticator;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "cache",
   imports = {}
)
   )
   public final Cache _deprecated_cache/* $FF was: -deprecated_cache*/() {
      return this.cache;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "callTimeoutMillis",
   imports = {}
)
   )
   public final int _deprecated_callTimeoutMillis/* $FF was: -deprecated_callTimeoutMillis*/() {
      return this.callTimeoutMillis;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "certificatePinner",
   imports = {}
)
   )
   public final CertificatePinner _deprecated_certificatePinner/* $FF was: -deprecated_certificatePinner*/() {
      return this.certificatePinner;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "connectTimeoutMillis",
   imports = {}
)
   )
   public final int _deprecated_connectTimeoutMillis/* $FF was: -deprecated_connectTimeoutMillis*/() {
      return this.connectTimeoutMillis;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "connectionPool",
   imports = {}
)
   )
   public final ConnectionPool _deprecated_connectionPool/* $FF was: -deprecated_connectionPool*/() {
      return this.connectionPool;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "connectionSpecs",
   imports = {}
)
   )
   public final List<ConnectionSpec> _deprecated_connectionSpecs/* $FF was: -deprecated_connectionSpecs*/() {
      return this.connectionSpecs;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "cookieJar",
   imports = {}
)
   )
   public final CookieJar _deprecated_cookieJar/* $FF was: -deprecated_cookieJar*/() {
      return this.cookieJar;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "dispatcher",
   imports = {}
)
   )
   public final Dispatcher _deprecated_dispatcher/* $FF was: -deprecated_dispatcher*/() {
      return this.dispatcher;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "dns",
   imports = {}
)
   )
   public final Dns _deprecated_dns/* $FF was: -deprecated_dns*/() {
      return this.dns;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "eventListenerFactory",
   imports = {}
)
   )
   public final EventListener.Factory _deprecated_eventListenerFactory/* $FF was: -deprecated_eventListenerFactory*/() {
      return this.eventListenerFactory;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "followRedirects",
   imports = {}
)
   )
   public final boolean _deprecated_followRedirects/* $FF was: -deprecated_followRedirects*/() {
      return this.followRedirects;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "followSslRedirects",
   imports = {}
)
   )
   public final boolean _deprecated_followSslRedirects/* $FF was: -deprecated_followSslRedirects*/() {
      return this.followSslRedirects;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "hostnameVerifier",
   imports = {}
)
   )
   public final HostnameVerifier _deprecated_hostnameVerifier/* $FF was: -deprecated_hostnameVerifier*/() {
      return this.hostnameVerifier;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "interceptors",
   imports = {}
)
   )
   public final List<Interceptor> _deprecated_interceptors/* $FF was: -deprecated_interceptors*/() {
      return this.interceptors;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "networkInterceptors",
   imports = {}
)
   )
   public final List<Interceptor> _deprecated_networkInterceptors/* $FF was: -deprecated_networkInterceptors*/() {
      return this.networkInterceptors;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "pingIntervalMillis",
   imports = {}
)
   )
   public final int _deprecated_pingIntervalMillis/* $FF was: -deprecated_pingIntervalMillis*/() {
      return this.pingIntervalMillis;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "protocols",
   imports = {}
)
   )
   public final List<Protocol> _deprecated_protocols/* $FF was: -deprecated_protocols*/() {
      return this.protocols;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "proxy",
   imports = {}
)
   )
   public final Proxy _deprecated_proxy/* $FF was: -deprecated_proxy*/() {
      return this.proxy;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "proxyAuthenticator",
   imports = {}
)
   )
   public final Authenticator _deprecated_proxyAuthenticator/* $FF was: -deprecated_proxyAuthenticator*/() {
      return this.proxyAuthenticator;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "proxySelector",
   imports = {}
)
   )
   public final ProxySelector _deprecated_proxySelector/* $FF was: -deprecated_proxySelector*/() {
      return this.proxySelector;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "readTimeoutMillis",
   imports = {}
)
   )
   public final int _deprecated_readTimeoutMillis/* $FF was: -deprecated_readTimeoutMillis*/() {
      return this.readTimeoutMillis;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "retryOnConnectionFailure",
   imports = {}
)
   )
   public final boolean _deprecated_retryOnConnectionFailure/* $FF was: -deprecated_retryOnConnectionFailure*/() {
      return this.retryOnConnectionFailure;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "socketFactory",
   imports = {}
)
   )
   public final SocketFactory _deprecated_socketFactory/* $FF was: -deprecated_socketFactory*/() {
      return this.socketFactory;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "sslSocketFactory",
   imports = {}
)
   )
   public final SSLSocketFactory _deprecated_sslSocketFactory/* $FF was: -deprecated_sslSocketFactory*/() {
      return this.sslSocketFactory();
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "writeTimeoutMillis",
   imports = {}
)
   )
   public final int _deprecated_writeTimeoutMillis/* $FF was: -deprecated_writeTimeoutMillis*/() {
      return this.writeTimeoutMillis;
   }

   public final Authenticator authenticator() {
      return this.authenticator;
   }

   public final Cache cache() {
      return this.cache;
   }

   public final int callTimeoutMillis() {
      return this.callTimeoutMillis;
   }

   public final CertificateChainCleaner certificateChainCleaner() {
      return this.certificateChainCleaner;
   }

   public final CertificatePinner certificatePinner() {
      return this.certificatePinner;
   }

   public Object clone() {
      return super.clone();
   }

   public final int connectTimeoutMillis() {
      return this.connectTimeoutMillis;
   }

   public final ConnectionPool connectionPool() {
      return this.connectionPool;
   }

   public final List<ConnectionSpec> connectionSpecs() {
      return this.connectionSpecs;
   }

   public final CookieJar cookieJar() {
      return this.cookieJar;
   }

   public final Dispatcher dispatcher() {
      return this.dispatcher;
   }

   public final Dns dns() {
      return this.dns;
   }

   public final EventListener.Factory eventListenerFactory() {
      return this.eventListenerFactory;
   }

   public final boolean followRedirects() {
      return this.followRedirects;
   }

   public final boolean followSslRedirects() {
      return this.followSslRedirects;
   }

   public final RouteDatabase getRouteDatabase() {
      return this.routeDatabase;
   }

   public final HostnameVerifier hostnameVerifier() {
      return this.hostnameVerifier;
   }

   public final List<Interceptor> interceptors() {
      return this.interceptors;
   }

   public final long minWebSocketMessageToCompress() {
      return this.minWebSocketMessageToCompress;
   }

   public final List<Interceptor> networkInterceptors() {
      return this.networkInterceptors;
   }

   public Builder newBuilder() {
      return new Builder(this);
   }

   public Call newCall(Request var1) {
      Intrinsics.checkNotNullParameter(var1, "request");
      return (Call)(new RealCall(this, var1, false));
   }

   public WebSocket newWebSocket(Request var1, WebSocketListener var2) {
      Intrinsics.checkNotNullParameter(var1, "request");
      Intrinsics.checkNotNullParameter(var2, "listener");
      RealWebSocket var3 = new RealWebSocket(TaskRunner.INSTANCE, var1, var2, new Random(), (long)this.pingIntervalMillis, (WebSocketExtensions)null, this.minWebSocketMessageToCompress);
      var3.connect(this);
      return (WebSocket)var3;
   }

   public final int pingIntervalMillis() {
      return this.pingIntervalMillis;
   }

   public final List<Protocol> protocols() {
      return this.protocols;
   }

   public final Proxy proxy() {
      return this.proxy;
   }

   public final Authenticator proxyAuthenticator() {
      return this.proxyAuthenticator;
   }

   public final ProxySelector proxySelector() {
      return this.proxySelector;
   }

   public final int readTimeoutMillis() {
      return this.readTimeoutMillis;
   }

   public final boolean retryOnConnectionFailure() {
      return this.retryOnConnectionFailure;
   }

   public final SocketFactory socketFactory() {
      return this.socketFactory;
   }

   public final SSLSocketFactory sslSocketFactory() {
      SSLSocketFactory var1 = this.sslSocketFactoryOrNull;
      if (var1 != null) {
         return var1;
      } else {
         throw new IllegalStateException("CLEARTEXT-only client");
      }
   }

   public final int writeTimeoutMillis() {
      return this.writeTimeoutMillis;
   }

   public final X509TrustManager x509TrustManager() {
      return this.x509TrustManager;
   }

   @Metadata(
      d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0005¢\u0006\u0002\u0010\u0005J?\u0010\u009e\u0001\u001a\u00020\u00002*\b\u0004\u0010\u009f\u0001\u001a#\u0012\u0017\u0012\u00150¡\u0001¢\u0006\u000f\b¢\u0001\u0012\n\b£\u0001\u0012\u0005\b\b(¤\u0001\u0012\u0005\u0012\u00030¥\u00010 \u0001H\u0087\bø\u0001\u0000¢\u0006\u0003\b¦\u0001J\u0010\u0010\u009e\u0001\u001a\u00020\u00002\u0007\u0010§\u0001\u001a\u00020]J?\u0010¨\u0001\u001a\u00020\u00002*\b\u0004\u0010\u009f\u0001\u001a#\u0012\u0017\u0012\u00150¡\u0001¢\u0006\u000f\b¢\u0001\u0012\n\b£\u0001\u0012\u0005\b\b(¤\u0001\u0012\u0005\u0012\u00030¥\u00010 \u0001H\u0087\bø\u0001\u0000¢\u0006\u0003\b©\u0001J\u0010\u0010¨\u0001\u001a\u00020\u00002\u0007\u0010§\u0001\u001a\u00020]J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u0007\u0010ª\u0001\u001a\u00020\u0003J\u0010\u0010\f\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0012\u0010\u0012\u001a\u00020\u00002\b\u0010«\u0001\u001a\u00030¬\u0001H\u0007J\u0019\u0010\u0012\u001a\u00020\u00002\u0007\u0010\u00ad\u0001\u001a\u00020`2\b\u0010®\u0001\u001a\u00030¯\u0001J\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001fJ\u0012\u0010$\u001a\u00020\u00002\b\u0010«\u0001\u001a\u00030¬\u0001H\u0007J\u0019\u0010$\u001a\u00020\u00002\u0007\u0010\u00ad\u0001\u001a\u00020`2\b\u0010®\u0001\u001a\u00030¯\u0001J\u000e\u0010'\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(J\u0014\u0010-\u001a\u00020\u00002\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.J\u000e\u00104\u001a\u00020\u00002\u0006\u00104\u001a\u000205J\u000e\u0010:\u001a\u00020\u00002\u0006\u0010:\u001a\u00020;J\u000e\u0010@\u001a\u00020\u00002\u0006\u0010@\u001a\u00020AJ\u0011\u0010°\u0001\u001a\u00020\u00002\b\u0010°\u0001\u001a\u00030±\u0001J\u000e\u0010F\u001a\u00020\u00002\u0006\u0010F\u001a\u00020GJ\u000e\u0010L\u001a\u00020\u00002\u0006\u0010L\u001a\u00020MJ\u000f\u0010R\u001a\u00020\u00002\u0007\u0010²\u0001\u001a\u00020MJ\u000e\u0010U\u001a\u00020\u00002\u0006\u0010U\u001a\u00020VJ\f\u0010[\u001a\b\u0012\u0004\u0012\u00020]0\\J\u000f\u0010_\u001a\u00020\u00002\u0007\u0010³\u0001\u001a\u00020`J\f\u0010e\u001a\b\u0012\u0004\u0012\u00020]0\\J\u0012\u0010g\u001a\u00020\u00002\b\u0010«\u0001\u001a\u00030¬\u0001H\u0007J\u0019\u0010g\u001a\u00020\u00002\u0007\u0010´\u0001\u001a\u00020`2\b\u0010®\u0001\u001a\u00030¯\u0001J\u0014\u0010j\u001a\u00020\u00002\f\u0010j\u001a\b\u0012\u0004\u0012\u00020k0.J\u0010\u0010n\u001a\u00020\u00002\b\u0010n\u001a\u0004\u0018\u00010oJ\u000e\u0010t\u001a\u00020\u00002\u0006\u0010t\u001a\u00020\u0007J\u000e\u0010w\u001a\u00020\u00002\u0006\u0010w\u001a\u00020xJ\u0012\u0010}\u001a\u00020\u00002\b\u0010«\u0001\u001a\u00030¬\u0001H\u0007J\u0019\u0010}\u001a\u00020\u00002\u0007\u0010\u00ad\u0001\u001a\u00020`2\b\u0010®\u0001\u001a\u00030¯\u0001J\u0010\u0010\u0080\u0001\u001a\u00020\u00002\u0007\u0010\u0080\u0001\u001a\u00020MJ\u0011\u0010\u0089\u0001\u001a\u00020\u00002\b\u0010\u0089\u0001\u001a\u00030\u008a\u0001J\u0013\u0010µ\u0001\u001a\u00020\u00002\b\u0010µ\u0001\u001a\u00030\u0090\u0001H\u0007J\u001b\u0010µ\u0001\u001a\u00020\u00002\b\u0010µ\u0001\u001a\u00030\u0090\u00012\b\u0010¶\u0001\u001a\u00030\u0099\u0001J\u0013\u0010\u0095\u0001\u001a\u00020\u00002\b\u0010«\u0001\u001a\u00030¬\u0001H\u0007J\u001a\u0010\u0095\u0001\u001a\u00020\u00002\u0007\u0010\u00ad\u0001\u001a\u00020`2\b\u0010®\u0001\u001a\u00030¯\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0015\"\u0004\b&\u0010\u0017R\u001a\u0010'\u001a\u00020(X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R \u0010-\u001a\b\u0012\u0004\u0012\u00020/0.X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00104\u001a\u000205X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001a\u0010:\u001a\u00020;X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001a\u0010@\u001a\u00020AX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001a\u0010F\u001a\u00020GX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001a\u0010L\u001a\u00020MX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001a\u0010R\u001a\u00020MX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010O\"\u0004\bT\u0010QR\u001a\u0010U\u001a\u00020VX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020]0\\X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b^\u00101R\u001a\u0010_\u001a\u00020`X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020]0\\X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bf\u00101R\u001a\u0010g\u001a\u00020\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\u0015\"\u0004\bi\u0010\u0017R \u0010j\u001a\b\u0012\u0004\u0012\u00020k0.X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u00101\"\u0004\bm\u00103R\u001c\u0010n\u001a\u0004\u0018\u00010oX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u001a\u0010t\u001a\u00020\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010\t\"\u0004\bv\u0010\u000bR\u001c\u0010w\u001a\u0004\u0018\u00010xX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R\u001a\u0010}\u001a\u00020\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u0010\u0015\"\u0004\b\u007f\u0010\u0017R\u001d\u0010\u0080\u0001\u001a\u00020MX\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0001\u0010O\"\u0005\b\u0082\u0001\u0010QR\"\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0084\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R \u0010\u0089\u0001\u001a\u00030\u008a\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R\"\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u0090\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001d\u0010\u0095\u0001\u001a\u00020\u0013X\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0001\u0010\u0015\"\u0005\b\u0097\u0001\u0010\u0017R\"\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0099\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006·\u0001"},
      d2 = {"Lokhttp3/OkHttpClient$Builder;", "", "okHttpClient", "Lokhttp3/OkHttpClient;", "(Lokhttp3/OkHttpClient;)V", "()V", "authenticator", "Lokhttp3/Authenticator;", "getAuthenticator$okhttp", "()Lokhttp3/Authenticator;", "setAuthenticator$okhttp", "(Lokhttp3/Authenticator;)V", "cache", "Lokhttp3/Cache;", "getCache$okhttp", "()Lokhttp3/Cache;", "setCache$okhttp", "(Lokhttp3/Cache;)V", "callTimeout", "", "getCallTimeout$okhttp", "()I", "setCallTimeout$okhttp", "(I)V", "certificateChainCleaner", "Lokhttp3/internal/tls/CertificateChainCleaner;", "getCertificateChainCleaner$okhttp", "()Lokhttp3/internal/tls/CertificateChainCleaner;", "setCertificateChainCleaner$okhttp", "(Lokhttp3/internal/tls/CertificateChainCleaner;)V", "certificatePinner", "Lokhttp3/CertificatePinner;", "getCertificatePinner$okhttp", "()Lokhttp3/CertificatePinner;", "setCertificatePinner$okhttp", "(Lokhttp3/CertificatePinner;)V", "connectTimeout", "getConnectTimeout$okhttp", "setConnectTimeout$okhttp", "connectionPool", "Lokhttp3/ConnectionPool;", "getConnectionPool$okhttp", "()Lokhttp3/ConnectionPool;", "setConnectionPool$okhttp", "(Lokhttp3/ConnectionPool;)V", "connectionSpecs", "", "Lokhttp3/ConnectionSpec;", "getConnectionSpecs$okhttp", "()Ljava/util/List;", "setConnectionSpecs$okhttp", "(Ljava/util/List;)V", "cookieJar", "Lokhttp3/CookieJar;", "getCookieJar$okhttp", "()Lokhttp3/CookieJar;", "setCookieJar$okhttp", "(Lokhttp3/CookieJar;)V", "dispatcher", "Lokhttp3/Dispatcher;", "getDispatcher$okhttp", "()Lokhttp3/Dispatcher;", "setDispatcher$okhttp", "(Lokhttp3/Dispatcher;)V", "dns", "Lokhttp3/Dns;", "getDns$okhttp", "()Lokhttp3/Dns;", "setDns$okhttp", "(Lokhttp3/Dns;)V", "eventListenerFactory", "Lokhttp3/EventListener$Factory;", "getEventListenerFactory$okhttp", "()Lokhttp3/EventListener$Factory;", "setEventListenerFactory$okhttp", "(Lokhttp3/EventListener$Factory;)V", "followRedirects", "", "getFollowRedirects$okhttp", "()Z", "setFollowRedirects$okhttp", "(Z)V", "followSslRedirects", "getFollowSslRedirects$okhttp", "setFollowSslRedirects$okhttp", "hostnameVerifier", "Ljavax/net/ssl/HostnameVerifier;", "getHostnameVerifier$okhttp", "()Ljavax/net/ssl/HostnameVerifier;", "setHostnameVerifier$okhttp", "(Ljavax/net/ssl/HostnameVerifier;)V", "interceptors", "", "Lokhttp3/Interceptor;", "getInterceptors$okhttp", "minWebSocketMessageToCompress", "", "getMinWebSocketMessageToCompress$okhttp", "()J", "setMinWebSocketMessageToCompress$okhttp", "(J)V", "networkInterceptors", "getNetworkInterceptors$okhttp", "pingInterval", "getPingInterval$okhttp", "setPingInterval$okhttp", "protocols", "Lokhttp3/Protocol;", "getProtocols$okhttp", "setProtocols$okhttp", "proxy", "Ljava/net/Proxy;", "getProxy$okhttp", "()Ljava/net/Proxy;", "setProxy$okhttp", "(Ljava/net/Proxy;)V", "proxyAuthenticator", "getProxyAuthenticator$okhttp", "setProxyAuthenticator$okhttp", "proxySelector", "Ljava/net/ProxySelector;", "getProxySelector$okhttp", "()Ljava/net/ProxySelector;", "setProxySelector$okhttp", "(Ljava/net/ProxySelector;)V", "readTimeout", "getReadTimeout$okhttp", "setReadTimeout$okhttp", "retryOnConnectionFailure", "getRetryOnConnectionFailure$okhttp", "setRetryOnConnectionFailure$okhttp", "routeDatabase", "Lokhttp3/internal/connection/RouteDatabase;", "getRouteDatabase$okhttp", "()Lokhttp3/internal/connection/RouteDatabase;", "setRouteDatabase$okhttp", "(Lokhttp3/internal/connection/RouteDatabase;)V", "socketFactory", "Ljavax/net/SocketFactory;", "getSocketFactory$okhttp", "()Ljavax/net/SocketFactory;", "setSocketFactory$okhttp", "(Ljavax/net/SocketFactory;)V", "sslSocketFactoryOrNull", "Ljavax/net/ssl/SSLSocketFactory;", "getSslSocketFactoryOrNull$okhttp", "()Ljavax/net/ssl/SSLSocketFactory;", "setSslSocketFactoryOrNull$okhttp", "(Ljavax/net/ssl/SSLSocketFactory;)V", "writeTimeout", "getWriteTimeout$okhttp", "setWriteTimeout$okhttp", "x509TrustManagerOrNull", "Ljavax/net/ssl/X509TrustManager;", "getX509TrustManagerOrNull$okhttp", "()Ljavax/net/ssl/X509TrustManager;", "setX509TrustManagerOrNull$okhttp", "(Ljavax/net/ssl/X509TrustManager;)V", "addInterceptor", "block", "Lkotlin/Function1;", "Lokhttp3/Interceptor$Chain;", "Lkotlin/ParameterName;", "name", "chain", "Lokhttp3/Response;", "-addInterceptor", "interceptor", "addNetworkInterceptor", "-addNetworkInterceptor", "build", "duration", "Ljava/time/Duration;", "timeout", "unit", "Ljava/util/concurrent/TimeUnit;", "eventListener", "Lokhttp3/EventListener;", "followProtocolRedirects", "bytes", "interval", "sslSocketFactory", "trustManager", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Builder {
      private Authenticator authenticator;
      private Cache cache;
      private int callTimeout;
      private CertificateChainCleaner certificateChainCleaner;
      private CertificatePinner certificatePinner;
      private int connectTimeout;
      private ConnectionPool connectionPool;
      private List<ConnectionSpec> connectionSpecs;
      private CookieJar cookieJar;
      private Dispatcher dispatcher;
      private Dns dns;
      private EventListener.Factory eventListenerFactory;
      private boolean followRedirects;
      private boolean followSslRedirects;
      private HostnameVerifier hostnameVerifier;
      private final List<Interceptor> interceptors;
      private long minWebSocketMessageToCompress;
      private final List<Interceptor> networkInterceptors;
      private int pingInterval;
      private List<? extends Protocol> protocols;
      private Proxy proxy;
      private Authenticator proxyAuthenticator;
      private ProxySelector proxySelector;
      private int readTimeout;
      private boolean retryOnConnectionFailure;
      private RouteDatabase routeDatabase;
      private SocketFactory socketFactory;
      private SSLSocketFactory sslSocketFactoryOrNull;
      private int writeTimeout;
      private X509TrustManager x509TrustManagerOrNull;

      public Builder() {
         this.dispatcher = new Dispatcher();
         this.connectionPool = new ConnectionPool();
         this.interceptors = (List)(new ArrayList());
         this.networkInterceptors = (List)(new ArrayList());
         this.eventListenerFactory = Util.asFactory(EventListener.NONE);
         this.retryOnConnectionFailure = true;
         this.authenticator = Authenticator.NONE;
         this.followRedirects = true;
         this.followSslRedirects = true;
         this.cookieJar = CookieJar.NO_COOKIES;
         this.dns = Dns.SYSTEM;
         this.proxyAuthenticator = Authenticator.NONE;
         SocketFactory var1 = SocketFactory.getDefault();
         Intrinsics.checkNotNullExpressionValue(var1, "getDefault()");
         this.socketFactory = var1;
         this.connectionSpecs = OkHttpClient.Companion.getDEFAULT_CONNECTION_SPECS$okhttp();
         this.protocols = OkHttpClient.Companion.getDEFAULT_PROTOCOLS$okhttp();
         this.hostnameVerifier = (HostnameVerifier)OkHostnameVerifier.INSTANCE;
         this.certificatePinner = CertificatePinner.DEFAULT;
         this.connectTimeout = 10000;
         this.readTimeout = 10000;
         this.writeTimeout = 10000;
         this.minWebSocketMessageToCompress = 1024L;
      }

      public Builder(OkHttpClient var1) {
         Intrinsics.checkNotNullParameter(var1, "okHttpClient");
         this();
         this.dispatcher = var1.dispatcher();
         this.connectionPool = var1.connectionPool();
         CollectionsKt.addAll((Collection)this.interceptors, (Iterable)var1.interceptors());
         CollectionsKt.addAll((Collection)this.networkInterceptors, (Iterable)var1.networkInterceptors());
         this.eventListenerFactory = var1.eventListenerFactory();
         this.retryOnConnectionFailure = var1.retryOnConnectionFailure();
         this.authenticator = var1.authenticator();
         this.followRedirects = var1.followRedirects();
         this.followSslRedirects = var1.followSslRedirects();
         this.cookieJar = var1.cookieJar();
         this.cache = var1.cache();
         this.dns = var1.dns();
         this.proxy = var1.proxy();
         this.proxySelector = var1.proxySelector();
         this.proxyAuthenticator = var1.proxyAuthenticator();
         this.socketFactory = var1.socketFactory();
         this.sslSocketFactoryOrNull = var1.sslSocketFactoryOrNull;
         this.x509TrustManagerOrNull = var1.x509TrustManager();
         this.connectionSpecs = var1.connectionSpecs();
         this.protocols = var1.protocols();
         this.hostnameVerifier = var1.hostnameVerifier();
         this.certificatePinner = var1.certificatePinner();
         this.certificateChainCleaner = var1.certificateChainCleaner();
         this.callTimeout = var1.callTimeoutMillis();
         this.connectTimeout = var1.connectTimeoutMillis();
         this.readTimeout = var1.readTimeoutMillis();
         this.writeTimeout = var1.writeTimeoutMillis();
         this.pingInterval = var1.pingIntervalMillis();
         this.minWebSocketMessageToCompress = var1.minWebSocketMessageToCompress();
         this.routeDatabase = var1.getRouteDatabase();
      }

      public final Builder _addInterceptor/* $FF was: -addInterceptor*/(Function1<? super Interceptor.Chain, Response> var1) {
         Intrinsics.checkNotNullParameter(var1, "block");
         return this.addInterceptor((Interceptor)(new Interceptor(var1) {
            final Function1<Interceptor.Chain, Response> $block;

            public {
               this.$block = var1;
            }

            public final Response intercept(Interceptor.Chain var1) {
               Intrinsics.checkNotNullParameter(var1, "chain");
               return (Response)this.$block.invoke(var1);
            }
         }));
      }

      public final Builder _addNetworkInterceptor/* $FF was: -addNetworkInterceptor*/(Function1<? super Interceptor.Chain, Response> var1) {
         Intrinsics.checkNotNullParameter(var1, "block");
         return this.addNetworkInterceptor((Interceptor)(new Interceptor(var1) {
            final Function1<Interceptor.Chain, Response> $block;

            public {
               this.$block = var1;
            }

            public final Response intercept(Interceptor.Chain var1) {
               Intrinsics.checkNotNullParameter(var1, "chain");
               return (Response)this.$block.invoke(var1);
            }
         }));
      }

      public final Builder addInterceptor(Interceptor var1) {
         Intrinsics.checkNotNullParameter(var1, "interceptor");
         Builder var2 = (Builder)this;
         ((Collection)this.getInterceptors$okhttp()).add(var1);
         return this;
      }

      public final Builder addNetworkInterceptor(Interceptor var1) {
         Intrinsics.checkNotNullParameter(var1, "interceptor");
         Builder var2 = (Builder)this;
         ((Collection)this.getNetworkInterceptors$okhttp()).add(var1);
         return this;
      }

      public final Builder authenticator(Authenticator var1) {
         Intrinsics.checkNotNullParameter(var1, "authenticator");
         Builder var2 = (Builder)this;
         this.setAuthenticator$okhttp(var1);
         return this;
      }

      public final OkHttpClient build() {
         return new OkHttpClient(this);
      }

      public final Builder cache(Cache var1) {
         Builder var2 = (Builder)this;
         this.setCache$okhttp(var1);
         return this;
      }

      public final Builder callTimeout(long var1, TimeUnit var3) {
         Intrinsics.checkNotNullParameter(var3, "unit");
         Builder var4 = (Builder)this;
         this.setCallTimeout$okhttp(Util.checkDuration("timeout", var1, var3));
         return this;
      }

      public final Builder callTimeout(Duration var1) {
         Intrinsics.checkNotNullParameter(var1, "duration");
         Builder var2 = (Builder)this;
         this.callTimeout(var1.toMillis(), TimeUnit.MILLISECONDS);
         return this;
      }

      public final Builder certificatePinner(CertificatePinner var1) {
         Intrinsics.checkNotNullParameter(var1, "certificatePinner");
         Builder var2 = (Builder)this;
         if (!Intrinsics.areEqual(var1, this.getCertificatePinner$okhttp())) {
            this.setRouteDatabase$okhttp((RouteDatabase)null);
         }

         this.setCertificatePinner$okhttp(var1);
         return this;
      }

      public final Builder connectTimeout(long var1, TimeUnit var3) {
         Intrinsics.checkNotNullParameter(var3, "unit");
         Builder var4 = (Builder)this;
         this.setConnectTimeout$okhttp(Util.checkDuration("timeout", var1, var3));
         return this;
      }

      public final Builder connectTimeout(Duration var1) {
         Intrinsics.checkNotNullParameter(var1, "duration");
         Builder var2 = (Builder)this;
         this.connectTimeout(var1.toMillis(), TimeUnit.MILLISECONDS);
         return this;
      }

      public final Builder connectionPool(ConnectionPool var1) {
         Intrinsics.checkNotNullParameter(var1, "connectionPool");
         Builder var2 = (Builder)this;
         this.setConnectionPool$okhttp(var1);
         return this;
      }

      public final Builder connectionSpecs(List<ConnectionSpec> var1) {
         Intrinsics.checkNotNullParameter(var1, "connectionSpecs");
         Builder var2 = (Builder)this;
         if (!Intrinsics.areEqual(var1, this.getConnectionSpecs$okhttp())) {
            this.setRouteDatabase$okhttp((RouteDatabase)null);
         }

         this.setConnectionSpecs$okhttp(Util.toImmutableList(var1));
         return this;
      }

      public final Builder cookieJar(CookieJar var1) {
         Intrinsics.checkNotNullParameter(var1, "cookieJar");
         Builder var2 = (Builder)this;
         this.setCookieJar$okhttp(var1);
         return this;
      }

      public final Builder dispatcher(Dispatcher var1) {
         Intrinsics.checkNotNullParameter(var1, "dispatcher");
         Builder var2 = (Builder)this;
         this.setDispatcher$okhttp(var1);
         return this;
      }

      public final Builder dns(Dns var1) {
         Intrinsics.checkNotNullParameter(var1, "dns");
         Builder var2 = (Builder)this;
         if (!Intrinsics.areEqual(var1, this.getDns$okhttp())) {
            this.setRouteDatabase$okhttp((RouteDatabase)null);
         }

         this.setDns$okhttp(var1);
         return this;
      }

      public final Builder eventListener(EventListener var1) {
         Intrinsics.checkNotNullParameter(var1, "eventListener");
         Builder var2 = (Builder)this;
         this.setEventListenerFactory$okhttp(Util.asFactory(var1));
         return this;
      }

      public final Builder eventListenerFactory(EventListener.Factory var1) {
         Intrinsics.checkNotNullParameter(var1, "eventListenerFactory");
         Builder var2 = (Builder)this;
         this.setEventListenerFactory$okhttp(var1);
         return this;
      }

      public final Builder followRedirects(boolean var1) {
         Builder var2 = (Builder)this;
         this.setFollowRedirects$okhttp(var1);
         return this;
      }

      public final Builder followSslRedirects(boolean var1) {
         Builder var2 = (Builder)this;
         this.setFollowSslRedirects$okhttp(var1);
         return this;
      }

      public final Authenticator getAuthenticator$okhttp() {
         return this.authenticator;
      }

      public final Cache getCache$okhttp() {
         return this.cache;
      }

      public final int getCallTimeout$okhttp() {
         return this.callTimeout;
      }

      public final CertificateChainCleaner getCertificateChainCleaner$okhttp() {
         return this.certificateChainCleaner;
      }

      public final CertificatePinner getCertificatePinner$okhttp() {
         return this.certificatePinner;
      }

      public final int getConnectTimeout$okhttp() {
         return this.connectTimeout;
      }

      public final ConnectionPool getConnectionPool$okhttp() {
         return this.connectionPool;
      }

      public final List<ConnectionSpec> getConnectionSpecs$okhttp() {
         return this.connectionSpecs;
      }

      public final CookieJar getCookieJar$okhttp() {
         return this.cookieJar;
      }

      public final Dispatcher getDispatcher$okhttp() {
         return this.dispatcher;
      }

      public final Dns getDns$okhttp() {
         return this.dns;
      }

      public final EventListener.Factory getEventListenerFactory$okhttp() {
         return this.eventListenerFactory;
      }

      public final boolean getFollowRedirects$okhttp() {
         return this.followRedirects;
      }

      public final boolean getFollowSslRedirects$okhttp() {
         return this.followSslRedirects;
      }

      public final HostnameVerifier getHostnameVerifier$okhttp() {
         return this.hostnameVerifier;
      }

      public final List<Interceptor> getInterceptors$okhttp() {
         return this.interceptors;
      }

      public final long getMinWebSocketMessageToCompress$okhttp() {
         return this.minWebSocketMessageToCompress;
      }

      public final List<Interceptor> getNetworkInterceptors$okhttp() {
         return this.networkInterceptors;
      }

      public final int getPingInterval$okhttp() {
         return this.pingInterval;
      }

      public final List<Protocol> getProtocols$okhttp() {
         return this.protocols;
      }

      public final Proxy getProxy$okhttp() {
         return this.proxy;
      }

      public final Authenticator getProxyAuthenticator$okhttp() {
         return this.proxyAuthenticator;
      }

      public final ProxySelector getProxySelector$okhttp() {
         return this.proxySelector;
      }

      public final int getReadTimeout$okhttp() {
         return this.readTimeout;
      }

      public final boolean getRetryOnConnectionFailure$okhttp() {
         return this.retryOnConnectionFailure;
      }

      public final RouteDatabase getRouteDatabase$okhttp() {
         return this.routeDatabase;
      }

      public final SocketFactory getSocketFactory$okhttp() {
         return this.socketFactory;
      }

      public final SSLSocketFactory getSslSocketFactoryOrNull$okhttp() {
         return this.sslSocketFactoryOrNull;
      }

      public final int getWriteTimeout$okhttp() {
         return this.writeTimeout;
      }

      public final X509TrustManager getX509TrustManagerOrNull$okhttp() {
         return this.x509TrustManagerOrNull;
      }

      public final Builder hostnameVerifier(HostnameVerifier var1) {
         Intrinsics.checkNotNullParameter(var1, "hostnameVerifier");
         Builder var2 = (Builder)this;
         if (!Intrinsics.areEqual(var1, this.getHostnameVerifier$okhttp())) {
            this.setRouteDatabase$okhttp((RouteDatabase)null);
         }

         this.setHostnameVerifier$okhttp(var1);
         return this;
      }

      public final List<Interceptor> interceptors() {
         return this.interceptors;
      }

      public final Builder minWebSocketMessageToCompress(long var1) {
         Builder var4 = (Builder)this;
         boolean var3;
         if (var1 >= 0L) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            this.setMinWebSocketMessageToCompress$okhttp(var1);
            return this;
         } else {
            throw new IllegalArgumentException(Intrinsics.stringPlus("minWebSocketMessageToCompress must be positive: ", var1).toString());
         }
      }

      public final List<Interceptor> networkInterceptors() {
         return this.networkInterceptors;
      }

      public final Builder pingInterval(long var1, TimeUnit var3) {
         Intrinsics.checkNotNullParameter(var3, "unit");
         Builder var4 = (Builder)this;
         this.setPingInterval$okhttp(Util.checkDuration("interval", var1, var3));
         return this;
      }

      public final Builder pingInterval(Duration var1) {
         Intrinsics.checkNotNullParameter(var1, "duration");
         Builder var2 = (Builder)this;
         this.pingInterval(var1.toMillis(), TimeUnit.MILLISECONDS);
         return this;
      }

      public final Builder protocols(List<? extends Protocol> var1) {
         Intrinsics.checkNotNullParameter(var1, "protocols");
         Builder var5 = (Builder)this;
         var1 = CollectionsKt.toMutableList((Collection)var1);
         boolean var4 = var1.contains(Protocol.H2_PRIOR_KNOWLEDGE);
         boolean var3 = false;
         boolean var2;
         if (!var4 && !var1.contains(Protocol.HTTP_1_1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         if (!var2) {
            throw new IllegalArgumentException(Intrinsics.stringPlus("protocols must contain h2_prior_knowledge or http/1.1: ", var1).toString());
         } else {
            label35: {
               if (var1.contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
                  var2 = var3;
                  if (var1.size() > 1) {
                     break label35;
                  }
               }

               var2 = true;
            }

            if (var2) {
               if (var1.contains(Protocol.HTTP_1_0) ^ true) {
                  if (var1.contains((Object)null) ^ true) {
                     var1.remove(Protocol.SPDY_3);
                     if (!Intrinsics.areEqual(var1, this.getProtocols$okhttp())) {
                        this.setRouteDatabase$okhttp((RouteDatabase)null);
                     }

                     var1 = Collections.unmodifiableList(var1);
                     Intrinsics.checkNotNullExpressionValue(var1, "unmodifiableList(protocolsCopy)");
                     this.setProtocols$okhttp(var1);
                     return this;
                  } else {
                     throw new IllegalArgumentException("protocols must not contain null".toString());
                  }
               } else {
                  throw new IllegalArgumentException(Intrinsics.stringPlus("protocols must not contain http/1.0: ", var1).toString());
               }
            } else {
               throw new IllegalArgumentException(Intrinsics.stringPlus("protocols containing h2_prior_knowledge cannot use other protocols: ", var1).toString());
            }
         }
      }

      public final Builder proxy(Proxy var1) {
         Builder var2 = (Builder)this;
         if (!Intrinsics.areEqual(var1, this.getProxy$okhttp())) {
            this.setRouteDatabase$okhttp((RouteDatabase)null);
         }

         this.setProxy$okhttp(var1);
         return this;
      }

      public final Builder proxyAuthenticator(Authenticator var1) {
         Intrinsics.checkNotNullParameter(var1, "proxyAuthenticator");
         Builder var2 = (Builder)this;
         if (!Intrinsics.areEqual(var1, this.getProxyAuthenticator$okhttp())) {
            this.setRouteDatabase$okhttp((RouteDatabase)null);
         }

         this.setProxyAuthenticator$okhttp(var1);
         return this;
      }

      public final Builder proxySelector(ProxySelector var1) {
         Intrinsics.checkNotNullParameter(var1, "proxySelector");
         Builder var2 = (Builder)this;
         if (!Intrinsics.areEqual(var1, this.getProxySelector$okhttp())) {
            this.setRouteDatabase$okhttp((RouteDatabase)null);
         }

         this.setProxySelector$okhttp(var1);
         return this;
      }

      public final Builder readTimeout(long var1, TimeUnit var3) {
         Intrinsics.checkNotNullParameter(var3, "unit");
         Builder var4 = (Builder)this;
         this.setReadTimeout$okhttp(Util.checkDuration("timeout", var1, var3));
         return this;
      }

      public final Builder readTimeout(Duration var1) {
         Intrinsics.checkNotNullParameter(var1, "duration");
         Builder var2 = (Builder)this;
         this.readTimeout(var1.toMillis(), TimeUnit.MILLISECONDS);
         return this;
      }

      public final Builder retryOnConnectionFailure(boolean var1) {
         Builder var2 = (Builder)this;
         this.setRetryOnConnectionFailure$okhttp(var1);
         return this;
      }

      public final void setAuthenticator$okhttp(Authenticator var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.authenticator = var1;
      }

      public final void setCache$okhttp(Cache var1) {
         this.cache = var1;
      }

      public final void setCallTimeout$okhttp(int var1) {
         this.callTimeout = var1;
      }

      public final void setCertificateChainCleaner$okhttp(CertificateChainCleaner var1) {
         this.certificateChainCleaner = var1;
      }

      public final void setCertificatePinner$okhttp(CertificatePinner var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.certificatePinner = var1;
      }

      public final void setConnectTimeout$okhttp(int var1) {
         this.connectTimeout = var1;
      }

      public final void setConnectionPool$okhttp(ConnectionPool var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.connectionPool = var1;
      }

      public final void setConnectionSpecs$okhttp(List<ConnectionSpec> var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.connectionSpecs = var1;
      }

      public final void setCookieJar$okhttp(CookieJar var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.cookieJar = var1;
      }

      public final void setDispatcher$okhttp(Dispatcher var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.dispatcher = var1;
      }

      public final void setDns$okhttp(Dns var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.dns = var1;
      }

      public final void setEventListenerFactory$okhttp(EventListener.Factory var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.eventListenerFactory = var1;
      }

      public final void setFollowRedirects$okhttp(boolean var1) {
         this.followRedirects = var1;
      }

      public final void setFollowSslRedirects$okhttp(boolean var1) {
         this.followSslRedirects = var1;
      }

      public final void setHostnameVerifier$okhttp(HostnameVerifier var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.hostnameVerifier = var1;
      }

      public final void setMinWebSocketMessageToCompress$okhttp(long var1) {
         this.minWebSocketMessageToCompress = var1;
      }

      public final void setPingInterval$okhttp(int var1) {
         this.pingInterval = var1;
      }

      public final void setProtocols$okhttp(List<? extends Protocol> var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.protocols = var1;
      }

      public final void setProxy$okhttp(Proxy var1) {
         this.proxy = var1;
      }

      public final void setProxyAuthenticator$okhttp(Authenticator var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.proxyAuthenticator = var1;
      }

      public final void setProxySelector$okhttp(ProxySelector var1) {
         this.proxySelector = var1;
      }

      public final void setReadTimeout$okhttp(int var1) {
         this.readTimeout = var1;
      }

      public final void setRetryOnConnectionFailure$okhttp(boolean var1) {
         this.retryOnConnectionFailure = var1;
      }

      public final void setRouteDatabase$okhttp(RouteDatabase var1) {
         this.routeDatabase = var1;
      }

      public final void setSocketFactory$okhttp(SocketFactory var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.socketFactory = var1;
      }

      public final void setSslSocketFactoryOrNull$okhttp(SSLSocketFactory var1) {
         this.sslSocketFactoryOrNull = var1;
      }

      public final void setWriteTimeout$okhttp(int var1) {
         this.writeTimeout = var1;
      }

      public final void setX509TrustManagerOrNull$okhttp(X509TrustManager var1) {
         this.x509TrustManagerOrNull = var1;
      }

      public final Builder socketFactory(SocketFactory var1) {
         Intrinsics.checkNotNullParameter(var1, "socketFactory");
         Builder var2 = (Builder)this;
         if (var1 instanceof SSLSocketFactory ^ true) {
            if (!Intrinsics.areEqual(var1, this.getSocketFactory$okhttp())) {
               this.setRouteDatabase$okhttp((RouteDatabase)null);
            }

            this.setSocketFactory$okhttp(var1);
            return this;
         } else {
            throw new IllegalArgumentException("socketFactory instanceof SSLSocketFactory".toString());
         }
      }

      @Deprecated(
         level = DeprecationLevel.ERROR,
         message = "Use the sslSocketFactory overload that accepts a X509TrustManager."
      )
      public final Builder sslSocketFactory(SSLSocketFactory var1) {
         Intrinsics.checkNotNullParameter(var1, "sslSocketFactory");
         Builder var2 = (Builder)this;
         if (!Intrinsics.areEqual(var1, this.getSslSocketFactoryOrNull$okhttp())) {
            this.setRouteDatabase$okhttp((RouteDatabase)null);
         }

         this.setSslSocketFactoryOrNull$okhttp(var1);
         X509TrustManager var4 = Platform.Companion.get().trustManager(var1);
         if (var4 != null) {
            this.setX509TrustManagerOrNull$okhttp(var4);
            Platform var6 = Platform.Companion.get();
            X509TrustManager var3 = this.getX509TrustManagerOrNull$okhttp();
            Intrinsics.checkNotNull(var3);
            this.setCertificateChainCleaner$okhttp(var6.buildCertificateChainCleaner(var3));
            return this;
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append("Unable to extract the trust manager on ");
            var5.append(Platform.Companion.get());
            var5.append(", sslSocketFactory is ");
            var5.append(var1.getClass());
            throw new IllegalStateException(var5.toString());
         }
      }

      public final Builder sslSocketFactory(SSLSocketFactory var1, X509TrustManager var2) {
         Intrinsics.checkNotNullParameter(var1, "sslSocketFactory");
         Intrinsics.checkNotNullParameter(var2, "trustManager");
         Builder var3 = (Builder)this;
         if (!Intrinsics.areEqual(var1, this.getSslSocketFactoryOrNull$okhttp()) || !Intrinsics.areEqual(var2, this.getX509TrustManagerOrNull$okhttp())) {
            this.setRouteDatabase$okhttp((RouteDatabase)null);
         }

         this.setSslSocketFactoryOrNull$okhttp(var1);
         this.setCertificateChainCleaner$okhttp(CertificateChainCleaner.Companion.get(var2));
         this.setX509TrustManagerOrNull$okhttp(var2);
         return this;
      }

      public final Builder writeTimeout(long var1, TimeUnit var3) {
         Intrinsics.checkNotNullParameter(var3, "unit");
         Builder var4 = (Builder)this;
         this.setWriteTimeout$okhttp(Util.checkDuration("timeout", var1, var3));
         return this;
      }

      public final Builder writeTimeout(Duration var1) {
         Intrinsics.checkNotNullParameter(var1, "duration");
         Builder var2 = (Builder)this;
         this.writeTimeout(var1.toMillis(), TimeUnit.MILLISECONDS);
         return this;
      }
   }

   @Metadata(
      d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007¨\u0006\u000b"},
      d2 = {"Lokhttp3/OkHttpClient$Companion;", "", "()V", "DEFAULT_CONNECTION_SPECS", "", "Lokhttp3/ConnectionSpec;", "getDEFAULT_CONNECTION_SPECS$okhttp", "()Ljava/util/List;", "DEFAULT_PROTOCOLS", "Lokhttp3/Protocol;", "getDEFAULT_PROTOCOLS$okhttp", "okhttp"},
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

      public final List<ConnectionSpec> getDEFAULT_CONNECTION_SPECS$okhttp() {
         return OkHttpClient.DEFAULT_CONNECTION_SPECS;
      }

      public final List<Protocol> getDEFAULT_PROTOCOLS$okhttp() {
         return OkHttpClient.DEFAULT_PROTOCOLS;
      }
   }
}
