package okhttp3.internal.http1;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ForwardingTimeout;
import okio.Sink;
import okio.Source;
import okio.Timeout;

@Metadata(
   d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 ?2\u00020\u0001:\u0007<=>?@ABB'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020\u001cH\u0016J\b\u0010&\u001a\u00020\u001cH\u0016J\b\u0010'\u001a\u00020\u001eH\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0002J\u0010\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020!H\u0002J\b\u0010.\u001a\u00020\u001eH\u0002J\b\u0010/\u001a\u00020)H\u0002J\u0010\u00100\u001a\u00020)2\u0006\u00101\u001a\u00020\u0019H\u0016J\u0012\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u00020\u0010H\u0016J\u0010\u00105\u001a\u00020!2\u0006\u00101\u001a\u00020\u0019H\u0016J\u000e\u00106\u001a\u00020\u001c2\u0006\u00101\u001a\u00020\u0019J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0016\u00107\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u00152\u0006\u00109\u001a\u00020:J\u0010\u0010;\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u0017H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0016\u001a\u00020\u0010*\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018R\u0018\u0010\u0016\u001a\u00020\u0010*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u001a¨\u0006C"},
   d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec;", "Lokhttp3/internal/http/ExchangeCodec;", "client", "Lokhttp3/OkHttpClient;", "connection", "Lokhttp3/internal/connection/RealConnection;", "source", "Lokio/BufferedSource;", "sink", "Lokio/BufferedSink;", "(Lokhttp3/OkHttpClient;Lokhttp3/internal/connection/RealConnection;Lokio/BufferedSource;Lokio/BufferedSink;)V", "getConnection", "()Lokhttp3/internal/connection/RealConnection;", "headersReader", "Lokhttp3/internal/http1/HeadersReader;", "isClosed", "", "()Z", "state", "", "trailers", "Lokhttp3/Headers;", "isChunked", "Lokhttp3/Request;", "(Lokhttp3/Request;)Z", "Lokhttp3/Response;", "(Lokhttp3/Response;)Z", "cancel", "", "createRequestBody", "Lokio/Sink;", "request", "contentLength", "", "detachTimeout", "timeout", "Lokio/ForwardingTimeout;", "finishRequest", "flushRequest", "newChunkedSink", "newChunkedSource", "Lokio/Source;", "url", "Lokhttp3/HttpUrl;", "newFixedLengthSource", "length", "newKnownLengthSink", "newUnknownLengthSource", "openResponseBodySource", "response", "readResponseHeaders", "Lokhttp3/Response$Builder;", "expectContinue", "reportedContentLength", "skipConnectBody", "writeRequest", "headers", "requestLine", "", "writeRequestHeaders", "AbstractSource", "ChunkedSink", "ChunkedSource", "Companion", "FixedLengthSource", "KnownLengthSink", "UnknownLengthSource", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class Http1ExchangeCodec implements ExchangeCodec {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final long NO_CHUNK_YET = -1L;
   private static final int STATE_CLOSED = 6;
   private static final int STATE_IDLE = 0;
   private static final int STATE_OPEN_REQUEST_BODY = 1;
   private static final int STATE_OPEN_RESPONSE_BODY = 4;
   private static final int STATE_READING_RESPONSE_BODY = 5;
   private static final int STATE_READ_RESPONSE_HEADERS = 3;
   private static final int STATE_WRITING_REQUEST_BODY = 2;
   private final OkHttpClient client;
   private final RealConnection connection;
   private final HeadersReader headersReader;
   private final BufferedSink sink;
   private final BufferedSource source;
   private int state;
   private Headers trailers;

   public Http1ExchangeCodec(OkHttpClient var1, RealConnection var2, BufferedSource var3, BufferedSink var4) {
      Intrinsics.checkNotNullParameter(var2, "connection");
      Intrinsics.checkNotNullParameter(var3, "source");
      Intrinsics.checkNotNullParameter(var4, "sink");
      super();
      this.client = var1;
      this.connection = var2;
      this.source = var3;
      this.sink = var4;
      this.headersReader = new HeadersReader(var3);
   }

   private final void detachTimeout(ForwardingTimeout var1) {
      Timeout var2 = var1.delegate();
      var1.setDelegate(Timeout.NONE);
      var2.clearDeadline();
      var2.clearTimeout();
   }

   private final boolean isChunked(Request var1) {
      return StringsKt.equals("chunked", var1.header("Transfer-Encoding"), true);
   }

   private final boolean isChunked(Response var1) {
      return StringsKt.equals("chunked", Response.header$default(var1, "Transfer-Encoding", (String)null, 2, (Object)null), true);
   }

   private final Sink newChunkedSink() {
      int var2 = this.state;
      boolean var1 = true;
      if (var2 != 1) {
         var1 = false;
      }

      if (var1) {
         this.state = 2;
         return (Sink)(new ChunkedSink(this));
      } else {
         throw new IllegalStateException(Intrinsics.stringPlus("state: ", var2).toString());
      }
   }

   private final Source newChunkedSource(HttpUrl var1) {
      int var3 = this.state;
      boolean var2;
      if (var3 == 4) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         this.state = 5;
         return (Source)(new ChunkedSource(this, var1));
      } else {
         throw new IllegalStateException(Intrinsics.stringPlus("state: ", var3).toString());
      }
   }

   private final Source newFixedLengthSource(long var1) {
      int var4 = this.state;
      boolean var3;
      if (var4 == 4) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         this.state = 5;
         return (Source)(new FixedLengthSource(this, var1));
      } else {
         throw new IllegalStateException(Intrinsics.stringPlus("state: ", var4).toString());
      }
   }

   private final Sink newKnownLengthSink() {
      int var2 = this.state;
      boolean var1 = true;
      if (var2 != 1) {
         var1 = false;
      }

      if (var1) {
         this.state = 2;
         return (Sink)(new KnownLengthSink(this));
      } else {
         throw new IllegalStateException(Intrinsics.stringPlus("state: ", var2).toString());
      }
   }

   private final Source newUnknownLengthSource() {
      int var2 = this.state;
      boolean var1;
      if (var2 == 4) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         this.state = 5;
         this.getConnection().noNewExchanges$okhttp();
         return (Source)(new UnknownLengthSource(this));
      } else {
         throw new IllegalStateException(Intrinsics.stringPlus("state: ", var2).toString());
      }
   }

   public void cancel() {
      this.getConnection().cancel();
   }

   public Sink createRequestBody(Request var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "request");
      if (var1.body() != null && var1.body().isDuplex()) {
         throw new ProtocolException("Duplex connections are not supported for HTTP/1");
      } else {
         Sink var4;
         if (this.isChunked(var1)) {
            var4 = this.newChunkedSink();
         } else {
            if (var2 == -1L) {
               throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
            }

            var4 = this.newKnownLengthSink();
         }

         return var4;
      }
   }

   public void finishRequest() {
      this.sink.flush();
   }

   public void flushRequest() {
      this.sink.flush();
   }

   public RealConnection getConnection() {
      return this.connection;
   }

   public final boolean isClosed() {
      boolean var1;
      if (this.state == 6) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public Source openResponseBodySource(Response var1) {
      Intrinsics.checkNotNullParameter(var1, "response");
      Source var4;
      if (!HttpHeaders.promisesBody(var1)) {
         var4 = this.newFixedLengthSource(0L);
      } else if (this.isChunked(var1)) {
         var4 = this.newChunkedSource(var1.request().url());
      } else {
         long var2 = Util.headersContentLength(var1);
         if (var2 != -1L) {
            var4 = this.newFixedLengthSource(var2);
         } else {
            var4 = this.newUnknownLengthSource();
         }
      }

      return var4;
   }

   public Response.Builder readResponseHeaders(boolean var1) {
      int var4 = this.state;
      boolean var3 = true;
      boolean var2 = var3;
      if (var4 != 1) {
         if (var4 == 3) {
            var2 = var3;
         } else {
            var2 = false;
         }
      }

      if (var2) {
         EOFException var10000;
         label66: {
            Response.Builder var5;
            StatusLine var6;
            boolean var10001;
            try {
               var6 = StatusLine.Companion.parse(this.headersReader.readLine());
               var5 = new Response.Builder();
               var5 = var5.protocol(var6.protocol).code(var6.code).message(var6.message).headers(this.headersReader.readHeaders());
            } catch (EOFException var12) {
               var10000 = var12;
               var10001 = false;
               break label66;
            }

            label70: {
               if (var1) {
                  label69: {
                     try {
                        if (var6.code != 100) {
                           break label69;
                        }
                     } catch (EOFException var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label66;
                     }

                     var5 = null;

                     try {
                        Response.Builder var14 = (Response.Builder)null;
                        break label70;
                     } catch (EOFException var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label66;
                     }
                  }
               }

               try {
                  if (var6.code == 100) {
                     this.state = 3;
                     break label70;
                  }
               } catch (EOFException var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label66;
               }

               try {
                  this.state = 4;
               } catch (EOFException var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label66;
               }
            }

            try {
               return var5;
            } catch (EOFException var7) {
               var10000 = var7;
               var10001 = false;
            }
         }

         EOFException var13 = var10000;
         throw new IOException(Intrinsics.stringPlus("unexpected end of stream on ", this.getConnection().route().address().url().redact()), (Throwable)var13);
      } else {
         throw new IllegalStateException(Intrinsics.stringPlus("state: ", var4).toString());
      }
   }

   public long reportedContentLength(Response var1) {
      Intrinsics.checkNotNullParameter(var1, "response");
      long var2;
      if (!HttpHeaders.promisesBody(var1)) {
         var2 = 0L;
      } else if (this.isChunked(var1)) {
         var2 = -1L;
      } else {
         var2 = Util.headersContentLength(var1);
      }

      return var2;
   }

   public final void skipConnectBody(Response var1) {
      Intrinsics.checkNotNullParameter(var1, "response");
      long var2 = Util.headersContentLength(var1);
      if (var2 != -1L) {
         Source var4 = this.newFixedLengthSource(var2);
         Util.skipAll(var4, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
         var4.close();
      }
   }

   public Headers trailers() {
      boolean var1;
      if (this.state == 6) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         Headers var3 = this.trailers;
         Headers var2 = var3;
         if (var3 == null) {
            var2 = Util.EMPTY_HEADERS;
         }

         return var2;
      } else {
         throw new IllegalStateException("too early; can't read the trailers yet".toString());
      }
   }

   public final void writeRequest(Headers var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "headers");
      Intrinsics.checkNotNullParameter(var2, "requestLine");
      int var5 = this.state;
      byte var4 = 0;
      boolean var3;
      if (var5 == 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (!var3) {
         throw new IllegalStateException(Intrinsics.stringPlus("state: ", var5).toString());
      } else {
         this.sink.writeUtf8(var2).writeUtf8("\r\n");
         var5 = var1.size();

         for(int var6 = var4; var6 < var5; ++var6) {
            this.sink.writeUtf8(var1.name(var6)).writeUtf8(": ").writeUtf8(var1.value(var6)).writeUtf8("\r\n");
         }

         this.sink.writeUtf8("\r\n");
         this.state = 1;
      }
   }

   public void writeRequestHeaders(Request var1) {
      Intrinsics.checkNotNullParameter(var1, "request");
      RequestLine var2 = RequestLine.INSTANCE;
      Proxy.Type var3 = this.getConnection().route().proxy().type();
      Intrinsics.checkNotNullExpressionValue(var3, "connection.route().proxy.type()");
      String var4 = var2.get(var1, var3);
      this.writeRequest(var1.headers(), var4);
   }

   @Metadata(
      d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b¢\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eH\u0016J\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\t\u001a\u00020\u0014H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"},
      d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec$AbstractSource;", "Lokio/Source;", "(Lokhttp3/internal/http1/Http1ExchangeCodec;)V", "closed", "", "getClosed", "()Z", "setClosed", "(Z)V", "timeout", "Lokio/ForwardingTimeout;", "getTimeout", "()Lokio/ForwardingTimeout;", "read", "", "sink", "Lokio/Buffer;", "byteCount", "responseBodyComplete", "", "Lokio/Timeout;", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private abstract class AbstractSource implements Source {
      private boolean closed;
      final Http1ExchangeCodec this$0;
      private final ForwardingTimeout timeout;

      public AbstractSource(Http1ExchangeCodec var1) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         this.this$0 = var1;
         super();
         this.timeout = new ForwardingTimeout(var1.source.timeout());
      }

      protected final boolean getClosed() {
         return this.closed;
      }

      protected final ForwardingTimeout getTimeout() {
         return this.timeout;
      }

      public long read(Buffer var1, long var2) {
         Intrinsics.checkNotNullParameter(var1, "sink");

         try {
            var2 = this.this$0.source.read(var1, var2);
            return var2;
         } catch (IOException var4) {
            this.this$0.getConnection().noNewExchanges$okhttp();
            this.responseBodyComplete();
            throw var4;
         }
      }

      public final void responseBodyComplete() {
         if (this.this$0.state != 6) {
            if (this.this$0.state == 5) {
               this.this$0.detachTimeout(this.timeout);
               this.this$0.state = 6;
            } else {
               throw new IllegalStateException(Intrinsics.stringPlus("state: ", this.this$0.state));
            }
         }
      }

      protected final void setClosed(boolean var1) {
         this.closed = var1;
      }

      public Timeout timeout() {
         return (Timeout)this.timeout;
      }
   }

   @Metadata(
      d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u0005\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"},
      d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec$ChunkedSink;", "Lokio/Sink;", "(Lokhttp3/internal/http1/Http1ExchangeCodec;)V", "closed", "", "timeout", "Lokio/ForwardingTimeout;", "close", "", "flush", "Lokio/Timeout;", "write", "source", "Lokio/Buffer;", "byteCount", "", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private final class ChunkedSink implements Sink {
      private boolean closed;
      final Http1ExchangeCodec this$0;
      private final ForwardingTimeout timeout;

      public ChunkedSink(Http1ExchangeCodec var1) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         this.this$0 = var1;
         super();
         this.timeout = new ForwardingTimeout(var1.sink.timeout());
      }

      public void close() {
         synchronized(this){}

         Throwable var10000;
         label78: {
            boolean var1;
            boolean var10001;
            try {
               var1 = this.closed;
            } catch (Throwable var8) {
               var10000 = var8;
               var10001 = false;
               break label78;
            }

            if (var1) {
               return;
            }

            try {
               this.closed = true;
               this.this$0.sink.writeUtf8("0\r\n\r\n");
               this.this$0.detachTimeout(this.timeout);
               this.this$0.state = 3;
            } catch (Throwable var7) {
               var10000 = var7;
               var10001 = false;
               break label78;
            }

            return;
         }

         Throwable var2 = var10000;
         throw var2;
      }

      public void flush() {
         synchronized(this){}

         Throwable var10000;
         label78: {
            boolean var1;
            boolean var10001;
            try {
               var1 = this.closed;
            } catch (Throwable var8) {
               var10000 = var8;
               var10001 = false;
               break label78;
            }

            if (var1) {
               return;
            }

            try {
               this.this$0.sink.flush();
            } catch (Throwable var7) {
               var10000 = var7;
               var10001 = false;
               break label78;
            }

            return;
         }

         Throwable var2 = var10000;
         throw var2;
      }

      public Timeout timeout() {
         return (Timeout)this.timeout;
      }

      public void write(Buffer var1, long var2) {
         Intrinsics.checkNotNullParameter(var1, "source");
         if (this.closed ^ true) {
            if (var2 != 0L) {
               this.this$0.sink.writeHexadecimalUnsignedLong(var2);
               this.this$0.sink.writeUtf8("\r\n");
               this.this$0.sink.write(var1, var2);
               this.this$0.sink.writeUtf8("\r\n");
            }
         } else {
            throw new IllegalStateException("closed".toString());
         }
      }
   }

   @Metadata(
      d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"},
      d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec$ChunkedSource;", "Lokhttp3/internal/http1/Http1ExchangeCodec$AbstractSource;", "Lokhttp3/internal/http1/Http1ExchangeCodec;", "url", "Lokhttp3/HttpUrl;", "(Lokhttp3/internal/http1/Http1ExchangeCodec;Lokhttp3/HttpUrl;)V", "bytesRemainingInChunk", "", "hasMoreChunks", "", "close", "", "read", "sink", "Lokio/Buffer;", "byteCount", "readChunkSize", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private final class ChunkedSource extends AbstractSource {
      private long bytesRemainingInChunk;
      private boolean hasMoreChunks;
      final Http1ExchangeCodec this$0;
      private final HttpUrl url;

      public ChunkedSource(Http1ExchangeCodec var1, HttpUrl var2) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         Intrinsics.checkNotNullParameter(var2, "url");
         this.this$0 = var1;
         super(var1);
         this.url = var2;
         this.bytesRemainingInChunk = -1L;
         this.hasMoreChunks = true;
      }

      private final void readChunkSize() {
         if (this.bytesRemainingInChunk != -1L) {
            this.this$0.source.readUtf8LineStrict();
         }

         NumberFormatException var10000;
         label53: {
            label48: {
               String var4;
               boolean var10001;
               label54: {
                  boolean var1;
                  label46: {
                     label45: {
                        try {
                           this.bytesRemainingInChunk = this.this$0.source.readHexadecimalUnsignedLong();
                           var4 = StringsKt.trim((CharSequence)this.this$0.source.readUtf8LineStrict()).toString();
                           if (this.bytesRemainingInChunk < 0L) {
                              break label54;
                           }

                           if (((CharSequence)var4).length() > 0) {
                              break label45;
                           }
                        } catch (NumberFormatException var8) {
                           var10000 = var8;
                           var10001 = false;
                           break label53;
                        }

                        var1 = false;
                        break label46;
                     }

                     var1 = true;
                  }

                  if (!var1) {
                     break label48;
                  }

                  boolean var2;
                  try {
                     var2 = StringsKt.startsWith$default(var4, ";", false, 2, (Object)null);
                  } catch (NumberFormatException var7) {
                     var10000 = var7;
                     var10001 = false;
                     break label53;
                  }

                  if (var2) {
                     break label48;
                  }
               }

               try {
                  StringBuilder var14 = new StringBuilder();
                  var14.append("expected chunk size and optional extensions but was \"");
                  var14.append(this.bytesRemainingInChunk);
                  var14.append(var4);
                  var14.append('"');
                  ProtocolException var12 = new ProtocolException(var14.toString());
                  throw var12;
               } catch (NumberFormatException var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label53;
               }
            }

            if (this.bytesRemainingInChunk == 0L) {
               this.hasMoreChunks = false;
               Http1ExchangeCodec var3 = this.this$0;
               var3.trailers = var3.headersReader.readHeaders();
               OkHttpClient var9 = this.this$0.client;
               Intrinsics.checkNotNull(var9);
               CookieJar var13 = var9.cookieJar();
               HttpUrl var10 = this.url;
               Headers var5 = this.this$0.trailers;
               Intrinsics.checkNotNull(var5);
               HttpHeaders.receiveHeaders(var13, var10, var5);
               this.responseBodyComplete();
            }

            return;
         }

         NumberFormatException var11 = var10000;
         throw new ProtocolException(var11.getMessage());
      }

      public void close() {
         if (!this.getClosed()) {
            if (this.hasMoreChunks && !Util.discard((Source)this, 100, TimeUnit.MILLISECONDS)) {
               this.this$0.getConnection().noNewExchanges$okhttp();
               this.responseBodyComplete();
            }

            this.setClosed(true);
         }
      }

      public long read(Buffer var1, long var2) {
         Intrinsics.checkNotNullParameter(var1, "sink");
         boolean var4;
         if (var2 >= 0L) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (!var4) {
            throw new IllegalArgumentException(Intrinsics.stringPlus("byteCount < 0: ", var2).toString());
         } else if (true ^ this.getClosed()) {
            if (!this.hasMoreChunks) {
               return -1L;
            } else {
               long var5 = this.bytesRemainingInChunk;
               if (var5 == 0L || var5 == -1L) {
                  this.readChunkSize();
                  if (!this.hasMoreChunks) {
                     return -1L;
                  }
               }

               var2 = super.read(var1, Math.min(var2, this.bytesRemainingInChunk));
               if (var2 != -1L) {
                  this.bytesRemainingInChunk -= var2;
                  return var2;
               } else {
                  this.this$0.getConnection().noNewExchanges$okhttp();
                  ProtocolException var7 = new ProtocolException("unexpected end of stream");
                  this.responseBodyComplete();
                  throw var7;
               }
            }
         } else {
            throw new IllegalStateException("closed".toString());
         }
      }
   }

   @Metadata(
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"},
      d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec$Companion;", "", "()V", "NO_CHUNK_YET", "", "STATE_CLOSED", "", "STATE_IDLE", "STATE_OPEN_REQUEST_BODY", "STATE_OPEN_RESPONSE_BODY", "STATE_READING_RESPONSE_BODY", "STATE_READ_RESPONSE_HEADERS", "STATE_WRITING_REQUEST_BODY", "okhttp"},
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
   }

   @Metadata(
      d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"},
      d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec$FixedLengthSource;", "Lokhttp3/internal/http1/Http1ExchangeCodec$AbstractSource;", "Lokhttp3/internal/http1/Http1ExchangeCodec;", "bytesRemaining", "", "(Lokhttp3/internal/http1/Http1ExchangeCodec;J)V", "close", "", "read", "sink", "Lokio/Buffer;", "byteCount", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private final class FixedLengthSource extends AbstractSource {
      private long bytesRemaining;
      final Http1ExchangeCodec this$0;

      public FixedLengthSource(Http1ExchangeCodec var1, long var2) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         this.this$0 = var1;
         super(var1);
         this.bytesRemaining = var2;
         if (var2 == 0L) {
            this.responseBodyComplete();
         }

      }

      public void close() {
         if (!this.getClosed()) {
            if (this.bytesRemaining != 0L && !Util.discard((Source)this, 100, TimeUnit.MILLISECONDS)) {
               this.this$0.getConnection().noNewExchanges$okhttp();
               this.responseBodyComplete();
            }

            this.setClosed(true);
         }
      }

      public long read(Buffer var1, long var2) {
         Intrinsics.checkNotNullParameter(var1, "sink");
         boolean var4;
         if (var2 >= 0L) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4) {
            if (true ^ this.getClosed()) {
               long var5 = this.bytesRemaining;
               if (var5 == 0L) {
                  return -1L;
               } else {
                  var5 = super.read(var1, Math.min(var5, var2));
                  if (var5 != -1L) {
                     var2 = this.bytesRemaining - var5;
                     this.bytesRemaining = var2;
                     if (var2 == 0L) {
                        this.responseBodyComplete();
                     }

                     return var5;
                  } else {
                     this.this$0.getConnection().noNewExchanges$okhttp();
                     ProtocolException var7 = new ProtocolException("unexpected end of stream");
                     this.responseBodyComplete();
                     throw var7;
                  }
               }
            } else {
               throw new IllegalStateException("closed".toString());
            }
         } else {
            throw new IllegalArgumentException(Intrinsics.stringPlus("byteCount < 0: ", var2).toString());
         }
      }
   }

   @Metadata(
      d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u0005\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"},
      d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec$KnownLengthSink;", "Lokio/Sink;", "(Lokhttp3/internal/http1/Http1ExchangeCodec;)V", "closed", "", "timeout", "Lokio/ForwardingTimeout;", "close", "", "flush", "Lokio/Timeout;", "write", "source", "Lokio/Buffer;", "byteCount", "", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private final class KnownLengthSink implements Sink {
      private boolean closed;
      final Http1ExchangeCodec this$0;
      private final ForwardingTimeout timeout;

      public KnownLengthSink(Http1ExchangeCodec var1) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         this.this$0 = var1;
         super();
         this.timeout = new ForwardingTimeout(var1.sink.timeout());
      }

      public void close() {
         if (!this.closed) {
            this.closed = true;
            this.this$0.detachTimeout(this.timeout);
            this.this$0.state = 3;
         }
      }

      public void flush() {
         if (!this.closed) {
            this.this$0.sink.flush();
         }
      }

      public Timeout timeout() {
         return (Timeout)this.timeout;
      }

      public void write(Buffer var1, long var2) {
         Intrinsics.checkNotNullParameter(var1, "source");
         if (this.closed ^ true) {
            Util.checkOffsetAndCount(var1.size(), 0L, var2);
            this.this$0.sink.write(var1, var2);
         } else {
            throw new IllegalStateException("closed".toString());
         }
      }
   }

   @Metadata(
      d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"},
      d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec$UnknownLengthSource;", "Lokhttp3/internal/http1/Http1ExchangeCodec$AbstractSource;", "Lokhttp3/internal/http1/Http1ExchangeCodec;", "(Lokhttp3/internal/http1/Http1ExchangeCodec;)V", "inputExhausted", "", "close", "", "read", "", "sink", "Lokio/Buffer;", "byteCount", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private final class UnknownLengthSource extends AbstractSource {
      private boolean inputExhausted;
      final Http1ExchangeCodec this$0;

      public UnknownLengthSource(Http1ExchangeCodec var1) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         this.this$0 = var1;
         super(var1);
      }

      public void close() {
         if (!this.getClosed()) {
            if (!this.inputExhausted) {
               this.responseBodyComplete();
            }

            this.setClosed(true);
         }
      }

      public long read(Buffer var1, long var2) {
         Intrinsics.checkNotNullParameter(var1, "sink");
         boolean var4;
         if (var2 >= 0L) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4) {
            if (this.getClosed() ^ true) {
               if (this.inputExhausted) {
                  return -1L;
               } else {
                  var2 = super.read(var1, var2);
                  if (var2 == -1L) {
                     this.inputExhausted = true;
                     this.responseBodyComplete();
                     return -1L;
                  } else {
                     return var2;
                  }
               }
            } else {
               throw new IllegalStateException("closed".toString());
            }
         } else {
            throw new IllegalArgumentException(Intrinsics.stringPlus("byteCount < 0: ", var2).toString());
         }
      }
   }
}
