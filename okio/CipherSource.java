package okio;

import java.io.IOException;
import javax.crypto.Cipher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0011H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"},
   d2 = {"Lokio/CipherSource;", "Lokio/Source;", "source", "Lokio/BufferedSource;", "cipher", "Ljavax/crypto/Cipher;", "(Lokio/BufferedSource;Ljavax/crypto/Cipher;)V", "blockSize", "", "buffer", "Lokio/Buffer;", "getCipher", "()Ljavax/crypto/Cipher;", "closed", "", "final", "close", "", "doFinal", "read", "", "sink", "byteCount", "refill", "timeout", "Lokio/Timeout;", "update", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class CipherSource implements Source {
   private final int blockSize;
   private final Buffer buffer;
   private final Cipher cipher;
   private boolean closed;
   private boolean final;
   private final BufferedSource source;

   public CipherSource(BufferedSource var1, Cipher var2) {
      Intrinsics.checkNotNullParameter(var1, "source");
      Intrinsics.checkNotNullParameter(var2, "cipher");
      super();
      this.source = var1;
      this.cipher = var2;
      int var3 = var2.getBlockSize();
      this.blockSize = var3;
      this.buffer = new Buffer();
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

   private final void doFinal() {
      int var1 = this.cipher.getOutputSize(0);
      if (var1 != 0) {
         Segment var2 = this.buffer.writableSegment$okio(var1);
         var1 = this.cipher.doFinal(var2.data, var2.pos);
         var2.limit += var1;
         Buffer var3 = this.buffer;
         var3.setSize$okio(var3.size() + (long)var1);
         if (var2.pos == var2.limit) {
            this.buffer.head = var2.pop();
            SegmentPool.recycle(var2);
         }

      }
   }

   private final void refill() {
      while(true) {
         if (this.buffer.size() == 0L) {
            if (!this.source.exhausted()) {
               this.update();
               continue;
            }

            this.final = true;
            this.doFinal();
         }

         return;
      }
   }

   private final void update() {
      Segment var6 = this.source.getBuffer().head;
      Intrinsics.checkNotNull(var6);
      int var1 = var6.limit - var6.pos;

      int var2;
      for(var2 = this.cipher.getOutputSize(var1); var2 > 8192; var2 = this.cipher.getOutputSize(var1)) {
         int var4 = this.blockSize;
         boolean var3;
         if (var1 > var4) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (!var3) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Unexpected output size ");
            var5.append(var2);
            var5.append(" for input size ");
            var5.append(var1);
            throw (Throwable)(new IllegalStateException(var5.toString().toString()));
         }

         var1 -= var4;
      }

      Segment var7 = this.buffer.writableSegment$okio(var2);
      var2 = this.cipher.update(var6.data, var6.pos, var1, var7.data, var7.pos);
      this.source.skip((long)var1);
      var7.limit += var2;
      Buffer var8 = this.buffer;
      var8.setSize$okio(var8.size() + (long)var2);
      if (var7.pos == var7.limit) {
         this.buffer.head = var7.pop();
         SegmentPool.recycle(var7);
      }

   }

   public void close() throws IOException {
      this.closed = true;
      this.source.close();
   }

   public final Cipher getCipher() {
      return this.cipher;
   }

   public long read(Buffer var1, long var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "sink");
      long var6;
      int var5 = (var6 = var2 - 0L) == 0L ? 0 : (var6 < 0L ? -1 : 1);
      boolean var4;
      if (var5 >= 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         if (true ^ this.closed) {
            if (var5 == 0) {
               return 0L;
            } else if (this.final) {
               return this.buffer.read(var1, var2);
            } else {
               this.refill();
               return this.buffer.read(var1, var2);
            }
         } else {
            throw (Throwable)(new IllegalStateException("closed".toString()));
         }
      } else {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("byteCount < 0: ", var2).toString()));
      }
   }

   public Timeout timeout() {
      return this.source.timeout();
   }
}
