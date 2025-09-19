package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http1.HeadersReader;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Options;
import okio.Source;
import okio.Timeout;

@Metadata(
   d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0003\u001c\u001d\u001eB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bR\u0013\u0010\u0007\u001a\u00020\b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0018\u00010\u0010R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"},
   d2 = {"Lokhttp3/MultipartReader;", "Ljava/io/Closeable;", "response", "Lokhttp3/ResponseBody;", "(Lokhttp3/ResponseBody;)V", "source", "Lokio/BufferedSource;", "boundary", "", "(Lokio/BufferedSource;Ljava/lang/String;)V", "()Ljava/lang/String;", "closed", "", "crlfDashDashBoundary", "Lokio/ByteString;", "currentPart", "Lokhttp3/MultipartReader$PartSource;", "dashDashBoundary", "noMoreParts", "partCount", "", "close", "", "currentPartBytesRemaining", "", "maxResult", "nextPart", "Lokhttp3/MultipartReader$Part;", "Companion", "Part", "PartSource", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class MultipartReader implements Closeable {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final Options afterBoundaryOptions;
   private final String boundary;
   private boolean closed;
   private final ByteString crlfDashDashBoundary;
   private PartSource currentPart;
   private final ByteString dashDashBoundary;
   private boolean noMoreParts;
   private int partCount;
   private final BufferedSource source;

   static {
      afterBoundaryOptions = Options.Companion.of(ByteString.Companion.encodeUtf8("\r\n"), ByteString.Companion.encodeUtf8("--"), ByteString.Companion.encodeUtf8(" "), ByteString.Companion.encodeUtf8("\t"));
   }

   public MultipartReader(ResponseBody var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "response");
      BufferedSource var2 = var1.source();
      MediaType var3 = var1.contentType();
      String var4;
      if (var3 == null) {
         var4 = null;
      } else {
         var4 = var3.parameter("boundary");
      }

      if (var4 != null) {
         this(var2, var4);
      } else {
         throw new ProtocolException("expected the Content-Type to have a boundary parameter");
      }
   }

   public MultipartReader(BufferedSource var1, String var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "source");
      Intrinsics.checkNotNullParameter(var2, "boundary");
      super();
      this.source = var1;
      this.boundary = var2;
      this.dashDashBoundary = (new Buffer()).writeUtf8("--").writeUtf8(var2).readByteString();
      this.crlfDashDashBoundary = (new Buffer()).writeUtf8("\r\n--").writeUtf8(var2).readByteString();
   }

   private final long currentPartBytesRemaining(long var1) {
      this.source.require((long)this.crlfDashDashBoundary.size());
      long var3 = this.source.getBuffer().indexOf(this.crlfDashDashBoundary);
      if (var3 == -1L) {
         var1 = Math.min(var1, this.source.getBuffer().size() - (long)this.crlfDashDashBoundary.size() + 1L);
      } else {
         var1 = Math.min(var1, var3);
      }

      return var1;
   }

   public final String boundary() {
      return this.boundary;
   }

   public void close() throws IOException {
      if (!this.closed) {
         this.closed = true;
         this.currentPart = null;
         this.source.close();
      }
   }

   public final Part nextPart() throws IOException {
      if (this.closed ^ true) {
         if (this.noMoreParts) {
            return null;
         } else {
            if (this.partCount == 0 && this.source.rangeEquals(0L, this.dashDashBoundary)) {
               this.source.skip((long)this.dashDashBoundary.size());
            } else {
               while(true) {
                  long var3 = this.currentPartBytesRemaining(8192L);
                  if (var3 == 0L) {
                     this.source.skip((long)this.crlfDashDashBoundary.size());
                     break;
                  }

                  this.source.skip(var3);
               }
            }

            boolean var1 = false;

            while(true) {
               int var2;
               do {
                  var2 = this.source.select(afterBoundaryOptions);
                  if (var2 == -1) {
                     throw new ProtocolException("unexpected characters after boundary");
                  }

                  if (var2 == 0) {
                     ++this.partCount;
                     Headers var5 = (new HeadersReader(this.source)).readHeaders();
                     PartSource var6 = new PartSource(this);
                     this.currentPart = var6;
                     return new Part(var5, Okio.buffer((Source)var6));
                  }

                  if (var2 == 1) {
                     if (!var1) {
                        if (this.partCount != 0) {
                           this.noMoreParts = true;
                           return null;
                        }

                        throw new ProtocolException("expected at least 1 part");
                     }

                     throw new ProtocolException("unexpected characters after boundary");
                  }
               } while(var2 != 2 && var2 != 3);

               var1 = true;
            }
         }
      } else {
         throw new IllegalStateException("closed".toString());
      }
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"},
      d2 = {"Lokhttp3/MultipartReader$Companion;", "", "()V", "afterBoundaryOptions", "Lokio/Options;", "getAfterBoundaryOptions", "()Lokio/Options;", "okhttp"},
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

      public final Options getAfterBoundaryOptions() {
         return MultipartReader.afterBoundaryOptions;
      }
   }

   @Metadata(
      d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\t\u001a\u00020\nH\u0096\u0001R\u0013\u0010\u0004\u001a\u00020\u00058\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\b¨\u0006\u000b"},
      d2 = {"Lokhttp3/MultipartReader$Part;", "Ljava/io/Closeable;", "headers", "Lokhttp3/Headers;", "body", "Lokio/BufferedSource;", "(Lokhttp3/Headers;Lokio/BufferedSource;)V", "()Lokio/BufferedSource;", "()Lokhttp3/Headers;", "close", "", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Part implements Closeable {
      private final BufferedSource body;
      private final Headers headers;

      public Part(Headers var1, BufferedSource var2) {
         Intrinsics.checkNotNullParameter(var1, "headers");
         Intrinsics.checkNotNullParameter(var2, "body");
         super();
         this.headers = var1;
         this.body = var2;
      }

      public final BufferedSource body() {
         return this.body;
      }

      public void close() {
         this.body.close();
      }

      public final Headers headers() {
         return this.headers;
      }
   }

   @Metadata(
      d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\u0003\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"},
      d2 = {"Lokhttp3/MultipartReader$PartSource;", "Lokio/Source;", "(Lokhttp3/MultipartReader;)V", "timeout", "Lokio/Timeout;", "close", "", "read", "", "sink", "Lokio/Buffer;", "byteCount", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private final class PartSource implements Source {
      final MultipartReader this$0;
      private final Timeout timeout;

      public PartSource(MultipartReader var1) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         this.this$0 = var1;
         super();
         this.timeout = new Timeout();
      }

      public void close() {
         if (Intrinsics.areEqual(this.this$0.currentPart, this)) {
            this.this$0.currentPart = null;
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
            if (!Intrinsics.areEqual(this.this$0.currentPart, this)) {
               throw new IllegalStateException("closed".toString());
            } else {
               Timeout var10 = this.this$0.source.timeout();
               Timeout var9 = this.timeout;
               MultipartReader var11 = this.this$0;
               long var5 = var10.timeoutNanos();
               var10.timeout(Timeout.Companion.minTimeout(var9.timeoutNanos(), var10.timeoutNanos()), TimeUnit.NANOSECONDS);
               Throwable var32;
               Throwable var10000;
               boolean var10001;
               if (var10.hasDeadline()) {
                  long var7 = var10.deadlineNanoTime();
                  if (var9.hasDeadline()) {
                     var10.deadlineNanoTime(Math.min(var10.deadlineNanoTime(), var9.deadlineNanoTime()));
                  }

                  label432: {
                     label433: {
                        try {
                           var2 = var11.currentPartBytesRemaining(var2);
                        } catch (Throwable var29) {
                           var10000 = var29;
                           var10001 = false;
                           break label433;
                        }

                        if (var2 == 0L) {
                           var2 = -1L;
                           break label432;
                        }

                        label401:
                        try {
                           var2 = var11.source.read(var1, var2);
                           break label432;
                        } catch (Throwable var28) {
                           var10000 = var28;
                           var10001 = false;
                           break label401;
                        }
                     }

                     var32 = var10000;
                     var10.timeout(var5, TimeUnit.NANOSECONDS);
                     if (var9.hasDeadline()) {
                        var10.deadlineNanoTime(var7);
                     }

                     throw var32;
                  }

                  var10.timeout(var5, TimeUnit.NANOSECONDS);
                  if (var9.hasDeadline()) {
                     var10.deadlineNanoTime(var7);
                  }

                  return var2;
               } else {
                  if (var9.hasDeadline()) {
                     var10.deadlineNanoTime(var9.deadlineNanoTime());
                  }

                  label434: {
                     label435: {
                        try {
                           var2 = var11.currentPartBytesRemaining(var2);
                        } catch (Throwable var31) {
                           var10000 = var31;
                           var10001 = false;
                           break label435;
                        }

                        if (var2 == 0L) {
                           var2 = -1L;
                           break label434;
                        }

                        label415:
                        try {
                           var2 = var11.source.read(var1, var2);
                           break label434;
                        } catch (Throwable var30) {
                           var10000 = var30;
                           var10001 = false;
                           break label415;
                        }
                     }

                     var32 = var10000;
                     var10.timeout(var5, TimeUnit.NANOSECONDS);
                     if (var9.hasDeadline()) {
                        var10.clearDeadline();
                     }

                     throw var32;
                  }

                  var10.timeout(var5, TimeUnit.NANOSECONDS);
                  if (var9.hasDeadline()) {
                     var10.clearDeadline();
                  }

                  return var2;
               }
            }
         } else {
            throw new IllegalArgumentException(Intrinsics.stringPlus("byteCount < 0: ", var2).toString());
         }
      }

      public Timeout timeout() {
         return this.timeout;
      }
   }
}
