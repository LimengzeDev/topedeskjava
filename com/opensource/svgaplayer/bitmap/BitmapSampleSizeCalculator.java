package com.opensource.svgaplayer.bitmap;

import android.graphics.BitmapFactory;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¨\u0006\t"},
   d2 = {"Lcom/opensource/svgaplayer/bitmap/BitmapSampleSizeCalculator;", "", "()V", "calculate", "", "options", "Landroid/graphics/BitmapFactory$Options;", "reqWidth", "reqHeight", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class BitmapSampleSizeCalculator {
   public static final BitmapSampleSizeCalculator INSTANCE = new BitmapSampleSizeCalculator();

   private BitmapSampleSizeCalculator() {
   }

   public final int calculate(BitmapFactory.Options var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "options");
      Pair var9 = TuplesKt.to(var1.outHeight, var1.outWidth);
      int var8 = ((Number)var9.component1()).intValue();
      int var7 = ((Number)var9.component2()).intValue();
      int var6 = 1;
      int var4 = 1;
      int var5 = var6;
      if (var3 > 0) {
         if (var2 <= 0) {
            var5 = var6;
         } else {
            if (var8 <= var3) {
               var5 = var6;
               if (var7 <= var2) {
                  return var5;
               }
            }

            var6 = var8 / 2;
            var7 /= 2;

            while(true) {
               var5 = var4;
               if (var6 / var4 < var3) {
                  break;
               }

               var5 = var4;
               if (var7 / var4 < var2) {
                  break;
               }

               var4 *= 2;
            }
         }
      }

      return var5;
   }
}
