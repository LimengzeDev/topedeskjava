package okio;

import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0006\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\tH\u0003J\r\u0010\u000e\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u000fJ\b\u0010\u0010\u001a\u00020\u000bH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"},
   d2 = {"Lokio/DeflaterSink;", "Lokio/Sink;", "sink", "deflater", "Ljava/util/zip/Deflater;", "(Lokio/Sink;Ljava/util/zip/Deflater;)V", "Lokio/BufferedSink;", "(Lokio/BufferedSink;Ljava/util/zip/Deflater;)V", "closed", "", "close", "", "deflate", "syncFlush", "finishDeflate", "finishDeflate$okio", "flush", "timeout", "Lokio/Timeout;", "toString", "", "write", "source", "Lokio/Buffer;", "byteCount", "", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class DeflaterSink implements Sink {
   private boolean closed;
   private final Deflater deflater;
   private final BufferedSink sink;

   public DeflaterSink(BufferedSink var1, Deflater var2) {
      Intrinsics.checkNotNullParameter(var1, "sink");
      Intrinsics.checkNotNullParameter(var2, "deflater");
      super();
      this.sink = var1;
      this.deflater = var2;
   }

   public DeflaterSink(Sink var1, Deflater var2) {
      Intrinsics.checkNotNullParameter(var1, "sink");
      Intrinsics.checkNotNullParameter(var2, "deflater");
      this(Okio.buffer(var1), var2);
   }

   private final void deflate(boolean var1) {
      Buffer var4 = this.sink.getBuffer();

      while(true) {
         Segment var3 = var4.writableSegment$okio(1);
         int var2;
         if (var1) {
            var2 = this.deflater.deflate(var3.data, var3.limit, 8192 - var3.limit, 2);
         } else {
            var2 = this.deflater.deflate(var3.data, var3.limit, 8192 - var3.limit);
         }

         if (var2 > 0) {
            var3.limit += var2;
            var4.setSize$okio(var4.size() + (long)var2);
            this.sink.emitCompleteSegments();
         } else if (this.deflater.needsInput()) {
            if (var3.pos == var3.limit) {
               var4.head = var3.pop();
               SegmentPool.recycle(var3);
            }

            return;
         }
      }
   }

   public void close() throws IOException {
      if (!this.closed) {
         Throwable var2 = null;

         label168:
         try {
            this.finishDeflate$okio();
         } finally {
            break label168;
         }

         Throwable var1;
         label165: {
            try {
               this.deflater.end();
            } catch (Throwable var14) {
               var1 = var2;
               if (var2 == null) {
                  var1 = var14;
               }
               break label165;
            }

            var1 = var2;
         }

         label158: {
            try {
               this.sink.close();
            } catch (Throwable var13) {
               var2 = var1;
               if (var1 == null) {
                  var2 = var13;
               }
               break label158;
            }

            var2 = var1;
         }

         this.closed = true;
         if (var2 != null) {
            throw var2;
         }
      }
   }

   public final void finishDeflate$okio() {
      this.deflater.finish();
      this.deflate(false);
   }

   public void flush() throws IOException {
      this.deflate(true);
      this.sink.flush();
   }

   public Timeout timeout() {
      return this.sink.timeout();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DeflaterSink(");
      var1.append(this.sink);
      var1.append(')');
      return var1.toString();
   }

   public void write(Buffer var1, long var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "source");
      _UtilKt.checkOffsetAndCount(var1.size(), 0L, var2);

      long var7;
      for(; var2 > 0L; var2 -= var7) {
         Segment var9 = var1.head;
         Intrinsics.checkNotNull(var9);
         int var4 = (int)Math.min(var2, (long)(var9.limit - var9.pos));
         this.deflater.setInput(var9.data, var9.pos, var4);
         this.deflate(false);
         long var5 = var1.size();
         var7 = (long)var4;
         var1.setSize$okio(var5 - var7);
         var9.pos += var4;
         if (var9.pos == var9.limit) {
            var1.head = var9.pop();
            SegmentPool.recycle(var9);
         }
      }

   }
}
