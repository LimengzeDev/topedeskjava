package com.tpln.verification.utils;

import android.text.TextUtils;
import android.util.Base64;
import java.nio.charset.Charset;
import java.security.Key;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\f"},
   d2 = {"Lcom/tpln/verification/utils/AESUtil;", "", "()V", "ALGORITHM", "", "ALGORITHMSTR", "encode", "content", "key", "encrypt", "", "encryptKey", "verification_release"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class AESUtil {
   private static final String ALGORITHM = "AES";
   private static final String ALGORITHMSTR = "AES/ECB/PKCS7Padding";
   public static final AESUtil INSTANCE = new AESUtil();

   private AESUtil() {
   }

   private final byte[] encrypt(String var1, String var2) throws Exception {
      Charset var3 = Charsets.UTF_8;
      Objects.requireNonNull(var1, "null cannot be cast to non-null type java.lang.String");
      byte[] var4 = var1.getBytes(var3);
      Intrinsics.checkNotNullExpressionValue(var4, "(this as java.lang.String).getBytes(charset)");
      SecretKeySpec var7 = new SecretKeySpec(var4, ALGORITHM);
      Cipher var5 = Cipher.getInstance(ALGORITHMSTR);
      var5.init(1, (Key)var7);
      var3 = Charset.forName("UTF-8");
      Intrinsics.checkNotNullExpressionValue(var3, "Charset.forName(charsetName)");
      Objects.requireNonNull(var2, "null cannot be cast to non-null type java.lang.String");
      byte[] var6 = var2.getBytes(var3);
      Intrinsics.checkNotNullExpressionValue(var6, "(this as java.lang.String).getBytes(charset)");
      var4 = var5.doFinal(var6);
      Intrinsics.checkNotNullExpressionValue(var4, "cipher.doFinal(content.toByteArray(charset(\"UTF-8\")))");
      return var4;
   }

   public final String encode(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "content");
      Intrinsics.checkNotNullParameter(var2, "key");
      if (TextUtils.isEmpty((CharSequence)var1)) {
         return var1;
      } else {
         boolean var3;
         if (((CharSequence)var2).length() == 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            return var1;
         } else {
            try {
               byte[] var5 = Base64.encode(this.encrypt(var2, var1), 0);
               Intrinsics.checkNotNullExpressionValue(var5, "encode(result, Base64.DEFAULT)");
               var2 = new String(var5, Charsets.UTF_8);
               if (StringsKt.contains$default((CharSequence)var2, (CharSequence)"\n", false, 2, (Object)null)) {
                  var1 = StringsKt.replace$default(var2, "\n", "", false, 4, (Object)null);
                  return var1;
               } else {
                  return var2;
               }
            } catch (Exception var4) {
               var4.printStackTrace();
               return "";
            }
         }
      }
   }
}
