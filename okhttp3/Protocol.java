package okhttp3;

import java.io.IOException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"},
   d2 = {"Lokhttp3/Protocol;", "", "protocol", "", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "HTTP_1_0", "HTTP_1_1", "SPDY_3", "HTTP_2", "H2_PRIOR_KNOWLEDGE", "QUIC", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public enum Protocol {
   private static final Protocol[] $VALUES = $values();
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
   HTTP_1_0("http/1.0"),
   HTTP_1_1("http/1.1"),
   HTTP_2("h2"),
   QUIC("quic"),
   @Deprecated(
      message = "OkHttp has dropped support for SPDY. Prefer {@link #HTTP_2}."
   )
   SPDY_3("spdy/3.1");

   private final String protocol;

   // $FF: synthetic method
   private static final Protocol[] $values() {
      return new Protocol[]{HTTP_1_0, HTTP_1_1, SPDY_3, HTTP_2, H2_PRIOR_KNOWLEDGE, QUIC};
   }

   private Protocol(String var3) {
      this.protocol = var3;
   }

   @JvmStatic
   public static final Protocol get(String var0) throws IOException {
      return Companion.get(var0);
   }

   public String toString() {
      return this.protocol;
   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"},
      d2 = {"Lokhttp3/Protocol$Companion;", "", "()V", "get", "Lokhttp3/Protocol;", "protocol", "", "okhttp"},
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

      @JvmStatic
      public final Protocol get(String var1) throws IOException {
         Intrinsics.checkNotNullParameter(var1, "protocol");
         Protocol var2;
         if (Intrinsics.areEqual(var1, Protocol.HTTP_1_0.protocol)) {
            var2 = Protocol.HTTP_1_0;
         } else if (Intrinsics.areEqual(var1, Protocol.HTTP_1_1.protocol)) {
            var2 = Protocol.HTTP_1_1;
         } else if (Intrinsics.areEqual(var1, Protocol.H2_PRIOR_KNOWLEDGE.protocol)) {
            var2 = Protocol.H2_PRIOR_KNOWLEDGE;
         } else if (Intrinsics.areEqual(var1, Protocol.HTTP_2.protocol)) {
            var2 = Protocol.HTTP_2;
         } else if (Intrinsics.areEqual(var1, Protocol.SPDY_3.protocol)) {
            var2 = Protocol.SPDY_3;
         } else {
            if (!Intrinsics.areEqual(var1, Protocol.QUIC.protocol)) {
               throw new IOException(Intrinsics.stringPlus("Unexpected protocol: ", var1));
            }

            var2 = Protocol.QUIC;
         }

         return var2;
      }
   }
}
