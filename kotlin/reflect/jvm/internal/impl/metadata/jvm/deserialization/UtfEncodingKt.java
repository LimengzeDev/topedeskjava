package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.jvm.internal.Intrinsics;

public final class UtfEncodingKt {
   public static final byte[] stringsToBytes(String[] var0) {
      Intrinsics.checkNotNullParameter(var0, "strings");
      int var3 = var0.length;
      int var1 = 0;

      int var2;
      for(var2 = 0; var1 < var3; ++var1) {
         var2 += var0[var1].length();
      }

      byte[] var7 = new byte[var2];
      int var4 = var0.length;
      var1 = 0;

      for(var2 = 0; var1 < var4; ++var1) {
         String var6 = var0[var1];
         int var5 = var6.length();

         for(var3 = 0; var3 < var5; ++var2) {
            var7[var2] = (byte)var6.charAt(var3);
            ++var3;
         }
      }

      return var7;
   }
}
