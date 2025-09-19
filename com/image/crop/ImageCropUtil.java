package com.image.crop;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build.VERSION;
import androidx.core.content.FileProvider;
import com.image.crop.widget.Crop;
import java.io.File;

public class ImageCropUtil {
   public static void beginCrop(Activity var0, String var1, String var2) {
      Crop.of(Uri.fromFile(new File(var1)), Uri.fromFile(new File(var2))).asSquare().start(var0);
   }

   private static Uri getUri(Context var0, String var1) {
      File var4 = new File(var1);
      if (VERSION.SDK_INT >= 24) {
         try {
            Uri var3 = FileProvider.getUriForFile(var0, "pakgename.fileprovider", var4);
            return var3;
         } catch (Exception var2) {
            var2.printStackTrace();
            return null;
         }
      } else {
         return Uri.fromFile(var4);
      }
   }
}
