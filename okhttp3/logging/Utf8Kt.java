package okhttp3.logging;

import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import okio.Buffer;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"},
   d2 = {"isProbablyUtf8", "", "Lokio/Buffer;", "okhttp-logging-interceptor"},
   k = 2,
   mv = {1, 4, 0}
)
public final class Utf8Kt {
   public static final boolean isProbablyUtf8(Buffer var0) {
      Intrinsics.checkNotNullParameter(var0, "$this$isProbablyUtf8");

      boolean var10001;
      Buffer var4;
      try {
         var4 = new Buffer();
         var0.copyTo(var4, 0L, RangesKt.coerceAtMost(var0.size(), 64L));
      } catch (EOFException var7) {
         var10001 = false;
         return false;
      }

      int var1 = 0;

      while(true) {
         if (var1 >= 16) {
            return true;
         }

         try {
            if (var4.exhausted()) {
               return true;
            }
         } catch (EOFException var5) {
            var10001 = false;
            break;
         }

         label35: {
            boolean var3;
            try {
               int var2 = var4.readUtf8CodePoint();
               if (!Character.isISOControl(var2)) {
                  break label35;
               }

               var3 = Character.isWhitespace(var2);
            } catch (EOFException var6) {
               var10001 = false;
               break;
            }

            if (!var3) {
               return false;
            }
         }

         ++var1;
      }

      return false;
   }
}
