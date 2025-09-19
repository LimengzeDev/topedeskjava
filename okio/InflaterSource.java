package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0006\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\u0016\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fJ\u0006\u0010\u0014\u001a\u00020\u000bJ\b\u0010\u0015\u001a\u00020\rH\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"},
   d2 = {"Lokio/InflaterSource;", "Lokio/Source;", "source", "inflater", "Ljava/util/zip/Inflater;", "(Lokio/Source;Ljava/util/zip/Inflater;)V", "Lokio/BufferedSource;", "(Lokio/BufferedSource;Ljava/util/zip/Inflater;)V", "bufferBytesHeldByInflater", "", "closed", "", "close", "", "read", "", "sink", "Lokio/Buffer;", "byteCount", "readOrInflate", "refill", "releaseBytesAfterInflate", "timeout", "Lokio/Timeout;", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class InflaterSource implements Source {
   private int bufferBytesHeldByInflater;
   private boolean closed;
   private final Inflater inflater;
   private final BufferedSource source;

   public InflaterSource(BufferedSource var1, Inflater var2) {
      Intrinsics.checkNotNullParameter(var1, "source");
      Intrinsics.checkNotNullParameter(var2, "inflater");
      super();
      this.source = var1;
      this.inflater = var2;
   }

   public InflaterSource(Source var1, Inflater var2) {
      Intrinsics.checkNotNullParameter(var1, "source");
      Intrinsics.checkNotNullParameter(var2, "inflater");
      this(Okio.buffer(var1), var2);
   }

   private final void releaseBytesAfterInflate() {
      int var1 = this.bufferBytesHeldByInflater;
      if (var1 != 0) {
         var1 -= this.inflater.getRemaining();
         this.bufferBytesHeldByInflater -= var1;
         this.source.skip((long)var1);
      }
   }

   public void close() throws IOException {
      if (!this.closed) {
         this.inflater.end();
         this.closed = true;
         this.source.close();
      }
   }

   public long read(Buffer var1, long var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "sink");

      do {
         long var4 = this.readOrInflate(var1, var2);
         if (var4 > 0L) {
            return var4;
         }

         if (this.inflater.finished() || this.inflater.needsDictionary()) {
            return -1L;
         }
      } while(!this.source.exhausted());

      throw new EOFException("source exhausted prematurely");
   }

   public final long readOrInflate(Buffer var1, long var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "sink");
      long var15;
      int var5 = (var15 = var2 - 0L) == 0L ? 0 : (var15 < 0L ? -1 : 1);
      boolean var4;
      if (var5 >= 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         if (!(this.closed ^ true)) {
            throw (Throwable)(new IllegalStateException("closed".toString()));
         } else if (var5 == 0) {
            return 0L;
         } else {
            DataFormatException var10000;
            label48: {
               Segment var8;
               int var14;
               boolean var10001;
               try {
                  var8 = var1.writableSegment$okio(1);
                  var14 = (int)Math.min(var2, (long)(8192 - var8.limit));
                  this.refill();
                  var14 = this.inflater.inflate(var8.data, var8.limit, var14);
                  this.releaseBytesAfterInflate();
               } catch (DataFormatException var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label48;
               }

               if (var14 > 0) {
                  label58: {
                     try {
                        var8.limit += var14;
                        var2 = var1.size();
                     } catch (DataFormatException var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label58;
                     }

                     long var6 = (long)var14;

                     try {
                        var1.setSize$okio(var2 + var6);
                        return var6;
                     } catch (DataFormatException var9) {
                        var10000 = var9;
                        var10001 = false;
                     }
                  }
               } else {
                  try {
                     if (var8.pos == var8.limit) {
                        var1.head = var8.pop();
                        SegmentPool.recycle(var8);
                     }

                     return 0L;
                  } catch (DataFormatException var11) {
                     var10000 = var11;
                     var10001 = false;
                  }
               }
            }

            DataFormatException var13 = var10000;
            throw new IOException((Throwable)var13);
         }
      } else {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("byteCount < 0: ", var2).toString()));
      }
   }

   public final boolean refill() throws IOException {
      if (!this.inflater.needsInput()) {
         return false;
      } else if (this.source.exhausted()) {
         return true;
      } else {
         Segment var1 = this.source.getBuffer().head;
         Intrinsics.checkNotNull(var1);
         this.bufferBytesHeldByInflater = var1.limit - var1.pos;
         this.inflater.setInput(var1.data, var1.pos, this.bufferBytesHeldByInflater);
         return false;
      }
   }

   public Timeout timeout() {
      return this.source.timeout();
   }
}
