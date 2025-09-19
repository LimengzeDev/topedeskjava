package ren.yale.android.cachewebviewlib.utils;

import java.security.MessageDigest;

public class MD5Utils {
   public static String bytesToHex(byte[] var0, boolean var1) {
      StringBuffer var5 = new StringBuffer();

      for(int var2 = 0; var2 < var0.length; ++var2) {
         byte var4 = var0[var2];
         int var3 = var4;
         if (var4 < 0) {
            var3 = var4 + 256;
         }

         if (var3 < 16) {
            var5.append("0");
         }

         var5.append(Integer.toHexString(var3));
      }

      if (var1) {
         return var5.toString().toUpperCase();
      } else {
         return var5.toString().toLowerCase();
      }
   }

   public static String getMD5(String var0) {
      return getMD5(var0, true);
   }

   public static String getMD5(String var0, boolean var1) {
      try {
         var0 = bytesToHex(MessageDigest.getInstance("MD5").digest(var0.getBytes()), var1);
      } catch (Exception var2) {
         var2.printStackTrace();
         var0 = "";
      }

      return var0;
   }
}
