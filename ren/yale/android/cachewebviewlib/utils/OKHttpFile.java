package ren.yale.android.cachewebviewlib.utils;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.InputStream;
import okio.ByteString;
import okio.GzipSource;
import okio.Okio;
import okio.Source;

public class OKHttpFile {
   private static final int ENTRY_BODY = 1;
   private static final int ENTRY_METADATA = 0;

   public static InputStream getCacheFile(File var0, String var1) {
      if (TextUtils.isEmpty(var1)) {
         return null;
      } else {
         String var4 = ByteString.encodeUtf8(var1.toString()).md5().hex();
         String var5 = var0.getAbsolutePath();
         StringBuilder var13 = new StringBuilder();
         var13.append(var4);
         var13.append(".");
         boolean var3 = false;
         var13.append(0);
         File var15 = new File(var5, var13.toString());
         var5 = var0.getAbsolutePath();
         StringBuilder var11 = new StringBuilder();
         var11.append(var4);
         var11.append(".");
         var11.append(1);
         var0 = new File(var5, var11.toString());
         if (var15.exists() && var0.exists()) {
            Exception var10000;
            label55: {
               boolean var10001;
               BufferedReader var19;
               try {
                  FileReader var20 = new FileReader(var15);
                  var19 = new BufferedReader(var20, 1024);
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label55;
               }

               while(true) {
                  try {
                     var1 = var19.readLine();
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break;
                  }

                  boolean var2 = var3;
                  if (var1 != null) {
                     try {
                        if (!var1.contains("Content-Encoding") || !var1.contains("gzip")) {
                           continue;
                        }
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                        break;
                     }

                     var2 = true;
                  }

                  FileInputStream var17;
                  try {
                     var17 = new FileInputStream(var0);
                  } catch (Exception var7) {
                     var10000 = var7;
                     var10001 = false;
                     break;
                  }

                  if (!var2) {
                     return var17;
                  }

                  try {
                     Source var18 = Okio.source(var0);
                     GzipSource var14 = new GzipSource(var18);
                     InputStream var16 = Okio.buffer((Source)var14).inputStream();
                     return var16;
                  } catch (Exception var6) {
                     var10000 = var6;
                     var10001 = false;
                     break;
                  }
               }
            }

            Exception var12 = var10000;
            var12.printStackTrace();
         }

         return null;
      }
   }
}
