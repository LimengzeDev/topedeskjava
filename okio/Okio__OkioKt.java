package okio;

import java.io.Closeable;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

// $FF: synthetic class
@Metadata(
   d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\b\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0001\u001a\n\u0010\u0003\u001a\u00020\u0005*\u00020\u0006\u001aA\u0010\u0007\u001a\u0002H\b\"\u0010\b\u0000\u0010\t*\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b\"\u0004\b\u0001\u0010\b*\u0002H\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u0002H\b0\rH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u000e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"},
   d2 = {"blackholeSink", "Lokio/Sink;", "blackhole", "buffer", "Lokio/BufferedSink;", "Lokio/BufferedSource;", "Lokio/Source;", "use", "R", "T", "Ljava/io/Closeable;", "Lokio/Closeable;", "block", "Lkotlin/Function1;", "(Ljava/io/Closeable;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "okio"},
   k = 5,
   mv = {1, 5, 1},
   xi = 48,
   xs = "okio/Okio"
)
final class Okio__OkioKt {
   public static final Sink blackhole() {
      return (Sink)(new BlackholeSink());
   }

   public static final BufferedSink buffer(Sink var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return (BufferedSink)(new RealBufferedSink(var0));
   }

   public static final BufferedSource buffer(Source var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return (BufferedSource)(new RealBufferedSource(var0));
   }

   public static final <T extends Closeable, R> R use(T var0, Function1<? super T, ? extends R> var1) {
      Intrinsics.checkNotNullParameter(var1, "block");
      Object var2 = null;

      Object var3;
      try {
         var3 = var1.invoke(var0);
      } finally {
         ;
      }

      Throwable var10 = (Throwable)var2;
      if (var0 != null) {
         label90:
         try {
            var0.close();
         } catch (Throwable var9) {
            if (var2 == null) {
               var10 = var9;
            } else {
               ExceptionsKt.addSuppressed((Throwable)var2, var9);
            }
            break label90;
         }
      }

      if (var10 == null) {
         Intrinsics.checkNotNull(var3);
         return var3;
      } else {
         throw var10;
      }
   }
}
