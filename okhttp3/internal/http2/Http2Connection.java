package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;

@Metadata(
   d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 \u0099\u00012\u00020\u0001:\b\u0098\u0001\u0099\u0001\u009a\u0001\u009b\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010P\u001a\u00020QJ\b\u0010R\u001a\u00020QH\u0016J'\u0010R\u001a\u00020Q2\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020T2\b\u0010V\u001a\u0004\u0018\u00010WH\u0000¢\u0006\u0002\bXJ\u0012\u0010Y\u001a\u00020Q2\b\u0010Z\u001a\u0004\u0018\u00010WH\u0002J\u0006\u0010[\u001a\u00020QJ\u0010\u0010\\\u001a\u0004\u0018\u00010B2\u0006\u0010]\u001a\u00020\u0012J\u000e\u0010^\u001a\u00020\t2\u0006\u0010_\u001a\u00020\u0006J&\u0010`\u001a\u00020B2\u0006\u0010a\u001a\u00020\u00122\f\u0010b\u001a\b\u0012\u0004\u0012\u00020d0c2\u0006\u0010e\u001a\u00020\tH\u0002J\u001c\u0010`\u001a\u00020B2\f\u0010b\u001a\b\u0012\u0004\u0012\u00020d0c2\u0006\u0010e\u001a\u00020\tJ\u0006\u0010f\u001a\u00020\u0012J-\u0010g\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\u0006\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020\u00122\u0006\u0010l\u001a\u00020\tH\u0000¢\u0006\u0002\bmJ+\u0010n\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\f\u0010b\u001a\b\u0012\u0004\u0012\u00020d0c2\u0006\u0010l\u001a\u00020\tH\u0000¢\u0006\u0002\boJ#\u0010p\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\f\u0010b\u001a\b\u0012\u0004\u0012\u00020d0cH\u0000¢\u0006\u0002\bqJ\u001d\u0010r\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\u0006\u0010s\u001a\u00020TH\u0000¢\u0006\u0002\btJ$\u0010u\u001a\u00020B2\u0006\u0010a\u001a\u00020\u00122\f\u0010b\u001a\b\u0012\u0004\u0012\u00020d0c2\u0006\u0010e\u001a\u00020\tJ\u0015\u0010v\u001a\u00020\t2\u0006\u0010h\u001a\u00020\u0012H\u0000¢\u0006\u0002\bwJ\u0017\u0010x\u001a\u0004\u0018\u00010B2\u0006\u0010h\u001a\u00020\u0012H\u0000¢\u0006\u0002\byJ\r\u0010z\u001a\u00020QH\u0000¢\u0006\u0002\b{J\u000e\u0010|\u001a\u00020Q2\u0006\u0010}\u001a\u00020&J\u000e\u0010~\u001a\u00020Q2\u0006\u0010\u007f\u001a\u00020TJ\u001e\u0010\u0080\u0001\u001a\u00020Q2\t\b\u0002\u0010\u0081\u0001\u001a\u00020\t2\b\b\u0002\u0010E\u001a\u00020FH\u0007J\u0018\u0010\u0082\u0001\u001a\u00020Q2\u0007\u0010\u0083\u0001\u001a\u00020\u0006H\u0000¢\u0006\u0003\b\u0084\u0001J,\u0010\u0085\u0001\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\u0007\u0010\u0086\u0001\u001a\u00020\t2\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u00012\u0006\u0010k\u001a\u00020\u0006J/\u0010\u0089\u0001\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\u0007\u0010\u0086\u0001\u001a\u00020\t2\r\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020d0cH\u0000¢\u0006\u0003\b\u008b\u0001J\u0007\u0010\u008c\u0001\u001a\u00020QJ\"\u0010\u008c\u0001\u001a\u00020Q2\u0007\u0010\u008d\u0001\u001a\u00020\t2\u0007\u0010\u008e\u0001\u001a\u00020\u00122\u0007\u0010\u008f\u0001\u001a\u00020\u0012J\u0007\u0010\u0090\u0001\u001a\u00020QJ\u001f\u0010\u0091\u0001\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\u0006\u0010\u007f\u001a\u00020TH\u0000¢\u0006\u0003\b\u0092\u0001J\u001f\u0010\u0093\u0001\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\u0006\u0010s\u001a\u00020TH\u0000¢\u0006\u0003\b\u0094\u0001J \u0010\u0095\u0001\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\u0007\u0010\u0096\u0001\u001a\u00020\u0006H\u0000¢\u0006\u0003\b\u0097\u0001R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001b\"\u0004\b$\u0010\u001dR\u0011\u0010%\u001a\u00020&¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010(\"\u0004\b+\u0010,R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u001e\u00105\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b6\u00104R\u0015\u00107\u001a\u000608R\u00020\u0000¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u000e\u0010;\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010<\u001a\u00020=X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R \u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020B0AX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u000e\u0010E\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010G\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bH\u00104R\u001e\u0010I\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bJ\u00104R\u0011\u0010K\u001a\u00020L¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u000e\u0010O\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u009c\u0001"},
   d2 = {"Lokhttp3/internal/http2/Http2Connection;", "Ljava/io/Closeable;", "builder", "Lokhttp3/internal/http2/Http2Connection$Builder;", "(Lokhttp3/internal/http2/Http2Connection$Builder;)V", "awaitPingsSent", "", "awaitPongsReceived", "client", "", "getClient$okhttp", "()Z", "connectionName", "", "getConnectionName$okhttp", "()Ljava/lang/String;", "currentPushRequests", "", "", "degradedPingsSent", "degradedPongDeadlineNs", "degradedPongsReceived", "intervalPingsSent", "intervalPongsReceived", "isShutdown", "lastGoodStreamId", "getLastGoodStreamId$okhttp", "()I", "setLastGoodStreamId$okhttp", "(I)V", "listener", "Lokhttp3/internal/http2/Http2Connection$Listener;", "getListener$okhttp", "()Lokhttp3/internal/http2/Http2Connection$Listener;", "nextStreamId", "getNextStreamId$okhttp", "setNextStreamId$okhttp", "okHttpSettings", "Lokhttp3/internal/http2/Settings;", "getOkHttpSettings", "()Lokhttp3/internal/http2/Settings;", "peerSettings", "getPeerSettings", "setPeerSettings", "(Lokhttp3/internal/http2/Settings;)V", "pushObserver", "Lokhttp3/internal/http2/PushObserver;", "pushQueue", "Lokhttp3/internal/concurrent/TaskQueue;", "<set-?>", "readBytesAcknowledged", "getReadBytesAcknowledged", "()J", "readBytesTotal", "getReadBytesTotal", "readerRunnable", "Lokhttp3/internal/http2/Http2Connection$ReaderRunnable;", "getReaderRunnable", "()Lokhttp3/internal/http2/Http2Connection$ReaderRunnable;", "settingsListenerQueue", "socket", "Ljava/net/Socket;", "getSocket$okhttp", "()Ljava/net/Socket;", "streams", "", "Lokhttp3/internal/http2/Http2Stream;", "getStreams$okhttp", "()Ljava/util/Map;", "taskRunner", "Lokhttp3/internal/concurrent/TaskRunner;", "writeBytesMaximum", "getWriteBytesMaximum", "writeBytesTotal", "getWriteBytesTotal", "writer", "Lokhttp3/internal/http2/Http2Writer;", "getWriter", "()Lokhttp3/internal/http2/Http2Writer;", "writerQueue", "awaitPong", "", "close", "connectionCode", "Lokhttp3/internal/http2/ErrorCode;", "streamCode", "cause", "Ljava/io/IOException;", "close$okhttp", "failConnection", "e", "flush", "getStream", "id", "isHealthy", "nowNs", "newStream", "associatedStreamId", "requestHeaders", "", "Lokhttp3/internal/http2/Header;", "out", "openStreamCount", "pushDataLater", "streamId", "source", "Lokio/BufferedSource;", "byteCount", "inFinished", "pushDataLater$okhttp", "pushHeadersLater", "pushHeadersLater$okhttp", "pushRequestLater", "pushRequestLater$okhttp", "pushResetLater", "errorCode", "pushResetLater$okhttp", "pushStream", "pushedStream", "pushedStream$okhttp", "removeStream", "removeStream$okhttp", "sendDegradedPingLater", "sendDegradedPingLater$okhttp", "setSettings", "settings", "shutdown", "statusCode", "start", "sendConnectionPreface", "updateConnectionFlowControl", "read", "updateConnectionFlowControl$okhttp", "writeData", "outFinished", "buffer", "Lokio/Buffer;", "writeHeaders", "alternating", "writeHeaders$okhttp", "writePing", "reply", "payload1", "payload2", "writePingAndAwaitPong", "writeSynReset", "writeSynReset$okhttp", "writeSynResetLater", "writeSynResetLater$okhttp", "writeWindowUpdateLater", "unacknowledgedBytesRead", "writeWindowUpdateLater$okhttp", "Builder", "Companion", "Listener", "ReaderRunnable", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class Http2Connection implements Closeable {
   public static final int AWAIT_PING = 3;
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final Settings DEFAULT_SETTINGS;
   public static final int DEGRADED_PING = 2;
   public static final int DEGRADED_PONG_TIMEOUT_NS = 1000000000;
   public static final int INTERVAL_PING = 1;
   public static final int OKHTTP_CLIENT_WINDOW_SIZE = 16777216;
   private long awaitPingsSent;
   private long awaitPongsReceived;
   private final boolean client;
   private final String connectionName;
   private final Set<Integer> currentPushRequests;
   private long degradedPingsSent;
   private long degradedPongDeadlineNs;
   private long degradedPongsReceived;
   private long intervalPingsSent;
   private long intervalPongsReceived;
   private boolean isShutdown;
   private int lastGoodStreamId;
   private final Listener listener;
   private int nextStreamId;
   private final Settings okHttpSettings;
   private Settings peerSettings;
   private final PushObserver pushObserver;
   private final TaskQueue pushQueue;
   private long readBytesAcknowledged;
   private long readBytesTotal;
   private final ReaderRunnable readerRunnable;
   private final TaskQueue settingsListenerQueue;
   private final Socket socket;
   private final Map<Integer, Http2Stream> streams;
   private final TaskRunner taskRunner;
   private long writeBytesMaximum;
   private long writeBytesTotal;
   private final Http2Writer writer;
   private final TaskQueue writerQueue;

   static {
      Settings var0 = new Settings();
      var0.set(7, 65535);
      var0.set(5, 16384);
      DEFAULT_SETTINGS = var0;
   }

   public Http2Connection(Builder var1) {
      Intrinsics.checkNotNullParameter(var1, "builder");
      super();
      boolean var5 = var1.getClient$okhttp();
      this.client = var5;
      this.listener = var1.getListener$okhttp();
      this.streams = (Map)(new LinkedHashMap());
      String var7 = var1.getConnectionName$okhttp();
      this.connectionName = var7;
      byte var2;
      if (var1.getClient$okhttp()) {
         var2 = 3;
      } else {
         var2 = 2;
      }

      this.nextStreamId = var2;
      TaskRunner var8 = var1.getTaskRunner$okhttp();
      this.taskRunner = var8;
      TaskQueue var6 = var8.newQueue();
      this.writerQueue = var6;
      this.pushQueue = var8.newQueue();
      this.settingsListenerQueue = var8.newQueue();
      this.pushObserver = var1.getPushObserver$okhttp();
      Settings var9 = new Settings();
      if (var1.getClient$okhttp()) {
         var9.set(7, 16777216);
      }

      this.okHttpSettings = var9;
      var9 = DEFAULT_SETTINGS;
      this.peerSettings = var9;
      this.writeBytesMaximum = (long)var9.getInitialWindowSize();
      this.socket = var1.getSocket$okhttp();
      this.writer = new Http2Writer(var1.getSink$okhttp(), var5);
      this.readerRunnable = new ReaderRunnable(this, new Http2Reader(var1.getSource$okhttp(), var5));
      this.currentPushRequests = (Set)(new LinkedHashSet());
      if (var1.getPingIntervalMillis$okhttp() != 0) {
         long var3 = TimeUnit.MILLISECONDS.toNanos((long)var1.getPingIntervalMillis$okhttp());
         var6.schedule((Task)(new Task(Intrinsics.stringPlus(var7, " ping"), this, var3) {
            final String $name;
            final long $pingIntervalNanos$inlined;
            final Http2Connection this$0;

            public {
               this.$name = var1;
               this.this$0 = var2;
               this.$pingIntervalNanos$inlined = var3;
            }

            public long runOnce() {
               Http2Connection var4 = this.this$0;
               synchronized(var4){}
               boolean var7 = false;

               boolean var1;
               long var2;
               label53: {
                  label52: {
                     try {
                        var7 = true;
                        if (this.this$0.intervalPongsReceived < this.this$0.intervalPingsSent) {
                           var7 = false;
                           break label52;
                        }

                        var2 = this.this$0.intervalPingsSent;
                        this.this$0.intervalPingsSent = var2 + 1L;
                        var7 = false;
                     } finally {
                        if (var7) {
                           ;
                        }
                     }

                     var1 = false;
                     break label53;
                  }

                  var1 = true;
               }

               if (var1) {
                  this.this$0.failConnection((IOException)null);
                  var2 = -1L;
               } else {
                  this.this$0.writePing(false, 1, 0);
                  var2 = this.$pingIntervalNanos$inlined;
               }

               return var2;
            }
         }), var3);
      }

   }

   // $FF: synthetic method
   public static final TaskQueue access$getSettingsListenerQueue$p(Http2Connection var0) {
      return var0.settingsListenerQueue;
   }

   private final void failConnection(IOException var1) {
      this.close$okhttp(ErrorCode.PROTOCOL_ERROR, ErrorCode.PROTOCOL_ERROR, var1);
   }

   private final Http2Stream newStream(int param1, List<Header> param2, boolean param3) throws IOException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   public static void start$default(Http2Connection var0, boolean var1, TaskRunner var2, int var3, Object var4) throws IOException {
      if ((var3 & 1) != 0) {
         var1 = true;
      }

      if ((var3 & 2) != 0) {
         var2 = TaskRunner.INSTANCE;
      }

      var0.start(var1, var2);
   }

   public final void awaitPong() throws InterruptedException {
      synchronized(this){}

      while(true) {
         boolean var3 = false;

         try {
            var3 = true;
            if (this.awaitPongsReceived >= this.awaitPingsSent) {
               var3 = false;
               return;
            }

            ((Object)this).wait();
            var3 = false;
         } finally {
            if (var3) {
               ;
            }
         }
      }
   }

   public void close() {
      this.close$okhttp(ErrorCode.NO_ERROR, ErrorCode.CANCEL, (IOException)null);
   }

   public final void close$okhttp(ErrorCode var1, ErrorCode var2, IOException var3) {
      Intrinsics.checkNotNullParameter(var1, "connectionCode");
      Intrinsics.checkNotNullParameter(var2, "streamCode");
      if (Util.assertionsEnabled && Thread.holdsLock(this)) {
         StringBuilder var66 = new StringBuilder();
         var66.append("Thread ");
         var66.append(Thread.currentThread().getName());
         var66.append(" MUST NOT hold lock on ");
         var66.append(this);
         throw new AssertionError(var66.toString());
      } else {
         try {
            this.shutdown(var1);
         } catch (IOException var56) {
         }

         Object[] var62 = null;
         synchronized(this){}

         Throwable var10000;
         label478: {
            boolean var6;
            boolean var10001;
            try {
               var6 = this.getStreams$okhttp().isEmpty();
            } catch (Throwable var61) {
               var10000 = var61;
               var10001 = false;
               break label478;
            }

            int var4 = 0;
            if (var6 ^ true) {
               try {
                  var62 = this.getStreams$okhttp().values().toArray(new Http2Stream[0]);
               } catch (Throwable var60) {
                  var10000 = var60;
                  var10001 = false;
                  break label478;
               }

               if (var62 == null) {
                  try {
                     NullPointerException var65 = new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                     throw var65;
                  } catch (Throwable var57) {
                     var10000 = var57;
                     var10001 = false;
                     break label478;
                  }
               }

               try {
                  this.getStreams$okhttp().clear();
               } catch (Throwable var59) {
                  var10000 = var59;
                  var10001 = false;
                  break label478;
               }
            }

            try {
               Unit var7 = Unit.INSTANCE;
            } catch (Throwable var58) {
               var10000 = var58;
               var10001 = false;
               break label478;
            }

            Http2Stream[] var63 = (Http2Stream[])var62;
            if (var63 != null) {
               for(int var5 = var63.length; var4 < var5; ++var4) {
                  Http2Stream var67 = var63[var4];

                  try {
                     var67.close(var2, var3);
                  } catch (IOException var55) {
                  }
               }
            }

            try {
               this.getWriter().close();
            } catch (IOException var54) {
            }

            try {
               this.getSocket$okhttp().close();
            } catch (IOException var53) {
            }

            this.writerQueue.shutdown();
            this.pushQueue.shutdown();
            this.settingsListenerQueue.shutdown();
            return;
         }

         Throwable var64 = var10000;
         throw var64;
      }
   }

   public final void flush() throws IOException {
      this.writer.flush();
   }

   public final boolean getClient$okhttp() {
      return this.client;
   }

   public final String getConnectionName$okhttp() {
      return this.connectionName;
   }

   public final int getLastGoodStreamId$okhttp() {
      return this.lastGoodStreamId;
   }

   public final Listener getListener$okhttp() {
      return this.listener;
   }

   public final int getNextStreamId$okhttp() {
      return this.nextStreamId;
   }

   public final Settings getOkHttpSettings() {
      return this.okHttpSettings;
   }

   public final Settings getPeerSettings() {
      return this.peerSettings;
   }

   public final long getReadBytesAcknowledged() {
      return this.readBytesAcknowledged;
   }

   public final long getReadBytesTotal() {
      return this.readBytesTotal;
   }

   public final ReaderRunnable getReaderRunnable() {
      return this.readerRunnable;
   }

   public final Socket getSocket$okhttp() {
      return this.socket;
   }

   public final Http2Stream getStream(int var1) {
      synchronized(this){}

      Http2Stream var2;
      try {
         var2 = (Http2Stream)this.streams.get(var1);
      } finally {
         ;
      }

      return var2;
   }

   public final Map<Integer, Http2Stream> getStreams$okhttp() {
      return this.streams;
   }

   public final long getWriteBytesMaximum() {
      return this.writeBytesMaximum;
   }

   public final long getWriteBytesTotal() {
      return this.writeBytesTotal;
   }

   public final Http2Writer getWriter() {
      return this.writer;
   }

   public final boolean isHealthy(long var1) {
      synchronized(this){}

      long var3;
      label97: {
         Throwable var10000;
         label102: {
            boolean var10001;
            boolean var5;
            try {
               var5 = this.isShutdown;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label102;
            }

            if (var5) {
               return false;
            }

            label92:
            try {
               if (this.degradedPongsReceived >= this.degradedPingsSent) {
                  return true;
               }

               var3 = this.degradedPongDeadlineNs;
               break label97;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               break label92;
            }
         }

         Throwable var6 = var10000;
         throw var6;
      }

      if (var1 >= var3) {
         return false;
      } else {
         return true;
      }
   }

   public final Http2Stream newStream(List<Header> var1, boolean var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "requestHeaders");
      return this.newStream(0, var1, var2);
   }

   public final int openStreamCount() {
      synchronized(this){}

      int var1;
      try {
         var1 = this.streams.size();
      } finally {
         ;
      }

      return var1;
   }

   public final void pushDataLater$okhttp(int var1, BufferedSource var2, int var3, boolean var4) throws IOException {
      Intrinsics.checkNotNullParameter(var2, "source");
      Buffer var7 = new Buffer();
      long var5 = (long)var3;
      var2.require(var5);
      var2.read(var7, var5);
      TaskQueue var8 = this.pushQueue;
      StringBuilder var9 = new StringBuilder();
      var9.append(this.connectionName);
      var9.append('[');
      var9.append(var1);
      var9.append("] onData");
      var8.schedule((Task)(new Task(var9.toString(), true, this, var1, var7, var3, var4) {
         final Buffer $buffer$inlined;
         final int $byteCount$inlined;
         final boolean $cancelable;
         final boolean $inFinished$inlined;
         final String $name;
         final int $streamId$inlined;
         final Http2Connection this$0;

         public {
            this.$name = var1;
            this.$cancelable = var2;
            this.this$0 = var3;
            this.$streamId$inlined = var4;
            this.$buffer$inlined = var5;
            this.$byteCount$inlined = var6;
            this.$inFinished$inlined = var7;
         }

         public long runOnce() {
            // $FF: Couldn't be decompiled
         }
      }), 0L);
   }

   public final void pushHeadersLater$okhttp(int var1, List<Header> var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var2, "requestHeaders");
      TaskQueue var4 = this.pushQueue;
      StringBuilder var5 = new StringBuilder();
      var5.append(this.connectionName);
      var5.append('[');
      var5.append(var1);
      var5.append("] onHeaders");
      var4.schedule((Task)(new Task(var5.toString(), true, this, var1, var2, var3) {
         final boolean $cancelable;
         final boolean $inFinished$inlined;
         final String $name;
         final List $requestHeaders$inlined;
         final int $streamId$inlined;
         final Http2Connection this$0;

         public {
            this.$name = var1;
            this.$cancelable = var2;
            this.this$0 = var3;
            this.$streamId$inlined = var4;
            this.$requestHeaders$inlined = var5;
            this.$inFinished$inlined = var6;
         }

         public long runOnce() {
            // $FF: Couldn't be decompiled
         }
      }), 0L);
   }

   public final void pushRequestLater$okhttp(int var1, List<Header> var2) {
      Intrinsics.checkNotNullParameter(var2, "requestHeaders");
      synchronized(this){}

      label42: {
         try {
            if (!this.currentPushRequests.contains(var1)) {
               this.currentPushRequests.add(var1);
               break label42;
            }

            this.writeSynResetLater$okhttp(var1, ErrorCode.PROTOCOL_ERROR);
         } finally {
            ;
         }

         return;
      }

      TaskQueue var4 = this.pushQueue;
      StringBuilder var3 = new StringBuilder();
      var3.append(this.connectionName);
      var3.append('[');
      var3.append(var1);
      var3.append("] onRequest");
      var4.schedule((Task)(new Task(var3.toString(), true, this, var1, var2) {
         final boolean $cancelable;
         final String $name;
         final List $requestHeaders$inlined;
         final int $streamId$inlined;
         final Http2Connection this$0;

         public {
            this.$name = var1;
            this.$cancelable = var2;
            this.this$0 = var3;
            this.$streamId$inlined = var4;
            this.$requestHeaders$inlined = var5;
         }

         public long runOnce() {
            // $FF: Couldn't be decompiled
         }
      }), 0L);
   }

   public final void pushResetLater$okhttp(int var1, ErrorCode var2) {
      Intrinsics.checkNotNullParameter(var2, "errorCode");
      TaskQueue var4 = this.pushQueue;
      StringBuilder var3 = new StringBuilder();
      var3.append(this.connectionName);
      var3.append('[');
      var3.append(var1);
      var3.append("] onReset");
      var4.schedule((Task)(new Task(var3.toString(), true, this, var1, var2) {
         final boolean $cancelable;
         final ErrorCode $errorCode$inlined;
         final String $name;
         final int $streamId$inlined;
         final Http2Connection this$0;

         public {
            this.$name = var1;
            this.$cancelable = var2;
            this.this$0 = var3;
            this.$streamId$inlined = var4;
            this.$errorCode$inlined = var5;
         }

         public long runOnce() {
            this.this$0.pushObserver.onReset(this.$streamId$inlined, this.$errorCode$inlined);
            Http2Connection var1 = this.this$0;
            synchronized(var1){}

            try {
               this.this$0.currentPushRequests.remove(this.$streamId$inlined);
               Unit var2 = Unit.INSTANCE;
            } finally {
               ;
            }

            return -1L;
         }
      }), 0L);
   }

   public final Http2Stream pushStream(int var1, List<Header> var2, boolean var3) throws IOException {
      Intrinsics.checkNotNullParameter(var2, "requestHeaders");
      if (this.client ^ true) {
         return this.newStream(var1, var2, var3);
      } else {
         throw new IllegalStateException("Client cannot push requests.".toString());
      }
   }

   public final boolean pushedStream$okhttp(int var1) {
      boolean var2 = true;
      if (var1 == 0 || (var1 & 1) != 0) {
         var2 = false;
      }

      return var2;
   }

   public final Http2Stream removeStream$okhttp(int var1) {
      synchronized(this){}

      Http2Stream var2;
      try {
         var2 = (Http2Stream)this.streams.remove(var1);
         ((Object)this).notifyAll();
      } finally {
         ;
      }

      return var2;
   }

   public final void sendDegradedPingLater$okhttp() {
      synchronized(this){}

      Throwable var10000;
      label78: {
         long var1;
         boolean var10001;
         long var3;
         try {
            var1 = this.degradedPongsReceived;
            var3 = this.degradedPingsSent;
         } catch (Throwable var11) {
            var10000 = var11;
            var10001 = false;
            break label78;
         }

         if (var1 < var3) {
            return;
         }

         try {
            this.degradedPingsSent = var3 + 1L;
            this.degradedPongDeadlineNs = System.nanoTime() + (long)1000000000;
            Unit var12 = Unit.INSTANCE;
         } catch (Throwable var10) {
            var10000 = var10;
            var10001 = false;
            break label78;
         }

         this.writerQueue.schedule((Task)(new Task(Intrinsics.stringPlus(this.connectionName, " ping"), true, this) {
            final boolean $cancelable;
            final String $name;
            final Http2Connection this$0;

            public {
               this.$name = var1;
               this.$cancelable = var2;
               this.this$0 = var3;
            }

            public long runOnce() {
               this.this$0.writePing(false, 2, 0);
               return -1L;
            }
         }), 0L);
         return;
      }

      Throwable var5 = var10000;
      throw var5;
   }

   public final void setLastGoodStreamId$okhttp(int var1) {
      this.lastGoodStreamId = var1;
   }

   public final void setNextStreamId$okhttp(int var1) {
      this.nextStreamId = var1;
   }

   public final void setPeerSettings(Settings var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.peerSettings = var1;
   }

   public final void setSettings(Settings param1) throws IOException {
      // $FF: Couldn't be decompiled
   }

   public final void shutdown(ErrorCode param1) throws IOException {
      // $FF: Couldn't be decompiled
   }

   public final void start() throws IOException {
      start$default(this, false, (TaskRunner)null, 3, (Object)null);
   }

   public final void start(boolean var1) throws IOException {
      start$default(this, var1, (TaskRunner)null, 2, (Object)null);
   }

   public final void start(boolean var1, TaskRunner var2) throws IOException {
      // $FF: Couldn't be decompiled
   }

   public final void updateConnectionFlowControl$okhttp(long var1) {
      synchronized(this){}

      try {
         var1 += this.readBytesTotal;
         this.readBytesTotal = var1;
         var1 -= this.readBytesAcknowledged;
         if (var1 >= (long)(this.okHttpSettings.getInitialWindowSize() / 2)) {
            this.writeWindowUpdateLater$okhttp(0, var1);
            this.readBytesAcknowledged += var1;
         }
      } finally {
         ;
      }

   }

   public final void writeData(int param1, boolean param2, Buffer param3, long param4) throws IOException {
      // $FF: Couldn't be decompiled
   }

   public final void writeHeaders$okhttp(int var1, boolean var2, List<Header> var3) throws IOException {
      Intrinsics.checkNotNullParameter(var3, "alternating");
      this.writer.headers(var2, var1, var3);
   }

   public final void writePing() throws InterruptedException {
      synchronized(this){}

      try {
         ++this.awaitPingsSent;
      } finally {
         ;
      }

      this.writePing(false, 3, 1330343787);
   }

   public final void writePing(boolean var1, int var2, int var3) {
      try {
         this.writer.ping(var1, var2, var3);
      } catch (IOException var5) {
         this.failConnection(var5);
      }

   }

   public final void writePingAndAwaitPong() throws InterruptedException {
      this.writePing();
      this.awaitPong();
   }

   public final void writeSynReset$okhttp(int var1, ErrorCode var2) throws IOException {
      Intrinsics.checkNotNullParameter(var2, "statusCode");
      this.writer.rstStream(var1, var2);
   }

   public final void writeSynResetLater$okhttp(int var1, ErrorCode var2) {
      Intrinsics.checkNotNullParameter(var2, "errorCode");
      TaskQueue var3 = this.writerQueue;
      StringBuilder var4 = new StringBuilder();
      var4.append(this.connectionName);
      var4.append('[');
      var4.append(var1);
      var4.append("] writeSynReset");
      var3.schedule((Task)(new Task(var4.toString(), true, this, var1, var2) {
         final boolean $cancelable;
         final ErrorCode $errorCode$inlined;
         final String $name;
         final int $streamId$inlined;
         final Http2Connection this$0;

         public {
            this.$name = var1;
            this.$cancelable = var2;
            this.this$0 = var3;
            this.$streamId$inlined = var4;
            this.$errorCode$inlined = var5;
         }

         public long runOnce() {
            try {
               this.this$0.writeSynReset$okhttp(this.$streamId$inlined, this.$errorCode$inlined);
            } catch (IOException var2) {
               this.this$0.failConnection(var2);
            }

            return -1L;
         }
      }), 0L);
   }

   public final void writeWindowUpdateLater$okhttp(int var1, long var2) {
      TaskQueue var4 = this.writerQueue;
      StringBuilder var5 = new StringBuilder();
      var5.append(this.connectionName);
      var5.append('[');
      var5.append(var1);
      var5.append("] windowUpdate");
      var4.schedule((Task)(new Task(var5.toString(), true, this, var1, var2) {
         final boolean $cancelable;
         final String $name;
         final int $streamId$inlined;
         final long $unacknowledgedBytesRead$inlined;
         final Http2Connection this$0;

         public {
            this.$name = var1;
            this.$cancelable = var2;
            this.this$0 = var3;
            this.$streamId$inlined = var4;
            this.$unacknowledgedBytesRead$inlined = var5;
         }

         public long runOnce() {
            try {
               this.this$0.getWriter().windowUpdate(this.$streamId$inlined, this.$unacknowledgedBytesRead$inlined);
            } catch (IOException var2) {
               this.this$0.failConnection(var2);
            }

            return -1L;
         }
      }), 0L);
   }

   @Metadata(
      d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u00107\u001a\u000208J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001eJ.\u0010)\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\b\b\u0002\u00109\u001a\u00020\f2\b\b\u0002\u0010/\u001a\u0002002\b\b\u0002\u0010#\u001a\u00020$H\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020$X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020*X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010/\u001a\u000200X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00106¨\u0006:"},
      d2 = {"Lokhttp3/internal/http2/Http2Connection$Builder;", "", "client", "", "taskRunner", "Lokhttp3/internal/concurrent/TaskRunner;", "(ZLokhttp3/internal/concurrent/TaskRunner;)V", "getClient$okhttp", "()Z", "setClient$okhttp", "(Z)V", "connectionName", "", "getConnectionName$okhttp", "()Ljava/lang/String;", "setConnectionName$okhttp", "(Ljava/lang/String;)V", "listener", "Lokhttp3/internal/http2/Http2Connection$Listener;", "getListener$okhttp", "()Lokhttp3/internal/http2/Http2Connection$Listener;", "setListener$okhttp", "(Lokhttp3/internal/http2/Http2Connection$Listener;)V", "pingIntervalMillis", "", "getPingIntervalMillis$okhttp", "()I", "setPingIntervalMillis$okhttp", "(I)V", "pushObserver", "Lokhttp3/internal/http2/PushObserver;", "getPushObserver$okhttp", "()Lokhttp3/internal/http2/PushObserver;", "setPushObserver$okhttp", "(Lokhttp3/internal/http2/PushObserver;)V", "sink", "Lokio/BufferedSink;", "getSink$okhttp", "()Lokio/BufferedSink;", "setSink$okhttp", "(Lokio/BufferedSink;)V", "socket", "Ljava/net/Socket;", "getSocket$okhttp", "()Ljava/net/Socket;", "setSocket$okhttp", "(Ljava/net/Socket;)V", "source", "Lokio/BufferedSource;", "getSource$okhttp", "()Lokio/BufferedSource;", "setSource$okhttp", "(Lokio/BufferedSource;)V", "getTaskRunner$okhttp", "()Lokhttp3/internal/concurrent/TaskRunner;", "build", "Lokhttp3/internal/http2/Http2Connection;", "peerName", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Builder {
      private boolean client;
      public String connectionName;
      private Listener listener;
      private int pingIntervalMillis;
      private PushObserver pushObserver;
      public BufferedSink sink;
      public Socket socket;
      public BufferedSource source;
      private final TaskRunner taskRunner;

      public Builder(boolean var1, TaskRunner var2) {
         Intrinsics.checkNotNullParameter(var2, "taskRunner");
         super();
         this.client = var1;
         this.taskRunner = var2;
         this.listener = Http2Connection.Listener.REFUSE_INCOMING_STREAMS;
         this.pushObserver = PushObserver.CANCEL;
      }

      // $FF: synthetic method
      public static Builder socket$default(Builder var0, Socket var1, String var2, BufferedSource var3, BufferedSink var4, int var5, Object var6) throws IOException {
         if ((var5 & 2) != 0) {
            var2 = Util.peerName(var1);
         }

         if ((var5 & 4) != 0) {
            var3 = Okio.buffer(Okio.source(var1));
         }

         if ((var5 & 8) != 0) {
            var4 = Okio.buffer(Okio.sink(var1));
         }

         return var0.socket(var1, var2, var3, var4);
      }

      public final Http2Connection build() {
         return new Http2Connection(this);
      }

      public final boolean getClient$okhttp() {
         return this.client;
      }

      public final String getConnectionName$okhttp() {
         String var1 = this.connectionName;
         if (var1 != null) {
            return var1;
         } else {
            Intrinsics.throwUninitializedPropertyAccessException("connectionName");
            return null;
         }
      }

      public final Listener getListener$okhttp() {
         return this.listener;
      }

      public final int getPingIntervalMillis$okhttp() {
         return this.pingIntervalMillis;
      }

      public final PushObserver getPushObserver$okhttp() {
         return this.pushObserver;
      }

      public final BufferedSink getSink$okhttp() {
         BufferedSink var1 = this.sink;
         if (var1 != null) {
            return var1;
         } else {
            Intrinsics.throwUninitializedPropertyAccessException("sink");
            return null;
         }
      }

      public final Socket getSocket$okhttp() {
         Socket var1 = this.socket;
         if (var1 != null) {
            return var1;
         } else {
            Intrinsics.throwUninitializedPropertyAccessException("socket");
            return null;
         }
      }

      public final BufferedSource getSource$okhttp() {
         BufferedSource var1 = this.source;
         if (var1 != null) {
            return var1;
         } else {
            Intrinsics.throwUninitializedPropertyAccessException("source");
            return null;
         }
      }

      public final TaskRunner getTaskRunner$okhttp() {
         return this.taskRunner;
      }

      public final Builder listener(Listener var1) {
         Intrinsics.checkNotNullParameter(var1, "listener");
         Builder var2 = (Builder)this;
         this.setListener$okhttp(var1);
         return this;
      }

      public final Builder pingIntervalMillis(int var1) {
         Builder var2 = (Builder)this;
         this.setPingIntervalMillis$okhttp(var1);
         return this;
      }

      public final Builder pushObserver(PushObserver var1) {
         Intrinsics.checkNotNullParameter(var1, "pushObserver");
         Builder var2 = (Builder)this;
         this.setPushObserver$okhttp(var1);
         return this;
      }

      public final void setClient$okhttp(boolean var1) {
         this.client = var1;
      }

      public final void setConnectionName$okhttp(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.connectionName = var1;
      }

      public final void setListener$okhttp(Listener var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.listener = var1;
      }

      public final void setPingIntervalMillis$okhttp(int var1) {
         this.pingIntervalMillis = var1;
      }

      public final void setPushObserver$okhttp(PushObserver var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.pushObserver = var1;
      }

      public final void setSink$okhttp(BufferedSink var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.sink = var1;
      }

      public final void setSocket$okhttp(Socket var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.socket = var1;
      }

      public final void setSource$okhttp(BufferedSource var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.source = var1;
      }

      public final Builder socket(Socket var1) throws IOException {
         Intrinsics.checkNotNullParameter(var1, "socket");
         return socket$default(this, var1, (String)null, (BufferedSource)null, (BufferedSink)null, 14, (Object)null);
      }

      public final Builder socket(Socket var1, String var2) throws IOException {
         Intrinsics.checkNotNullParameter(var1, "socket");
         Intrinsics.checkNotNullParameter(var2, "peerName");
         return socket$default(this, var1, var2, (BufferedSource)null, (BufferedSink)null, 12, (Object)null);
      }

      public final Builder socket(Socket var1, String var2, BufferedSource var3) throws IOException {
         Intrinsics.checkNotNullParameter(var1, "socket");
         Intrinsics.checkNotNullParameter(var2, "peerName");
         Intrinsics.checkNotNullParameter(var3, "source");
         return socket$default(this, var1, var2, var3, (BufferedSink)null, 8, (Object)null);
      }

      public final Builder socket(Socket var1, String var2, BufferedSource var3, BufferedSink var4) throws IOException {
         Intrinsics.checkNotNullParameter(var1, "socket");
         Intrinsics.checkNotNullParameter(var2, "peerName");
         Intrinsics.checkNotNullParameter(var3, "source");
         Intrinsics.checkNotNullParameter(var4, "sink");
         Builder var5 = (Builder)this;
         this.setSocket$okhttp(var1);
         String var7;
         if (this.getClient$okhttp()) {
            StringBuilder var6 = new StringBuilder();
            var6.append(Util.okHttpName);
            var6.append(' ');
            var6.append(var2);
            var7 = var6.toString();
         } else {
            var7 = Intrinsics.stringPlus("MockWebServer ", var2);
         }

         this.setConnectionName$okhttp(var7);
         this.setSource$okhttp(var3);
         this.setSink$okhttp(var4);
         return this;
      }
   }

   @Metadata(
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"},
      d2 = {"Lokhttp3/internal/http2/Http2Connection$Companion;", "", "()V", "AWAIT_PING", "", "DEFAULT_SETTINGS", "Lokhttp3/internal/http2/Settings;", "getDEFAULT_SETTINGS", "()Lokhttp3/internal/http2/Settings;", "DEGRADED_PING", "DEGRADED_PONG_TIMEOUT_NS", "INTERVAL_PING", "OKHTTP_CLIENT_WINDOW_SIZE", "okhttp"},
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

      public final Settings getDEFAULT_SETTINGS() {
         return Http2Connection.DEFAULT_SETTINGS;
      }
   }

   @Metadata(
      d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\r"},
      d2 = {"Lokhttp3/internal/http2/Http2Connection$Listener;", "", "()V", "onSettings", "", "connection", "Lokhttp3/internal/http2/Http2Connection;", "settings", "Lokhttp3/internal/http2/Settings;", "onStream", "stream", "Lokhttp3/internal/http2/Http2Stream;", "Companion", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public abstract static class Listener {
      public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
      public static final Listener REFUSE_INCOMING_STREAMS = (Listener)(new Listener() {
         public void onStream(Http2Stream var1) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "stream");
            var1.close(ErrorCode.REFUSED_STREAM, (IOException)null);
         }
      });

      public void onSettings(Http2Connection var1, Settings var2) {
         Intrinsics.checkNotNullParameter(var1, "connection");
         Intrinsics.checkNotNullParameter(var2, "settings");
      }

      public abstract void onStream(Http2Stream var1) throws IOException;

      @Metadata(
         d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"},
         d2 = {"Lokhttp3/internal/http2/Http2Connection$Listener$Companion;", "", "()V", "REFUSE_INCOMING_STREAMS", "Lokhttp3/internal/http2/Http2Connection$Listener;", "okhttp"},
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
   }

   @Metadata(
      d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u000f\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\u0003H\u0016J8\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0016\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J(\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\fH\u0016J \u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0010H\u0016J.\u0010$\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010%\u001a\u00020\f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0016J\t\u0010)\u001a\u00020\u0003H\u0096\u0002J \u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020\fH\u0016J(\u0010.\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010/\u001a\u00020\f2\u0006\u00100\u001a\u00020\f2\u0006\u00101\u001a\u00020\u0017H\u0016J&\u00102\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u00103\u001a\u00020\f2\f\u00104\u001a\b\u0012\u0004\u0012\u00020(0'H\u0016J\u0018\u00105\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010!\u001a\u00020\"H\u0016J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u00106\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u00107\u001a\u00020\u0014H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u00068"},
      d2 = {"Lokhttp3/internal/http2/Http2Connection$ReaderRunnable;", "Lokhttp3/internal/http2/Http2Reader$Handler;", "Lkotlin/Function0;", "", "reader", "Lokhttp3/internal/http2/Http2Reader;", "(Lokhttp3/internal/http2/Http2Connection;Lokhttp3/internal/http2/Http2Reader;)V", "getReader$okhttp", "()Lokhttp3/internal/http2/Http2Reader;", "ackSettings", "alternateService", "streamId", "", "origin", "", "protocol", "Lokio/ByteString;", "host", "port", "maxAge", "", "applyAndAckSettings", "clearPrevious", "", "settings", "Lokhttp3/internal/http2/Settings;", "data", "inFinished", "source", "Lokio/BufferedSource;", "length", "goAway", "lastGoodStreamId", "errorCode", "Lokhttp3/internal/http2/ErrorCode;", "debugData", "headers", "associatedStreamId", "headerBlock", "", "Lokhttp3/internal/http2/Header;", "invoke", "ping", "ack", "payload1", "payload2", "priority", "streamDependency", "weight", "exclusive", "pushPromise", "promisedStreamId", "requestHeaders", "rstStream", "windowUpdate", "windowSizeIncrement", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class ReaderRunnable implements Http2Reader.Handler, Function0<Unit> {
      private final Http2Reader reader;
      final Http2Connection this$0;

      public ReaderRunnable(Http2Connection var1, Http2Reader var2) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         Intrinsics.checkNotNullParameter(var2, "reader");
         this.this$0 = var1;
         super();
         this.reader = var2;
      }

      public void ackSettings() {
      }

      public void alternateService(int var1, String var2, ByteString var3, String var4, int var5, long var6) {
         Intrinsics.checkNotNullParameter(var2, "origin");
         Intrinsics.checkNotNullParameter(var3, "protocol");
         Intrinsics.checkNotNullParameter(var4, "host");
      }

      public final void applyAndAckSettings(boolean param1, Settings param2) {
         // $FF: Couldn't be decompiled
      }

      public void data(boolean var1, int var2, BufferedSource var3, int var4) throws IOException {
         Intrinsics.checkNotNullParameter(var3, "source");
         if (this.this$0.pushedStream$okhttp(var2)) {
            this.this$0.pushDataLater$okhttp(var2, var3, var4, var1);
         } else {
            Http2Stream var7 = this.this$0.getStream(var2);
            if (var7 == null) {
               this.this$0.writeSynResetLater$okhttp(var2, ErrorCode.PROTOCOL_ERROR);
               Http2Connection var8 = this.this$0;
               long var5 = (long)var4;
               var8.updateConnectionFlowControl$okhttp(var5);
               var3.skip(var5);
            } else {
               var7.receiveData(var3, var4);
               if (var1) {
                  var7.receiveHeaders(Util.EMPTY_HEADERS, true);
               }

            }
         }
      }

      public final Http2Reader getReader$okhttp() {
         return this.reader;
      }

      public void goAway(int var1, ErrorCode var2, ByteString var3) {
         Intrinsics.checkNotNullParameter(var2, "errorCode");
         Intrinsics.checkNotNullParameter(var3, "debugData");
         var3.size();
         Http2Connection var28 = this.this$0;
         synchronized(var28){}

         Throwable var10000;
         label234: {
            boolean var10001;
            Collection var30;
            try {
               var30 = var28.getStreams$okhttp().values();
            } catch (Throwable var27) {
               var10000 = var27;
               var10001 = false;
               break label234;
            }

            int var4 = 0;

            Object[] var7;
            try {
               var7 = var30.toArray(new Http2Stream[0]);
            } catch (Throwable var26) {
               var10000 = var26;
               var10001 = false;
               break label234;
            }

            if (var7 != null) {
               label237: {
                  try {
                     var28.isShutdown = true;
                     Unit var31 = Unit.INSTANCE;
                  } catch (Throwable var24) {
                     var10000 = var24;
                     var10001 = false;
                     break label237;
                  }

                  Http2Stream[] var32 = (Http2Stream[])var7;
                  int var6 = var32.length;

                  while(var4 < var6) {
                     Http2Stream var29 = var32[var4];
                     int var5 = var4 + 1;
                     var4 = var5;
                     if (var29.getId() > var1) {
                        var4 = var5;
                        if (var29.isLocallyInitiated()) {
                           var29.receiveRstStream(ErrorCode.REFUSED_STREAM);
                           this.this$0.removeStream$okhttp(var29.getId());
                           var4 = var5;
                        }
                     }
                  }

                  return;
               }
            } else {
               label222:
               try {
                  NullPointerException var34 = new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                  throw var34;
               } catch (Throwable var25) {
                  var10000 = var25;
                  var10001 = false;
                  break label222;
               }
            }
         }

         Throwable var33 = var10000;
         throw var33;
      }

      public void headers(boolean var1, int var2, int var3, List<Header> var4) {
         Intrinsics.checkNotNullParameter(var4, "headerBlock");
         if (this.this$0.pushedStream$okhttp(var2)) {
            this.this$0.pushHeadersLater$okhttp(var2, var4, var1);
         } else {
            Http2Connection var6 = this.this$0;
            synchronized(var6){}

            Throwable var10000;
            label421: {
               Http2Stream var7;
               boolean var10001;
               try {
                  var7 = var6.getStream(var2);
               } catch (Throwable var51) {
                  var10000 = var51;
                  var10001 = false;
                  break label421;
               }

               if (var7 == null) {
                  label427: {
                     boolean var5;
                     try {
                        var5 = var6.isShutdown;
                     } catch (Throwable var49) {
                        var10000 = var49;
                        var10001 = false;
                        break label427;
                     }

                     if (var5) {
                        return;
                     }

                     try {
                        var3 = var6.getLastGoodStreamId$okhttp();
                     } catch (Throwable var48) {
                        var10000 = var48;
                        var10001 = false;
                        break label427;
                     }

                     if (var2 <= var3) {
                        return;
                     }

                     try {
                        var3 = var6.getNextStreamId$okhttp();
                     } catch (Throwable var47) {
                        var10000 = var47;
                        var10001 = false;
                        break label427;
                     }

                     if (var2 % 2 == var3 % 2) {
                        return;
                     }

                     try {
                        Headers var54 = Util.toHeaders(var4);
                        Http2Stream var52 = new Http2Stream(var2, var6, false, var1, var54);
                        var6.setLastGoodStreamId$okhttp(var2);
                        var6.getStreams$okhttp().put(var2, var52);
                        TaskQueue var55 = var6.taskRunner.newQueue();
                        StringBuilder var8 = new StringBuilder();
                        var8.append(var6.getConnectionName$okhttp());
                        var8.append('[');
                        var8.append(var2);
                        var8.append("] onStream");
                        String var9 = var8.toString();
                        Task var56 = new Task(var9, true, var6, var52) {
                           final boolean $cancelable;
                           final String $name;
                           final Http2Stream $newStream$inlined;
                           final Http2Connection this$0;

                           public {
                              this.$name = var1;
                              this.$cancelable = var2;
                              this.this$0 = var3;
                              this.$newStream$inlined = var4;
                           }

                           public long runOnce() {
                              try {
                                 this.this$0.getListener$okhttp().onStream(this.$newStream$inlined);
                              } catch (IOException var3) {
                                 IOException var1 = var3;
                                 Platform.Companion.get().log(Intrinsics.stringPlus("Http2Connection.Listener failure for ", this.this$0.getConnectionName$okhttp()), 4, (Throwable)var3);

                                 try {
                                    this.$newStream$inlined.close(ErrorCode.PROTOCOL_ERROR, var1);
                                 } catch (IOException var2) {
                                 }
                              }

                              return -1L;
                           }
                        };
                        var55.schedule((Task)var56, 0L);
                     } catch (Throwable var46) {
                        var10000 = var46;
                        var10001 = false;
                        break label427;
                     }

                     return;
                  }
               } else {
                  label417: {
                     try {
                        Unit var57 = Unit.INSTANCE;
                     } catch (Throwable var50) {
                        var10000 = var50;
                        var10001 = false;
                        break label417;
                     }

                     var7.receiveHeaders(Util.toHeaders(var4), var1);
                     return;
                  }
               }
            }

            Throwable var53 = var10000;
            throw var53;
         }
      }

      public void invoke() {
         // $FF: Couldn't be decompiled
      }

      public void ping(boolean var1, int var2, int var3) {
         if (!var1) {
            this.this$0.writerQueue.schedule((Task)(new Task(Intrinsics.stringPlus(this.this$0.getConnectionName$okhttp(), " ping"), true, this.this$0, var2, var3) {
               final boolean $cancelable;
               final String $name;
               final int $payload1$inlined;
               final int $payload2$inlined;
               final Http2Connection this$0;

               public {
                  this.$name = var1;
                  this.$cancelable = var2;
                  this.this$0 = var3;
                  this.$payload1$inlined = var4;
                  this.$payload2$inlined = var5;
               }

               public long runOnce() {
                  this.this$0.writePing(true, this.$payload1$inlined, this.$payload2$inlined);
                  return -1L;
               }
            }), 0L);
         } else {
            Http2Connection var6 = this.this$0;
            synchronized(var6){}
            long var4;
            Throwable var10000;
            boolean var10001;
            if (var2 != 1) {
               label222: {
                  if (var2 != 2) {
                     if (var2 == 3) {
                        try {
                           var6.awaitPongsReceived = var6.awaitPongsReceived + 1L;
                           ((Object)var6).notifyAll();
                        } catch (Throwable var25) {
                           var10000 = var25;
                           var10001 = false;
                           break label222;
                        }
                     }

                     try {
                        Unit var7 = Unit.INSTANCE;
                     } catch (Throwable var24) {
                        var10000 = var24;
                        var10001 = false;
                        break label222;
                     }
                  } else {
                     try {
                        var4 = var6.degradedPongsReceived;
                        var6.degradedPongsReceived = 1L + var4;
                     } catch (Throwable var26) {
                        var10000 = var26;
                        var10001 = false;
                        break label222;
                     }
                  }

                  return;
               }
            } else {
               label211:
               try {
                  var4 = var6.intervalPongsReceived;
                  var6.intervalPongsReceived = 1L + var4;
                  return;
               } catch (Throwable var27) {
                  var10000 = var27;
                  var10001 = false;
                  break label211;
               }
            }

            Throwable var28 = var10000;
            throw var28;
         }
      }

      public void priority(int var1, int var2, int var3, boolean var4) {
      }

      public void pushPromise(int var1, int var2, List<Header> var3) {
         Intrinsics.checkNotNullParameter(var3, "requestHeaders");
         this.this$0.pushRequestLater$okhttp(var2, var3);
      }

      public void rstStream(int var1, ErrorCode var2) {
         Intrinsics.checkNotNullParameter(var2, "errorCode");
         if (this.this$0.pushedStream$okhttp(var1)) {
            this.this$0.pushResetLater$okhttp(var1, var2);
         } else {
            Http2Stream var3 = this.this$0.removeStream$okhttp(var1);
            if (var3 != null) {
               var3.receiveRstStream(var2);
            }

         }
      }

      public void settings(boolean var1, Settings var2) {
         Intrinsics.checkNotNullParameter(var2, "settings");
         this.this$0.writerQueue.schedule((Task)(new Task(Intrinsics.stringPlus(this.this$0.getConnectionName$okhttp(), " applyAndAckSettings"), true, this, var1, var2) {
            final boolean $cancelable;
            final boolean $clearPrevious$inlined;
            final String $name;
            final Settings $settings$inlined;
            final ReaderRunnable this$0;

            public {
               this.$name = var1;
               this.$cancelable = var2;
               this.this$0 = var3;
               this.$clearPrevious$inlined = var4;
               this.$settings$inlined = var5;
            }

            public long runOnce() {
               this.this$0.applyAndAckSettings(this.$clearPrevious$inlined, this.$settings$inlined);
               return -1L;
            }
         }), 0L);
      }

      public void windowUpdate(int var1, long var2) {
         Unit var5;
         if (var1 == 0) {
            Http2Connection var4 = this.this$0;
            synchronized(var4){}

            try {
               var4.writeBytesMaximum = var4.getWriteBytesMaximum() + var2;
               ((Object)var4).notifyAll();
               var5 = Unit.INSTANCE;
            } finally {
               ;
            }
         } else {
            Http2Stream var12 = this.this$0.getStream(var1);
            if (var12 != null) {
               synchronized(var12){}

               try {
                  var12.addBytesToWriteWindow(var2);
                  var5 = Unit.INSTANCE;
               } finally {
                  ;
               }
            }
         }

      }
   }
}
