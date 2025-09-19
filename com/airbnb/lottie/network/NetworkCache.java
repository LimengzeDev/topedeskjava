package com.airbnb.lottie.network;

import android.util.Pair;
import com.airbnb.lottie.utils.Logger;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class NetworkCache {
   private final LottieNetworkCacheProvider cacheProvider;

   public NetworkCache(LottieNetworkCacheProvider var1) {
      this.cacheProvider = var1;
   }

   private static String filenameForUrl(String var0, FileExtension var1, boolean var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("lottie_cache_");
      var3.append(var0.replaceAll("\\W+", ""));
      if (var2) {
         var0 = var1.tempExtension();
      } else {
         var0 = var1.extension;
      }

      var3.append(var0);
      return var3.toString();
   }

   private File getCachedFile(String var1) throws FileNotFoundException {
      File var2 = new File(this.parentDir(), filenameForUrl(var1, FileExtension.JSON, false));
      if (var2.exists()) {
         return var2;
      } else {
         File var3 = new File(this.parentDir(), filenameForUrl(var1, FileExtension.ZIP, false));
         return var3.exists() ? var3 : null;
      }
   }

   private File parentDir() {
      File var1 = this.cacheProvider.getCacheDir();
      if (var1.isFile()) {
         var1.delete();
      }

      if (!var1.exists()) {
         var1.mkdirs();
      }

      return var1;
   }

   public void clear() {
      File var3 = this.parentDir();
      if (var3.exists()) {
         File[] var4 = var3.listFiles();
         if (var4 != null && var4.length > 0) {
            var4 = var3.listFiles();
            int var2 = var4.length;

            for(int var1 = 0; var1 < var2; ++var1) {
               var4[var1].delete();
            }
         }

         var3.delete();
      }

   }

   Pair<FileExtension, InputStream> fetch(String param1) {
      // $FF: Couldn't be decompiled
   }

   void renameTempFile(String var1, FileExtension var2) {
      var1 = filenameForUrl(var1, var2, true);
      File var6 = new File(this.parentDir(), var1);
      File var5 = new File(var6.getAbsolutePath().replace(".temp", ""));
      boolean var3 = var6.renameTo(var5);
      StringBuilder var4 = new StringBuilder();
      var4.append("Copying temp file to real file (");
      var4.append(var5);
      var4.append(")");
      Logger.debug(var4.toString());
      if (!var3) {
         var4 = new StringBuilder();
         var4.append("Unable to rename cache file ");
         var4.append(var6.getAbsolutePath());
         var4.append(" to ");
         var4.append(var5.getAbsolutePath());
         var4.append(".");
         Logger.warning(var4.toString());
      }

   }

   File writeTempCacheFile(String var1, InputStream var2, FileExtension var3) throws IOException {
      var1 = filenameForUrl(var1, var3, true);
      File var64 = new File(this.parentDir(), var1);

      label442: {
         Throwable var10000;
         label446: {
            boolean var10001;
            FileOutputStream var62;
            try {
               var62 = new FileOutputStream(var64);
            } catch (Throwable var61) {
               var10000 = var61;
               var10001 = false;
               break label446;
            }

            label447: {
               label436: {
                  byte[] var5;
                  try {
                     var5 = new byte[1024];
                  } catch (Throwable var60) {
                     var10000 = var60;
                     var10001 = false;
                     break label436;
                  }

                  while(true) {
                     int var4;
                     try {
                        var4 = var2.read(var5);
                     } catch (Throwable var58) {
                        var10000 = var58;
                        var10001 = false;
                        break;
                     }

                     if (var4 == -1) {
                        try {
                           var62.flush();
                           break label447;
                        } catch (Throwable var57) {
                           var10000 = var57;
                           var10001 = false;
                           break;
                        }
                     }

                     try {
                        var62.write(var5, 0, var4);
                     } catch (Throwable var59) {
                        var10000 = var59;
                        var10001 = false;
                        break;
                     }
                  }
               }

               Throwable var65 = var10000;

               try {
                  var62.close();
                  throw var65;
               } catch (Throwable var55) {
                  var10000 = var55;
                  var10001 = false;
                  break label446;
               }
            }

            label422:
            try {
               var62.close();
               break label442;
            } catch (Throwable var56) {
               var10000 = var56;
               var10001 = false;
               break label422;
            }
         }

         Throwable var63 = var10000;
         var2.close();
         throw var63;
      }

      var2.close();
      return var64;
   }
}
