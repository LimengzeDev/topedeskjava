package androidx.core.graphics.drawable;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Bitmap.Config;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a*\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0003\u0010\u0003\u001a\u00020\u00042\b\b\u0003\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u001a2\u0010\b\u001a\u00020\t*\u00020\u00022\b\b\u0003\u0010\n\u001a\u00020\u00042\b\b\u0003\u0010\u000b\u001a\u00020\u00042\b\b\u0003\u0010\f\u001a\u00020\u00042\b\b\u0003\u0010\r\u001a\u00020\u0004¨\u0006\u000e"},
   d2 = {"toBitmap", "Landroid/graphics/Bitmap;", "Landroid/graphics/drawable/Drawable;", "width", "", "height", "config", "Landroid/graphics/Bitmap$Config;", "updateBounds", "", "left", "top", "right", "bottom", "core-ktx_release"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class DrawableKt {
   public static final Bitmap toBitmap(Drawable var0, int var1, int var2, Bitmap.Config var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (!(var0 instanceof BitmapDrawable) || var3 != null && ((BitmapDrawable)var0).getBitmap().getConfig() != var3) {
         Rect var8 = var0.getBounds();
         Intrinsics.checkNotNullExpressionValue(var8, "bounds");
         int var6 = var8.left;
         int var4 = var8.top;
         int var5 = var8.right;
         int var7 = var8.bottom;
         Bitmap.Config var12 = var3;
         if (var3 == null) {
            var12 = Config.ARGB_8888;
         }

         Bitmap var11 = Bitmap.createBitmap(var1, var2, var12);
         var0.setBounds(0, 0, var1, var2);
         var0.draw(new Canvas(var11));
         var0.setBounds(var6, var4, var5, var7);
         Intrinsics.checkNotNullExpressionValue(var11, "bitmap");
         return var11;
      } else {
         BitmapDrawable var9 = (BitmapDrawable)var0;
         Bitmap var10;
         if (var1 == var9.getBitmap().getWidth() && var2 == var9.getBitmap().getHeight()) {
            var10 = var9.getBitmap();
            Intrinsics.checkNotNullExpressionValue(var10, "bitmap");
            return var10;
         } else {
            var10 = Bitmap.createScaledBitmap(var9.getBitmap(), var1, var2, true);
            Intrinsics.checkNotNullExpressionValue(var10, "createScaledBitmap(bitmap, width, height, true)");
            return var10;
         }
      }
   }

   // $FF: synthetic method
   public static Bitmap toBitmap$default(Drawable var0, int var1, int var2, Bitmap.Config var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.getIntrinsicWidth();
      }

      if ((var4 & 2) != 0) {
         var2 = var0.getIntrinsicHeight();
      }

      if ((var4 & 4) != 0) {
         var3 = null;
      }

      return toBitmap(var0, var1, var2, var3);
   }

   public static final void updateBounds(Drawable var0, int var1, int var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.setBounds(var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static void updateBounds$default(Drawable var0, int var1, int var2, int var3, int var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.getBounds().left;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.getBounds().top;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.getBounds().right;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.getBounds().bottom;
      }

      updateBounds(var0, var1, var2, var3, var4);
   }
}
