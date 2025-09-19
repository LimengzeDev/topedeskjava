package ren.yale.android.cachewebviewlib.utils;

import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class FileUtil {
   public static void copy(InputStream var0, OutputStream var1) throws IOException {
      byte[] var3 = new byte[512];

      while(true) {
         int var2 = var0.read(var3);
         if (var2 == -1) {
            var0.close();
            var1.close();
            return;
         }

         var1.write(var3, 0, var2);
      }
   }

   public static void deleteDirs(String var0, boolean var1) {
      if (!TextUtils.isEmpty(var0)) {
         File var5 = new File(var0);
         if (var5.exists()) {
            File[] var6 = var5.listFiles();
            int var3 = var6.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               File var4 = var6[var2];
               if (var4.isDirectory()) {
                  deleteDirs(var4.getAbsolutePath(), var1);
               } else {
                  var4.delete();
               }
            }

            if (var1) {
               var5.delete();
            }

         }
      }
   }
}
