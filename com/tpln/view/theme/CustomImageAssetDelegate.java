package com.tpln.view.theme;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieImageAsset;
import com.tpln.core.utils.L;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"},
   d2 = {"Lcom/tpln/view/theme/CustomImageAssetDelegate;", "Lcom/airbnb/lottie/ImageAssetDelegate;", "imagePath", "", "(Ljava/lang/String;)V", "fetchBitmap", "Landroid/graphics/Bitmap;", "asset", "Lcom/airbnb/lottie/LottieImageAsset;", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
final class CustomImageAssetDelegate implements ImageAssetDelegate {
   private final String imagePath;

   public CustomImageAssetDelegate(String var1) {
      Intrinsics.checkNotNullParameter(var1, "imagePath");
      super();
      this.imagePath = var1;
   }

   public Bitmap fetchBitmap(LottieImageAsset var1) {
      Intrinsics.checkNotNullParameter(var1, "asset");
      File var4 = new File(this.imagePath, var1.getFileName());

      IOException var10000;
      label381: {
         FileInputStream var5;
         boolean var10001;
         Closeable var52;
         try {
            if (!var4.exists()) {
               return null;
            }

            var5 = new FileInputStream(var4);
            var52 = (Closeable)var5;
         } catch (IOException var51) {
            var10000 = var51;
            var10001 = false;
            break label381;
         }

         Bitmap var54;
         label382: {
            Throwable var58;
            label383: {
               Bitmap var56;
               try {
                  var5 = (FileInputStream)var52;
                  BitmapFactory.Options var6 = new BitmapFactory.Options();
                  var6.inScaled = true;
                  var6.inDensity = 160;
                  var56 = BitmapFactory.decodeStream((InputStream)var5, (Rect)null, var6);
               } catch (Throwable var50) {
                  var58 = var50;
                  var10001 = false;
                  break label383;
               }

               if (var56 == null) {
                  try {
                     CloseableKt.closeFinally(var52, (Throwable)null);
                     return null;
                  } catch (IOException var47) {
                     var10000 = var47;
                     var10001 = false;
                     break label381;
                  }
               }

               label366: {
                  int var2;
                  int var3;
                  try {
                     if (var56.getWidth() != var1.getWidth()) {
                        break label366;
                     }

                     var3 = var56.getHeight();
                     var2 = var1.getHeight();
                  } catch (Throwable var49) {
                     var58 = var49;
                     var10001 = false;
                     break label383;
                  }

                  if (var3 == var2) {
                     try {
                        CloseableKt.closeFinally(var52, (Throwable)null);
                        return var56;
                     } catch (IOException var46) {
                        var10000 = var46;
                        var10001 = false;
                        break label381;
                     }
                  }
               }

               label360:
               try {
                  var54 = Bitmap.createScaledBitmap(var56, var1.getWidth(), var1.getHeight(), true);
                  var56.recycle();
                  break label382;
               } catch (Throwable var48) {
                  var58 = var48;
                  var10001 = false;
                  break label360;
               }
            }

            Throwable var57 = var58;

            try {
               throw var57;
            } finally {
               try {
                  CloseableKt.closeFinally(var52, var57);
               } catch (IOException var43) {
                  var10000 = var43;
                  var10001 = false;
                  break label381;
               }
            }
         }

         try {
            CloseableKt.closeFinally(var52, (Throwable)null);
            return var54;
         } catch (IOException var45) {
            var10000 = var45;
            var10001 = false;
         }
      }

      IOException var53 = var10000;
      var53.printStackTrace();
      StringBuilder var55 = new StringBuilder();
      var55.append("customImageAssetDelegate  fetchBitmap error  image=[");
      var55.append(this.imagePath);
      var55.append(var1.getFileName());
      var55.append("] error=[");
      var55.append(var53.getMessage());
      L.e(var55.toString());
      return null;
   }
}
