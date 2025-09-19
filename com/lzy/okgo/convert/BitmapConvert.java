package com.lzy.okgo.convert;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Bitmap.Config;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class BitmapConvert implements Converter<Bitmap> {
   private Bitmap.Config decodeConfig;
   private int maxHeight;
   private int maxWidth;
   private ImageView.ScaleType scaleType;

   public BitmapConvert() {
      this(1000, 1000, Config.ARGB_8888, ScaleType.CENTER_INSIDE);
   }

   public BitmapConvert(int var1, int var2) {
      this(var1, var2, Config.ARGB_8888, ScaleType.CENTER_INSIDE);
   }

   public BitmapConvert(int var1, int var2, Bitmap.Config var3, ImageView.ScaleType var4) {
      this.maxWidth = var1;
      this.maxHeight = var2;
      this.decodeConfig = var3;
      this.scaleType = var4;
   }

   private static int findBestSampleSize(int var0, int var1, int var2, int var3) {
      double var4 = Math.min((double)var0 / (double)var2, (double)var1 / (double)var3);
      float var6 = 1.0F;

      while(true) {
         float var7 = 2.0F * var6;
         if (!((double)var7 <= var4)) {
            return (int)var6;
         }

         var6 = var7;
      }
   }

   private static int getResizedDimension(int var0, int var1, int var2, int var3, ImageView.ScaleType var4) {
      if (var0 == 0 && var1 == 0) {
         return var2;
      } else if (var4 == ScaleType.FIT_XY) {
         return var0 == 0 ? var2 : var0;
      } else {
         double var5;
         if (var0 == 0) {
            var5 = (double)var1 / (double)var3;
            return (int)((double)var2 * var5);
         } else if (var1 == 0) {
            return var0;
         } else {
            var5 = (double)var3 / (double)var2;
            double var7;
            double var9;
            if (var4 == ScaleType.CENTER_CROP) {
               var7 = (double)var0;
               var9 = (double)var1;
               if (var7 * var5 < var9) {
                  var0 = (int)(var9 / var5);
               }

               return var0;
            } else {
               var9 = (double)var0;
               var7 = (double)var1;
               if (var9 * var5 > var7) {
                  var0 = (int)(var7 / var5);
               }

               return var0;
            }
         }
      }
   }

   private Bitmap parse(byte[] var1) throws OutOfMemoryError {
      BitmapFactory.Options var6 = new BitmapFactory.Options();
      Bitmap var7;
      if (this.maxWidth == 0 && this.maxHeight == 0) {
         var6.inPreferredConfig = this.decodeConfig;
         var7 = BitmapFactory.decodeByteArray(var1, 0, var1.length, var6);
      } else {
         var6.inJustDecodeBounds = true;
         BitmapFactory.decodeByteArray(var1, 0, var1.length, var6);
         int var5 = var6.outWidth;
         int var2 = var6.outHeight;
         int var3 = getResizedDimension(this.maxWidth, this.maxHeight, var5, var2, this.scaleType);
         int var4 = getResizedDimension(this.maxHeight, this.maxWidth, var2, var5, this.scaleType);
         var6.inJustDecodeBounds = false;
         var6.inSampleSize = findBestSampleSize(var5, var2, var3, var4);
         Bitmap var8 = BitmapFactory.decodeByteArray(var1, 0, var1.length, var6);
         var7 = var8;
         if (var8 != null) {
            if (var8.getWidth() <= var3) {
               var7 = var8;
               if (var8.getHeight() <= var4) {
                  return var7;
               }
            }

            var7 = Bitmap.createScaledBitmap(var8, var3, var4, true);
            var8.recycle();
         }
      }

      return var7;
   }

   public Bitmap convertResponse(Response var1) throws Throwable {
      ResponseBody var2 = var1.body();
      return var2 == null ? null : this.parse(var2.bytes());
   }
}
