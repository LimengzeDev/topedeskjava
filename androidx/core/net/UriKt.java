package androidx.core.net;

import android.net.Uri;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0086\b\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0004H\u0086\b¨\u0006\u0005"},
   d2 = {"toFile", "Ljava/io/File;", "Landroid/net/Uri;", "toUri", "", "core-ktx_release"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class UriKt {
   public static final File toFile(Uri var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (Intrinsics.areEqual(var0.getScheme(), "file")) {
         String var1 = var0.getPath();
         if (var1 != null) {
            return new File(var1);
         } else {
            throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("Uri path is null: ", var0).toString()));
         }
      } else {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("Uri lacks 'file' scheme: ", var0).toString()));
      }
   }

   public static final Uri toUri(File var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Uri var1 = Uri.fromFile(var0);
      Intrinsics.checkNotNullExpressionValue(var1, "fromFile(this)");
      return var1;
   }

   public static final Uri toUri(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Uri var1 = Uri.parse(var0);
      Intrinsics.checkNotNullExpressionValue(var1, "parse(this)");
      return var1;
   }
}
