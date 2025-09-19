package okhttp3.internal.http1;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okio.BufferedSource;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"},
   d2 = {"Lokhttp3/internal/http1/HeadersReader;", "", "source", "Lokio/BufferedSource;", "(Lokio/BufferedSource;)V", "headerLimit", "", "getSource", "()Lokio/BufferedSource;", "readHeaders", "Lokhttp3/Headers;", "readLine", "", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class HeadersReader {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final int HEADER_LIMIT = 262144;
   private long headerLimit;
   private final BufferedSource source;

   public HeadersReader(BufferedSource var1) {
      Intrinsics.checkNotNullParameter(var1, "source");
      super();
      this.source = var1;
      this.headerLimit = 262144L;
   }

   public final BufferedSource getSource() {
      return this.source;
   }

   public final Headers readHeaders() {
      Headers.Builder var2 = new Headers.Builder();

      while(true) {
         String var3 = this.readLine();
         boolean var1;
         if (((CharSequence)var3).length() == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            return var2.build();
         }

         var2.addLenient$okhttp(var3);
      }
   }

   public final String readLine() {
      String var1 = this.source.readUtf8LineStrict(this.headerLimit);
      this.headerLimit -= (long)var1.length();
      return var1;
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"},
      d2 = {"Lokhttp3/internal/http1/HeadersReader$Companion;", "", "()V", "HEADER_LIMIT", "", "okhttp"},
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
