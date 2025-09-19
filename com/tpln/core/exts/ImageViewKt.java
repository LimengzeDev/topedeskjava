package com.tpln.core.exts;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.GlideHelper;
import com.tpln.core.utils.L;
import com.tpln.core.utils.glidetransform.RoundDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a4\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n\u001a\u0014\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0012\u0010\f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\r\u001a\u00020\u000e\u001a\u0012\u0010\f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\r\u001a\u00020\n\u001a\u001c\u0010\f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\n\u001a\u0014\u0010\f\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0012\u0010\u0010\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\r\u001a\u00020\n\u001a\u0012\u0010\u0011\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\n\u001a\u0014\u0010\u0011\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0014\u0010\u0013\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u001a\u0010\u0014\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\n\u001a8\u0010\u0014\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\u0017\u001a$\u0010\u0019\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n\u001a\u001e\u0010\u001a\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0015\u001a\u00020\n\u001a4\u0010\u001b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d\u001a\u001e\u0010\u001e\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\n¨\u0006\u001f"},
   d2 = {"showBothSidesRadius", "", "Landroid/widget/ImageView;", "target", "url", "", "leftRadius", "", "rightRadius", "placeHolderId", "", "showCircleImage", "showGifImage", "gif", "Landroid/graphics/drawable/Drawable;", "count", "showGifImageCircle", "showImage", "resId", "showNoCache", "showRadiusImage", "radius", "listener", "Lkotlin/Function1;", "", "showRadiusImageRight", "showRadiusNoCache", "showSpecifyRound", "direction", "Lcom/tpln/core/utils/glidetransform/RoundDirection;", "showUrl", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class ImageViewKt {
   public static final void showBothSidesRadius(ImageView var0, ImageView var1, String var2, float var3, float var4, int var5) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "target");
      GlideHelper.INSTANCE.showSpecifyRoundImageViewByBothSides(var1, var2, var3, var4, var5);
   }

   public static final void showCircleImage(ImageView var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var1 != null) {
         GlideHelper.INSTANCE.showCircleImageView(var0, var1);
      }

   }

   public static final void showGifImage(ImageView var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      GlideHelper.playGifImageView$default(GlideHelper.INSTANCE, var0, var1, (Integer)null, 4, (Object)null);
   }

   public static final void showGifImage(ImageView var0, int var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      GlideHelper.INSTANCE.playGifImageView(var0, var1, var2);
   }

   public static final void showGifImage(ImageView var0, Drawable var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "gif");
      GlideHelper.playGifImageView$default(GlideHelper.INSTANCE, var0, var1, (Integer)null, 4, (Object)null);
   }

   public static final void showGifImage(ImageView var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      GlideHelper.INSTANCE.showGif(var0, var1);
   }

   // $FF: synthetic method
   public static void showGifImage$default(ImageView var0, int var1, int var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = 1;
      }

      showGifImage(var0, var1, var2);
   }

   public static final void showGifImageCircle(ImageView var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      GlideHelper.INSTANCE.playGifImageViewCircle(var0, var1);
   }

   public static final void showImage(ImageView var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (Intrinsics.areEqual(AppManagerKt.isPlugin(), true)) {
         L.i("当前是插件");
         Drawable var2 = ContextCompat.getDrawable(var0.getContext(), var1);
         ((RequestBuilder)Glide.with(var0.getContext()).load(var2).diskCacheStrategy(DiskCacheStrategy.NONE)).into(var0);
      } else {
         ((RequestBuilder)Glide.with(var0.getContext()).load(var1).diskCacheStrategy(DiskCacheStrategy.NONE)).into(var0);
      }

   }

   public static final void showImage(ImageView var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var1 != null) {
         Glide.with(var0.getContext()).load(var1).into(var0);
      } else {
         var0.setImageDrawable((Drawable)null);
      }

   }

   public static final void showNoCache(ImageView var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      GlideHelper var2 = GlideHelper.INSTANCE;
      if (var1 != null) {
         ((RequestBuilder)((RequestBuilder)Glide.with(var0.getContext()).load(var1).skipMemoryCache(true)).diskCacheStrategy(DiskCacheStrategy.NONE)).into(var0);
      }

   }

   public static final void showRadiusImage(ImageView var0, String var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "url");
      showRadiusImage$default(var0, var1, var2, -1, (Function1)null, 8, (Object)null);
   }

   public static final void showRadiusImage(ImageView var0, String var1, int var2, int var3, Function1<? super Boolean, Unit> var4) {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   public static void showRadiusImage$default(ImageView var0, String var1, int var2, int var3, Function1 var4, int var5, Object var6) {
      if ((var5 & 8) != 0) {
         var4 = (Function1)null.INSTANCE;
      }

      showRadiusImage(var0, var1, var2, var3, var4);
   }

   public static final void showRadiusImageRight(ImageView var0, String var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var1 != null) {
         GlideHelper.INSTANCE.showRightRadiusImageView(var0, var1, var2, var3);
      }

   }

   public static final void showRadiusNoCache(ImageView var0, String var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (!TextUtils.isEmpty((CharSequence)var1)) {
         GlideHelper var3 = GlideHelper.INSTANCE;
         Intrinsics.checkNotNull(var1);
         RequestOptions var4 = new RequestOptions();
         var4.transform((Transformation)var3.buildRoundCornerTransformation(var0, var2));
         ((RequestBuilder)((RequestBuilder)Glide.with(var0.getContext()).load(var1).skipMemoryCache(true)).diskCacheStrategy(DiskCacheStrategy.NONE)).apply((BaseRequestOptions)var4).into(var0);
      }

   }

   // $FF: synthetic method
   public static void showRadiusNoCache$default(ImageView var0, String var1, int var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = 10;
      }

      showRadiusNoCache(var0, var1, var2);
   }

   public static final void showSpecifyRound(ImageView var0, ImageView var1, String var2, int var3, int var4, RoundDirection var5) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "target");
      Intrinsics.checkNotNullParameter(var5, "direction");
      GlideHelper.INSTANCE.showSpecifyRoundImageView(var1, var2, var3, var4, var5);
   }

   public static final void showUrl(ImageView var0, String var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var1 != null) {
         if (StringsKt.endsWith$default(var1, ".gif", false, 2, (Object)null)) {
            GlideHelper.INSTANCE.showGif(var0, var1, var2);
         } else {
            GlideHelper var3 = GlideHelper.INSTANCE;
            if (var2 == -1) {
               Glide.with(var0.getContext()).load(var1).into(var0);
            } else {
               ((RequestBuilder)Glide.with(var0.getContext()).load(var1).placeholder(var2)).into(var0);
            }
         }
      } else {
         var0.setImageDrawable((Drawable)null);
      }

   }

   // $FF: synthetic method
   public static void showUrl$default(ImageView var0, String var1, int var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = -1;
      }

      showUrl(var0, var1, var2);
   }
}
