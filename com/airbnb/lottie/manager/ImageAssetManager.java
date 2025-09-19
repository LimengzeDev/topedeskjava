package com.airbnb.lottie.manager;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class ImageAssetManager {
   private static final Object bitmapHashLock = new Object();
   private final Context context;
   private ImageAssetDelegate delegate;
   private final Map<String, LottieImageAsset> imageAssets;
   private final String imagesFolder;

   public ImageAssetManager(Drawable.Callback var1, String var2, ImageAssetDelegate var3, Map<String, LottieImageAsset> var4) {
      if (!TextUtils.isEmpty(var2) && var2.charAt(var2.length() - 1) != '/') {
         StringBuilder var5 = new StringBuilder();
         var5.append(var2);
         var5.append('/');
         this.imagesFolder = var5.toString();
      } else {
         this.imagesFolder = var2;
      }

      if (!(var1 instanceof View)) {
         Logger.warning("LottieDrawable must be inside of a view for images to work.");
         this.imageAssets = new HashMap();
         this.context = null;
      } else {
         this.context = ((View)var1).getContext();
         this.imageAssets = var4;
         this.setDelegate(var3);
      }
   }

   private Bitmap putBitmap(String param1, Bitmap param2) {
      // $FF: Couldn't be decompiled
   }

   public Bitmap bitmapForId(String var1) {
      LottieImageAsset var2 = (LottieImageAsset)this.imageAssets.get(var1);
      if (var2 == null) {
         return null;
      } else {
         Bitmap var3 = var2.getBitmap();
         if (var3 != null) {
            return var3;
         } else {
            ImageAssetDelegate var13 = this.delegate;
            if (var13 != null) {
               Bitmap var12 = var13.fetchBitmap(var2);
               if (var12 != null) {
                  this.putBitmap(var1, var12);
               }

               return var12;
            } else {
               String var5 = var2.getFileName();
               BitmapFactory.Options var14 = new BitmapFactory.Options();
               var14.inScaled = true;
               var14.inDensity = 160;
               if (var5.startsWith("data:") && var5.indexOf("base64,") > 0) {
                  byte[] var11;
                  try {
                     var11 = Base64.decode(var5.substring(var5.indexOf(44) + 1), 0);
                  } catch (IllegalArgumentException var7) {
                     Logger.warning("data URL did not have correct base64 format.", var7);
                     return null;
                  }

                  return this.putBitmap(var1, BitmapFactory.decodeByteArray(var11, 0, var11.length, var14));
               } else {
                  InputStream var15;
                  try {
                     if (TextUtils.isEmpty(this.imagesFolder)) {
                        IllegalStateException var10 = new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                        throw var10;
                     }

                     AssetManager var6 = this.context.getAssets();
                     StringBuilder var4 = new StringBuilder();
                     var4.append(this.imagesFolder);
                     var4.append(var5);
                     var15 = var6.open(var4.toString());
                  } catch (IOException var9) {
                     Logger.warning("Unable to open asset.", var9);
                     return null;
                  }

                  try {
                     var3 = BitmapFactory.decodeStream(var15, (Rect)null, var14);
                  } catch (IllegalArgumentException var8) {
                     Logger.warning("Unable to decode image.", var8);
                     return null;
                  }

                  return this.putBitmap(var1, Utils.resizeBitmapIfNeeded(var3, var2.getWidth(), var2.getHeight()));
               }
            }
         }
      }
   }

   public boolean hasSameContext(Context var1) {
      boolean var2;
      if ((var1 != null || this.context != null) && !this.context.equals(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public void setDelegate(ImageAssetDelegate var1) {
      this.delegate = var1;
   }

   public Bitmap updateBitmap(String var1, Bitmap var2) {
      if (var2 == null) {
         LottieImageAsset var5 = (LottieImageAsset)this.imageAssets.get(var1);
         Bitmap var4 = var5.getBitmap();
         var5.setBitmap((Bitmap)null);
         return var4;
      } else {
         Bitmap var3 = ((LottieImageAsset)this.imageAssets.get(var1)).getBitmap();
         this.putBitmap(var1, var2);
         return var3;
      }
   }
}
