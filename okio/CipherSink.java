package okio;

import java.io.IOException;
import javax.crypto.Cipher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0018\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0018H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"},
   d2 = {"Lokio/CipherSink;", "Lokio/Sink;", "sink", "Lokio/BufferedSink;", "cipher", "Ljavax/crypto/Cipher;", "(Lokio/BufferedSink;Ljavax/crypto/Cipher;)V", "blockSize", "", "getCipher", "()Ljavax/crypto/Cipher;", "closed", "", "close", "", "doFinal", "", "flush", "timeout", "Lokio/Timeout;", "update", "source", "Lokio/Buffer;", "remaining", "", "write", "byteCount", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class CipherSink implements Sink {
   private final int blockSize;
   private final Cipher cipher;
   private boolean closed;
   private final BufferedSink sink;

   public CipherSink(BufferedSink var1, Cipher var2) {
      Intrinsics.checkNotNullParameter(var1, "sink");
      Intrinsics.checkNotNullParameter(var2, "cipher");
      super();
      this.sink = var1;
      this.cipher = var2;
      int var3 = var2.getBlockSize();
      this.blockSize = var3;
      boolean var4;
      if (var3 > 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (!var4) {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("Block cipher required ", this.getCipher()).toString()));
      }
   }

   private final Throwable doFinal() {
      int var1 = this.cipher.getOutputSize(0);
      Object var2 = null;
      if (var1 == 0) {
         return null;
      } else {
         Buffer var3 = this.sink.getBuffer();
         Segment var4 = var3.writableSegment$okio(var1);

         label38:
         try {
            var1 = this.cipher.doFinal(var4.data, var4.limit);
            var4.limit += var1;
            var3.setSize$okio(var3.size() + (long)var1);
         } finally {
            break label38;
         }

         if (var4.pos == var4.limit) {
            var3.head = var4.pop();
            SegmentPool.recycle(var4);
         }

         return (Throwable)var2;
      }
   }

   private final int update(Buffer var1, long var2) {
      Segment var9 = var1.head;
      Intrinsics.checkNotNull(var9);
      int var4 = (int)Math.min(var2, (long)(var9.limit - var9.pos));
      Buffer var10 = this.sink.getBuffer();

      int var5;
      for(var5 = this.cipher.getOutputSize(var4); var5 > 8192; var5 = this.cipher.getOutputSize(var4)) {
         int var7 = this.blockSize;
         boolean var6;
         if (var4 > var7) {
            var6 = true;
         } else {
            var6 = false;
         }

         if (!var6) {
            StringBuilder var11 = new StringBuilder();
            var11.append("Unexpected output size ");
            var11.append(var5);
            var11.append(" for input size ");
            var11.append(var4);
            throw (Throwable)(new IllegalStateException(var11.toString().toString()));
         }

         var4 -= var7;
      }

      Segment var8 = var10.writableSegment$okio(var5);
      var5 = this.cipher.update(var9.data, var9.pos, var4, var8.data, var8.limit);
      var8.limit += var5;
      var10.setSize$okio(var10.size() + (long)var5);
      if (var8.pos == var8.limit) {
         var10.head = var8.pop();
         SegmentPool.recycle(var8);
      }

      this.sink.emitCompleteSegments();
      var1.setSize$okio(var1.size() - (long)var4);
      var9.pos += var4;
      if (var9.pos == var9.limit) {
         var1.head = var9.pop();
         SegmentPool.recycle(var9);
      }

      return var4;
   }

   public void close() throws IOException {
      if (!this.closed) {
         this.closed = true;
         Throwable var3 = this.doFinal();

         Throwable var1;
         label49: {
            try {
               this.sink.close();
            } catch (Throwable var5) {
               var1 = var3;
               if (var3 == null) {
                  var1 = var5;
               }
               break label49;
            }

            var1 = var3;
         }

         if (var1 != null) {
            throw var1;
         }
      }
   }

   public void flush() {
      this.sink.flush();
   }

   public final Cipher getCipher() {
      return this.cipher;
   }

   public Timeout timeout() {
      return this.sink.timeout();
   }

   public void write(Buffer var1, long var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "source");
      _UtilKt.checkOffsetAndCount(var1.size(), 0L, var2);
      if (!(this.closed ^ true)) {
         throw (Throwable)(new IllegalStateException("closed".toString()));
      } else {
         while(var2 > 0L) {
            var2 -= (long)this.update(var1, var2);
         }

      }
   }
}
