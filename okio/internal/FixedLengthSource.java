package okio.internal;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.ForwardingSource;
import okio.Source;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0016J\u0014\u0010\u000e\u001a\u00020\u000f*\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0002R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"},
   d2 = {"Lokio/internal/FixedLengthSource;", "Lokio/ForwardingSource;", "delegate", "Lokio/Source;", "size", "", "truncate", "", "(Lokio/Source;JZ)V", "bytesReceived", "read", "sink", "Lokio/Buffer;", "byteCount", "truncateToSize", "", "newSize", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class FixedLengthSource extends ForwardingSource {
   private long bytesReceived;
   private final long size;
   private final boolean truncate;

   public FixedLengthSource(Source var1, long var2, boolean var4) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      super(var1);
      this.size = var2;
      this.truncate = var4;
   }

   private final void truncateToSize(Buffer var1, long var2) {
      Buffer var4 = new Buffer();
      var4.writeAll((Source)var1);
      var1.write(var4, var2);
      var4.clear();
   }

   public long read(Buffer var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "sink");
      long var9 = this.bytesReceived;
      long var7 = this.size;
      long var5;
      if (var9 > var7) {
         var5 = 0L;
      } else {
         var5 = var2;
         if (this.truncate) {
            var5 = var7 - var9;
            if (var5 == 0L) {
               return -1L;
            }

            var5 = Math.min(var2, var5);
         }
      }

      var2 = super.read(var1, var5);
      long var12;
      int var4 = (var12 = var2 - -1L) == 0L ? 0 : (var12 < 0L ? -1 : 1);
      if (var4 != 0) {
         this.bytesReceived += var2;
      }

      var5 = this.bytesReceived;
      var7 = this.size;
      if ((var5 >= var7 || var4 != 0) && var5 <= var7) {
         return var2;
      } else {
         if (var2 > 0L && var5 > var7) {
            this.truncateToSize(var1, var1.size() - (this.bytesReceived - this.size));
         }

         StringBuilder var11 = new StringBuilder();
         var11.append("expected ");
         var11.append(this.size);
         var11.append(" bytes but got ");
         var11.append(this.bytesReceived);
         throw new IOException(var11.toString());
      }
   }
}
