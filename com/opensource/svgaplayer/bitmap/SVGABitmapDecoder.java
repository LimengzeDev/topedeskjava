package com.opensource.svgaplayer.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Bitmap.Config;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J%\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\u001f\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\rH&¢\u0006\u0002\u0010\u000e¨\u0006\u000f"},
   d2 = {"Lcom/opensource/svgaplayer/bitmap/SVGABitmapDecoder;", "T", "", "()V", "decodeBitmapFrom", "Landroid/graphics/Bitmap;", "data", "reqWidth", "", "reqHeight", "(Ljava/lang/Object;II)Landroid/graphics/Bitmap;", "onDecode", "ops", "Landroid/graphics/BitmapFactory$Options;", "(Ljava/lang/Object;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class SVGABitmapDecoder<T> {
   public final Bitmap decodeBitmapFrom(T var1, int var2, int var3) {
      BitmapFactory.Options var6 = new BitmapFactory.Options();
      boolean var4;
      if (var2 > 0 && var3 > 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      var6.inJustDecodeBounds = var4;
      var6.inPreferredConfig = Config.RGB_565;
      Bitmap var5 = this.onDecode(var1, var6);
      if (!var6.inJustDecodeBounds) {
         return var5;
      } else {
         var6.inSampleSize = BitmapSampleSizeCalculator.INSTANCE.calculate(var6, var2, var3);
         var6.inJustDecodeBounds = false;
         return this.onDecode(var1, var6);
      }
   }

   public abstract Bitmap onDecode(T var1, BitmapFactory.Options var2);
}
