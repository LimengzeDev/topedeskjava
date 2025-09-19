package okhttp3.internal.connection;

import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownServiceException;
import java.net.Proxy.Type;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.CertificatePinner;
import okhttp3.CipherSuite;
import okhttp3.Connection;
import okhttp3.ConnectionSpec;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.TlsVersion;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http1.Http1ExchangeCodec;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2ExchangeCodec;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.OkHostnameVerifier;
import okhttp3.internal.ws.RealWebSocket;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;

@Metadata(
   d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 {2\u00020\u00012\u00020\u0002:\u0001{B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0006\u00105\u001a\u000206J\u0018\u00107\u001a\u00020\u001d2\u0006\u00108\u001a\u0002092\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J>\u0010:\u001a\u0002062\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\t2\u0006\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CJ%\u0010D\u001a\u0002062\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u00062\u0006\u0010H\u001a\u00020IH\u0000¢\u0006\u0002\bJJ(\u0010K\u001a\u0002062\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\t2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0002J\u0010\u0010L\u001a\u0002062\u0006\u0010M\u001a\u00020NH\u0002J0\u0010O\u001a\u0002062\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\t2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0002J*\u0010P\u001a\u0004\u0018\u00010Q2\u0006\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\t2\u0006\u0010R\u001a\u00020Q2\u0006\u00108\u001a\u000209H\u0002J\b\u0010S\u001a\u00020QH\u0002J(\u0010T\u001a\u0002062\u0006\u0010M\u001a\u00020N2\u0006\u0010>\u001a\u00020\t2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0002J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\r\u0010U\u001a\u000206H\u0000¢\u0006\u0002\bVJ%\u0010W\u001a\u00020\u001d2\u0006\u0010X\u001a\u00020Y2\u000e\u0010Z\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010[H\u0000¢\u0006\u0002\b\\J\u000e\u0010]\u001a\u00020\u001d2\u0006\u0010^\u001a\u00020\u001dJ\u001d\u0010_\u001a\u00020`2\u0006\u0010E\u001a\u00020F2\u0006\u0010a\u001a\u00020bH\u0000¢\u0006\u0002\bcJ\u0015\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020gH\u0000¢\u0006\u0002\bhJ\r\u0010 \u001a\u000206H\u0000¢\u0006\u0002\biJ\r\u0010!\u001a\u000206H\u0000¢\u0006\u0002\bjJ\u0018\u0010k\u001a\u0002062\u0006\u0010l\u001a\u00020\u00152\u0006\u0010m\u001a\u00020nH\u0016J\u0010\u0010o\u001a\u0002062\u0006\u0010p\u001a\u00020qH\u0016J\b\u0010%\u001a\u00020&H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0016\u0010r\u001a\u00020\u001d2\f\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00060[H\u0002J\b\u00101\u001a\u00020(H\u0016J\u0010\u0010t\u001a\u0002062\u0006\u0010>\u001a\u00020\tH\u0002J\u0010\u0010u\u001a\u00020\u001d2\u0006\u00108\u001a\u000209H\u0002J\b\u0010v\u001a\u00020wH\u0016J\u001f\u0010x\u001a\u0002062\u0006\u0010@\u001a\u00020\r2\b\u0010y\u001a\u0004\u0018\u00010IH\u0000¢\u0006\u0002\bzR\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u00020\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010$R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006|"},
   d2 = {"Lokhttp3/internal/connection/RealConnection;", "Lokhttp3/internal/http2/Http2Connection$Listener;", "Lokhttp3/Connection;", "connectionPool", "Lokhttp3/internal/connection/RealConnectionPool;", "route", "Lokhttp3/Route;", "(Lokhttp3/internal/connection/RealConnectionPool;Lokhttp3/Route;)V", "allocationLimit", "", "calls", "", "Ljava/lang/ref/Reference;", "Lokhttp3/internal/connection/RealCall;", "getCalls", "()Ljava/util/List;", "getConnectionPool", "()Lokhttp3/internal/connection/RealConnectionPool;", "handshake", "Lokhttp3/Handshake;", "http2Connection", "Lokhttp3/internal/http2/Http2Connection;", "idleAtNs", "", "getIdleAtNs$okhttp", "()J", "setIdleAtNs$okhttp", "(J)V", "isMultiplexed", "", "isMultiplexed$okhttp", "()Z", "noCoalescedConnections", "noNewExchanges", "getNoNewExchanges", "setNoNewExchanges", "(Z)V", "protocol", "Lokhttp3/Protocol;", "rawSocket", "Ljava/net/Socket;", "refusedStreamCount", "routeFailureCount", "getRouteFailureCount$okhttp", "()I", "setRouteFailureCount$okhttp", "(I)V", "sink", "Lokio/BufferedSink;", "socket", "source", "Lokio/BufferedSource;", "successCount", "cancel", "", "certificateSupportHost", "url", "Lokhttp3/HttpUrl;", "connect", "connectTimeout", "readTimeout", "writeTimeout", "pingIntervalMillis", "connectionRetryEnabled", "call", "Lokhttp3/Call;", "eventListener", "Lokhttp3/EventListener;", "connectFailed", "client", "Lokhttp3/OkHttpClient;", "failedRoute", "failure", "Ljava/io/IOException;", "connectFailed$okhttp", "connectSocket", "connectTls", "connectionSpecSelector", "Lokhttp3/internal/connection/ConnectionSpecSelector;", "connectTunnel", "createTunnel", "Lokhttp3/Request;", "tunnelRequest", "createTunnelRequest", "establishProtocol", "incrementSuccessCount", "incrementSuccessCount$okhttp", "isEligible", "address", "Lokhttp3/Address;", "routes", "", "isEligible$okhttp", "isHealthy", "doExtensiveChecks", "newCodec", "Lokhttp3/internal/http/ExchangeCodec;", "chain", "Lokhttp3/internal/http/RealInterceptorChain;", "newCodec$okhttp", "newWebSocketStreams", "Lokhttp3/internal/ws/RealWebSocket$Streams;", "exchange", "Lokhttp3/internal/connection/Exchange;", "newWebSocketStreams$okhttp", "noCoalescedConnections$okhttp", "noNewExchanges$okhttp", "onSettings", "connection", "settings", "Lokhttp3/internal/http2/Settings;", "onStream", "stream", "Lokhttp3/internal/http2/Http2Stream;", "routeMatchesAny", "candidates", "startHttp2", "supportsUrl", "toString", "", "trackFailure", "e", "trackFailure$okhttp", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class RealConnection extends Http2Connection.Listener implements Connection {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final long IDLE_CONNECTION_HEALTHY_NS = 10000000000L;
   private static final int MAX_TUNNEL_ATTEMPTS = 21;
   private static final String NPE_THROW_WITH_NULL = "throw with null exception";
   private int allocationLimit;
   private final List<Reference<RealCall>> calls;
   private final RealConnectionPool connectionPool;
   private Handshake handshake;
   private Http2Connection http2Connection;
   private long idleAtNs;
   private boolean noCoalescedConnections;
   private boolean noNewExchanges;
   private Protocol protocol;
   private Socket rawSocket;
   private int refusedStreamCount;
   private final Route route;
   private int routeFailureCount;
   private BufferedSink sink;
   private Socket socket;
   private BufferedSource source;
   private int successCount;

   public RealConnection(RealConnectionPool var1, Route var2) {
      Intrinsics.checkNotNullParameter(var1, "connectionPool");
      Intrinsics.checkNotNullParameter(var2, "route");
      super();
      this.connectionPool = var1;
      this.route = var2;
      this.allocationLimit = 1;
      this.calls = (List)(new ArrayList());
      this.idleAtNs = Long.MAX_VALUE;
   }

   private final boolean certificateSupportHost(HttpUrl var1, Handshake var2) {
      List var5 = var2.peerCertificates();
      boolean var4 = ((Collection)var5).isEmpty();
      boolean var3 = true;
      if (!(var4 ^ true) || !OkHostnameVerifier.INSTANCE.verify(var1.host(), (X509Certificate)var5.get(0))) {
         var3 = false;
      }

      return var3;
   }

   private final void connectSocket(int var1, int var2, Call var3, EventListener var4) throws IOException {
      Proxy var7 = this.route.proxy();
      Address var8 = this.route.address();
      Proxy.Type var6 = var7.type();
      int var5;
      if (var6 == null) {
         var5 = -1;
      } else {
         var5 = RealConnection.WhenMappings.$EnumSwitchMapping$0[var6.ordinal()];
      }

      Socket var12;
      if (var5 != 1 && var5 != 2) {
         var12 = new Socket(var7);
      } else {
         var12 = var8.socketFactory().createSocket();
         Intrinsics.checkNotNull(var12);
      }

      this.rawSocket = var12;
      var4.connectStart(var3, this.route.socketAddress(), var7);
      var12.setSoTimeout(var2);

      try {
         Platform.Companion.get().connectSocket(var12, this.route.socketAddress(), var1);
      } catch (ConnectException var9) {
         ConnectException var11 = new ConnectException(Intrinsics.stringPlus("Failed to connect to ", this.route.socketAddress()));
         var11.initCause((Throwable)var9);
         throw (Throwable)var11;
      }

      try {
         this.source = Okio.buffer(Okio.source(var12));
         this.sink = Okio.buffer(Okio.sink(var12));
      } catch (NullPointerException var10) {
         if (Intrinsics.areEqual(var10.getMessage(), "throw with null exception")) {
            throw new IOException((Throwable)var10);
         }
      }

   }

   private final void connectTls(ConnectionSpecSelector var1) throws IOException {
      Address var5 = this.route.address();
      SSLSocketFactory var2 = var5.sslSocketFactory();
      Handshake.Companion var4 = null;
      StringBuilder var3 = null;

      SSLSocket var173;
      Throwable var177;
      label1431: {
         Throwable var10000;
         label1430: {
            boolean var10001;
            Socket var171;
            try {
               Intrinsics.checkNotNull(var2);
               var171 = var2.createSocket(this.rawSocket, var5.url().host(), var5.url().port(), true);
            } catch (Throwable var167) {
               var10000 = var167;
               var10001 = false;
               break label1430;
            }

            if (var171 != null) {
               label1435: {
                  try {
                     var173 = (SSLSocket)var171;
                  } catch (Throwable var166) {
                     var10000 = var166;
                     var10001 = false;
                     break label1435;
                  }

                  label1436: {
                     ConnectionSpec var168;
                     try {
                        var168 = var1.configureSecureSocket(var173);
                        if (var168.supportsTlsExtensions()) {
                           Platform.Companion.get().configureTlsExtensions(var173, var5.url().host(), var5.protocols());
                        }
                     } catch (Throwable var164) {
                        var10000 = var164;
                        var10001 = false;
                        break label1436;
                     }

                     Handshake var178;
                     label1420: {
                        try {
                           var173.startHandshake();
                           SSLSession var6 = var173.getSession();
                           var4 = Handshake.Companion;
                           Intrinsics.checkNotNullExpressionValue(var6, "sslSocketSession");
                           var178 = var4.get(var6);
                           HostnameVerifier var7 = var5.hostnameVerifier();
                           Intrinsics.checkNotNull(var7);
                           if (var7.verify(var5.url().host(), var6)) {
                              break label1420;
                           }

                           List var169 = var178.peerCertificates();
                           if (((Collection)var169).isEmpty() ^ true) {
                              X509Certificate var172 = (X509Certificate)var169.get(0);
                              StringBuilder var179 = new StringBuilder();
                              var179.append("\n              |Hostname ");
                              var179.append(var5.url().host());
                              var179.append(" not verified:\n              |    certificate: ");
                              var179.append(CertificatePinner.Companion.pin((Certificate)var172));
                              var179.append("\n              |    DN: ");
                              var179.append(var172.getSubjectDN().getName());
                              var179.append("\n              |    subjectAltNames: ");
                              var179.append(OkHostnameVerifier.INSTANCE.allSubjectAltNames(var172));
                              var179.append("\n              ");
                              SSLPeerUnverifiedException var175 = new SSLPeerUnverifiedException(StringsKt.trimMargin$default(var179.toString(), (String)null, 1, (Object)null));
                              throw var175;
                           }
                        } catch (Throwable var165) {
                           var10000 = var165;
                           var10001 = false;
                           break label1436;
                        }

                        try {
                           var3 = new StringBuilder();
                           var3.append("Hostname ");
                           var3.append(var5.url().host());
                           var3.append(" not verified (no certificates)");
                           SSLPeerUnverifiedException var170 = new SSLPeerUnverifiedException(var3.toString());
                           throw var170;
                        } catch (Throwable var156) {
                           var10000 = var156;
                           var10001 = false;
                           break label1436;
                        }
                     }

                     String var174;
                     label1439: {
                        try {
                           CertificatePinner var183 = var5.certificatePinner();
                           Intrinsics.checkNotNull(var183);
                           TlsVersion var8 = var178.tlsVersion();
                           CipherSuite var11 = var178.cipherSuite();
                           List var9 = var178.localCertificates();
                           Function0 var184 = new Function0<List<? extends Certificate>>(var183, var178, var5) {
                              final Address $address;
                              final CertificatePinner $certificatePinner;
                              final Handshake $unverifiedHandshake;

                              {
                                 this.$certificatePinner = var1;
                                 this.$unverifiedHandshake = var2;
                                 this.$address = var3;
                              }

                              public final List<Certificate> invoke() {
                                 CertificateChainCleaner var1 = this.$certificatePinner.getCertificateChainCleaner$okhttp();
                                 Intrinsics.checkNotNull(var1);
                                 return var1.clean(this.$unverifiedHandshake.peerCertificates(), this.$address.url().host());
                              }
                           };
                           Handshake var10 = new Handshake(var8, var11, var9, (Function0)var184);
                           this.handshake = var10;
                           String var180 = var5.url().host();
                           Function0 var181 = new Function0<List<? extends X509Certificate>>(this) {
                              final RealConnection this$0;

                              {
                                 this.this$0 = var1;
                              }

                              public final List<X509Certificate> invoke() {
                                 Handshake var1 = this.this$0.handshake;
                                 Intrinsics.checkNotNull(var1);
                                 Iterable var2 = (Iterable)var1.peerCertificates();
                                 Collection var3 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
                                 Iterator var4 = var2.iterator();

                                 while(var4.hasNext()) {
                                    var3.add((X509Certificate)((Certificate)var4.next()));
                                 }

                                 return (List)var3;
                              }
                           };
                           var183.check$okhttp(var180, (Function0)var181);
                           if (var168.supportsTlsExtensions()) {
                              var174 = Platform.Companion.get().getSelectedProtocol(var173);
                              break label1439;
                           }
                        } catch (Throwable var163) {
                           var10000 = var163;
                           var10001 = false;
                           break label1436;
                        }

                        try {
                           var174 = (String)null;
                        } catch (Throwable var162) {
                           var10000 = var162;
                           var10001 = false;
                           break label1436;
                        }

                        var174 = var3;
                     }

                     try {
                        this.socket = (Socket)var173;
                        this.source = Okio.buffer(Okio.source((Socket)var173));
                        this.sink = Okio.buffer(Okio.sink((Socket)var173));
                     } catch (Throwable var161) {
                        var10000 = var161;
                        var10001 = false;
                        break label1436;
                     }

                     Protocol var176;
                     if (var174 != null) {
                        try {
                           var176 = Protocol.Companion.get(var174);
                        } catch (Throwable var160) {
                           var10000 = var160;
                           var10001 = false;
                           break label1436;
                        }
                     } else {
                        try {
                           var176 = Protocol.HTTP_1_1;
                        } catch (Throwable var159) {
                           var10000 = var159;
                           var10001 = false;
                           break label1436;
                        }
                     }

                     try {
                        this.protocol = var176;
                     } catch (Throwable var157) {
                        var10000 = var157;
                        var10001 = false;
                        break label1436;
                     }

                     Platform.Companion.get().afterHandshake(var173);
                     return;
                  }

                  var177 = var10000;
                  break label1431;
               }
            } else {
               label1387:
               try {
                  NullPointerException var182 = new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
                  throw var182;
               } catch (Throwable var158) {
                  var10000 = var158;
                  var10001 = false;
                  break label1387;
               }
            }
         }

         var177 = var10000;
         var173 = var4;
      }

      if (var173 != null) {
         Platform.Companion.get().afterHandshake(var173);
      }

      if (var173 != null) {
         Util.closeQuietly((Socket)var173);
      }

      throw var177;
   }

   private final void connectTunnel(int var1, int var2, int var3, Call var4, EventListener var5) throws IOException {
      Request var7 = this.createTunnelRequest();
      HttpUrl var8 = var7.url();
      int var6 = 0;

      while(var6 < 21) {
         ++var6;
         this.connectSocket(var1, var2, var4, var5);
         var7 = this.createTunnel(var2, var3, var7, var8);
         if (var7 == null) {
            break;
         }

         Socket var9 = this.rawSocket;
         if (var9 != null) {
            Util.closeQuietly(var9);
         }

         this.rawSocket = null;
         this.sink = null;
         this.source = null;
         var5.connectEnd(var4, this.route.socketAddress(), this.route.proxy(), (Protocol)null);
      }

   }

   private final Request createTunnel(int var1, int var2, Request var3, HttpUrl var4) throws IOException {
      StringBuilder var6 = new StringBuilder();
      var6.append("CONNECT ");
      var6.append(Util.toHostHeader(var4, true));
      var6.append(" HTTP/1.1");
      String var10 = var6.toString();

      Response var12;
      do {
         BufferedSource var7 = this.source;
         Intrinsics.checkNotNull(var7);
         BufferedSink var11 = this.sink;
         Intrinsics.checkNotNull(var11);
         Http1ExchangeCodec var8 = new Http1ExchangeCodec((OkHttpClient)null, this, var7, var11);
         var7.timeout().timeout((long)var1, TimeUnit.MILLISECONDS);
         var11.timeout().timeout((long)var2, TimeUnit.MILLISECONDS);
         var8.writeRequest(var3.headers(), var10);
         var8.finishRequest();
         Response.Builder var9 = var8.readResponseHeaders(false);
         Intrinsics.checkNotNull(var9);
         var12 = var9.request(var3).build();
         var8.skipConnectBody(var12);
         int var5 = var12.code();
         if (var5 == 200) {
            if (var7.getBuffer().exhausted() && var11.getBuffer().exhausted()) {
               return null;
            }

            throw new IOException("TLS tunnel buffered too many bytes!");
         }

         if (var5 != 407) {
            throw new IOException(Intrinsics.stringPlus("Unexpected response code for CONNECT: ", var12.code()));
         }

         var3 = this.route.address().proxyAuthenticator().authenticate(this.route, var12);
         if (var3 == null) {
            throw new IOException("Failed to authenticate with proxy");
         }
      } while(!StringsKt.equals("close", Response.header$default(var12, "Connection", (String)null, 2, (Object)null), true));

      return var3;
   }

   private final Request createTunnelRequest() throws IOException {
      Request var1 = (new Request.Builder()).url(this.route.address().url()).method("CONNECT", (RequestBody)null).header("Host", Util.toHostHeader(this.route.address().url(), true)).header("Proxy-Connection", "Keep-Alive").header("User-Agent", "okhttp/4.10.0").build();
      Response var2 = (new Response.Builder()).request(var1).protocol(Protocol.HTTP_1_1).code(407).message("Preemptive Authenticate").body(Util.EMPTY_RESPONSE).sentRequestAtMillis(-1L).receivedResponseAtMillis(-1L).header("Proxy-Authenticate", "OkHttp-Preemptive").build();
      Request var3 = this.route.address().proxyAuthenticator().authenticate(this.route, var2);
      if (var3 != null) {
         var1 = var3;
      }

      return var1;
   }

   private final void establishProtocol(ConnectionSpecSelector var1, int var2, Call var3, EventListener var4) throws IOException {
      if (this.route.address().sslSocketFactory() == null) {
         if (this.route.address().protocols().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            this.socket = this.rawSocket;
            this.protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            this.startHttp2(var2);
         } else {
            this.socket = this.rawSocket;
            this.protocol = Protocol.HTTP_1_1;
         }
      } else {
         var4.secureConnectStart(var3);
         this.connectTls(var1);
         var4.secureConnectEnd(var3, this.handshake);
         if (this.protocol == Protocol.HTTP_2) {
            this.startHttp2(var2);
         }

      }
   }

   private final boolean routeMatchesAny(List<Route> var1) {
      Iterable var6 = (Iterable)var1;
      boolean var4 = var6 instanceof Collection;
      boolean var3 = true;
      if (!var4 || !((Collection)var6).isEmpty()) {
         Iterator var7 = var6.iterator();

         while(var7.hasNext()) {
            Route var5 = (Route)var7.next();
            boolean var2;
            if (var5.proxy().type() == Type.DIRECT && this.route.proxy().type() == Type.DIRECT && Intrinsics.areEqual(this.route.socketAddress(), var5.socketAddress())) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (var2) {
               return var3;
            }
         }
      }

      var3 = false;
      return var3;
   }

   private final void startHttp2(int var1) throws IOException {
      Socket var2 = this.socket;
      Intrinsics.checkNotNull(var2);
      BufferedSource var3 = this.source;
      Intrinsics.checkNotNull(var3);
      BufferedSink var4 = this.sink;
      Intrinsics.checkNotNull(var4);
      var2.setSoTimeout(0);
      Http2Connection var5 = (new Http2Connection.Builder(true, TaskRunner.INSTANCE)).socket(var2, this.route.address().url().host(), var3, var4).listener((Http2Connection.Listener)this).pingIntervalMillis(var1).build();
      this.http2Connection = var5;
      this.allocationLimit = Http2Connection.Companion.getDEFAULT_SETTINGS().getMaxConcurrentStreams();
      Http2Connection.start$default(var5, false, (TaskRunner)null, 3, (Object)null);
   }

   private final boolean supportsUrl(HttpUrl var1) {
      if (Util.assertionsEnabled && !Thread.holdsLock(this)) {
         StringBuilder var7 = new StringBuilder();
         var7.append("Thread ");
         var7.append(Thread.currentThread().getName());
         var7.append(" MUST hold lock on ");
         var7.append(this);
         throw new AssertionError(var7.toString());
      } else {
         HttpUrl var6 = this.route.address().url();
         int var3 = var1.port();
         int var2 = var6.port();
         boolean var5 = false;
         if (var3 != var2) {
            return false;
         } else if (Intrinsics.areEqual(var1.host(), var6.host())) {
            return true;
         } else {
            boolean var4 = var5;
            if (!this.noCoalescedConnections) {
               Handshake var8 = this.handshake;
               var4 = var5;
               if (var8 != null) {
                  Intrinsics.checkNotNull(var8);
                  var4 = var5;
                  if (this.certificateSupportHost(var1, var8)) {
                     var4 = true;
                  }
               }
            }

            return var4;
         }
      }
   }

   public final void cancel() {
      Socket var1 = this.rawSocket;
      if (var1 != null) {
         Util.closeQuietly(var1);
      }

   }

   public final void connect(int var1, int var2, int var3, int var4, boolean var5, Call var6, EventListener var7) {
      Intrinsics.checkNotNullParameter(var6, "call");
      Intrinsics.checkNotNullParameter(var7, "eventListener");
      boolean var8;
      if (this.protocol == null) {
         var8 = true;
      } else {
         var8 = false;
      }

      if (!var8) {
         throw new IllegalStateException("already connected".toString());
      } else {
         List var9 = this.route.address().connectionSpecs();
         ConnectionSpecSelector var11 = new ConnectionSpecSelector(var9);
         if (this.route.address().sslSocketFactory() == null) {
            if (!var9.contains(ConnectionSpec.CLEARTEXT)) {
               throw new RouteException((IOException)(new UnknownServiceException("CLEARTEXT communication not enabled for client")));
            }

            String var17 = this.route.address().url().host();
            if (!Platform.Companion.get().isCleartextTrafficPermitted(var17)) {
               StringBuilder var16 = new StringBuilder();
               var16.append("CLEARTEXT communication to ");
               var16.append(var17);
               var16.append(" not permitted by network security policy");
               throw new RouteException((IOException)(new UnknownServiceException(var16.toString())));
            }
         } else if (this.route.address().protocols().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            throw new RouteException((IOException)(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS")));
         }

         RouteException var10 = null;

         while(true) {
            IOException var18;
            label86: {
               label85: {
                  Socket var19;
                  label84: {
                     try {
                        if (this.route.requiresTunnel()) {
                           this.connectTunnel(var1, var2, var3, var6, var7);
                           var19 = this.rawSocket;
                           break label84;
                        }
                     } catch (IOException var15) {
                        var18 = var15;
                        break label86;
                     }

                     try {
                        this.connectSocket(var1, var2, var6, var7);
                        break label85;
                     } catch (IOException var14) {
                        var18 = var14;
                        break label86;
                     }
                  }

                  if (var19 == null) {
                     break;
                  }
               }

               try {
                  this.establishProtocol(var11, var4, var6, var7);
                  var7.connectEnd(var6, this.route.socketAddress(), this.route.proxy(), this.protocol);
                  break;
               } catch (IOException var13) {
                  var18 = var13;
               }
            }

            Socket var12 = this.socket;
            if (var12 != null) {
               Util.closeQuietly(var12);
            }

            var12 = this.rawSocket;
            if (var12 != null) {
               Util.closeQuietly(var12);
            }

            this.socket = null;
            this.rawSocket = null;
            this.source = null;
            this.sink = null;
            this.handshake = null;
            this.protocol = null;
            this.http2Connection = null;
            this.allocationLimit = 1;
            var7.connectFailed(var6, this.route.socketAddress(), this.route.proxy(), (Protocol)null, var18);
            if (var10 == null) {
               var10 = new RouteException(var18);
            } else {
               var10.addConnectException(var18);
            }

            if (!var5 || !var11.connectionFailed(var18)) {
               throw var10;
            }
         }

         if (this.route.requiresTunnel() && this.rawSocket == null) {
            throw new RouteException((IOException)(new ProtocolException("Too many tunnel connections attempted: 21")));
         } else {
            this.idleAtNs = System.nanoTime();
         }
      }
   }

   public final void connectFailed$okhttp(OkHttpClient var1, Route var2, IOException var3) {
      Intrinsics.checkNotNullParameter(var1, "client");
      Intrinsics.checkNotNullParameter(var2, "failedRoute");
      Intrinsics.checkNotNullParameter(var3, "failure");
      if (var2.proxy().type() != Type.DIRECT) {
         Address var4 = var2.address();
         var4.proxySelector().connectFailed(var4.url().uri(), var2.proxy().address(), var3);
      }

      var1.getRouteDatabase().failed(var2);
   }

   public final List<Reference<RealCall>> getCalls() {
      return this.calls;
   }

   public final RealConnectionPool getConnectionPool() {
      return this.connectionPool;
   }

   public final long getIdleAtNs$okhttp() {
      return this.idleAtNs;
   }

   public final boolean getNoNewExchanges() {
      return this.noNewExchanges;
   }

   public final int getRouteFailureCount$okhttp() {
      return this.routeFailureCount;
   }

   public Handshake handshake() {
      return this.handshake;
   }

   public final void incrementSuccessCount$okhttp() {
      synchronized(this){}

      try {
         ++this.successCount;
      } finally {
         ;
      }

   }

   public final boolean isEligible$okhttp(Address var1, List<Route> var2) {
      Intrinsics.checkNotNullParameter(var1, "address");
      if (Util.assertionsEnabled && !Thread.holdsLock(this)) {
         StringBuilder var6 = new StringBuilder();
         var6.append("Thread ");
         var6.append(Thread.currentThread().getName());
         var6.append(" MUST hold lock on ");
         var6.append(this);
         throw new AssertionError(var6.toString());
      } else {
         if (this.calls.size() < this.allocationLimit && !this.noNewExchanges) {
            if (!this.route.address().equalsNonHost$okhttp(var1)) {
               return false;
            }

            if (Intrinsics.areEqual(var1.url().host(), this.route().address().url().host())) {
               return true;
            }

            if (this.http2Connection == null) {
               return false;
            }

            if (var2 != null && this.routeMatchesAny(var2)) {
               if (var1.hostnameVerifier() != OkHostnameVerifier.INSTANCE) {
                  return false;
               }

               if (!this.supportsUrl(var1.url())) {
                  return false;
               }

               try {
                  CertificatePinner var7 = var1.certificatePinner();
                  Intrinsics.checkNotNull(var7);
                  String var3 = var1.url().host();
                  Handshake var5 = this.handshake();
                  Intrinsics.checkNotNull(var5);
                  var7.check(var3, var5.peerCertificates());
                  return true;
               } catch (SSLPeerUnverifiedException var4) {
               }
            }
         }

         return false;
      }
   }

   public final boolean isHealthy(boolean var1) {
      if (Util.assertionsEnabled && Thread.holdsLock(this)) {
         StringBuilder var11 = new StringBuilder();
         var11.append("Thread ");
         var11.append(Thread.currentThread().getName());
         var11.append(" MUST NOT hold lock on ");
         var11.append(this);
         throw new AssertionError(var11.toString());
      } else {
         long var2 = System.nanoTime();
         Socket var8 = this.rawSocket;
         Intrinsics.checkNotNull(var8);
         Socket var7 = this.socket;
         Intrinsics.checkNotNull(var7);
         BufferedSource var6 = this.source;
         Intrinsics.checkNotNull(var6);
         if (!var8.isClosed() && !var7.isClosed() && !var7.isInputShutdown() && !var7.isOutputShutdown()) {
            Http2Connection var12 = this.http2Connection;
            if (var12 != null) {
               return var12.isHealthy(var2);
            } else {
               synchronized(this){}

               long var4;
               try {
                  var4 = this.getIdleAtNs$okhttp();
               } finally {
                  ;
               }

               return var2 - var4 >= 10000000000L && var1 ? Util.isHealthy(var7, var6) : true;
            }
         } else {
            return false;
         }
      }
   }

   public final boolean isMultiplexed$okhttp() {
      boolean var1;
      if (this.http2Connection != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final ExchangeCodec newCodec$okhttp(OkHttpClient var1, RealInterceptorChain var2) throws SocketException {
      Intrinsics.checkNotNullParameter(var1, "client");
      Intrinsics.checkNotNullParameter(var2, "chain");
      Socket var3 = this.socket;
      Intrinsics.checkNotNull(var3);
      BufferedSource var6 = this.source;
      Intrinsics.checkNotNull(var6);
      BufferedSink var4 = this.sink;
      Intrinsics.checkNotNull(var4);
      Http2Connection var5 = this.http2Connection;
      ExchangeCodec var7;
      if (var5 != null) {
         var7 = (ExchangeCodec)(new Http2ExchangeCodec(var1, this, var2, var5));
      } else {
         var3.setSoTimeout(var2.readTimeoutMillis());
         var6.timeout().timeout((long)var2.getReadTimeoutMillis$okhttp(), TimeUnit.MILLISECONDS);
         var4.timeout().timeout((long)var2.getWriteTimeoutMillis$okhttp(), TimeUnit.MILLISECONDS);
         var7 = (ExchangeCodec)(new Http1ExchangeCodec(var1, this, var6, var4));
      }

      return var7;
   }

   public final RealWebSocket.Streams newWebSocketStreams$okhttp(Exchange var1) throws SocketException {
      Intrinsics.checkNotNullParameter(var1, "exchange");
      Socket var2 = this.socket;
      Intrinsics.checkNotNull(var2);
      BufferedSource var3 = this.source;
      Intrinsics.checkNotNull(var3);
      BufferedSink var4 = this.sink;
      Intrinsics.checkNotNull(var4);
      var2.setSoTimeout(0);
      this.noNewExchanges$okhttp();
      return (RealWebSocket.Streams)(new RealWebSocket.Streams(var3, var4, var1) {
         final Exchange $exchange;
         final BufferedSink $sink;
         final BufferedSource $source;

         {
            this.$source = var1;
            this.$sink = var2;
            this.$exchange = var3;
         }

         public void close() {
            this.$exchange.bodyComplete(-1L, true, true, (IOException)null);
         }
      });
   }

   public final void noCoalescedConnections$okhttp() {
      synchronized(this){}

      try {
         this.noCoalescedConnections = true;
      } finally {
         ;
      }

   }

   public final void noNewExchanges$okhttp() {
      synchronized(this){}

      try {
         this.noNewExchanges = true;
      } finally {
         ;
      }

   }

   public void onSettings(Http2Connection var1, Settings var2) {
      synchronized(this){}

      try {
         Intrinsics.checkNotNullParameter(var1, "connection");
         Intrinsics.checkNotNullParameter(var2, "settings");
         this.allocationLimit = var2.getMaxConcurrentStreams();
      } finally {
         ;
      }

   }

   public void onStream(Http2Stream var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "stream");
      var1.close(ErrorCode.REFUSED_STREAM, (IOException)null);
   }

   public Protocol protocol() {
      Protocol var1 = this.protocol;
      Intrinsics.checkNotNull(var1);
      return var1;
   }

   public Route route() {
      return this.route;
   }

   public final void setIdleAtNs$okhttp(long var1) {
      this.idleAtNs = var1;
   }

   public final void setNoNewExchanges(boolean var1) {
      this.noNewExchanges = var1;
   }

   public final void setRouteFailureCount$okhttp(int var1) {
      this.routeFailureCount = var1;
   }

   public Socket socket() {
      Socket var1 = this.socket;
      Intrinsics.checkNotNull(var1);
      return var1;
   }

   public String toString() {
      StringBuilder var3 = new StringBuilder();
      var3.append("Connection{");
      var3.append(this.route.address().url().host());
      var3.append(':');
      var3.append(this.route.address().url().port());
      var3.append(", proxy=");
      var3.append(this.route.proxy());
      var3.append(" hostAddress=");
      var3.append(this.route.socketAddress());
      var3.append(" cipherSuite=");
      Handshake var2 = this.handshake;
      Object var1 = "none";
      if (var2 != null) {
         CipherSuite var4 = var2.cipherSuite();
         if (var4 != null) {
            var1 = var4;
         }
      }

      var3.append(var1);
      var3.append(" protocol=");
      var3.append(this.protocol);
      var3.append('}');
      return var3.toString();
   }

   public final void trackFailure$okhttp(RealCall var1, IOException var2) {
      synchronized(this){}

      Throwable var10000;
      label719: {
         boolean var10001;
         label720: {
            int var3;
            label721: {
               try {
                  Intrinsics.checkNotNullParameter(var1, "call");
                  if (var2 instanceof StreamResetException) {
                     if (((StreamResetException)var2).errorCode != ErrorCode.REFUSED_STREAM) {
                        break label720;
                     }

                     var3 = this.refusedStreamCount + 1;
                     this.refusedStreamCount = var3;
                     break label721;
                  }
               } catch (Throwable var75) {
                  var10000 = var75;
                  var10001 = false;
                  break label719;
               }

               try {
                  if (this.isMultiplexed$okhttp() && !(var2 instanceof ConnectionShutdownException)) {
                     return;
                  }
               } catch (Throwable var74) {
                  var10000 = var74;
                  var10001 = false;
                  break label719;
               }

               try {
                  this.noNewExchanges = true;
                  if (this.successCount != 0) {
                     return;
                  }
               } catch (Throwable var73) {
                  var10000 = var73;
                  var10001 = false;
                  break label719;
               }

               if (var2 != null) {
                  try {
                     this.connectFailed$okhttp(var1.getClient(), this.route, var2);
                  } catch (Throwable var72) {
                     var10000 = var72;
                     var10001 = false;
                     break label719;
                  }
               }

               try {
                  ++this.routeFailureCount;
                  return;
               } catch (Throwable var71) {
                  var10000 = var71;
                  var10001 = false;
                  break label719;
               }
            }

            if (var3 <= 1) {
               return;
            }

            try {
               this.noNewExchanges = true;
               ++this.routeFailureCount;
               return;
            } catch (Throwable var68) {
               var10000 = var68;
               var10001 = false;
               break label719;
            }
         }

         try {
            if (((StreamResetException)var2).errorCode == ErrorCode.CANCEL && var1.isCanceled()) {
               return;
            }
         } catch (Throwable var70) {
            var10000 = var70;
            var10001 = false;
            break label719;
         }

         label687:
         try {
            this.noNewExchanges = true;
            ++this.routeFailureCount;
            return;
         } catch (Throwable var69) {
            var10000 = var69;
            var10001 = false;
            break label687;
         }
      }

      Throwable var76 = var10000;
      throw var76;
   }

   @Metadata(
      d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"},
      d2 = {"Lokhttp3/internal/connection/RealConnection$Companion;", "", "()V", "IDLE_CONNECTION_HEALTHY_NS", "", "MAX_TUNNEL_ATTEMPTS", "", "NPE_THROW_WITH_NULL", "", "newTestConnection", "Lokhttp3/internal/connection/RealConnection;", "connectionPool", "Lokhttp3/internal/connection/RealConnectionPool;", "route", "Lokhttp3/Route;", "socket", "Ljava/net/Socket;", "idleAtNs", "okhttp"},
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

      public final RealConnection newTestConnection(RealConnectionPool var1, Route var2, Socket var3, long var4) {
         Intrinsics.checkNotNullParameter(var1, "connectionPool");
         Intrinsics.checkNotNullParameter(var2, "route");
         Intrinsics.checkNotNullParameter(var3, "socket");
         RealConnection var6 = new RealConnection(var1, var2);
         var6.socket = var3;
         var6.setIdleAtNs$okhttp(var4);
         return var6;
      }
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[Type.values().length];
         var0[Type.DIRECT.ordinal()] = 1;
         var0[Type.HTTP.ordinal()] = 2;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
