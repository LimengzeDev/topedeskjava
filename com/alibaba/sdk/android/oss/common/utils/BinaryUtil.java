package com.alibaba.sdk.android.oss.common.utils;

import android.util.Base64;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class BinaryUtil {
   public static String calculateBase64Md5(String var0) throws IOException {
      return toBase64String(calculateMd5(var0));
   }

   public static String calculateBase64Md5(byte[] var0) {
      return toBase64String(calculateMd5(var0));
   }

   public static byte[] calculateMd5(String var0) throws IOException {
      boolean var10001;
      byte[] var2;
      MessageDigest var3;
      FileInputStream var5;
      try {
         var3 = MessageDigest.getInstance("MD5");
         var2 = new byte[10240];
         File var4 = new File(var0);
         var5 = new FileInputStream(var4);
      } catch (NoSuchAlgorithmException var9) {
         var10001 = false;
         throw new RuntimeException("MD5 algorithm not found.");
      }

      while(true) {
         int var1;
         try {
            var1 = var5.read(var2);
         } catch (NoSuchAlgorithmException var7) {
            var10001 = false;
            break;
         }

         if (var1 == -1) {
            try {
               var5.close();
               byte[] var10 = var3.digest();
               return var10;
            } catch (NoSuchAlgorithmException var6) {
               var10001 = false;
               break;
            }
         }

         try {
            var3.update(var2, 0, var1);
         } catch (NoSuchAlgorithmException var8) {
            var10001 = false;
            break;
         }
      }

      throw new RuntimeException("MD5 algorithm not found.");
   }

   public static byte[] calculateMd5(byte[] var0) {
      MessageDigest var1;
      try {
         var1 = MessageDigest.getInstance("MD5");
      } catch (NoSuchAlgorithmException var2) {
         throw new RuntimeException("MD5 algorithm not found.");
      }

      var1.update(var0);
      return var1.digest();
   }

   public static String calculateMd5Str(String var0) throws IOException {
      return getMd5StrFromBytes(calculateMd5(var0));
   }

   public static String calculateMd5Str(byte[] var0) {
      return getMd5StrFromBytes(calculateMd5(var0));
   }

   private static String convertHashToString(byte[] var0) {
      String var2 = "";

      for(int var1 = 0; var1 < var0.length; ++var1) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var2);
         var3.append(Integer.toString((var0[var1] & 255) + 256, 16).substring(1));
         var2 = var3.toString();
      }

      return var2.toLowerCase();
   }

   public static String fileToSHA1(String param0) {
      // $FF: Couldn't be decompiled
   }

   public static byte[] fromBase64String(String var0) {
      return Base64.decode(var0, 0);
   }

   public static String getMd5StrFromBytes(byte[] var0) {
      if (var0 == null) {
         return "";
      } else {
         StringBuilder var2 = new StringBuilder();

         for(int var1 = 0; var1 < var0.length; ++var1) {
            var2.append(String.format("%02x", var0[var1]));
         }

         return var2.toString();
      }
   }

   public static String toBase64String(byte[] var0) {
      return (new String(Base64.encode(var0, 0))).trim();
   }
}
