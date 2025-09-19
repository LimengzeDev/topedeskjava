package com.tpln.verification.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

@Metadata(
   d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0006"},
   d2 = {"Lcom/tpln/verification/utils/MD5Util;", "", "()V", "encode", "", "text", "verification_release"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class MD5Util {
   public static final MD5Util INSTANCE = new MD5Util();

   private MD5Util() {
   }

   public final String encode(String var1) {
      Intrinsics.checkNotNullParameter(var1, "text");

      NoSuchAlgorithmException var10000;
      label60: {
         StringBuffer var6;
         byte[] var7;
         boolean var10001;
         try {
            MessageDigest var5 = MessageDigest.getInstance("MD5");
            Intrinsics.checkNotNullExpressionValue(var5, "getInstance(\"MD5\")");
            byte[] var14 = var1.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(var14, "(this as java.lang.String).getBytes(charset)");
            var7 = var5.digest(var14);
            Intrinsics.checkNotNullExpressionValue(var7, "instance.digest(text.toByteArray())");
            var6 = new StringBuffer();
         } catch (NoSuchAlgorithmException var13) {
            var10000 = var13;
            var10001 = false;
            break label60;
         }

         int var2 = 0;

         int var3;
         try {
            var3 = var7.length;
         } catch (NoSuchAlgorithmException var11) {
            var10000 = var11;
            var10001 = false;
            break label60;
         }

         while(var2 < var3) {
            byte var4 = var7[var2];
            ++var2;

            String var16;
            try {
               var16 = Integer.toHexString(var4 & 255);
            } catch (NoSuchAlgorithmException var10) {
               var10000 = var10;
               var10001 = false;
               break label60;
            }

            var1 = var16;

            try {
               if (var16.length() < 2) {
                  var1 = Intrinsics.stringPlus("0", var16);
               }
            } catch (NoSuchAlgorithmException var12) {
               var10000 = var12;
               var10001 = false;
               break label60;
            }

            try {
               var6.append(var1);
            } catch (NoSuchAlgorithmException var9) {
               var10000 = var9;
               var10001 = false;
               break label60;
            }
         }

         try {
            var1 = var6.toString();
            Intrinsics.checkNotNullExpressionValue(var1, "sb.toString()");
            return var1;
         } catch (NoSuchAlgorithmException var8) {
            var10000 = var8;
            var10001 = false;
         }
      }

      NoSuchAlgorithmException var15 = var10000;
      var15.printStackTrace();
      return "";
   }
}
