package okio;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u000e\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\nH\u0000\u001a\u0016\u0010\u000b\u001a\u00020\n*\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u0001H\u0000\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u001c\u0010\u0006\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\u0005¨\u0006\r"},
   d2 = {"BASE64", "", "getBASE64$annotations", "()V", "getBASE64", "()[B", "BASE64_URL_SAFE", "getBASE64_URL_SAFE$annotations", "getBASE64_URL_SAFE", "decodeBase64ToArray", "", "encodeBase64", "map", "okio"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class _Base64Kt {
   private static final byte[] BASE64;
   private static final byte[] BASE64_URL_SAFE;

   static {
      BASE64 = ByteString.Companion.encodeUtf8("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").getData$okio();
      BASE64_URL_SAFE = ByteString.Companion.encodeUtf8("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_").getData$okio();
   }

   public static final byte[] decodeBase64ToArray(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");

      int var1;
      int var4;
      for(var4 = var0.length(); var4 > 0; --var4) {
         var1 = var0.charAt(var4 - 1);
         if (var1 != 61 && var1 != 10 && var1 != 13 && var1 != 32 && var1 != 9) {
            break;
         }
      }

      int var10 = (int)((long)var4 * 6L / 8L);
      byte[] var11 = new byte[var10];
      int var2;
      int var3;
      if (var4 > 0) {
         int var8 = 0;
         int var5 = 0;
         int var7 = 0;
         int var6 = 0;

         while(true) {
            int var9 = var8 + 1;
            char var14 = var0.charAt(var8);
            boolean var13;
            if ('A' <= var14 && var14 <= 'Z') {
               var13 = true;
            } else {
               var13 = false;
            }

            label104: {
               if (var13) {
                  var1 = var14 - 65;
               } else {
                  if ('a' <= var14 && var14 <= 'z') {
                     var13 = true;
                  } else {
                     var13 = false;
                  }

                  if (var13) {
                     var1 = var14 - 71;
                  } else {
                     if ('0' <= var14 && var14 <= '9') {
                        var13 = true;
                     } else {
                        var13 = false;
                     }

                     if (var13) {
                        var1 = var14 + 4;
                     } else if (var14 != '+' && var14 != '-') {
                        if (var14 != '/' && var14 != '_') {
                           var1 = var5;
                           var3 = var7;
                           var2 = var6;
                           if (var14 != '\n') {
                              var1 = var5;
                              var3 = var7;
                              var2 = var6;
                              if (var14 != '\r') {
                                 var1 = var5;
                                 var3 = var7;
                                 var2 = var6;
                                 if (var14 != ' ') {
                                    if (var14 != '\t') {
                                       return null;
                                    }

                                    var1 = var5;
                                    var3 = var7;
                                    var2 = var6;
                                 }
                              }
                           }
                           break label104;
                        }

                        var1 = 63;
                     } else {
                        var1 = 62;
                     }
                  }
               }

               var6 = var6 << 6 | var1;
               ++var7;
               var1 = var5;
               var3 = var7;
               var2 = var6;
               if (var7 % 4 == 0) {
                  var1 = var5 + 1;
                  var11[var5] = (byte)(var6 >> 16);
                  var2 = var1 + 1;
                  var11[var1] = (byte)(var6 >> 8);
                  var1 = var2 + 1;
                  var11[var2] = (byte)var6;
                  var2 = var6;
                  var3 = var7;
               }
            }

            if (var9 >= var4) {
               break;
            }

            var8 = var9;
            var5 = var1;
            var7 = var3;
            var6 = var2;
         }
      } else {
         var3 = 0;
         var1 = 0;
         var2 = 0;
      }

      var3 %= 4;
      if (var3 != 1) {
         if (var3 != 2) {
            if (var3 == 3) {
               var2 <<= 6;
               var3 = var1 + 1;
               var11[var1] = (byte)(var2 >> 16);
               var1 = var3 + 1;
               var11[var3] = (byte)(var2 >> 8);
            }
         } else {
            var11[var1] = (byte)(var2 << 12 >> 16);
            ++var1;
         }

         if (var1 == var10) {
            return var11;
         } else {
            byte[] var12 = Arrays.copyOf(var11, var1);
            Intrinsics.checkNotNullExpressionValue(var12, "java.util.Arrays.copyOf(this, newSize)");
            return var12;
         }
      } else {
         return null;
      }
   }

   public static final String encodeBase64(byte[] var0, byte[] var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "map");
      byte[] var10 = new byte[(var0.length + 2) / 3 * 4];
      int var5 = var0.length - var0.length % 3;
      int var4 = 0;

      int var3;
      int var6;
      for(var3 = 0; var4 < var5; ++var4) {
         var6 = var4 + 1;
         int var8 = var0[var4];
         var4 = var6 + 1;
         byte var7 = var0[var6];
         byte var13 = var0[var4];
         int var9 = var3 + 1;
         var10[var3] = var1[(var8 & 255) >> 2];
         var3 = var9 + 1;
         var10[var9] = var1[(var8 & 3) << 4 | (var7 & 255) >> 4];
         var8 = var3 + 1;
         var10[var3] = var1[(var7 & 15) << 2 | (var13 & 255) >> 6];
         var3 = var8 + 1;
         var10[var8] = var1[var13 & 63];
      }

      var5 = var0.length - var5;
      byte var12;
      if (var5 != 1) {
         if (var5 == 2) {
            var12 = var0[var4];
            byte var11 = var0[var4 + 1];
            var6 = var3 + 1;
            var10[var3] = var1[(var12 & 255) >> 2];
            var3 = var6 + 1;
            var10[var6] = var1[(var12 & 3) << 4 | (var11 & 255) >> 4];
            var10[var3] = var1[(var11 & 15) << 2];
            var10[var3 + 1] = (byte)61;
         }
      } else {
         var12 = var0[var4];
         var4 = var3 + 1;
         var10[var3] = var1[(var12 & 255) >> 2];
         var3 = var4 + 1;
         var10[var4] = var1[(var12 & 3) << 4];
         byte var2 = (byte)61;
         var10[var3] = var2;
         var10[var3 + 1] = var2;
      }

      return _JvmPlatformKt.toUtf8String(var10);
   }

   // $FF: synthetic method
   public static String encodeBase64$default(byte[] var0, byte[] var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = BASE64;
      }

      return encodeBase64(var0, var1);
   }

   public static final byte[] getBASE64() {
      return BASE64;
   }

   // $FF: synthetic method
   public static void getBASE64$annotations() {
   }

   public static final byte[] getBASE64_URL_SAFE() {
      return BASE64_URL_SAFE;
   }

   // $FF: synthetic method
   public static void getBASE64_URL_SAFE$annotations() {
   }
}
