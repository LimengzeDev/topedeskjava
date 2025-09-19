package okhttp3;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\r\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u0006R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0005j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"},
   d2 = {"Lokhttp3/TlsVersion;", "", "javaName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "()Ljava/lang/String;", "-deprecated_javaName", "TLS_1_3", "TLS_1_2", "TLS_1_1", "TLS_1_0", "SSL_3_0", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public enum TlsVersion {
   private static final TlsVersion[] $VALUES = $values();
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   SSL_3_0("SSLv3"),
   TLS_1_0("TLSv1"),
   TLS_1_1("TLSv1.1"),
   TLS_1_2("TLSv1.2"),
   TLS_1_3("TLSv1.3");

   private final String javaName;

   // $FF: synthetic method
   private static final TlsVersion[] $values() {
      return new TlsVersion[]{TLS_1_3, TLS_1_2, TLS_1_1, TLS_1_0, SSL_3_0};
   }

   private TlsVersion(String var3) {
      this.javaName = var3;
   }

   @JvmStatic
   public static final TlsVersion forJavaName(String var0) {
      return Companion.forJavaName(var0);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "javaName",
   imports = {}
)
   )
   public final String _deprecated_javaName/* $FF was: -deprecated_javaName*/() {
      return this.javaName;
   }

   public final String javaName() {
      return this.javaName;
   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"},
      d2 = {"Lokhttp3/TlsVersion$Companion;", "", "()V", "forJavaName", "Lokhttp3/TlsVersion;", "javaName", "", "okhttp"},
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
      public final TlsVersion forJavaName(String var1) {
         Intrinsics.checkNotNullParameter(var1, "javaName");
         int var2 = var1.hashCode();
         TlsVersion var3;
         if (var2 != 79201641) {
            if (var2 != 79923350) {
               switch (var2) {
                  case -503070503:
                     if (!var1.equals("TLSv1.1")) {
                        throw new IllegalArgumentException(Intrinsics.stringPlus("Unexpected TLS version: ", var1));
                     }

                     var3 = TlsVersion.TLS_1_1;
                     break;
                  case -503070502:
                     if (!var1.equals("TLSv1.2")) {
                        throw new IllegalArgumentException(Intrinsics.stringPlus("Unexpected TLS version: ", var1));
                     }

                     var3 = TlsVersion.TLS_1_2;
                     break;
                  case -503070501:
                     if (var1.equals("TLSv1.3")) {
                        var3 = TlsVersion.TLS_1_3;
                        break;
                     }

                     throw new IllegalArgumentException(Intrinsics.stringPlus("Unexpected TLS version: ", var1));
                  default:
                     throw new IllegalArgumentException(Intrinsics.stringPlus("Unexpected TLS version: ", var1));
               }
            } else {
               if (!var1.equals("TLSv1")) {
                  throw new IllegalArgumentException(Intrinsics.stringPlus("Unexpected TLS version: ", var1));
               }

               var3 = TlsVersion.TLS_1_0;
            }
         } else {
            if (!var1.equals("SSLv3")) {
               throw new IllegalArgumentException(Intrinsics.stringPlus("Unexpected TLS version: ", var1));
            }

            var3 = TlsVersion.SSL_3_0;
         }

         return var3;
      }
   }
}
