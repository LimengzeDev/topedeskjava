package com.tpln.verification.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.LruCache;
import android.util.TypedValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\bJ\u0016\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"},
   d2 = {"Lcom/tpln/verification/utils/ImageUtil;", "", "()V", "cacheSize", "", "mMemoryCache", "Landroid/util/LruCache;", "", "Landroid/graphics/Bitmap;", "base64ToBitmap", "base64Data", "bitmapToBase64", "bitmap", "getBitmap", "context", "Landroid/content/Context;", "resId", "verification_release"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class ImageUtil {
   public static final ImageUtil INSTANCE = new ImageUtil();
   private static int cacheSize;
   private static LruCache<String, Bitmap> mMemoryCache;

   private ImageUtil() {
   }

   public final Bitmap base64ToBitmap(String param1) {
      // $FF: Couldn't be decompiled
   }

   public final String bitmapToBase64(Bitmap param1) {
      // $FF: Couldn't be decompiled
   }

   public final Bitmap getBitmap(Context var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      BitmapFactory.Options var4 = new BitmapFactory.Options();
      TypedValue var3 = new TypedValue();
      var1.getResources().openRawResource(var2, var3);
      var4.inTargetDensity = var3.density;
      var4.inScaled = false;
      Bitmap var5 = BitmapFactory.decodeResource(var1.getResources(), var2, var4);
      Intrinsics.checkNotNullExpressionValue(var5, "decodeResource(context.resources, resId, options)");
      return var5;
   }
}
