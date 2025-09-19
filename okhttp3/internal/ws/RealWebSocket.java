package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.EventListener;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;

@Metadata(
   d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u0000 `2\u00020\u00012\u00020\u0002:\u0005_`abcB?\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0002\u0010\u0010J\u0016\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\f2\u0006\u00105\u001a\u000206J\b\u00107\u001a\u000203H\u0016J\u001f\u00108\u001a\u0002032\u0006\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010<H\u0000¢\u0006\u0002\b=J\u001a\u0010>\u001a\u00020\u00122\u0006\u0010?\u001a\u00020%2\b\u0010@\u001a\u0004\u0018\u00010\u0018H\u0016J \u0010>\u001a\u00020\u00122\u0006\u0010?\u001a\u00020%2\b\u0010@\u001a\u0004\u0018\u00010\u00182\u0006\u0010A\u001a\u00020\fJ\u000e\u0010B\u001a\u0002032\u0006\u0010C\u001a\u00020DJ\u001c\u0010E\u001a\u0002032\n\u0010F\u001a\u00060Gj\u0002`H2\b\u00109\u001a\u0004\u0018\u00010:J\u0016\u0010I\u001a\u0002032\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010*\u001a\u00020+J\u0006\u0010J\u001a\u000203J\u0018\u0010K\u001a\u0002032\u0006\u0010?\u001a\u00020%2\u0006\u0010@\u001a\u00020\u0018H\u0016J\u0010\u0010L\u001a\u0002032\u0006\u0010M\u001a\u00020\u0018H\u0016J\u0010\u0010L\u001a\u0002032\u0006\u0010N\u001a\u00020 H\u0016J\u0010\u0010O\u001a\u0002032\u0006\u0010P\u001a\u00020 H\u0016J\u0010\u0010Q\u001a\u0002032\u0006\u0010P\u001a\u00020 H\u0016J\u000e\u0010R\u001a\u00020\u00122\u0006\u0010P\u001a\u00020 J\u0006\u0010S\u001a\u00020\u0012J\b\u0010!\u001a\u00020\fH\u0016J\u0006\u0010'\u001a\u00020%J\u0006\u0010(\u001a\u00020%J\b\u0010T\u001a\u00020\u0006H\u0016J\b\u0010U\u001a\u000203H\u0002J\u0010\u0010V\u001a\u00020\u00122\u0006\u0010M\u001a\u00020\u0018H\u0016J\u0010\u0010V\u001a\u00020\u00122\u0006\u0010N\u001a\u00020 H\u0016J\u0018\u0010V\u001a\u00020\u00122\u0006\u0010W\u001a\u00020 2\u0006\u0010X\u001a\u00020%H\u0002J\u0006\u0010)\u001a\u00020%J\u0006\u0010Y\u001a\u000203J\r\u0010Z\u001a\u00020\u0012H\u0000¢\u0006\u0002\b[J\r\u0010\\\u001a\u000203H\u0000¢\u0006\u0002\b]J\f\u0010^\u001a\u00020\u0012*\u00020\u000eH\u0002R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006d"},
   d2 = {"Lokhttp3/internal/ws/RealWebSocket;", "Lokhttp3/WebSocket;", "Lokhttp3/internal/ws/WebSocketReader$FrameCallback;", "taskRunner", "Lokhttp3/internal/concurrent/TaskRunner;", "originalRequest", "Lokhttp3/Request;", "listener", "Lokhttp3/WebSocketListener;", "random", "Ljava/util/Random;", "pingIntervalMillis", "", "extensions", "Lokhttp3/internal/ws/WebSocketExtensions;", "minimumDeflateSize", "(Lokhttp3/internal/concurrent/TaskRunner;Lokhttp3/Request;Lokhttp3/WebSocketListener;Ljava/util/Random;JLokhttp3/internal/ws/WebSocketExtensions;J)V", "awaitingPong", "", "call", "Lokhttp3/Call;", "enqueuedClose", "failed", "key", "", "getListener$okhttp", "()Lokhttp3/WebSocketListener;", "messageAndCloseQueue", "Ljava/util/ArrayDeque;", "", "name", "pongQueue", "Lokio/ByteString;", "queueSize", "reader", "Lokhttp3/internal/ws/WebSocketReader;", "receivedCloseCode", "", "receivedCloseReason", "receivedPingCount", "receivedPongCount", "sentPingCount", "streams", "Lokhttp3/internal/ws/RealWebSocket$Streams;", "taskQueue", "Lokhttp3/internal/concurrent/TaskQueue;", "writer", "Lokhttp3/internal/ws/WebSocketWriter;", "writerTask", "Lokhttp3/internal/concurrent/Task;", "awaitTermination", "", "timeout", "timeUnit", "Ljava/util/concurrent/TimeUnit;", "cancel", "checkUpgradeSuccess", "response", "Lokhttp3/Response;", "exchange", "Lokhttp3/internal/connection/Exchange;", "checkUpgradeSuccess$okhttp", "close", "code", "reason", "cancelAfterCloseMillis", "connect", "client", "Lokhttp3/OkHttpClient;", "failWebSocket", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "initReaderAndWriter", "loopReader", "onReadClose", "onReadMessage", "text", "bytes", "onReadPing", "payload", "onReadPong", "pong", "processNextFrame", "request", "runWriter", "send", "data", "formatOpcode", "tearDown", "writeOneFrame", "writeOneFrame$okhttp", "writePingFrame", "writePingFrame$okhttp", "isValid", "Close", "Companion", "Message", "Streams", "WriterTask", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class RealWebSocket implements WebSocket, WebSocketReader.FrameCallback {
   private static final long CANCEL_AFTER_CLOSE_MILLIS = 60000L;
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final long DEFAULT_MINIMUM_DEFLATE_SIZE = 1024L;
   private static final long MAX_QUEUE_SIZE = 16777216L;
   private static final List<Protocol> ONLY_HTTP1;
   private boolean awaitingPong;
   private Call call;
   private boolean enqueuedClose;
   private WebSocketExtensions extensions;
   private boolean failed;
   private final String key;
   private final WebSocketListener listener;
   private final ArrayDeque<Object> messageAndCloseQueue;
   private long minimumDeflateSize;
   private String name;
   private final Request originalRequest;
   private final long pingIntervalMillis;
   private final ArrayDeque<ByteString> pongQueue;
   private long queueSize;
   private final Random random;
   private WebSocketReader reader;
   private int receivedCloseCode;
   private String receivedCloseReason;
   private int receivedPingCount;
   private int receivedPongCount;
   private int sentPingCount;
   private Streams streams;
   private TaskQueue taskQueue;
   private WebSocketWriter writer;
   private Task writerTask;

   static {
      ONLY_HTTP1 = CollectionsKt.listOf(Protocol.HTTP_1_1);
   }

   public RealWebSocket(TaskRunner var1, Request var2, WebSocketListener var3, Random var4, long var5, WebSocketExtensions var7, long var8) {
      Intrinsics.checkNotNullParameter(var1, "taskRunner");
      Intrinsics.checkNotNullParameter(var2, "originalRequest");
      Intrinsics.checkNotNullParameter(var3, "listener");
      Intrinsics.checkNotNullParameter(var4, "random");
      super();
      this.originalRequest = var2;
      this.listener = var3;
      this.random = var4;
      this.pingIntervalMillis = var5;
      this.extensions = var7;
      this.minimumDeflateSize = var8;
      this.taskQueue = var1.newQueue();
      this.pongQueue = new ArrayDeque();
      this.messageAndCloseQueue = new ArrayDeque();
      this.receivedCloseCode = -1;
      if (Intrinsics.areEqual("GET", var2.method())) {
         ByteString.Companion var10 = ByteString.Companion;
         byte[] var11 = new byte[16];
         var4.nextBytes(var11);
         Unit var12 = Unit.INSTANCE;
         this.key = ByteString.Companion.of$default(var10, var11, 0, 0, 3, (Object)null).base64();
      } else {
         throw new IllegalArgumentException(Intrinsics.stringPlus("Request must be GET: ", var2.method()).toString());
      }
   }

   private final boolean isValid(WebSocketExtensions var1) {
      if (var1.unknownValues) {
         return false;
      } else if (var1.clientMaxWindowBits != null) {
         return false;
      } else {
         return var1.serverMaxWindowBits == null || (new IntRange(8, 15)).contains(var1.serverMaxWindowBits);
      }
   }

   private final void runWriter() {
      if (Util.assertionsEnabled && !Thread.holdsLock(this)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Thread ");
         var2.append(Thread.currentThread().getName());
         var2.append(" MUST hold lock on ");
         var2.append(this);
         throw new AssertionError(var2.toString());
      } else {
         Task var1 = this.writerTask;
         if (var1 != null) {
            TaskQueue.schedule$default(this.taskQueue, var1, 0L, 2, (Object)null);
         }

      }
   }

   private final boolean send(ByteString var1, int var2) {
      synchronized(this){}

      try {
         if (this.failed || this.enqueuedClose) {
            return false;
         }

         if (this.queueSize + (long)var1.size() <= 16777216L) {
            this.queueSize += (long)var1.size();
            ArrayDeque var3 = this.messageAndCloseQueue;
            Message var4 = new Message(var2, var1);
            var3.add(var4);
            this.runWriter();
            return true;
         }

         this.close(1001, (String)null);
      } finally {
         ;
      }

      return false;
   }

   public final void awaitTermination(long var1, TimeUnit var3) throws InterruptedException {
      Intrinsics.checkNotNullParameter(var3, "timeUnit");
      this.taskQueue.idleLatch().await(var1, var3);
   }

   public void cancel() {
      Call var1 = this.call;
      Intrinsics.checkNotNull(var1);
      var1.cancel();
   }

   public final void checkUpgradeSuccess$okhttp(Response var1, Exchange var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "response");
      StringBuilder var6;
      if (var1.code() == 101) {
         String var3 = Response.header$default(var1, "Connection", (String)null, 2, (Object)null);
         StringBuilder var4;
         if (StringsKt.equals("Upgrade", var3, true)) {
            var3 = Response.header$default(var1, "Upgrade", (String)null, 2, (Object)null);
            if (StringsKt.equals("websocket", var3, true)) {
               var3 = Response.header$default(var1, "Sec-WebSocket-Accept", (String)null, 2, (Object)null);
               String var5 = ByteString.Companion.encodeUtf8(Intrinsics.stringPlus(this.key, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")).sha1().base64();
               if (Intrinsics.areEqual(var5, var3)) {
                  if (var2 == null) {
                     throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
                  }
               } else {
                  var6 = new StringBuilder();
                  var6.append("Expected 'Sec-WebSocket-Accept' header value '");
                  var6.append(var5);
                  var6.append("' but was '");
                  var6.append(var3);
                  var6.append('\'');
                  throw new ProtocolException(var6.toString());
               }
            } else {
               var4 = new StringBuilder();
               var4.append("Expected 'Upgrade' header value 'websocket' but was '");
               var4.append(var3);
               var4.append('\'');
               throw new ProtocolException(var4.toString());
            }
         } else {
            var4 = new StringBuilder();
            var4.append("Expected 'Connection' header value 'Upgrade' but was '");
            var4.append(var3);
            var4.append('\'');
            throw new ProtocolException(var4.toString());
         }
      } else {
         var6 = new StringBuilder();
         var6.append("Expected HTTP 101 response but was '");
         var6.append(var1.code());
         var6.append(' ');
         var6.append(var1.message());
         var6.append('\'');
         throw new ProtocolException(var6.toString());
      }
   }

   public boolean close(int var1, String var2) {
      return this.close(var1, var2, 60000L);
   }

   public final boolean close(int var1, String var2, long var3) {
      synchronized(this){}

      Throwable var10000;
      label332: {
         boolean var10001;
         try {
            WebSocketProtocol.INSTANCE.validateCloseCode(var1);
         } catch (Throwable var35) {
            var10000 = var35;
            var10001 = false;
            break label332;
         }

         ByteString var6 = null;
         if (var2 != null) {
            boolean var5;
            label324: {
               label323: {
                  try {
                     var6 = ByteString.Companion.encodeUtf8(var2);
                     if ((long)var6.size() <= 123L) {
                        break label323;
                     }
                  } catch (Throwable var37) {
                     var10000 = var37;
                     var10001 = false;
                     break label332;
                  }

                  var5 = false;
                  break label324;
               }

               var5 = true;
            }

            if (!var5) {
               try {
                  var2 = Intrinsics.stringPlus("reason.size() > 123: ", var2);
                  IllegalArgumentException var40 = new IllegalArgumentException(var2.toString());
                  throw var40;
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label332;
               }
            }
         }

         label317: {
            try {
               if (!this.failed && !this.enqueuedClose) {
                  break label317;
               }
            } catch (Throwable var36) {
               var10000 = var36;
               var10001 = false;
               break label332;
            }

            return false;
         }

         try {
            this.enqueuedClose = true;
            ArrayDeque var7 = this.messageAndCloseQueue;
            Close var38 = new Close(var1, var6, var3);
            var7.add(var38);
            this.runWriter();
         } catch (Throwable var34) {
            var10000 = var34;
            var10001 = false;
            break label332;
         }

         return true;
      }

      Throwable var39 = var10000;
      throw var39;
   }

   public final void connect(OkHttpClient var1) {
      Intrinsics.checkNotNullParameter(var1, "client");
      if (this.originalRequest.header("Sec-WebSocket-Extensions") != null) {
         this.failWebSocket((Exception)(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'")), (Response)null);
      } else {
         OkHttpClient var2 = var1.newBuilder().eventListener(EventListener.NONE).protocols(ONLY_HTTP1).build();
         Request var3 = this.originalRequest.newBuilder().header("Upgrade", "websocket").header("Connection", "Upgrade").header("Sec-WebSocket-Key", this.key).header("Sec-WebSocket-Version", "13").header("Sec-WebSocket-Extensions", "permessage-deflate").build();
         Call var4 = (Call)(new RealCall(var2, var3, true));
         this.call = var4;
         Intrinsics.checkNotNull(var4);
         var4.enqueue((Callback)(new Callback(this, var3) {
            final Request $request;
            final RealWebSocket this$0;

            {
               this.this$0 = var1;
               this.$request = var2;
            }

            public void onFailure(Call var1, IOException var2) {
               Intrinsics.checkNotNullParameter(var1, "call");
               Intrinsics.checkNotNullParameter(var2, "e");
               this.this$0.failWebSocket((Exception)var2, (Response)null);
            }

            public void onResponse(Call var1, Response var2) {
               Intrinsics.checkNotNullParameter(var1, "call");
               Intrinsics.checkNotNullParameter(var2, "response");
               Exchange var3 = var2.exchange();

               Streams var10;
               try {
                  this.this$0.checkUpgradeSuccess$okhttp(var2, var3);
                  Intrinsics.checkNotNull(var3);
                  var10 = var3.newWebSocketStreams();
               } catch (IOException var9) {
                  if (var3 != null) {
                     var3.webSocketUpgradeFailed();
                  }

                  this.this$0.failWebSocket((Exception)var9, var2);
                  Util.closeQuietly((Closeable)var2);
                  return;
               }

               WebSocketExtensions var11 = WebSocketExtensions.Companion.parse(var2.headers());
               this.this$0.extensions = var11;
               if (!this.this$0.isValid(var11)) {
                  RealWebSocket var12 = this.this$0;
                  synchronized(var12){}

                  try {
                     var12.messageAndCloseQueue.clear();
                     var12.close(1010, "unexpected Sec-WebSocket-Extensions in response header");
                  } finally {
                     ;
                  }
               }

               try {
                  StringBuilder var13 = new StringBuilder();
                  var13.append(Util.okHttpName);
                  var13.append(" WebSocket ");
                  var13.append(this.$request.url().redact());
                  String var14 = var13.toString();
                  this.this$0.initReaderAndWriter(var14, var10);
                  this.this$0.getListener$okhttp().onOpen((WebSocket)this.this$0, var2);
                  this.this$0.loopReader();
               } catch (Exception var7) {
                  this.this$0.failWebSocket(var7, (Response)null);
               }

            }
         }));
      }
   }

   public final void failWebSocket(Exception var1, Response var2) {
      Intrinsics.checkNotNullParameter(var1, "e");
      synchronized(this){}

      Throwable var10000;
      label205: {
         boolean var3;
         boolean var10001;
         try {
            var3 = this.failed;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            break label205;
         }

         if (var3) {
            return;
         }

         WebSocketWriter var4;
         WebSocketReader var5;
         Streams var6;
         try {
            this.failed = true;
            var6 = this.streams;
            this.streams = null;
            var5 = this.reader;
            this.reader = null;
            var4 = this.writer;
            this.writer = null;
            this.taskQueue.shutdown();
            Unit var7 = Unit.INSTANCE;
         } catch (Throwable var18) {
            var10000 = var18;
            var10001 = false;
            break label205;
         }

         try {
            this.listener.onFailure((WebSocket)this, (Throwable)var1, var2);
         } finally {
            if (var6 != null) {
               Util.closeQuietly((Closeable)var6);
            }

            if (var5 != null) {
               Util.closeQuietly((Closeable)var5);
            }

            if (var4 != null) {
               Util.closeQuietly((Closeable)var4);
            }

         }

         return;
      }

      Throwable var20 = var10000;
      throw var20;
   }

   public final WebSocketListener getListener$okhttp() {
      return this.listener;
   }

   public final void initReaderAndWriter(String var1, Streams var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "streams");
      WebSocketExtensions var5 = this.extensions;
      Intrinsics.checkNotNull(var5);
      synchronized(this){}

      try {
         this.name = var1;
         this.streams = var2;
         WebSocketWriter var6 = new WebSocketWriter(var2.getClient(), var2.getSink(), this.random, var5.perMessageDeflate, var5.noContextTakeover(var2.getClient()), this.minimumDeflateSize);
         this.writer = var6;
         WriterTask var11 = new WriterTask(this);
         this.writerTask = (Task)var11;
         if (this.pingIntervalMillis != 0L) {
            long var3 = TimeUnit.MILLISECONDS.toNanos(this.pingIntervalMillis);
            TaskQueue var12 = this.taskQueue;
            var1 = Intrinsics.stringPlus(var1, " ping");
            Task var7 = new Task(var1, this, var3) {
               final String $name;
               final long $pingIntervalNanos$inlined;
               final RealWebSocket this$0;

               public {
                  this.$name = var1;
                  this.this$0 = var2;
                  this.$pingIntervalNanos$inlined = var3;
               }

               public long runOnce() {
                  this.this$0.writePingFrame$okhttp();
                  return this.$pingIntervalNanos$inlined;
               }
            };
            var12.schedule((Task)var7, var3);
         }

         if (((Collection)this.messageAndCloseQueue).isEmpty() ^ true) {
            this.runWriter();
         }

         Unit var10 = Unit.INSTANCE;
      } finally {
         ;
      }

      this.reader = new WebSocketReader(var2.getClient(), var2.getSource(), (WebSocketReader.FrameCallback)this, var5.perMessageDeflate, var5.noContextTakeover(var2.getClient() ^ true));
   }

   public final void loopReader() throws IOException {
      while(this.receivedCloseCode == -1) {
         WebSocketReader var1 = this.reader;
         Intrinsics.checkNotNull(var1);
         var1.processNextFrame();
      }

   }

   public void onReadClose(int var1, String var2) {
      Intrinsics.checkNotNullParameter(var2, "reason");
      boolean var4 = true;
      boolean var3;
      if (var1 != -1) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         synchronized(this){}

         Throwable var66;
         Throwable var10000;
         label868: {
            boolean var10001;
            label867: {
               label866: {
                  try {
                     if (this.receivedCloseCode == -1) {
                        break label866;
                     }
                  } catch (Throwable var65) {
                     var10000 = var65;
                     var10001 = false;
                     break label868;
                  }

                  var3 = false;
                  break label867;
               }

               var3 = var4;
            }

            if (var3) {
               label879: {
                  boolean var5;
                  try {
                     this.receivedCloseCode = var1;
                     this.receivedCloseReason = var2;
                     var5 = this.enqueuedClose;
                  } catch (Throwable var63) {
                     var10000 = var63;
                     var10001 = false;
                     break label879;
                  }

                  WebSocketWriter var6;
                  Streams var7;
                  WebSocketReader var8;
                  label852: {
                     var7 = null;
                     if (var5) {
                        try {
                           if (this.messageAndCloseQueue.isEmpty()) {
                              var7 = this.streams;
                              this.streams = null;
                              var8 = this.reader;
                              this.reader = null;
                              var6 = this.writer;
                              this.writer = null;
                              this.taskQueue.shutdown();
                              break label852;
                           }
                        } catch (Throwable var62) {
                           var10000 = var62;
                           var10001 = false;
                           break label879;
                        }
                     }

                     var8 = null;
                     var6 = null;
                  }

                  try {
                     Unit var9 = Unit.INSTANCE;
                  } catch (Throwable var61) {
                     var10000 = var61;
                     var10001 = false;
                     break label879;
                  }

                  label877: {
                     label878: {
                        try {
                           this.listener.onClosing((WebSocket)this, var1, var2);
                        } catch (Throwable var60) {
                           var10000 = var60;
                           var10001 = false;
                           break label878;
                        }

                        if (var7 == null) {
                           break label877;
                        }

                        label834:
                        try {
                           this.listener.onClosed((WebSocket)this, var1, var2);
                           break label877;
                        } catch (Throwable var59) {
                           var10000 = var59;
                           var10001 = false;
                           break label834;
                        }
                     }

                     var66 = var10000;
                     if (var7 != null) {
                        Util.closeQuietly((Closeable)var7);
                     }

                     if (var8 != null) {
                        Util.closeQuietly((Closeable)var8);
                     }

                     if (var6 != null) {
                        Util.closeQuietly((Closeable)var6);
                     }

                     throw var66;
                  }

                  if (var7 != null) {
                     Util.closeQuietly((Closeable)var7);
                  }

                  if (var8 != null) {
                     Util.closeQuietly((Closeable)var8);
                  }

                  if (var6 != null) {
                     Util.closeQuietly((Closeable)var6);
                  }

                  return;
               }
            } else {
               label859:
               try {
                  IllegalStateException var67 = new IllegalStateException("already closed".toString());
                  throw var67;
               } catch (Throwable var64) {
                  var10000 = var64;
                  var10001 = false;
                  break label859;
               }
            }
         }

         var66 = var10000;
         throw var66;
      } else {
         throw new IllegalArgumentException("Failed requirement.".toString());
      }
   }

   public void onReadMessage(String var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "text");
      this.listener.onMessage((WebSocket)this, var1);
   }

   public void onReadMessage(ByteString var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "bytes");
      this.listener.onMessage((WebSocket)this, var1);
   }

   public void onReadPing(ByteString var1) {
      synchronized(this){}

      try {
         Intrinsics.checkNotNullParameter(var1, "payload");
         if (this.failed || this.enqueuedClose && this.messageAndCloseQueue.isEmpty()) {
            return;
         }

         this.pongQueue.add(var1);
         this.runWriter();
         ++this.receivedPingCount;
      } finally {
         ;
      }

   }

   public void onReadPong(ByteString var1) {
      synchronized(this){}

      try {
         Intrinsics.checkNotNullParameter(var1, "payload");
         ++this.receivedPongCount;
         this.awaitingPong = false;
      } finally {
         ;
      }

   }

   public final boolean pong(ByteString var1) {
      synchronized(this){}

      try {
         Intrinsics.checkNotNullParameter(var1, "payload");
         if (this.failed || this.enqueuedClose && this.messageAndCloseQueue.isEmpty()) {
            return false;
         }

         this.pongQueue.add(var1);
         this.runWriter();
      } finally {
         ;
      }

      return true;
   }

   public final boolean processNextFrame() throws IOException {
      boolean var2 = false;

      int var1;
      try {
         WebSocketReader var3 = this.reader;
         Intrinsics.checkNotNull(var3);
         var3.processNextFrame();
         var1 = this.receivedCloseCode;
      } catch (Exception var4) {
         this.failWebSocket(var4, (Response)null);
         return var2;
      }

      if (var1 == -1) {
         var2 = true;
      }

      return var2;
   }

   public long queueSize() {
      synchronized(this){}

      long var1;
      try {
         var1 = this.queueSize;
      } finally {
         ;
      }

      return var1;
   }

   public final int receivedPingCount() {
      synchronized(this){}

      int var1;
      try {
         var1 = this.receivedPingCount;
      } finally {
         ;
      }

      return var1;
   }

   public final int receivedPongCount() {
      synchronized(this){}

      int var1;
      try {
         var1 = this.receivedPongCount;
      } finally {
         ;
      }

      return var1;
   }

   public Request request() {
      return this.originalRequest;
   }

   public boolean send(String var1) {
      Intrinsics.checkNotNullParameter(var1, "text");
      return this.send(ByteString.Companion.encodeUtf8(var1), 1);
   }

   public boolean send(ByteString var1) {
      Intrinsics.checkNotNullParameter(var1, "bytes");
      return this.send(var1, 2);
   }

   public final int sentPingCount() {
      synchronized(this){}

      int var1;
      try {
         var1 = this.sentPingCount;
      } finally {
         ;
      }

      return var1;
   }

   public final void tearDown() throws InterruptedException {
      this.taskQueue.shutdown();
      this.taskQueue.idleLatch().await(10L, TimeUnit.SECONDS);
   }

   public final boolean writeOneFrame$okhttp() throws IOException {
      // $FF: Couldn't be decompiled
   }

   public final void writePingFrame$okhttp() {
      synchronized(this){}

      Throwable var10000;
      label293: {
         boolean var2;
         boolean var10001;
         try {
            var2 = this.failed;
         } catch (Throwable var29) {
            var10000 = var29;
            var10001 = false;
            break label293;
         }

         if (var2) {
            return;
         }

         WebSocketWriter var4;
         try {
            var4 = this.writer;
         } catch (Throwable var28) {
            var10000 = var28;
            var10001 = false;
            break label293;
         }

         if (var4 == null) {
            return;
         }

         int var1;
         label277: {
            try {
               if (this.awaitingPong) {
                  var1 = this.sentPingCount;
                  break label277;
               }
            } catch (Throwable var27) {
               var10000 = var27;
               var10001 = false;
               break label293;
            }

            var1 = -1;
         }

         try {
            ++this.sentPingCount;
            this.awaitingPong = true;
            Unit var30 = Unit.INSTANCE;
         } catch (Throwable var26) {
            var10000 = var26;
            var10001 = false;
            break label293;
         }

         if (var1 != -1) {
            StringBuilder var31 = new StringBuilder();
            var31.append("sent ping but didn't receive pong within ");
            var31.append(this.pingIntervalMillis);
            var31.append("ms (after ");
            var31.append(var1 - 1);
            var31.append(" successful ping/pongs)");
            this.failWebSocket((Exception)(new SocketTimeoutException(var31.toString())), (Response)null);
            return;
         }

         try {
            var4.writePing(ByteString.EMPTY);
         } catch (IOException var25) {
            this.failWebSocket((Exception)var25, (Response)null);
         }

         return;
      }

      Throwable var3 = var10000;
      throw var3;
   }

   @Metadata(
      d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"},
      d2 = {"Lokhttp3/internal/ws/RealWebSocket$Close;", "", "code", "", "reason", "Lokio/ByteString;", "cancelAfterCloseMillis", "", "(ILokio/ByteString;J)V", "getCancelAfterCloseMillis", "()J", "getCode", "()I", "getReason", "()Lokio/ByteString;", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Close {
      private final long cancelAfterCloseMillis;
      private final int code;
      private final ByteString reason;

      public Close(int var1, ByteString var2, long var3) {
         this.code = var1;
         this.reason = var2;
         this.cancelAfterCloseMillis = var3;
      }

      public final long getCancelAfterCloseMillis() {
         return this.cancelAfterCloseMillis;
      }

      public final int getCode() {
         return this.code;
      }

      public final ByteString getReason() {
         return this.reason;
      }
   }

   @Metadata(
      d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"},
      d2 = {"Lokhttp3/internal/ws/RealWebSocket$Companion;", "", "()V", "CANCEL_AFTER_CLOSE_MILLIS", "", "DEFAULT_MINIMUM_DEFLATE_SIZE", "MAX_QUEUE_SIZE", "ONLY_HTTP1", "", "Lokhttp3/Protocol;", "okhttp"},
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
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"},
      d2 = {"Lokhttp3/internal/ws/RealWebSocket$Message;", "", "formatOpcode", "", "data", "Lokio/ByteString;", "(ILokio/ByteString;)V", "getData", "()Lokio/ByteString;", "getFormatOpcode", "()I", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Message {
      private final ByteString data;
      private final int formatOpcode;

      public Message(int var1, ByteString var2) {
         Intrinsics.checkNotNullParameter(var2, "data");
         super();
         this.formatOpcode = var1;
         this.data = var2;
      }

      public final ByteString getData() {
         return this.data;
      }

      public final int getFormatOpcode() {
         return this.formatOpcode;
      }
   }

   @Metadata(
      d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"},
      d2 = {"Lokhttp3/internal/ws/RealWebSocket$Streams;", "Ljava/io/Closeable;", "client", "", "source", "Lokio/BufferedSource;", "sink", "Lokio/BufferedSink;", "(ZLokio/BufferedSource;Lokio/BufferedSink;)V", "getClient", "()Z", "getSink", "()Lokio/BufferedSink;", "getSource", "()Lokio/BufferedSource;", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public abstract static class Streams implements Closeable {
      private final boolean client;
      private final BufferedSink sink;
      private final BufferedSource source;

      public Streams(boolean var1, BufferedSource var2, BufferedSink var3) {
         Intrinsics.checkNotNullParameter(var2, "source");
         Intrinsics.checkNotNullParameter(var3, "sink");
         super();
         this.client = var1;
         this.source = var2;
         this.sink = var3;
      }

      public final boolean getClient() {
         return this.client;
      }

      public final BufferedSink getSink() {
         return this.sink;
      }

      public final BufferedSource getSource() {
         return this.source;
      }
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"},
      d2 = {"Lokhttp3/internal/ws/RealWebSocket$WriterTask;", "Lokhttp3/internal/concurrent/Task;", "(Lokhttp3/internal/ws/RealWebSocket;)V", "runOnce", "", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private final class WriterTask extends Task {
      final RealWebSocket this$0;

      public WriterTask(RealWebSocket var1) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         this.this$0 = var1;
         super(Intrinsics.stringPlus(var1.name, " writer"), false, 2, (DefaultConstructorMarker)null);
      }

      public long runOnce() {
         boolean var1;
         try {
            var1 = this.this$0.writeOneFrame$okhttp();
         } catch (IOException var3) {
            this.this$0.failWebSocket((Exception)var3, (Response)null);
            return -1L;
         }

         if (var1) {
            return 0L;
         } else {
            return -1L;
         }
      }
   }
}
