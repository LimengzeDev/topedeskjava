package com.tpln.core.utils;

import java.io.File;
import java.security.MessageDigest;

public class MD5Utils {
   public static String MD5(String var0) {
      char[] var6 = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

      Exception var10000;
      label32: {
         int var3;
         char[] var11;
         byte[] var13;
         boolean var10001;
         try {
            byte[] var10 = var0.getBytes();
            MessageDigest var7 = MessageDigest.getInstance("MD5");
            var7.update(var10);
            var13 = var7.digest();
            var3 = var13.length;
            var11 = new char[var3 * 2];
         } catch (Exception var9) {
            var10000 = var9;
            var10001 = false;
            break label32;
         }

         int var1 = 0;

         for(int var2 = 0; var1 < var3; ++var1) {
            byte var4 = var13[var1];
            int var5 = var2 + 1;
            var11[var2] = var6[var4 >>> 4 & 15];
            var2 = var5 + 1;
            var11[var5] = var6[var4 & 15];
         }

         try {
            var0 = new String(var11);
            return var0;
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
         }
      }

      Exception var12 = var10000;
      var12.printStackTrace();
      return null;
   }

   public static String exChange(String var0) {
      StringBuilder var3 = new StringBuilder();
      if (var0 != null) {
         for(int var2 = 0; var2 < var0.length(); ++var2) {
            char var1 = var0.charAt(var2);
            if (Character.isUpperCase(var1)) {
               var3.append(Character.toLowerCase(var1));
            } else if (Character.isLowerCase(var1)) {
               var3.append(Character.toUpperCase(var1));
            } else {
               var3.append(var1);
            }
         }
      }

      return var3.toString();
   }

   public static String fileGetMD5(File param0) {
      // $FF: Couldn't be decompiled
   }

   public static String getHexString(byte[] var0) {
      String var2 = "";

      for(int var1 = 0; var1 < var0.length; ++var1) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var2);
         var3.append(Integer.toString((var0[var1] & 255) + 256, 16).substring(1));
         var2 = var3.toString();
      }

      return var2;
   }
}
