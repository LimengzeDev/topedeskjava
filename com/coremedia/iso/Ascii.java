package com.coremedia.iso;

import java.io.UnsupportedEncodingException;

public final class Ascii {
   public static String convert(byte[] var0) {
      if (var0 != null) {
         try {
            String var2 = new String(var0, "us-ascii");
            return var2;
         } catch (UnsupportedEncodingException var1) {
            throw new Error(var1);
         }
      } else {
         return null;
      }
   }

   public static byte[] convert(String var0) {
      if (var0 != null) {
         try {
            byte[] var2 = var0.getBytes("us-ascii");
            return var2;
         } catch (UnsupportedEncodingException var1) {
            throw new Error(var1);
         }
      } else {
         return null;
      }
   }
}
