package io.sentry.android.core;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.UUID;

final class Installation {
   static final String INSTALLATION = "INSTALLATION";
   private static final Charset UTF_8 = Charset.forName("UTF-8");
   static String deviceId;

   private Installation() {
   }

   public static String id(Context var0) throws RuntimeException {
      Class var1 = Installation.class;
      synchronized(var1){}

      Throwable var10000;
      label313: {
         String var34;
         boolean var10001;
         label319: {
            File var2;
            try {
               if (deviceId != null) {
                  break label319;
               }

               var2 = new File(var0.getFilesDir(), "INSTALLATION");
            } catch (Throwable var30) {
               var10000 = var30;
               var10001 = false;
               break label313;
            }

            label305: {
               try {
                  if (!var2.exists()) {
                     var34 = writeInstallationFile(var2);
                     deviceId = var34;
                     return var34;
                  }
               } catch (Throwable var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label305;
               }

               label298:
               try {
                  deviceId = readInstallationFile(var2);
                  break label319;
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  break label298;
               }
            }

            Throwable var36 = var10000;

            try {
               RuntimeException var33 = new RuntimeException(var36);
               throw var33;
            } catch (Throwable var28) {
               var10000 = var28;
               var10001 = false;
               break label313;
            }
         }

         try {
            var34 = deviceId;
         } catch (Throwable var29) {
            var10000 = var29;
            var10001 = false;
            break label313;
         }

         return var34;
      }

      Throwable var35 = var10000;
      throw var35;
   }

   static String readInstallationFile(File var0) throws IOException {
      RandomAccessFile var8 = new RandomAccessFile(var0, "r");

      String var9;
      try {
         byte[] var1 = new byte[(int)var8.length()];
         var8.readFully(var1);
         var9 = new String(var1, UTF_8);
      } catch (Throwable var7) {
         try {
            var8.close();
         } catch (Throwable var6) {
            var7.addSuppressed(var6);
            throw var7;
         }

         throw var7;
      }

      var8.close();
      return var9;
   }

   static String writeInstallationFile(File var0) throws IOException {
      FileOutputStream var1 = new FileOutputStream(var0);

      String var8;
      try {
         var8 = UUID.randomUUID().toString();
         var1.write(var8.getBytes(UTF_8));
         var1.flush();
      } catch (Throwable var7) {
         try {
            var1.close();
         } catch (Throwable var6) {
            var7.addSuppressed(var6);
            throw var7;
         }

         throw var7;
      }

      var1.close();
      return var8;
   }
}
