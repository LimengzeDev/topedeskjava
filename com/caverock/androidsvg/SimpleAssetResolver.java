package com.caverock.androidsvg;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.os.Build.VERSION;
import android.util.Log;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class SimpleAssetResolver extends SVGExternalFileResolver {
   private static final String TAG = "SimpleAssetResolver";
   private static final Set<String> supportedFormats = new HashSet(8);
   private AssetManager assetManager;

   public SimpleAssetResolver(AssetManager var1) {
      Set var2 = supportedFormats;
      var2.add("image/svg+xml");
      var2.add("image/jpeg");
      var2.add("image/png");
      var2.add("image/pjpeg");
      var2.add("image/gif");
      var2.add("image/bmp");
      var2.add("image/x-windows-bmp");
      if (VERSION.SDK_INT >= 14) {
         var2.add("image/webp");
      }

      this.assetManager = var1;
   }

   public boolean isFormatSupported(String var1) {
      return supportedFormats.contains(var1);
   }

   public Typeface resolveFont(String var1, int var2, String var3) {
      String var5 = TAG;
      StringBuilder var4 = new StringBuilder("resolveFont(");
      var4.append(var1);
      var4.append(",");
      var4.append(var2);
      var4.append(",");
      var4.append(var3);
      var4.append(")");
      Log.i(var5, var4.toString());

      StringBuilder var9;
      AssetManager var11;
      try {
         var11 = this.assetManager;
         var9 = new StringBuilder(String.valueOf(var1));
         var9.append(".ttf");
         Typeface var10 = Typeface.createFromAsset(var11, var9.toString());
         return var10;
      } catch (Exception var7) {
         try {
            var11 = this.assetManager;
            var9 = new StringBuilder(String.valueOf(var1));
            var9.append(".otf");
            Typeface var8 = Typeface.createFromAsset(var11, var9.toString());
            return var8;
         } catch (Exception var6) {
            return null;
         }
      }
   }

   public Bitmap resolveImage(String var1) {
      String var2 = TAG;
      StringBuilder var3 = new StringBuilder("resolveImage(");
      var3.append(var1);
      var3.append(")");
      Log.i(var2, var3.toString());

      try {
         Bitmap var5 = BitmapFactory.decodeStream(this.assetManager.open(var1));
         return var5;
      } catch (IOException var4) {
         return null;
      }
   }
}
