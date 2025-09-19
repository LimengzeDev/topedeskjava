package com.tpln.core.utils;

import android.app.Application;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Bitmap.Config;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.tpln.core.R.dimen;
import java.io.IOException;
import java.util.Hashtable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

@Metadata(
   d1 = {"\u0000*\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0002\u001a\u0018\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b\u001a\"\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001\u001a\u0012\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u0001H\u0007\u001a\u0018\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0001\u001a\u0018\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\t\u001a \u0010\u0016\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001¨\u0006\u0018"},
   d2 = {"calculateInSampleSize", "", "options", "Landroid/graphics/BitmapFactory$Options;", "reqWidth", "reqHeight", "createQRImage", "", "url", "", "ivQrcode", "Landroid/widget/ImageView;", "decodeSampledBitmapFromFile", "Landroid/graphics/Bitmap;", "pathName", "getBitmap", "vectorDrawableId", "rotateImageView", "bitmap", "angle", "saveImage", "path", "zoomBitmap", "bm", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class BitmapUtilKt {
   private static final int calculateInSampleSize(BitmapFactory.Options var0, int var1, int var2) {
      int var3 = var0.outWidth;
      int var4 = var0.outHeight;
      if (var3 > var1 && var4 > var2) {
         var1 = Math.max(MathKt.roundToInt((float)var3 / (float)var1), MathKt.roundToInt((float)var4 / (float)var2));
      } else {
         var1 = 1;
      }

      return var1;
   }

   public static final void createQRImage(String var0, ImageView var1) {
      int var2;
      Application var6;
      Resources var14;
      label79: {
         Intrinsics.checkNotNullParameter(var1, "ivQrcode");
         var6 = AppManagerKt.getApplication();
         if (var6 != null) {
            var14 = var6.getResources();
            if (var14 != null) {
               var2 = var14.getDimensionPixelOffset(dimen.dp_135);
               break label79;
            }
         }

         var2 = 0;
      }

      int var3;
      label74: {
         var6 = AppManagerKt.getApplication();
         if (var6 != null) {
            var14 = var6.getResources();
            if (var14 != null) {
               var3 = var14.getDimensionPixelOffset(dimen.dp_135);
               break label74;
            }
         }

         var3 = 0;
      }

      WriterException var10000;
      label82: {
         boolean var10001;
         try {
            if (TextUtils.isEmpty((CharSequence)var0)) {
               return;
            }
         } catch (WriterException var11) {
            var10000 = var11;
            var10001 = false;
            break label82;
         }

         int[] var12;
         BitMatrix var16;
         try {
            Hashtable var15 = new Hashtable();
            ((Map)var15).put(EncodeHintType.CHARACTER_SET, "utf-8");
            QRCodeWriter var7 = new QRCodeWriter();
            var16 = var7.encode(var0, BarcodeFormat.QR_CODE, var2, var3, (Map)var15);
            Intrinsics.checkNotNullExpressionValue(var16, "QRCodeWriter().encode(ur…qrWidth, qrHeight, hints)");
            var12 = new int[var2 * var3];
         } catch (WriterException var10) {
            var10000 = var10;
            var10001 = false;
            break label82;
         }

         int var4 = 0;

         label61:
         while(true) {
            if (var4 >= var3) {
               try {
                  Bitmap var17 = Bitmap.createBitmap(var2, var3, Config.ARGB_8888);
                  var17.setPixels(var12, 0, var2, 0, 0, var2, var3);
                  var1.setImageBitmap(var17);
                  return;
               } catch (WriterException var8) {
                  var10000 = var8;
                  var10001 = false;
                  break;
               }
            }

            for(int var5 = 0; var5 < var2; ++var5) {
               label54: {
                  try {
                     if (var16.get(var5, var4)) {
                        break label54;
                     }
                  } catch (WriterException var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label61;
                  }

                  var12[var4 * var2 + var5] = -1;
                  continue;
               }

               var12[var4 * var2 + var5] = -16777216;
            }

            ++var4;
         }
      }

      WriterException var13 = var10000;
      var13.printStackTrace();
   }

   public static final Bitmap decodeSampledBitmapFromFile(String var0, int var1, int var2) {
      Object var4 = null;

      int var3;
      Bitmap var9;
      try {
         Intrinsics.checkNotNull(var0);
         ExifInterface var5 = new ExifInterface(var0);
         var3 = var5.getAttributeInt("Orientation", 0);
      } catch (IOException var8) {
         var9 = (Bitmap)var4;
         return var9;
      }

      short var10;
      if (var3 != 3) {
         if (var3 != 6) {
            if (var3 != 8) {
               var10 = 0;
            } else {
               var10 = 270;
            }
         } else {
            var10 = 90;
         }
      } else {
         var10 = 180;
      }

      label48: {
         boolean var10001;
         try {
            BitmapFactory.Options var11 = new BitmapFactory.Options();
            var11.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(var0, var11);
            var11.inSampleSize = calculateInSampleSize(var11, var1, var2);
            var11.inJustDecodeBounds = false;
            var9 = BitmapFactory.decodeFile(var0, var11);
         } catch (OutOfMemoryError var7) {
            var10001 = false;
            break label48;
         }

         if (var10 == 0) {
            return var9;
         }

         try {
            Intrinsics.checkNotNull(var9);
            Bitmap var12 = rotateImageView(var9, var10);
            var9.recycle();
            return var12;
         } catch (OutOfMemoryError var6) {
            var10001 = false;
         }
      }

      Log.e("eee", "内存泄露！");
      var9 = (Bitmap)null;
      var9 = (Bitmap)var4;
      return var9;
   }

   public static final Bitmap getBitmap(int var0) {
      Canvas var4 = null;
      Bitmap var3 = null;
      Bitmap var1 = var3;

      Exception var10000;
      label126: {
         Application var2;
         boolean var10001;
         label127: {
            try {
               if (VERSION.SDK_INT <= 21) {
                  break label127;
               }
            } catch (Exception var15) {
               var10000 = var15;
               var10001 = false;
               break label126;
            }

            var1 = var3;

            try {
               var2 = AppManagerKt.getApplication();
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break label126;
            }

            Drawable var16;
            if (var2 != null) {
               var1 = var3;

               try {
                  var16 = var2.getDrawable(var0);
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label126;
               }
            } else {
               var16 = null;
            }

            var1 = var4;
            if (var16 == null) {
               return var1;
            }

            var1 = var3;

            try {
               var3 = Bitmap.createBitmap(var16.getIntrinsicWidth(), var16.getIntrinsicHeight(), Config.ARGB_8888);
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label126;
            }

            var1 = var3;

            try {
               var4 = new Canvas;
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label126;
            }

            var1 = var3;

            try {
               var4.<init>(var3);
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label126;
            }

            var1 = var3;

            try {
               var16.setBounds(0, 0, var4.getWidth(), var4.getHeight());
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label126;
            }

            var1 = var3;

            try {
               var16.draw(var4);
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label126;
            }

            var1 = var3;
            return var1;
         }

         var1 = var3;

         try {
            var2 = AppManagerKt.getApplication();
         } catch (Exception var14) {
            var10000 = var14;
            var10001 = false;
            break label126;
         }

         Resources var17;
         if (var2 != null) {
            var1 = var3;

            try {
               var17 = var2.getResources();
            } catch (Exception var13) {
               var10000 = var13;
               var10001 = false;
               break label126;
            }
         } else {
            var17 = null;
         }

         var1 = var3;

         Bitmap var19;
         try {
            var19 = BitmapFactory.decodeResource(var17, var0);
         } catch (Exception var12) {
            var10000 = var12;
            var10001 = false;
            break label126;
         }

         var1 = var19;
         return var1;
      }

      Exception var18 = var10000;
      var18.printStackTrace();
      return var1;
   }

   public static final Bitmap rotateImageView(Bitmap var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "bitmap");
      Matrix var2 = new Matrix();
      var2.postRotate((float)var1);
      return Bitmap.createBitmap(var0, 0, 0, var0.getWidth(), var0.getHeight(), var2, true);
   }

   public static final String saveImage(Bitmap param0, String param1) {
      // $FF: Couldn't be decompiled
   }

   public static final Bitmap zoomBitmap(Bitmap var0, int var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "bm");
      int var4 = var0.getWidth();
      int var5 = var0.getHeight();
      float var3 = Math.min((float)var1 / (float)var4, (float)var2 / (float)var5);
      Matrix var6 = new Matrix();
      var6.postScale(var3, var3);
      return Bitmap.createBitmap(var0, 0, 0, var4, var5, var6, true);
   }
}
