package okhttp3.internal.http2;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.internal.Util;
import okio.AsyncTimeout;
import okio.Buffer;
import okio.BufferedSource;
import okio.Sink;
import okio.Source;
import okio.Timeout;

@Metadata(
   d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 _2\u00020\u0001:\u0004_`abB1\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u000e\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020#J\r\u0010C\u001a\u00020AH\u0000¢\u0006\u0002\bDJ\r\u0010E\u001a\u00020AH\u0000¢\u0006\u0002\bFJ\u0018\u0010G\u001a\u00020A2\u0006\u0010H\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u001a\u0010I\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u000e\u0010J\u001a\u00020A2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010K\u001a\u00020A2\u0006\u0010L\u001a\u00020\nJ\u0006\u0010M\u001a\u00020NJ\u0006\u0010O\u001a\u00020PJ\u0006\u0010,\u001a\u00020QJ\u0016\u0010R\u001a\u00020A2\u0006\u00104\u001a\u00020S2\u0006\u0010T\u001a\u00020\u0003J\u0016\u0010U\u001a\u00020A2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010V\u001a\u00020A2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010W\u001a\u00020\nJ\u0006\u0010L\u001a\u00020\nJ\r\u0010X\u001a\u00020AH\u0000¢\u0006\u0002\bYJ$\u0010Z\u001a\u00020A2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020]0\\2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010^\u001a\u00020\u0007J\u0006\u0010>\u001a\u00020QR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000f8@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b!\u0010 R$\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020#@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010)\u001a\u00020#2\u0006\u0010\"\u001a\u00020#@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R\u0018\u0010,\u001a\u00060-R\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0018\u00100\u001a\u000601R\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0018\u00104\u001a\u000605R\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R$\u00108\u001a\u00020#2\u0006\u0010\"\u001a\u00020#@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010&\"\u0004\b:\u0010(R$\u0010;\u001a\u00020#2\u0006\u0010\"\u001a\u00020#@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010&\"\u0004\b=\u0010(R\u0018\u0010>\u001a\u00060-R\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010/¨\u0006c"},
   d2 = {"Lokhttp3/internal/http2/Http2Stream;", "", "id", "", "connection", "Lokhttp3/internal/http2/Http2Connection;", "outFinished", "", "inFinished", "headers", "Lokhttp3/Headers;", "(ILokhttp3/internal/http2/Http2Connection;ZZLokhttp3/Headers;)V", "getConnection", "()Lokhttp3/internal/http2/Http2Connection;", "errorCode", "Lokhttp3/internal/http2/ErrorCode;", "getErrorCode$okhttp", "()Lokhttp3/internal/http2/ErrorCode;", "setErrorCode$okhttp", "(Lokhttp3/internal/http2/ErrorCode;)V", "errorException", "Ljava/io/IOException;", "getErrorException$okhttp", "()Ljava/io/IOException;", "setErrorException$okhttp", "(Ljava/io/IOException;)V", "hasResponseHeaders", "headersQueue", "Ljava/util/ArrayDeque;", "getId", "()I", "isLocallyInitiated", "()Z", "isOpen", "<set-?>", "", "readBytesAcknowledged", "getReadBytesAcknowledged", "()J", "setReadBytesAcknowledged$okhttp", "(J)V", "readBytesTotal", "getReadBytesTotal", "setReadBytesTotal$okhttp", "readTimeout", "Lokhttp3/internal/http2/Http2Stream$StreamTimeout;", "getReadTimeout$okhttp", "()Lokhttp3/internal/http2/Http2Stream$StreamTimeout;", "sink", "Lokhttp3/internal/http2/Http2Stream$FramingSink;", "getSink$okhttp", "()Lokhttp3/internal/http2/Http2Stream$FramingSink;", "source", "Lokhttp3/internal/http2/Http2Stream$FramingSource;", "getSource$okhttp", "()Lokhttp3/internal/http2/Http2Stream$FramingSource;", "writeBytesMaximum", "getWriteBytesMaximum", "setWriteBytesMaximum$okhttp", "writeBytesTotal", "getWriteBytesTotal", "setWriteBytesTotal$okhttp", "writeTimeout", "getWriteTimeout$okhttp", "addBytesToWriteWindow", "", "delta", "cancelStreamIfNecessary", "cancelStreamIfNecessary$okhttp", "checkOutNotClosed", "checkOutNotClosed$okhttp", "close", "rstStatusCode", "closeInternal", "closeLater", "enqueueTrailers", "trailers", "getSink", "Lokio/Sink;", "getSource", "Lokio/Source;", "Lokio/Timeout;", "receiveData", "Lokio/BufferedSource;", "length", "receiveHeaders", "receiveRstStream", "takeHeaders", "waitForIo", "waitForIo$okhttp", "writeHeaders", "responseHeaders", "", "Lokhttp3/internal/http2/Header;", "flushHeaders", "Companion", "FramingSink", "FramingSource", "StreamTimeout", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class Http2Stream {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final long EMIT_BUFFER_SIZE = 16384L;
   private final Http2Connection connection;
   private ErrorCode errorCode;
   private IOException errorException;
   private boolean hasResponseHeaders;
   private final ArrayDeque<Headers> headersQueue;
   private final int id;
   private long readBytesAcknowledged;
   private long readBytesTotal;
   private final StreamTimeout readTimeout;
   private final FramingSink sink;
   private final FramingSource source;
   private long writeBytesMaximum;
   private long writeBytesTotal;
   private final StreamTimeout writeTimeout;

   public Http2Stream(int var1, Http2Connection var2, boolean var3, boolean var4, Headers var5) {
      Intrinsics.checkNotNullParameter(var2, "connection");
      super();
      this.id = var1;
      this.connection = var2;
      this.writeBytesMaximum = (long)var2.getPeerSettings().getInitialWindowSize();
      ArrayDeque var6 = new ArrayDeque();
      this.headersQueue = var6;
      this.source = new FramingSource(this, (long)var2.getOkHttpSettings().getInitialWindowSize(), var4);
      this.sink = new FramingSink(this, var3);
      this.readTimeout = new StreamTimeout(this);
      this.writeTimeout = new StreamTimeout(this);
      if (var5 != null) {
         if (!(this.isLocallyInitiated() ^ true)) {
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
         }

         ((Collection)var6).add(var5);
      } else if (!this.isLocallyInitiated()) {
         throw new IllegalStateException("remotely-initiated streams should have headers".toString());
      }

   }

   private final boolean closeInternal(ErrorCode var1, IOException var2) {
      if (Util.assertionsEnabled && Thread.holdsLock(this)) {
         StringBuilder var19 = new StringBuilder();
         var19.append("Thread ");
         var19.append(Thread.currentThread().getName());
         var19.append(" MUST NOT hold lock on ");
         var19.append(this);
         throw new AssertionError(var19.toString());
      } else {
         synchronized(this){}

         label175: {
            Throwable var10000;
            label181: {
               ErrorCode var4;
               boolean var10001;
               try {
                  var4 = this.getErrorCode$okhttp();
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label181;
               }

               if (var4 != null) {
                  return false;
               }

               label169: {
                  boolean var3;
                  try {
                     if (!this.getSource$okhttp().getFinished$okhttp()) {
                        break label169;
                     }

                     var3 = this.getSink$okhttp().getFinished();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label181;
                  }

                  if (var3) {
                     return false;
                  }
               }

               label163:
               try {
                  this.setErrorCode$okhttp(var1);
                  this.setErrorException$okhttp(var2);
                  ((Object)this).notifyAll();
                  Unit var18 = Unit.INSTANCE;
                  break label175;
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label163;
               }
            }

            Throwable var17 = var10000;
            throw var17;
         }

         this.connection.removeStream$okhttp(this.id);
         return true;
      }
   }

   public final void addBytesToWriteWindow(long var1) {
      this.writeBytesMaximum += var1;
      if (var1 > 0L) {
         ((Object)this).notifyAll();
      }

   }

   public final void cancelStreamIfNecessary$okhttp() throws IOException {
      if (Util.assertionsEnabled && Thread.holdsLock(this)) {
         StringBuilder var11 = new StringBuilder();
         var11.append("Thread ");
         var11.append(Thread.currentThread().getName());
         var11.append(" MUST NOT hold lock on ");
         var11.append(this);
         throw new AssertionError(var11.toString());
      } else {
         synchronized(this){}

         boolean var1;
         boolean var2;
         label146: {
            Throwable var10000;
            label145: {
               boolean var10001;
               label144: {
                  label143: {
                     try {
                        if (!this.getSource$okhttp().getFinished$okhttp() && this.getSource$okhttp().getClosed$okhttp() && (this.getSink$okhttp().getFinished() || this.getSink$okhttp().getClosed())) {
                           break label143;
                        }
                     } catch (Throwable var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label145;
                     }

                     var1 = false;
                     break label144;
                  }

                  var1 = true;
               }

               label131:
               try {
                  var2 = this.isOpen();
                  Unit var10 = Unit.INSTANCE;
                  break label146;
               } catch (Throwable var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label131;
               }
            }

            Throwable var3 = var10000;
            throw var3;
         }

         if (var1) {
            this.close(ErrorCode.CANCEL, (IOException)null);
         } else if (!var2) {
            this.connection.removeStream$okhttp(this.id);
         }

      }
   }

   public final void checkOutNotClosed$okhttp() throws IOException {
      if (!this.sink.getClosed()) {
         if (!this.sink.getFinished()) {
            if (this.errorCode != null) {
               IOException var2 = this.errorException;
               Object var1 = var2;
               if (var2 == null) {
                  ErrorCode var3 = this.errorCode;
                  Intrinsics.checkNotNull(var3);
                  var1 = new StreamResetException(var3);
               }

               throw (Throwable)var1;
            }
         } else {
            throw new IOException("stream finished");
         }
      } else {
         throw new IOException("stream closed");
      }
   }

   public final void close(ErrorCode var1, IOException var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "rstStatusCode");
      if (this.closeInternal(var1, var2)) {
         this.connection.writeSynReset$okhttp(this.id, var1);
      }
   }

   public final void closeLater(ErrorCode var1) {
      Intrinsics.checkNotNullParameter(var1, "errorCode");
      if (this.closeInternal(var1, (IOException)null)) {
         this.connection.writeSynResetLater$okhttp(this.id, var1);
      }
   }

   public final void enqueueTrailers(Headers var1) {
      Intrinsics.checkNotNullParameter(var1, "trailers");
      synchronized(this){}

      Throwable var10000;
      label250: {
         boolean var3;
         boolean var10001;
         try {
            var3 = this.getSink$okhttp().getFinished();
         } catch (Throwable var33) {
            var10000 = var33;
            var10001 = false;
            break label250;
         }

         boolean var2 = true;
         if (var3 ^ true) {
            label244: {
               label243: {
                  try {
                     if (var1.size() != 0) {
                        break label243;
                     }
                  } catch (Throwable var31) {
                     var10000 = var31;
                     var10001 = false;
                     break label244;
                  }

                  var2 = false;
               }

               if (var2) {
                  label235: {
                     try {
                        this.getSink$okhttp().setTrailers(var1);
                        Unit var34 = Unit.INSTANCE;
                     } catch (Throwable var29) {
                        var10000 = var29;
                        var10001 = false;
                        break label235;
                     }

                     return;
                  }
               } else {
                  label237:
                  try {
                     IllegalArgumentException var35 = new IllegalArgumentException("trailers.size() == 0".toString());
                     throw var35;
                  } catch (Throwable var30) {
                     var10000 = var30;
                     var10001 = false;
                     break label237;
                  }
               }
            }
         } else {
            label246:
            try {
               IllegalStateException var37 = new IllegalStateException("already finished".toString());
               throw var37;
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label246;
            }
         }
      }

      Throwable var36 = var10000;
      throw var36;
   }

   public final Http2Connection getConnection() {
      return this.connection;
   }

   public final ErrorCode getErrorCode$okhttp() {
      synchronized(this){}

      ErrorCode var1;
      try {
         var1 = this.errorCode;
      } finally {
         ;
      }

      return var1;
   }

   public final IOException getErrorException$okhttp() {
      return this.errorException;
   }

   public final int getId() {
      return this.id;
   }

   public final long getReadBytesAcknowledged() {
      return this.readBytesAcknowledged;
   }

   public final long getReadBytesTotal() {
      return this.readBytesTotal;
   }

   public final StreamTimeout getReadTimeout$okhttp() {
      return this.readTimeout;
   }

   public final Sink getSink() {
      synchronized(this){}

      Throwable var10000;
      label150: {
         boolean var10001;
         boolean var1;
         label149: {
            label148: {
               try {
                  if (!this.hasResponseHeaders && !this.isLocallyInitiated()) {
                     break label148;
                  }
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label150;
               }

               var1 = true;
               break label149;
            }

            var1 = false;
         }

         if (var1) {
            label136: {
               try {
                  Unit var2 = Unit.INSTANCE;
               } catch (Throwable var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label136;
               }

               return (Sink)this.sink;
            }
         } else {
            label138:
            try {
               IllegalStateException var16 = new IllegalStateException("reply before requesting the sink".toString());
               throw var16;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label138;
            }
         }
      }

      Throwable var15 = var10000;
      throw var15;
   }

   public final FramingSink getSink$okhttp() {
      return this.sink;
   }

   public final Source getSource() {
      return (Source)this.source;
   }

   public final FramingSource getSource$okhttp() {
      return this.source;
   }

   public final long getWriteBytesMaximum() {
      return this.writeBytesMaximum;
   }

   public final long getWriteBytesTotal() {
      return this.writeBytesTotal;
   }

   public final StreamTimeout getWriteTimeout$okhttp() {
      return this.writeTimeout;
   }

   public final boolean isLocallyInitiated() {
      int var1 = this.id;
      boolean var3 = true;
      boolean var2;
      if ((var1 & 1) == 1) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (this.connection.getClient$okhttp() == var2) {
         var2 = var3;
      } else {
         var2 = false;
      }

      return var2;
   }

   public final boolean isOpen() {
      synchronized(this){}

      boolean var1;
      label240: {
         Throwable var10000;
         label245: {
            boolean var10001;
            ErrorCode var2;
            try {
               var2 = this.errorCode;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label245;
            }

            if (var2 != null) {
               return false;
            }

            try {
               if (!this.source.getFinished$okhttp() && !this.source.getClosed$okhttp()) {
                  return true;
               }
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label245;
            }

            try {
               if (!this.sink.getFinished() && !this.sink.getClosed()) {
                  return true;
               }
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               break label245;
            }

            label229:
            try {
               var1 = this.hasResponseHeaders;
               break label240;
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               break label229;
            }
         }

         Throwable var23 = var10000;
         throw var23;
      }

      if (var1) {
         return false;
      } else {
         return true;
      }
   }

   public final Timeout readTimeout() {
      return (Timeout)this.readTimeout;
   }

   public final void receiveData(BufferedSource var1, int var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "source");
      if (Util.assertionsEnabled && Thread.holdsLock(this)) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Thread ");
         var3.append(Thread.currentThread().getName());
         var3.append(" MUST NOT hold lock on ");
         var3.append(this);
         throw new AssertionError(var3.toString());
      } else {
         this.source.receive$okhttp(var1, (long)var2);
      }
   }

   public final void receiveHeaders(Headers var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "headers");
      if (Util.assertionsEnabled && Thread.holdsLock(this)) {
         StringBuilder var35 = new StringBuilder();
         var35.append("Thread ");
         var35.append(Thread.currentThread().getName());
         var35.append(" MUST NOT hold lock on ");
         var35.append(this);
         throw new AssertionError(var35.toString());
      } else {
         synchronized(this){}

         label309: {
            Throwable var10000;
            label315: {
               boolean var10001;
               label307: {
                  label306: {
                     try {
                        if (!this.hasResponseHeaders) {
                           break label306;
                        }
                     } catch (Throwable var32) {
                        var10000 = var32;
                        var10001 = false;
                        break label315;
                     }

                     if (var2) {
                        try {
                           this.getSource$okhttp().setTrailers(var1);
                           break label307;
                        } catch (Throwable var31) {
                           var10000 = var31;
                           var10001 = false;
                           break label315;
                        }
                     }
                  }

                  try {
                     this.hasResponseHeaders = true;
                     ((Collection)this.headersQueue).add(var1);
                  } catch (Throwable var30) {
                     var10000 = var30;
                     var10001 = false;
                     break label315;
                  }
               }

               if (var2) {
                  try {
                     this.getSource$okhttp().setFinished$okhttp(true);
                  } catch (Throwable var29) {
                     var10000 = var29;
                     var10001 = false;
                     break label315;
                  }
               }

               label293:
               try {
                  var2 = this.isOpen();
                  ((Object)this).notifyAll();
                  Unit var34 = Unit.INSTANCE;
                  break label309;
               } catch (Throwable var28) {
                  var10000 = var28;
                  var10001 = false;
                  break label293;
               }
            }

            Throwable var33 = var10000;
            throw var33;
         }

         if (!var2) {
            this.connection.removeStream$okhttp(this.id);
         }

      }
   }

   public final void receiveRstStream(ErrorCode var1) {
      synchronized(this){}

      try {
         Intrinsics.checkNotNullParameter(var1, "errorCode");
         if (this.errorCode == null) {
            this.errorCode = var1;
            ((Object)this).notifyAll();
         }
      } finally {
         ;
      }

   }

   public final void setErrorCode$okhttp(ErrorCode var1) {
      this.errorCode = var1;
   }

   public final void setErrorException$okhttp(IOException var1) {
      this.errorException = var1;
   }

   public final void setReadBytesAcknowledged$okhttp(long var1) {
      this.readBytesAcknowledged = var1;
   }

   public final void setReadBytesTotal$okhttp(long var1) {
      this.readBytesTotal = var1;
   }

   public final void setWriteBytesMaximum$okhttp(long var1) {
      this.writeBytesMaximum = var1;
   }

   public final void setWriteBytesTotal$okhttp(long var1) {
      this.writeBytesTotal = var1;
   }

   public final Headers takeHeaders() throws IOException {
      synchronized(this){}

      Throwable var10000;
      label524: {
         boolean var10001;
         try {
            this.readTimeout.enter();
         } catch (Throwable var57) {
            var10000 = var57;
            var10001 = false;
            break label524;
         }

         while(true) {
            boolean var45 = false;

            try {
               var45 = true;
               if (this.headersQueue.isEmpty()) {
                  if (this.errorCode == null) {
                     this.waitForIo$okhttp();
                     var45 = false;
                     continue;
                  }

                  var45 = false;
                  break;
               }

               var45 = false;
               break;
            } finally {
               if (var45) {
                  try {
                     this.readTimeout.exitAndThrowIfTimedOut();
                  } catch (Throwable var53) {
                     var10000 = var53;
                     var10001 = false;
                     break label524;
                  }
               }
            }
         }

         Object var1;
         try {
            this.readTimeout.exitAndThrowIfTimedOut();
            if (((Collection)this.headersQueue).isEmpty() ^ true) {
               var1 = this.headersQueue.removeFirst();
               Intrinsics.checkNotNullExpressionValue(var1, "headersQueue.removeFirst()");
               Headers var62 = (Headers)var1;
               return var62;
            }
         } catch (Throwable var58) {
            var10000 = var58;
            var10001 = false;
            break label524;
         }

         IOException var2;
         try {
            var2 = this.errorException;
         } catch (Throwable var56) {
            var10000 = var56;
            var10001 = false;
            break label524;
         }

         var1 = var2;
         if (var2 == null) {
            try {
               ErrorCode var61 = this.errorCode;
               Intrinsics.checkNotNull(var61);
               var1 = new StreamResetException(var61);
            } catch (Throwable var55) {
               var10000 = var55;
               var10001 = false;
               break label524;
            }
         }

         label488:
         try {
            throw (Throwable)var1;
         } catch (Throwable var54) {
            var10000 = var54;
            var10001 = false;
            break label488;
         }
      }

      Throwable var60 = var10000;
      throw var60;
   }

   public final Headers trailers() throws IOException {
      synchronized(this){}

      Throwable var10000;
      label429: {
         boolean var10001;
         label430: {
            Headers var2;
            try {
               if (!this.source.getFinished$okhttp() || !this.source.getReceiveBuffer().exhausted() || !this.source.getReadBuffer().exhausted()) {
                  break label430;
               }

               var2 = this.source.getTrailers();
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label429;
            }

            Headers var1 = var2;
            if (var2 == null) {
               try {
                  var1 = Util.EMPTY_HEADERS;
               } catch (Throwable var39) {
                  var10000 = var39;
                  var10001 = false;
                  break label429;
               }
            }

            return var1;
         }

         IOException var46;
         label413: {
            try {
               if (this.errorCode != null) {
                  var46 = this.errorException;
                  break label413;
               }
            } catch (Throwable var43) {
               var10000 = var43;
               var10001 = false;
               break label429;
            }

            try {
               IllegalStateException var45 = new IllegalStateException("too early; can't read the trailers yet");
               throw var45;
            } catch (Throwable var42) {
               var10000 = var42;
               var10001 = false;
               break label429;
            }
         }

         Object var47 = var46;
         if (var46 == null) {
            try {
               ErrorCode var48 = this.errorCode;
               Intrinsics.checkNotNull(var48);
               var47 = new StreamResetException(var48);
            } catch (Throwable var41) {
               var10000 = var41;
               var10001 = false;
               break label429;
            }
         }

         label400:
         try {
            throw (Throwable)var47;
         } catch (Throwable var40) {
            var10000 = var40;
            var10001 = false;
            break label400;
         }
      }

      Throwable var49 = var10000;
      throw var49;
   }

   public final void waitForIo$okhttp() throws InterruptedIOException {
      try {
         ((Object)this).wait();
      } catch (InterruptedException var2) {
         Thread.currentThread().interrupt();
         throw new InterruptedIOException();
      }
   }

   public final void writeHeaders(List<Header> var1, boolean var2, boolean var3) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "responseHeaders");
      if (Util.assertionsEnabled && Thread.holdsLock(this)) {
         StringBuilder var39 = new StringBuilder();
         var39.append("Thread ");
         var39.append(Thread.currentThread().getName());
         var39.append(" MUST NOT hold lock on ");
         var39.append(this);
         throw new AssertionError(var39.toString());
      } else {
         synchronized(this){}
         boolean var5 = true;

         Throwable var38;
         Throwable var10000;
         boolean var10001;
         label402: {
            label408: {
               try {
                  this.hasResponseHeaders = true;
               } catch (Throwable var37) {
                  var10000 = var37;
                  var10001 = false;
                  break label408;
               }

               if (var2) {
                  try {
                     this.getSink$okhttp().setFinished(true);
                  } catch (Throwable var36) {
                     var10000 = var36;
                     var10001 = false;
                     break label408;
                  }
               }

               label394:
               try {
                  Unit var6 = Unit.INSTANCE;
                  break label402;
               } catch (Throwable var35) {
                  var10000 = var35;
                  var10001 = false;
                  break label394;
               }
            }

            var38 = var10000;
            throw var38;
         }

         boolean var4 = var3;
         if (!var3) {
            Http2Connection var40 = this.connection;
            synchronized(var40){}

            label387: {
               label386: {
                  label385: {
                     label384: {
                        try {
                           if (this.getConnection().getWriteBytesTotal() >= this.getConnection().getWriteBytesMaximum()) {
                              break label384;
                           }
                        } catch (Throwable var34) {
                           var10000 = var34;
                           var10001 = false;
                           break label386;
                        }

                        var3 = false;
                        break label385;
                     }

                     var3 = var5;
                  }

                  label378:
                  try {
                     Unit var7 = Unit.INSTANCE;
                     break label387;
                  } catch (Throwable var33) {
                     var10000 = var33;
                     var10001 = false;
                     break label378;
                  }
               }

               var38 = var10000;
               throw var38;
            }

            var4 = var3;
         }

         this.connection.writeHeaders$okhttp(this.id, var2, var1);
         if (var4) {
            this.connection.flush();
         }

      }
   }

   public final Timeout writeTimeout() {
      return (Timeout)this.writeTimeout;
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0005"},
      d2 = {"Lokhttp3/internal/http2/Http2Stream$Companion;", "", "()V", "EMIT_BUFFER_SIZE", "", "okhttp"},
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
      d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0003H\u0002J\b\u0010\u0018\u001a\u00020\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f"},
      d2 = {"Lokhttp3/internal/http2/Http2Stream$FramingSink;", "Lokio/Sink;", "finished", "", "(Lokhttp3/internal/http2/Http2Stream;Z)V", "closed", "getClosed", "()Z", "setClosed", "(Z)V", "getFinished", "setFinished", "sendBuffer", "Lokio/Buffer;", "trailers", "Lokhttp3/Headers;", "getTrailers", "()Lokhttp3/Headers;", "setTrailers", "(Lokhttp3/Headers;)V", "close", "", "emitFrame", "outFinishedOnLastFrame", "flush", "timeout", "Lokio/Timeout;", "write", "source", "byteCount", "", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class FramingSink implements Sink {
      private boolean closed;
      private boolean finished;
      private final Buffer sendBuffer;
      final Http2Stream this$0;
      private Headers trailers;

      public FramingSink(Http2Stream var1, boolean var2) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         this.this$0 = var1;
         super();
         this.finished = var2;
         this.sendBuffer = new Buffer();
      }

      // $FF: synthetic method
      public FramingSink(Http2Stream var1, boolean var2, int var3, DefaultConstructorMarker var4) {
         this.this$0 = var1;
         if ((var3 & 1) != 0) {
            var2 = false;
         }

         this(var1, var2);
      }

      private final void emitFrame(boolean var1) throws IOException {
         Http2Stream var4 = this.this$0;
         synchronized(var4){}

         long var2;
         label574: {
            Throwable var10000;
            label573: {
               boolean var10001;
               try {
                  var4.getWriteTimeout$okhttp().enter();
               } catch (Throwable var61) {
                  var10000 = var61;
                  var10001 = false;
                  break label573;
               }

               while(true) {
                  boolean var48 = false;

                  try {
                     var48 = true;
                     if (var4.getWriteBytesTotal() >= var4.getWriteBytesMaximum()) {
                        if (!this.getFinished()) {
                           if (!this.getClosed()) {
                              if (var4.getErrorCode$okhttp() == null) {
                                 var4.waitForIo$okhttp();
                                 var48 = false;
                                 continue;
                              }

                              var48 = false;
                           } else {
                              var48 = false;
                           }
                        } else {
                           var48 = false;
                        }
                     } else {
                        var48 = false;
                     }
                  } finally {
                     if (var48) {
                        try {
                           var4.getWriteTimeout$okhttp().exitAndThrowIfTimedOut();
                        } catch (Throwable var57) {
                           var10000 = var57;
                           var10001 = false;
                           break;
                        }
                     }
                  }

                  try {
                     var4.getWriteTimeout$okhttp().exitAndThrowIfTimedOut();
                     var4.checkOutNotClosed$okhttp();
                     var2 = Math.min(var4.getWriteBytesMaximum() - var4.getWriteBytesTotal(), this.sendBuffer.size());
                     var4.setWriteBytesTotal$okhttp(var4.getWriteBytesTotal() + var2);
                  } catch (Throwable var60) {
                     var10000 = var60;
                     var10001 = false;
                     break;
                  }

                  label556: {
                     label555: {
                        if (var1) {
                           try {
                              if (var2 == this.sendBuffer.size()) {
                                 break label555;
                              }
                           } catch (Throwable var59) {
                              var10000 = var59;
                              var10001 = false;
                              break;
                           }
                        }

                        var1 = false;
                        break label556;
                     }

                     var1 = true;
                  }

                  try {
                     Unit var63 = Unit.INSTANCE;
                     break label574;
                  } catch (Throwable var58) {
                     var10000 = var58;
                     var10001 = false;
                     break;
                  }
               }
            }

            Throwable var5 = var10000;
            throw var5;
         }

         this.this$0.getWriteTimeout$okhttp().enter();

         try {
            this.this$0.getConnection().writeData(this.this$0.getId(), var1, this.sendBuffer, var2);
         } finally {
            this.this$0.getWriteTimeout$okhttp().exitAndThrowIfTimedOut();
         }

      }

      public void close() throws IOException {
         Http2Stream var5 = this.this$0;
         if (Util.assertionsEnabled && Thread.holdsLock(var5)) {
            StringBuilder var28 = new StringBuilder();
            var28.append("Thread ");
            var28.append(Thread.currentThread().getName());
            var28.append(" MUST NOT hold lock on ");
            var28.append(var5);
            throw new AssertionError(var28.toString());
         } else {
            Http2Stream var4 = this.this$0;
            synchronized(var4){}

            boolean var3;
            Unit var30;
            label434: {
               Throwable var10000;
               label440: {
                  boolean var10001;
                  try {
                     var3 = this.getClosed();
                  } catch (Throwable var25) {
                     var10000 = var25;
                     var10001 = false;
                     break label440;
                  }

                  if (var3) {
                     return;
                  }

                  label428: {
                     label427: {
                        try {
                           if (var4.getErrorCode$okhttp() == null) {
                              break label427;
                           }
                        } catch (Throwable var24) {
                           var10000 = var24;
                           var10001 = false;
                           break label440;
                        }

                        var3 = false;
                        break label428;
                     }

                     var3 = true;
                  }

                  label421:
                  try {
                     var30 = Unit.INSTANCE;
                     break label434;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     var10001 = false;
                     break label421;
                  }
               }

               Throwable var29 = var10000;
               throw var29;
            }

            if (!this.this$0.getSink$okhttp().finished) {
               boolean var1;
               if (this.sendBuffer.size() > 0L) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               boolean var2;
               if (this.trailers != null) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (!var2) {
                  if (var1) {
                     while(this.sendBuffer.size() > 0L) {
                        this.emitFrame(true);
                     }
                  } else if (var3) {
                     this.this$0.getConnection().writeData(this.this$0.getId(), true, (Buffer)null, 0L);
                  }
               } else {
                  while(this.sendBuffer.size() > 0L) {
                     this.emitFrame(false);
                  }

                  Http2Connection var31 = this.this$0.getConnection();
                  int var26 = this.this$0.getId();
                  Headers var27 = this.trailers;
                  Intrinsics.checkNotNull(var27);
                  var31.writeHeaders$okhttp(var26, var3, Util.toHeaderList(var27));
               }
            }

            var4 = this.this$0;
            synchronized(var4){}

            try {
               this.setClosed(true);
               var30 = Unit.INSTANCE;
            } finally {
               ;
            }

            this.this$0.getConnection().flush();
            this.this$0.cancelStreamIfNecessary$okhttp();
         }
      }

      public void flush() throws IOException {
         Http2Stream var1 = this.this$0;
         if (Util.assertionsEnabled && Thread.holdsLock(var1)) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Thread ");
            var5.append(Thread.currentThread().getName());
            var5.append(" MUST NOT hold lock on ");
            var5.append(var1);
            throw new AssertionError(var5.toString());
         } else {
            var1 = this.this$0;
            synchronized(var1){}

            try {
               var1.checkOutNotClosed$okhttp();
               Unit var2 = Unit.INSTANCE;
            } finally {
               ;
            }

            while(this.sendBuffer.size() > 0L) {
               this.emitFrame(false);
               this.this$0.getConnection().flush();
            }

         }
      }

      public final boolean getClosed() {
         return this.closed;
      }

      public final boolean getFinished() {
         return this.finished;
      }

      public final Headers getTrailers() {
         return this.trailers;
      }

      public final void setClosed(boolean var1) {
         this.closed = var1;
      }

      public final void setFinished(boolean var1) {
         this.finished = var1;
      }

      public final void setTrailers(Headers var1) {
         this.trailers = var1;
      }

      public Timeout timeout() {
         return (Timeout)this.this$0.getWriteTimeout$okhttp();
      }

      public void write(Buffer var1, long var2) throws IOException {
         Intrinsics.checkNotNullParameter(var1, "source");
         Http2Stream var4 = this.this$0;
         if (Util.assertionsEnabled && Thread.holdsLock(var4)) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Thread ");
            var5.append(Thread.currentThread().getName());
            var5.append(" MUST NOT hold lock on ");
            var5.append(var4);
            throw new AssertionError(var5.toString());
         } else {
            this.sendBuffer.write(var1, var2);

            while(this.sendBuffer.size() >= 16384L) {
               this.emitFrame(false);
            }

         }
      }
   }

   @Metadata(
      d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0018\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u0003H\u0016J\u001d\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\"J\b\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0003H\u0002R\u001a\u0010\u0007\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006&"},
      d2 = {"Lokhttp3/internal/http2/Http2Stream$FramingSource;", "Lokio/Source;", "maxByteCount", "", "finished", "", "(Lokhttp3/internal/http2/Http2Stream;JZ)V", "closed", "getClosed$okhttp", "()Z", "setClosed$okhttp", "(Z)V", "getFinished$okhttp", "setFinished$okhttp", "readBuffer", "Lokio/Buffer;", "getReadBuffer", "()Lokio/Buffer;", "receiveBuffer", "getReceiveBuffer", "trailers", "Lokhttp3/Headers;", "getTrailers", "()Lokhttp3/Headers;", "setTrailers", "(Lokhttp3/Headers;)V", "close", "", "read", "sink", "byteCount", "receive", "source", "Lokio/BufferedSource;", "receive$okhttp", "timeout", "Lokio/Timeout;", "updateConnectionFlowControl", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class FramingSource implements Source {
      private boolean closed;
      private boolean finished;
      private final long maxByteCount;
      private final Buffer readBuffer;
      private final Buffer receiveBuffer;
      final Http2Stream this$0;
      private Headers trailers;

      public FramingSource(Http2Stream var1, long var2, boolean var4) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         this.this$0 = var1;
         super();
         this.maxByteCount = var2;
         this.finished = var4;
         this.receiveBuffer = new Buffer();
         this.readBuffer = new Buffer();
      }

      private final void updateConnectionFlowControl(long var1) {
         Http2Stream var3 = this.this$0;
         if (Util.assertionsEnabled && Thread.holdsLock(var3)) {
            StringBuilder var4 = new StringBuilder();
            var4.append("Thread ");
            var4.append(Thread.currentThread().getName());
            var4.append(" MUST NOT hold lock on ");
            var4.append(var3);
            throw new AssertionError(var4.toString());
         } else {
            this.this$0.getConnection().updateConnectionFlowControl$okhttp(var1);
         }
      }

      public void close() throws IOException {
         Http2Stream var3 = this.this$0;
         synchronized(var3){}

         long var1;
         try {
            this.setClosed$okhttp(true);
            var1 = this.getReadBuffer().size();
            this.getReadBuffer().clear();
            ((Object)var3).notifyAll();
            Unit var4 = Unit.INSTANCE;
         } finally {
            ;
         }

         if (var1 > 0L) {
            this.updateConnectionFlowControl(var1);
         }

         this.this$0.cancelStreamIfNecessary$okhttp();
      }

      public final boolean getClosed$okhttp() {
         return this.closed;
      }

      public final boolean getFinished$okhttp() {
         return this.finished;
      }

      public final Buffer getReadBuffer() {
         return this.readBuffer;
      }

      public final Buffer getReceiveBuffer() {
         return this.receiveBuffer;
      }

      public final Headers getTrailers() {
         return this.trailers;
      }

      public long read(Buffer var1, long var2) throws IOException {
         Intrinsics.checkNotNullParameter(var1, "sink");
         boolean var4;
         if (var2 >= 0L) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (!var4) {
            throw new IllegalArgumentException(Intrinsics.stringPlus("byteCount < 0: ", var2).toString());
         } else {
            while(true) {
               IOException var11 = null;
               Http2Stream var13 = this.this$0;
               synchronized(var13){}

               Throwable var10000;
               Throwable var124;
               label1371: {
                  boolean var10001;
                  try {
                     var13.getReadTimeout$okhttp().enter();
                  } catch (Throwable var123) {
                     var10000 = var123;
                     var10001 = false;
                     break label1371;
                  }

                  label1372: {
                     label1359: {
                        IOException var12;
                        try {
                           if (var13.getErrorCode$okhttp() == null) {
                              break label1359;
                           }

                           var12 = var13.getErrorException$okhttp();
                        } catch (Throwable var122) {
                           var10000 = var122;
                           var10001 = false;
                           break label1372;
                        }

                        var11 = var12;
                        if (var12 == null) {
                           try {
                              ErrorCode var127 = var13.getErrorCode$okhttp();
                              Intrinsics.checkNotNull(var127);
                              StreamResetException var126 = new StreamResetException(var127);
                              var11 = (IOException)var126;
                           } catch (Throwable var118) {
                              var10000 = var118;
                              var10001 = false;
                              break label1372;
                           }
                        }
                     }

                     long var5;
                     label1353: {
                        label1352: {
                           label1373: {
                              label1350: {
                                 long var7;
                                 long var9;
                                 try {
                                    if (this.getClosed$okhttp()) {
                                       break label1352;
                                    }

                                    if (this.getReadBuffer().size() <= 0L) {
                                       break label1350;
                                    }

                                    var7 = this.getReadBuffer().read(var1, Math.min(var2, this.getReadBuffer().size()));
                                    var13.setReadBytesTotal$okhttp(var13.getReadBytesTotal() + var7);
                                    var9 = var13.getReadBytesTotal() - var13.getReadBytesAcknowledged();
                                 } catch (Throwable var121) {
                                    var10000 = var121;
                                    var10001 = false;
                                    break label1372;
                                 }

                                 var5 = var7;
                                 if (var11 == null) {
                                    var5 = var7;

                                    try {
                                       if (var9 < (long)(var13.getConnection().getOkHttpSettings().getInitialWindowSize() / 2)) {
                                          break label1373;
                                       }

                                       var13.getConnection().writeWindowUpdateLater$okhttp(var13.getId(), var9);
                                       var13.setReadBytesAcknowledged$okhttp(var13.getReadBytesTotal());
                                    } catch (Throwable var120) {
                                       var10000 = var120;
                                       var10001 = false;
                                       break label1372;
                                    }

                                    var5 = var7;
                                 }
                                 break label1373;
                              }

                              label1335: {
                                 try {
                                    if (this.getFinished$okhttp()) {
                                       break label1335;
                                    }
                                 } catch (Throwable var119) {
                                    var10000 = var119;
                                    var10001 = false;
                                    break label1372;
                                 }

                                 if (var11 == null) {
                                    try {
                                       var13.waitForIo$okhttp();
                                    } catch (Throwable var117) {
                                       var10000 = var117;
                                       var10001 = false;
                                       break label1372;
                                    }

                                    var5 = -1L;
                                    var4 = true;
                                    break label1353;
                                 }
                              }

                              var5 = -1L;
                           }

                           var4 = false;
                           break label1353;
                        }

                        try {
                           IOException var125 = new IOException("stream closed");
                           throw var125;
                        } catch (Throwable var116) {
                           var10000 = var116;
                           var10001 = false;
                           break label1372;
                        }
                     }

                     try {
                        var13.getReadTimeout$okhttp().exitAndThrowIfTimedOut();
                        Unit var128 = Unit.INSTANCE;
                     } catch (Throwable var115) {
                        var10000 = var115;
                        var10001 = false;
                        break label1371;
                     }

                     if (!var4) {
                        if (var5 != -1L) {
                           this.updateConnectionFlowControl(var5);
                           return var5;
                        }

                        if (var11 == null) {
                           return -1L;
                        }

                        throw (Throwable)var11;
                     }
                     continue;
                  }

                  var124 = var10000;

                  label1314:
                  try {
                     var13.getReadTimeout$okhttp().exitAndThrowIfTimedOut();
                     throw var124;
                  } catch (Throwable var114) {
                     var10000 = var114;
                     var10001 = false;
                     break label1314;
                  }
               }

               var124 = var10000;
               throw var124;
            }
         }
      }

      public final void receive$okhttp(BufferedSource var1, long var2) throws IOException {
         Intrinsics.checkNotNullParameter(var1, "source");
         Http2Stream var11 = this.this$0;
         long var6 = var2;
         if (Util.assertionsEnabled) {
            if (Thread.holdsLock(var11)) {
               StringBuilder var70 = new StringBuilder();
               var70.append("Thread ");
               var70.append(Thread.currentThread().getName());
               var70.append(" MUST NOT hold lock on ");
               var70.append(var11);
               throw new AssertionError(var70.toString());
            }

            var6 = var2;
         }

         while(true) {
            if (var6 > 0L) {
               var11 = this.this$0;
               synchronized(var11){}

               boolean var4;
               boolean var5;
               Throwable var69;
               long var8;
               boolean var10;
               Unit var12;
               Throwable var10000;
               boolean var10001;
               label821: {
                  label829: {
                     try {
                        var10 = this.getFinished$okhttp();
                        var8 = this.getReadBuffer().size();
                        var2 = this.maxByteCount;
                     } catch (Throwable var68) {
                        var10000 = var68;
                        var10001 = false;
                        break label829;
                     }

                     var5 = true;
                     if (var8 + var6 > var2) {
                        var4 = true;
                     } else {
                        var4 = false;
                     }

                     label816:
                     try {
                        var12 = Unit.INSTANCE;
                        break label821;
                     } catch (Throwable var67) {
                        var10000 = var67;
                        var10001 = false;
                        break label816;
                     }
                  }

                  var69 = var10000;
                  throw var69;
               }

               if (var4) {
                  var1.skip(var6);
                  this.this$0.closeLater(ErrorCode.FLOW_CONTROL_ERROR);
                  return;
               }

               if (var10) {
                  var1.skip(var6);
                  return;
               }

               var2 = var1.read(this.receiveBuffer, var6);
               if (var2 != -1L) {
                  var8 = var6 - var2;
                  var11 = this.this$0;
                  synchronized(var11){}

                  label806: {
                     label832: {
                        label831: {
                           try {
                              if (this.getClosed$okhttp()) {
                                 var2 = this.getReceiveBuffer().size();
                                 this.getReceiveBuffer().clear();
                                 break label831;
                              }
                           } catch (Throwable var66) {
                              var10000 = var66;
                              var10001 = false;
                              break label832;
                           }

                           label796: {
                              label795: {
                                 try {
                                    if (this.getReadBuffer().size() == 0L) {
                                       break label795;
                                    }
                                 } catch (Throwable var65) {
                                    var10000 = var65;
                                    var10001 = false;
                                    break label832;
                                 }

                                 var4 = false;
                                 break label796;
                              }

                              var4 = var5;
                           }

                           try {
                              this.getReadBuffer().writeAll((Source)this.getReceiveBuffer());
                           } catch (Throwable var64) {
                              var10000 = var64;
                              var10001 = false;
                              break label832;
                           }

                           if (var4) {
                              try {
                                 ((Object)var11).notifyAll();
                              } catch (Throwable var63) {
                                 var10000 = var63;
                                 var10001 = false;
                                 break label832;
                              }
                           }

                           var2 = 0L;
                        }

                        label782:
                        try {
                           var12 = Unit.INSTANCE;
                           break label806;
                        } catch (Throwable var62) {
                           var10000 = var62;
                           var10001 = false;
                           break label782;
                        }
                     }

                     var69 = var10000;
                     throw var69;
                  }

                  var6 = var8;
                  if (var2 > 0L) {
                     this.updateConnectionFlowControl(var2);
                     var6 = var8;
                  }
                  continue;
               }

               throw new EOFException();
            }

            return;
         }
      }

      public final void setClosed$okhttp(boolean var1) {
         this.closed = var1;
      }

      public final void setFinished$okhttp(boolean var1) {
         this.finished = var1;
      }

      public final void setTrailers(Headers var1) {
         this.trailers = var1;
      }

      public Timeout timeout() {
         return (Timeout)this.this$0.getReadTimeout$okhttp();
      }
   }

   @Metadata(
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\b\u0010\b\u001a\u00020\u0004H\u0014¨\u0006\t"},
      d2 = {"Lokhttp3/internal/http2/Http2Stream$StreamTimeout;", "Lokio/AsyncTimeout;", "(Lokhttp3/internal/http2/Http2Stream;)V", "exitAndThrowIfTimedOut", "", "newTimeoutException", "Ljava/io/IOException;", "cause", "timedOut", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class StreamTimeout extends AsyncTimeout {
      final Http2Stream this$0;

      public StreamTimeout(Http2Stream var1) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         this.this$0 = var1;
         super();
      }

      public final void exitAndThrowIfTimedOut() throws IOException {
         if (this.exit()) {
            throw this.newTimeoutException((IOException)null);
         }
      }

      protected IOException newTimeoutException(IOException var1) {
         SocketTimeoutException var2 = new SocketTimeoutException("timeout");
         if (var1 != null) {
            var2.initCause((Throwable)var1);
         }

         return (IOException)var2;
      }

      protected void timedOut() {
         this.this$0.closeLater(ErrorCode.CANCEL);
         this.this$0.getConnection().sendDegradedPingLater$okhttp();
      }
   }
}
