package io.sentry.util;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public final class FileUtils {
   public static boolean deleteRecursively(File var0) {
      if (var0 != null && var0.exists()) {
         if (var0.isFile()) {
            return var0.delete();
         } else {
            File[] var3 = var0.listFiles();
            if (var3 == null) {
               return true;
            } else {
               int var2 = var3.length;

               for(int var1 = 0; var1 < var2; ++var1) {
                  if (!deleteRecursively(var3[var1])) {
                     return false;
                  }
               }

               return var0.delete();
            }
         }
      } else {
         return true;
      }
   }

   public static String readText(File var0) throws IOException {
      if (var0 != null && var0.exists() && var0.isFile() && var0.canRead()) {
         StringBuilder var1 = new StringBuilder();
         BufferedReader var33 = new BufferedReader(new FileReader(var0));

         Throwable var10000;
         label349: {
            boolean var10001;
            String var2;
            try {
               var2 = var33.readLine();
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label349;
            }

            if (var2 != null) {
               try {
                  var1.append(var2);
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  break label349;
               }
            }

            while(true) {
               try {
                  var2 = var33.readLine();
               } catch (Throwable var30) {
                  var10000 = var30;
                  var10001 = false;
                  break;
               }

               if (var2 == null) {
                  var33.close();
                  return var1.toString();
               }

               try {
                  var1.append("\n");
                  var1.append(var2);
               } catch (Throwable var29) {
                  var10000 = var29;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var34 = var10000;

         try {
            var33.close();
         } catch (Throwable var28) {
            var34.addSuppressed(var28);
            throw var34;
         }

         throw var34;
      } else {
         return null;
      }
   }
}
