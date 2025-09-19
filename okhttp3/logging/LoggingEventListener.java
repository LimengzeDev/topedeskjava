package okhttp3.logging;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001CB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\fH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J*\u0010\u0016\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J2\u0010\u001d\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J \u0010\u001e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010 \u001a\u00020!H\u0016J\u0018\u0010\"\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010 \u001a\u00020!H\u0016J&\u0010#\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010$\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0016J\u0018\u0010)\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020%H\u0002J&\u0010,\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010-\u001a\u00020.2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001a0'H\u0016J\u0018\u00100\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010-\u001a\u00020.H\u0016J\u0018\u00101\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u00102\u001a\u00020\u0006H\u0016J\u0010\u00103\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u00104\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u00105\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u00106\u001a\u000207H\u0016J\u0010\u00108\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u00109\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u00102\u001a\u00020\u0006H\u0016J\u0010\u0010:\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010;\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010<\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\fH\u0016J\u0010\u0010=\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010>\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\fH\u0016J\u001a\u0010?\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010@\u001a\u0004\u0018\u00010AH\u0016J\u0010\u0010B\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006D"},
   d2 = {"Lokhttp3/logging/LoggingEventListener;", "Lokhttp3/EventListener;", "logger", "Lokhttp3/logging/HttpLoggingInterceptor$Logger;", "(Lokhttp3/logging/HttpLoggingInterceptor$Logger;)V", "startNs", "", "cacheConditionalHit", "", "call", "Lokhttp3/Call;", "cachedResponse", "Lokhttp3/Response;", "cacheHit", "response", "cacheMiss", "callEnd", "callFailed", "ioe", "Ljava/io/IOException;", "callStart", "canceled", "connectEnd", "inetSocketAddress", "Ljava/net/InetSocketAddress;", "proxy", "Ljava/net/Proxy;", "protocol", "Lokhttp3/Protocol;", "connectFailed", "connectStart", "connectionAcquired", "connection", "Lokhttp3/Connection;", "connectionReleased", "dnsEnd", "domainName", "", "inetAddressList", "", "Ljava/net/InetAddress;", "dnsStart", "logWithTime", "message", "proxySelectEnd", "url", "Lokhttp3/HttpUrl;", "proxies", "proxySelectStart", "requestBodyEnd", "byteCount", "requestBodyStart", "requestFailed", "requestHeadersEnd", "request", "Lokhttp3/Request;", "requestHeadersStart", "responseBodyEnd", "responseBodyStart", "responseFailed", "responseHeadersEnd", "responseHeadersStart", "satisfactionFailure", "secureConnectEnd", "handshake", "Lokhttp3/Handshake;", "secureConnectStart", "Factory", "okhttp-logging-interceptor"},
   k = 1,
   mv = {1, 4, 0}
)
public final class LoggingEventListener extends EventListener {
   private final HttpLoggingInterceptor.Logger logger;
   private long startNs;

   private LoggingEventListener(HttpLoggingInterceptor.Logger var1) {
      this.logger = var1;
   }

   // $FF: synthetic method
   public LoggingEventListener(HttpLoggingInterceptor.Logger var1, DefaultConstructorMarker var2) {
      this(var1);
   }

   private final void logWithTime(String var1) {
      long var2 = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.startNs);
      HttpLoggingInterceptor.Logger var5 = this.logger;
      StringBuilder var4 = new StringBuilder();
      var4.append('[');
      var4.append(var2);
      var4.append(" ms] ");
      var4.append(var1);
      var5.log(var4.toString());
   }

   public void cacheConditionalHit(Call var1, Response var2) {
      Intrinsics.checkNotNullParameter(var1, "call");
      Intrinsics.checkNotNullParameter(var2, "cachedResponse");
      StringBuilder var3 = new StringBuilder();
      var3.append("cacheConditionalHit: ");
      var3.append(var2);
      this.logWithTime(var3.toString());
   }

   public void cacheHit(Call var1, Response var2) {
      Intrinsics.checkNotNullParameter(var1, "call");
      Intrinsics.checkNotNullParameter(var2, "response");
      StringBuilder var3 = new StringBuilder();
      var3.append("cacheHit: ");
      var3.append(var2);
      this.logWithTime(var3.toString());
   }

   public void cacheMiss(Call var1) {
      Intrinsics.checkNotNullParameter(var1, "call");
      this.logWithTime("cacheMiss");
   }

   public void callEnd(Call var1) {
      Intrinsics.checkNotNullParameter(var1, "call");
      this.logWithTime("callEnd");
   }

   public void callFailed(Call var1, IOException var2) {
      Intrinsics.checkNotNullParameter(var1, "call");
      Intrinsics.checkNotNullParameter(var2, "ioe");
      StringBuilder var3 = new StringBuilder();
      var3.append("callFailed: ");
      var3.append(var2);
      this.logWithTime(var3.toString());
   }

   public void callStart(Call var1) {
      Intrinsics.checkNotNullParameter(var1, "call");
      this.startNs = System.nanoTime();
      StringBuilder var2 = new StringBuilder();
      var2.append("callStart: ");
      var2.append(var1.request());
      this.logWithTime(var2.toString());
   }

   public void canceled(Call var1) {
      Intrinsics.checkNotNullParameter(var1, "call");
      this.logWithTime("canceled");
   }

   public void connectEnd(Call var1, InetSocketAddress var2, Proxy var3, Protocol var4) {
      Intrinsics.checkNotNullParameter(var1, "call");
      Intrinsics.checkNotNullParameter(var2, "inetSocketAddress");
      Intrinsics.checkNotNullParameter(var3, "proxy");
      StringBuilder var5 = new StringBuilder();
      var5.append("connectEnd: ");
      var5.append(var4);
      this.logWithTime(var5.toString());
   }

   public void connectFailed(Call var1, InetSocketAddress var2, Proxy var3, Protocol var4, IOException var5) {
      Intrinsics.checkNotNullParameter(var1, "call");
      Intrinsics.checkNotNullParameter(var2, "inetSocketAddress");
      Intrinsics.checkNotNullParameter(var3, "proxy");
      Intrinsics.checkNotNullParameter(var5, "ioe");
      StringBuilder var6 = new StringBuilder();
      var6.append("connectFailed: ");
      var6.append(var4);
      var6.append(' ');
      var6.append(var5);
      this.logWithTime(var6.toString());
   }

   public void connectStart(Call var1, InetSocketAddress var2, Proxy var3) {
      Intrinsics.checkNotNullParameter(var1, "call");
      Intrinsics.checkNotNullParameter(var2, "inetSocketAddress");
      Intrinsics.checkNotNullParameter(var3, "proxy");
      StringBuilder var4 = new StringBuilder();
      var4.append("connectStart: ");
      var4.append(var2);
      var4.append(' ');
      var4.append(var3);
      this.logWithTime(var4.toString());
   }

   public void connectionAcquired(Call var1, Connection var2) {
      Intrinsics.checkNotNullParameter(var1, "call");
      Intrinsics.checkNotNullParameter(var2, "connection");
      StringBuilder var3 = new StringBuilder();
      var3.append("connectionAcquired: ");
      var3.append(var2);
      this.logWithTime(var3.toString());
   }

   public void connectionReleased(Call var1, Connection var2) {
      Intrinsics.checkNotNullParameter(var1, "call");
      Intrinsics.checkNotNullParameter(var2, "connection");
      this.logWithTime("connectionReleased");
   }

   public void dnsEnd(Call var1, String var2, List<? extends InetAddress> var3) {
      Intrinsics.checkNotNullParameter(var1, "call");
      Intrinsics.checkNotNullParameter(var2, "domainName");
      Intrinsics.checkNotNullParameter(var3, "inetAddressList");
      StringBuilder var4 = new StringBuilder();
      var4.append("dnsEnd: ");
      var4.append(var3);
      this.logWithTime(var4.toString());
   }

   public void dnsStart(Call var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "call");
      Intrinsics.checkNotNullParameter(var2, "domainName");
      StringBuilder var3 = new StringBuilder();
      var3.append("dnsStart: ");
      var3.append(var2);
      this.logWithTime(var3.toString());
   }

   public void proxySelectEnd(Call var1, HttpUrl var2, List<? extends Proxy> var3) {
      Intrinsics.checkNotNullParameter(var1, "call");
      Intrinsics.checkNotNullParameter(var2, "url");
      Intrinsics.checkNotNullParameter(var3, "proxies");
      StringBuilder var4 = new StringBuilder();
      var4.append("proxySelectEnd: ");
      var4.append(var3);
      this.logWithTime(var4.toString());
   }

   public void proxySelectStart(Call var1, HttpUrl var2) {
      Intrinsics.checkNotNullParameter(var1, "call");
      Intrinsics.checkNotNullParameter(var2, "url");
      StringBuilder var3 = new StringBuilder();
      var3.append("proxySelectStart: ");
      var3.append(var2);
      this.logWithTime(var3.toString());
   }

   public void requestBodyEnd(Call var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "call");
      StringBuilder var4 = new StringBuilder();
      var4.append("requestBodyEnd: byteCount=");
      var4.append(var2);
      this.logWithTime(var4.toString());
   }

   public void requestBodyStart(Call var1) {
      Intrinsics.checkNotNullParameter(var1, "call");
      this.logWithTime("requestBodyStart");
   }

   public void requestFailed(Call var1, IOException var2) {
      Intrinsics.checkNotNullParameter(var1, "call");
      Intrinsics.checkNotNullParameter(var2, "ioe");
      StringBuilder var3 = new StringBuilder();
      var3.append("requestFailed: ");
      var3.append(var2);
      this.logWithTime(var3.toString());
   }

   public void requestHeadersEnd(Call var1, Request var2) {
      Intrinsics.checkNotNullParameter(var1, "call");
      Intrinsics.checkNotNullParameter(var2, "request");
      this.logWithTime("requestHeadersEnd");
   }

   public void requestHeadersStart(Call var1) {
      Intrinsics.checkNotNullParameter(var1, "call");
      this.logWithTime("requestHeadersStart");
   }

   public void responseBodyEnd(Call var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "call");
      StringBuilder var4 = new StringBuilder();
      var4.append("responseBodyEnd: byteCount=");
      var4.append(var2);
      this.logWithTime(var4.toString());
   }

   public void responseBodyStart(Call var1) {
      Intrinsics.checkNotNullParameter(var1, "call");
      this.logWithTime("responseBodyStart");
   }

   public void responseFailed(Call var1, IOException var2) {
      Intrinsics.checkNotNullParameter(var1, "call");
      Intrinsics.checkNotNullParameter(var2, "ioe");
      StringBuilder var3 = new StringBuilder();
      var3.append("responseFailed: ");
      var3.append(var2);
      this.logWithTime(var3.toString());
   }

   public void responseHeadersEnd(Call var1, Response var2) {
      Intrinsics.checkNotNullParameter(var1, "call");
      Intrinsics.checkNotNullParameter(var2, "response");
      StringBuilder var3 = new StringBuilder();
      var3.append("responseHeadersEnd: ");
      var3.append(var2);
      this.logWithTime(var3.toString());
   }

   public void responseHeadersStart(Call var1) {
      Intrinsics.checkNotNullParameter(var1, "call");
      this.logWithTime("responseHeadersStart");
   }

   public void satisfactionFailure(Call var1, Response var2) {
      Intrinsics.checkNotNullParameter(var1, "call");
      Intrinsics.checkNotNullParameter(var2, "response");
      StringBuilder var3 = new StringBuilder();
      var3.append("satisfactionFailure: ");
      var3.append(var2);
      this.logWithTime(var3.toString());
   }

   public void secureConnectEnd(Call var1, Handshake var2) {
      Intrinsics.checkNotNullParameter(var1, "call");
      StringBuilder var3 = new StringBuilder();
      var3.append("secureConnectEnd: ");
      var3.append(var2);
      this.logWithTime(var3.toString());
   }

   public void secureConnectStart(Call var1) {
      Intrinsics.checkNotNullParameter(var1, "call");
      this.logWithTime("secureConnectStart");
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"},
      d2 = {"Lokhttp3/logging/LoggingEventListener$Factory;", "Lokhttp3/EventListener$Factory;", "logger", "Lokhttp3/logging/HttpLoggingInterceptor$Logger;", "(Lokhttp3/logging/HttpLoggingInterceptor$Logger;)V", "create", "Lokhttp3/EventListener;", "call", "Lokhttp3/Call;", "okhttp-logging-interceptor"},
      k = 1,
      mv = {1, 4, 0}
   )
   public static class Factory implements EventListener.Factory {
      private final HttpLoggingInterceptor.Logger logger;

      public Factory() {
         this((HttpLoggingInterceptor.Logger)null, 1, (DefaultConstructorMarker)null);
      }

      public Factory(HttpLoggingInterceptor.Logger var1) {
         Intrinsics.checkNotNullParameter(var1, "logger");
         super();
         this.logger = var1;
      }

      // $FF: synthetic method
      public Factory(HttpLoggingInterceptor.Logger var1, int var2, DefaultConstructorMarker var3) {
         if ((var2 & 1) != 0) {
            var1 = HttpLoggingInterceptor.Logger.DEFAULT;
         }

         this(var1);
      }

      public EventListener create(Call var1) {
         Intrinsics.checkNotNullParameter(var1, "call");
         return (EventListener)(new LoggingEventListener(this.logger, (DefaultConstructorMarker)null));
      }
   }
}
