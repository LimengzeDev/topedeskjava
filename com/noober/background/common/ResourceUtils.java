package com.noober.background.common;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;

public class ResourceUtils {
   public static int getColor(Context var0, String var1) {
      Resources var3 = var0.getResources();
      if (var1.startsWith("#")) {
         return Color.parseColor(var1);
      } else {
         int var2 = var3.getIdentifier(var1, "color", var0.getPackageName());
         return var2 == 0 ? -1 : ContextCompat.getColor(var0, var2);
      }
   }

   public static Drawable getDrawable(Context var0, String var1) {
      Resources var4 = var0.getResources();
      if (var1.startsWith("#")) {
         return new ColorDrawable(Color.parseColor(var1));
      } else {
         int var3 = var4.getIdentifier(var1, "drawable", var0.getPackageName());
         int var2 = var3;
         if (var3 == 0) {
            var2 = var4.getIdentifier(var1, "mipmap", var0.getPackageName());
         }

         var3 = var2;
         if (var2 == 0) {
            var3 = var4.getIdentifier(var1, "color", var0.getPackageName());
         }

         return var3 == 0 ? null : ContextCompat.getDrawable(var0, var3);
      }
   }
}
