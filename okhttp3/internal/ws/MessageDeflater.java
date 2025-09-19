package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.ByteString;
import okio.DeflaterSink;
import okio.Sink;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0016J\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006J\u0014\u0010\u000f\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"},
   d2 = {"Lokhttp3/internal/ws/MessageDeflater;", "Ljava/io/Closeable;", "noContextTakeover", "", "(Z)V", "deflatedBytes", "Lokio/Buffer;", "deflater", "Ljava/util/zip/Deflater;", "deflaterSink", "Lokio/DeflaterSink;", "close", "", "deflate", "buffer", "endsWith", "suffix", "Lokio/ByteString;", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class MessageDeflater implements Closeable {
   private final Buffer deflatedBytes;
   private final Deflater deflater;
   private final DeflaterSink deflaterSink;
   private final boolean noContextTakeover;

   public MessageDeflater(boolean var1) {
      this.noContextTakeover = var1;
      Buffer var2 = new Buffer();
      this.deflatedBytes = var2;
      Deflater var3 = new Deflater(-1, true);
      this.deflater = var3;
      this.deflaterSink = new DeflaterSink((Sink)var2, var3);
   }

   private final boolean endsWith(Buffer var1, ByteString var2) {
      return var1.rangeEquals(var1.size() - (long)var2.size(), var2);
   }

   public void close() throws IOException {
      this.deflaterSink.close();
   }

   public final void deflate(Buffer var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "buffer");
      boolean var2;
      if (this.deflatedBytes.size() == 0L) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         if (this.noContextTakeover) {
            this.deflater.reset();
         }

         this.deflaterSink.write(var1, var1.size());
         this.deflaterSink.flush();
         if (this.endsWith(this.deflatedBytes, MessageDeflaterKt.access$getEMPTY_DEFLATE_BLOCK$p())) {
            long var3 = this.deflatedBytes.size();
            long var5 = (long)4;
            Closeable var7 = (Closeable)Buffer.readAndWriteUnsafe$default(this.deflatedBytes, (Buffer.UnsafeCursor)null, 1, (Object)null);

            try {
               ((Buffer.UnsafeCursor)var7).resizeBuffer(var3 - var5);
            } catch (Throwable var14) {
               Throwable var8 = var14;

               try {
                  throw var8;
               } finally {
                  CloseableKt.closeFinally(var7, var14);
               }
            }

            CloseableKt.closeFinally(var7, (Throwable)null);
         } else {
            this.deflatedBytes.writeByte(0);
         }

         Buffer var15 = this.deflatedBytes;
         var1.write(var15, var15.size());
      } else {
         throw new IllegalArgumentException("Failed requirement.".toString());
      }
   }
}
