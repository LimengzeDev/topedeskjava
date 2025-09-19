package androidx.exifinterface.media;

import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build.VERSION;
import android.system.ErrnoException;
import android.system.Os;
import android.util.Log;
import java.io.Closeable;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

class ExifInterfaceUtils {
   private static final String TAG = "ExifInterfaceUtils";

   private ExifInterfaceUtils() {
   }

   static String byteArrayToHexString(byte[] var0) {
      StringBuilder var2 = new StringBuilder(var0.length * 2);

      for(int var1 = 0; var1 < var0.length; ++var1) {
         var2.append(String.format("%02x", var0[var1]));
      }

      return var2.toString();
   }

   static void closeFileDescriptor(FileDescriptor var0) {
      if (VERSION.SDK_INT >= 21) {
         try {
            ExifInterfaceUtils.Api21Impl.close(var0);
         } catch (Exception var1) {
            Log.e("ExifInterfaceUtils", "Error closing fd.");
         }
      } else {
         Log.e("ExifInterfaceUtils", "closeFileDescriptor is called in API < 21, which must be wrong.");
      }

   }

   static void closeQuietly(Closeable var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (RuntimeException var1) {
            throw var1;
         } catch (Exception var2) {
         }
      }

   }

   static long[] convertToLongArray(Object var0) {
      if (!(var0 instanceof int[])) {
         return var0 instanceof long[] ? (long[])var0 : null;
      } else {
         int[] var3 = (int[])var0;
         long[] var2 = new long[var3.length];

         for(int var1 = 0; var1 < var3.length; ++var1) {
            var2[var1] = (long)var3[var1];
         }

         return var2;
      }
   }

   static int copy(InputStream var0, OutputStream var1) throws IOException {
      byte[] var4 = new byte[8192];
      int var2 = 0;

      while(true) {
         int var3 = var0.read(var4);
         if (var3 == -1) {
            return var2;
         }

         var2 += var3;
         var1.write(var4, 0, var3);
      }
   }

   static void copy(InputStream var0, OutputStream var1, int var2) throws IOException {
      byte[] var5 = new byte[8192];

      while(var2 > 0) {
         int var4 = Math.min(var2, 8192);
         int var3 = var0.read(var5, 0, var4);
         if (var3 != var4) {
            throw new IOException("Failed to copy the given amount of bytes from the inputstream to the output stream.");
         }

         var2 -= var3;
         var1.write(var5, 0, var3);
      }

   }

   static long parseSubSeconds(String var0) {
      int var1;
      long var2;
      try {
         var1 = Math.min(var0.length(), 3);
         var2 = Long.parseLong(var0.substring(0, var1));
      } catch (NumberFormatException var4) {
         return 0L;
      }

      while(var1 < 3) {
         var2 *= 10L;
         ++var1;
      }

      return var2;
   }

   static boolean startsWith(byte[] var0, byte[] var1) {
      if (var0 != null && var1 != null) {
         if (var0.length < var1.length) {
            return false;
         } else {
            for(int var2 = 0; var2 < var1.length; ++var2) {
               if (var0[var2] != var1[var2]) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   static class Api21Impl {
      private Api21Impl() {
      }

      static void close(FileDescriptor var0) throws ErrnoException {
         Os.close(var0);
      }

      static FileDescriptor dup(FileDescriptor var0) throws ErrnoException {
         return Os.dup(var0);
      }

      static long lseek(FileDescriptor var0, long var1, int var3) throws ErrnoException {
         return Os.lseek(var0, var1, var3);
      }
   }

   static class Api23Impl {
      private Api23Impl() {
      }

      static void setDataSource(MediaMetadataRetriever var0, MediaDataSource var1) {
         var0.setDataSource(var1);
      }
   }
}
