package com.tpln.view.binding;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.databinding.BindingAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0007\u001a-\u0010\u0005\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0006*\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0002\u0010\u000b\u001a4\u0010\f\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\nH\u0007\u001a5\u0010\u0011\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0006*\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0002\u0010\u0012¨\u0006\u0013"},
   d2 = {"bindGif", "", "Landroid/widget/ImageView;", "gif", "Landroid/graphics/drawable/Drawable;", "bindImageUrl", "T", "imageUrl", "", "radius", "", "(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;)V", "bindImageUrlBothSides", "leftRadius", "", "rightRadius", "placeHolderId", "bindImageUrlRightRadius", "(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Integer;)V", "view_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class ImageViewKt {
   @BindingAdapter({"gif"})
   public static final void bindGif(ImageView var0, Drawable var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "gif");
      com.tpln.core.exts.ImageViewKt.showGifImage(var0, var1);
   }

   @BindingAdapter(
      requireAll = false,
      value = {"imageUrl", "radius"}
   )
   public static final <T> void bindImageUrl(ImageView var0, String var1, Integer var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var1 != null) {
         if (var2 != null) {
            Number var3 = (Number)var2;
            var3.intValue();
            com.tpln.core.exts.ImageViewKt.showRadiusImage(var0, var1, (int)var0.getResources().getDimension(var2));
            var3.intValue();
         } else {
            com.tpln.core.exts.ImageViewKt.showImage(var0, var1);
         }
      }

   }

   @BindingAdapter(
      requireAll = false,
      value = {"imageUrl", "leftRadius", "rightRadius", "placeHolderId"}
   )
   public static final void bindImageUrlBothSides(ImageView var0, String var1, float var2, float var3, int var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      com.tpln.core.exts.ImageViewKt.showBothSidesRadius(var0, var0, var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static void bindImageUrlBothSides$default(ImageView var0, String var1, float var2, float var3, int var4, int var5, Object var6) {
      if ((var5 & 2) != 0) {
         var2 = 0.0F;
      }

      if ((var5 & 4) != 0) {
         var3 = 0.0F;
      }

      if ((var5 & 8) != 0) {
         var4 = 0;
      }

      bindImageUrlBothSides(var0, var1, var2, var3, var4);
   }

   @BindingAdapter(
      requireAll = false,
      value = {"imageUrl", "radius", "placeHolderId"}
   )
   public static final <T> void bindImageUrlRightRadius(ImageView var0, String var1, Float var2, Integer var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var1 != null) {
         if (var2 != null) {
            Number var5 = (Number)var2;
            var5.floatValue();
            if (var3 != null) {
               Number var6 = (Number)var3;
               int var4 = var6.intValue();
               com.tpln.core.exts.ImageViewKt.showRadiusImageRight(var0, var1, (int)var2, var4);
               var6.intValue();
            } else {
               com.tpln.core.exts.ImageViewKt.showRadiusImage(var0, var1, (int)var2);
            }

            var5.floatValue();
         } else {
            com.tpln.core.exts.ImageViewKt.showImage(var0, var1);
         }
      }

   }
}
