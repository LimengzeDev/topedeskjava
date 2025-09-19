package com.alibaba.sdk.android.oss.common.utils;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class IOUtils {
   private static final int BUFFER_SIZE = 4096;

   public static byte[] readStreamAsBytesArray(InputStream var0) throws IOException {
      if (var0 == null) {
         return new byte[0];
      } else {
         ByteArrayOutputStream var2 = new ByteArrayOutputStream();
         byte[] var3 = new byte[4096];

         while(true) {
            int var1 = var0.read(var3);
            if (var1 <= -1) {
               var2.flush();
               safeClose((OutputStream)var2);
               return var2.toByteArray();
            }

            var2.write(var3, 0, var1);
         }
      }
   }

   public static byte[] readStreamAsBytesArray(InputStream var0, int var1) throws IOException {
      if (var0 == null) {
         return new byte[0];
      } else {
         ByteArrayOutputStream var8 = new ByteArrayOutputStream();
         byte[] var7 = new byte[4096];
         long var3 = 0L;

         while(true) {
            long var5 = (long)var1;
            if (var3 >= var5) {
               break;
            }

            int var2 = var0.read(var7, 0, Math.min(2048, (int)(var5 - var3)));
            if (var2 <= -1) {
               break;
            }

            var8.write(var7, 0, var2);
            var3 += (long)var2;
         }

         var8.flush();
         safeClose((OutputStream)var8);
         return var8.toByteArray();
      }
   }

   public static String readStreamAsString(InputStream param0, String param1) throws IOException {
      // $FF: Couldn't be decompiled
   }

   public static void safeClose(InputStream var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (IOException var1) {
         }
      }

   }

   public static void safeClose(OutputStream var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (IOException var1) {
         }
      }

   }
}
