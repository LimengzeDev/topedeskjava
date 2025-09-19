package okio;

import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"},
   d2 = {"Lokio/OutputStreamSink;", "Lokio/Sink;", "out", "Ljava/io/OutputStream;", "timeout", "Lokio/Timeout;", "(Ljava/io/OutputStream;Lokio/Timeout;)V", "close", "", "flush", "toString", "", "write", "source", "Lokio/Buffer;", "byteCount", "", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
final class OutputStreamSink implements Sink {
   private final OutputStream out;
   private final Timeout timeout;

   public OutputStreamSink(OutputStream var1, Timeout var2) {
      Intrinsics.checkNotNullParameter(var1, "out");
      Intrinsics.checkNotNullParameter(var2, "timeout");
      super();
      this.out = var1;
      this.timeout = var2;
   }

   public void close() {
      this.out.close();
   }

   public void flush() {
      this.out.flush();
   }

   public Timeout timeout() {
      return this.timeout;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("sink(");
      var1.append(this.out);
      var1.append(')');
      return var1.toString();
   }

   public void write(Buffer var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "source");
      _UtilKt.checkOffsetAndCount(var1.size(), 0L, var2);

      while(var2 > 0L) {
         this.timeout.throwIfReached();
         Segment var9 = var1.head;
         Intrinsics.checkNotNull(var9);
         int var4 = (int)Math.min(var2, (long)(var9.limit - var9.pos));
         this.out.write(var9.data, var9.pos, var4);
         var9.pos += var4;
         long var7 = (long)var4;
         long var5 = var2 - var7;
         var1.setSize$okio(var1.size() - var7);
         var2 = var5;
         if (var9.pos == var9.limit) {
            var1.head = var9.pop();
            SegmentPool.recycle(var9);
            var2 = var5;
         }
      }

   }
}
