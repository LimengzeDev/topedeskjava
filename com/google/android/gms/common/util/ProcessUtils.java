package com.google.android.gms.common.util;

import android.os.Process;
import android.os.StrictMode;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.FileReader;
import java.io.IOException;
import javax.annotation.Nullable;

public class ProcessUtils {
   private static String zzhf;
   private static int zzhg;

   private ProcessUtils() {
   }

   @Nullable
   public static String getMyProcessName() {
      if (zzhf == null) {
         if (zzhg == 0) {
            zzhg = Process.myPid();
         }

         zzhf = zzd(zzhg);
      }

      return zzhf;
   }

   @Nullable
   private static String zzd(int var0) {
      Object var2 = null;
      if (var0 <= 0) {
         return null;
      } else {
         BufferedReader var1;
         String var17;
         String var3;
         label117: {
            label105: {
               label104: {
                  try {
                     try {
                        StringBuilder var16 = new StringBuilder(25);
                        var16.append("/proc/");
                        var16.append(var0);
                        var16.append("/cmdline");
                        var1 = zzk(var16.toString());
                        break label104;
                     } catch (IOException var14) {
                     }
                  } catch (Throwable var15) {
                     var3 = null;
                     IOUtils.closeQuietly((Closeable)var3);
                     throw var15;
                  }

                  var1 = null;
                  break label105;
               }

               try {
                  var3 = var1.readLine().trim();
                  break label117;
               } catch (IOException var12) {
               } finally {
                  ;
               }
            }

            IOUtils.closeQuietly((Closeable)var1);
            var17 = (String)var2;
            return var17;
         }

         IOUtils.closeQuietly((Closeable)var1);
         var17 = var3;
         return var17;
      }
   }

   private static BufferedReader zzk(String var0) throws IOException {
      StrictMode.ThreadPolicy var1 = StrictMode.allowThreadDiskReads();

      BufferedReader var5;
      try {
         FileReader var2 = new FileReader(var0);
         var5 = new BufferedReader(var2);
      } finally {
         StrictMode.setThreadPolicy(var1);
      }

      return var5;
   }
}
