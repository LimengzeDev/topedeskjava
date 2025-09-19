package androidx.room.util;

import android.os.Build.VERSION;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;

public class FileUtil {
   private FileUtil() {
   }

   public static void copy(ReadableByteChannel var0, FileChannel var1) throws IOException {
      label272: {
         Throwable var10000;
         label276: {
            boolean var10001;
            label274: {
               try {
                  if (VERSION.SDK_INT > 23) {
                     var1.transferFrom(var0, 0L, Long.MAX_VALUE);
                     break label274;
                  }
               } catch (Throwable var35) {
                  var10000 = var35;
                  var10001 = false;
                  break label276;
               }

               InputStream var3;
               byte[] var4;
               OutputStream var5;
               try {
                  var3 = Channels.newInputStream(var0);
                  var5 = Channels.newOutputStream(var1);
                  var4 = new byte[4096];
               } catch (Throwable var34) {
                  var10000 = var34;
                  var10001 = false;
                  break label276;
               }

               while(true) {
                  int var2;
                  try {
                     var2 = var3.read(var4);
                  } catch (Throwable var32) {
                     var10000 = var32;
                     var10001 = false;
                     break label276;
                  }

                  if (var2 <= 0) {
                     break;
                  }

                  try {
                     var5.write(var4, 0, var2);
                  } catch (Throwable var33) {
                     var10000 = var33;
                     var10001 = false;
                     break label276;
                  }
               }
            }

            label252:
            try {
               var1.force(false);
               break label272;
            } catch (Throwable var31) {
               var10000 = var31;
               var10001 = false;
               break label252;
            }
         }

         Throwable var36 = var10000;
         var0.close();
         var1.close();
         throw var36;
      }

      var0.close();
      var1.close();
   }
}
