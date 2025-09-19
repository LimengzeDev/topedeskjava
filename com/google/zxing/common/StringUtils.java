package com.google.zxing.common;

import com.google.zxing.DecodeHintType;
import java.nio.charset.Charset;
import java.util.Map;

public final class StringUtils {
   private static final boolean ASSUME_SHIFT_JIS;
   private static final String EUC_JP = "EUC_JP";
   public static final String GB2312 = "GB2312";
   private static final String ISO88591 = "ISO8859_1";
   private static final String PLATFORM_DEFAULT_ENCODING;
   public static final String SHIFT_JIS = "SJIS";
   private static final String UTF8 = "UTF8";

   static {
      String var1 = Charset.defaultCharset().name();
      PLATFORM_DEFAULT_ENCODING = var1;
      boolean var0;
      if (!"SJIS".equalsIgnoreCase(var1) && !"EUC_JP".equalsIgnoreCase(var1)) {
         var0 = false;
      } else {
         var0 = true;
      }

      ASSUME_SHIFT_JIS = var0;
   }

   private StringUtils() {
   }

   public static String guessEncoding(byte[] var0, Map<DecodeHintType, ?> var1) {
      if (var1 != null && var1.containsKey(DecodeHintType.CHARACTER_SET)) {
         return var1.get(DecodeHintType.CHARACTER_SET).toString();
      } else {
         int var27 = var0.length;
         int var2 = var0.length;
         boolean var24 = true;
         int var6 = 0;
         boolean var12;
         if (var2 > 3 && var0[0] == -17 && var0[1] == -69 && var0[2] == -65) {
            var12 = true;
         } else {
            var12 = false;
         }

         int var16 = 0;
         boolean var5 = true;
         boolean var3 = true;
         int var13 = 0;
         int var8 = 0;
         int var7 = 0;
         int var25 = 0;
         int var23 = 0;
         int var22 = 0;
         int var4 = 0;
         int var10 = 0;
         int var17 = 0;

         int var11;
         for(int var15 = 0; var13 < var27 && (var24 || var5 || var3); var15 = var11) {
            int var28 = var0[var13] & 255;
            boolean var14 = var3;
            var2 = var8;
            int var18 = var25;
            int var19 = var23;
            int var20 = var22;
            if (var3) {
               label182: {
                  if (var8 > 0) {
                     var2 = var8;
                     if ((var28 & 128) != 0) {
                        var2 = var8 - 1;
                        var14 = var3;
                        var18 = var25;
                        var19 = var23;
                        var20 = var22;
                        break label182;
                     }
                  } else {
                     var14 = var3;
                     var2 = var8;
                     var18 = var25;
                     var19 = var23;
                     var20 = var22;
                     if ((var28 & 128) == 0) {
                        break label182;
                     }

                     var2 = var8;
                     if ((var28 & 64) != 0) {
                        var2 = var8 + 1;
                        if ((var28 & 32) == 0) {
                           var18 = var25 + 1;
                           var14 = var3;
                           var19 = var23;
                           var20 = var22;
                           break label182;
                        }

                        ++var2;
                        if ((var28 & 16) == 0) {
                           var19 = var23 + 1;
                           var14 = var3;
                           var18 = var25;
                           var20 = var22;
                           break label182;
                        }

                        var8 = var2 + 1;
                        var2 = var8;
                        if ((var28 & 8) == 0) {
                           var20 = var22 + 1;
                           var14 = var3;
                           var2 = var8;
                           var18 = var25;
                           var19 = var23;
                           break label182;
                        }
                     }
                  }

                  var14 = false;
                  var20 = var22;
                  var19 = var23;
                  var18 = var25;
               }
            }

            boolean var31 = var24;
            int var21 = var10;
            if (var24) {
               if (var28 > 127 && var28 < 160) {
                  var31 = false;
                  var21 = var10;
               } else {
                  var31 = var24;
                  var21 = var10;
                  if (var28 > 159) {
                     label163: {
                        if (var28 >= 192 && var28 != 215) {
                           var31 = var24;
                           var21 = var10;
                           if (var28 != 247) {
                              break label163;
                           }
                        }

                        var21 = var10 + 1;
                        var31 = var24;
                     }
                  }
               }
            }

            int var33 = var16;
            var23 = var6;
            boolean var32 = var5;
            var10 = var7;
            int var26 = var4;
            int var9 = var17;
            var11 = var15;
            if (var5) {
               label156: {
                  if (var7 > 0) {
                     if (var28 >= 64 && var28 != 127 && var28 <= 252) {
                        var10 = var7 - 1;
                        var33 = var16;
                        var23 = var6;
                        var32 = var5;
                        var26 = var4;
                        var9 = var17;
                        var11 = var15;
                        break label156;
                     }
                  } else if (var28 != 128 && var28 != 160 && var28 <= 239) {
                     if (var28 > 160 && var28 < 224) {
                        var33 = var16 + 1;
                        var11 = var15 + 1;
                        if (var11 > var4) {
                           var4 = var11;
                        }

                        var9 = 0;
                        var23 = var6;
                        var32 = var5;
                        var10 = var7;
                        var26 = var4;
                     } else {
                        int var29;
                        if (var28 > 127) {
                           ++var7;
                           var29 = var17 + 1;
                           if (var29 > var6) {
                              var6 = var29;
                              var29 = var29;
                           }
                        } else {
                           var29 = 0;
                        }

                        var11 = 0;
                        var33 = var16;
                        var23 = var6;
                        var32 = var5;
                        var10 = var7;
                        var26 = var4;
                        var9 = var29;
                     }
                     break label156;
                  }

                  var32 = false;
                  var11 = var15;
                  var9 = var17;
                  var26 = var4;
                  var10 = var7;
                  var23 = var6;
                  var33 = var16;
               }
            }

            ++var13;
            var16 = var33;
            var24 = var31;
            var6 = var23;
            var5 = var32;
            var3 = var14;
            var8 = var2;
            var7 = var10;
            var25 = var18;
            var23 = var19;
            var22 = var20;
            var4 = var26;
            var10 = var21;
            var17 = var9;
         }

         boolean var30 = var3;
         if (var3) {
            var30 = var3;
            if (var8 > 0) {
               var30 = false;
            }
         }

         var3 = var5;
         if (var5) {
            var3 = var5;
            if (var7 > 0) {
               var3 = false;
            }
         }

         if (!var30 || !var12 && var25 + var23 + var22 <= 0) {
            if (var3 && (ASSUME_SHIFT_JIS || var4 >= 3 || var6 >= 3)) {
               return "SJIS";
            } else if (var24 && var3) {
               return (var4 != 2 || var16 != 2) && var10 * 10 < var27 ? "ISO8859_1" : "SJIS";
            } else if (var24) {
               return "ISO8859_1";
            } else if (var3) {
               return "SJIS";
            } else {
               return var30 ? "UTF8" : PLATFORM_DEFAULT_ENCODING;
            }
         } else {
            return "UTF8";
         }
      }
   }
}
