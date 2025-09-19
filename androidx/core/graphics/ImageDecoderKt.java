package androidx.core.graphics;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aU\u0010\u0000\u001a\u00020\u0001*\u00020\u00022C\b\u0004\u0010\u0003\u001a=\u0012\u0004\u0012\u00020\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\u0002\b\fH\u0087\bø\u0001\u0000\u001aU\u0010\r\u001a\u00020\u000e*\u00020\u00022C\b\u0004\u0010\u0003\u001a=\u0012\u0004\u0012\u00020\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\u0002\b\fH\u0087\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"},
   d2 = {"decodeBitmap", "Landroid/graphics/Bitmap;", "Landroid/graphics/ImageDecoder$Source;", "action", "Lkotlin/Function3;", "Landroid/graphics/ImageDecoder;", "Landroid/graphics/ImageDecoder$ImageInfo;", "Lkotlin/ParameterName;", "name", "info", "source", "", "Lkotlin/ExtensionFunctionType;", "decodeDrawable", "Landroid/graphics/drawable/Drawable;", "core-ktx_release"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class ImageDecoderKt {
   public static final Bitmap decodeBitmap(ImageDecoder.Source var0, Function3<? super ImageDecoder, ? super ImageDecoder.ImageInfo, ? super ImageDecoder.Source, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "action");
      Bitmap var2 = ImageDecoder.decodeBitmap(var0, (ImageDecoder.OnHeaderDecodedListener)(new ImageDecoder.OnHeaderDecodedListener(var1) {
         final Function3<ImageDecoder, ImageDecoder.ImageInfo, ImageDecoder.Source, Unit> $action;

         public {
            this.$action = var1;
         }

         public final void onHeaderDecoded(ImageDecoder var1, ImageDecoder.ImageInfo var2, ImageDecoder.Source var3) {
            Intrinsics.checkNotNullParameter(var1, "decoder");
            Intrinsics.checkNotNullParameter(var2, "info");
            Intrinsics.checkNotNullParameter(var3, "source");
            this.$action.invoke(var1, var2, var3);
         }
      }));
      Intrinsics.checkNotNullExpressionValue(var2, "crossinline action: Imag…ction(info, source)\n    }");
      return var2;
   }

   public static final Drawable decodeDrawable(ImageDecoder.Source var0, Function3<? super ImageDecoder, ? super ImageDecoder.ImageInfo, ? super ImageDecoder.Source, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "action");
      Drawable var2 = ImageDecoder.decodeDrawable(var0, (ImageDecoder.OnHeaderDecodedListener)(new ImageDecoder.OnHeaderDecodedListener(var1) {
         final Function3<ImageDecoder, ImageDecoder.ImageInfo, ImageDecoder.Source, Unit> $action;

         public {
            this.$action = var1;
         }

         public final void onHeaderDecoded(ImageDecoder var1, ImageDecoder.ImageInfo var2, ImageDecoder.Source var3) {
            Intrinsics.checkNotNullParameter(var1, "decoder");
            Intrinsics.checkNotNullParameter(var2, "info");
            Intrinsics.checkNotNullParameter(var3, "source");
            this.$action.invoke(var1, var2, var3);
         }
      }));
      Intrinsics.checkNotNullExpressionValue(var2, "crossinline action: Imag…ction(info, source)\n    }");
      return var2;
   }
}
