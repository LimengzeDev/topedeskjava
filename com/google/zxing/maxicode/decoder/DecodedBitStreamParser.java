package com.google.zxing.maxicode.decoder;

import com.google.zxing.common.DecoderResult;
import java.text.DecimalFormat;
import java.util.List;

final class DecodedBitStreamParser {
   private static final char ECI = '\ufffa';
   private static final char FS = '\u001c';
   private static final char GS = '\u001d';
   private static final char LATCHA = '\ufff7';
   private static final char LATCHB = '\ufff8';
   private static final char LOCK = '\ufff9';
   private static final char NS = '\ufffb';
   private static final char PAD = '￼';
   private static final char RS = '\u001e';
   private static final String[] SETS = new String[]{"\nABCDEFGHIJKLMNOPQRSTUVWXYZ\ufffa\u001c\u001d\u001e\ufffb ￼\"#$%&'()*+,-./0123456789:\ufff1\ufff2\ufff3\ufff4\ufff8", "`abcdefghijklmnopqrstuvwxyz\ufffa\u001c\u001d\u001e\ufffb{￼}~\u007f;<=>?[\\]^_ ,./:@!|￼\ufff5\ufff6￼\ufff0\ufff2\ufff3\ufff4\ufff7", "ÀÁÂÃÄÅÆÇÈÉÊËÌÍÎÏÐÑÒÓÔÕÖ×ØÙÚ\ufffa\u001c\u001d\u001eÛÜÝÞßª¬±²³µ¹º¼½¾\u0080\u0081\u0082\u0083\u0084\u0085\u0086\u0087\u0088\u0089\ufff7 \ufff9\ufff3\ufff4\ufff8", "àáâãäåæçèéêëìíîïðñòóôõö÷øùú\ufffa\u001c\u001d\u001e\ufffbûüýþÿ¡¨«¯°´·¸»¿\u008a\u008b\u008c\u008d\u008e\u008f\u0090\u0091\u0092\u0093\u0094\ufff7 \ufff2\ufff9\ufff4\ufff8", "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\ufffa￼￼\u001b\ufffb\u001c\u001d\u001e\u001f\u009f ¢£¤¥¦§©\u00ad®¶\u0095\u0096\u0097\u0098\u0099\u009a\u009b\u009c\u009d\u009e\ufff7 \ufff2\ufff3\ufff9\ufff8", "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?"};
   private static final char SHIFTA = '\ufff0';
   private static final char SHIFTB = '\ufff1';
   private static final char SHIFTC = '\ufff2';
   private static final char SHIFTD = '\ufff3';
   private static final char SHIFTE = '\ufff4';
   private static final char THREESHIFTA = '\ufff6';
   private static final char TWOSHIFTA = '\ufff5';

   private DecodedBitStreamParser() {
   }

   static DecoderResult decode(byte[] var0, int var1) {
      StringBuilder var4 = new StringBuilder(144);
      if (var1 != 2 && var1 != 3) {
         if (var1 != 4) {
            if (var1 == 5) {
               var4.append(getMessage(var0, 1, 77));
            }
         } else {
            var4.append(getMessage(var0, 1, 93));
         }
      } else {
         String var3;
         if (var1 == 2) {
            int var2 = getPostCode2(var0);
            var3 = (new DecimalFormat("0000000000".substring(0, getPostCode2Length(var0)))).format((long)var2);
         } else {
            var3 = getPostCode3(var0);
         }

         DecimalFormat var6 = new DecimalFormat("000");
         String var5 = var6.format((long)getCountry(var0));
         String var8 = var6.format((long)getServiceClass(var0));
         var4.append(getMessage(var0, 10, 84));
         StringBuilder var7;
         if (var4.toString().startsWith("[)>\u001e01\u001d")) {
            var7 = new StringBuilder();
            var7.append(var3);
            var7.append('\u001d');
            var7.append(var5);
            var7.append('\u001d');
            var7.append(var8);
            var7.append('\u001d');
            var4.insert(9, var7.toString());
         } else {
            var7 = new StringBuilder();
            var7.append(var3);
            var7.append('\u001d');
            var7.append(var5);
            var7.append('\u001d');
            var7.append(var8);
            var7.append('\u001d');
            var4.insert(0, var7.toString());
         }
      }

      return new DecoderResult(var0, var4.toString(), (List)null, String.valueOf(var1));
   }

   private static int getBit(int var0, byte[] var1) {
      --var0;
      return (1 << 5 - var0 % 6 & var1[var0 / 6]) == 0 ? 0 : 1;
   }

   private static int getCountry(byte[] var0) {
      return getInt(var0, new byte[]{53, 54, 43, 44, 45, 46, 47, 48, 37, 38});
   }

   private static int getInt(byte[] var0, byte[] var1) {
      if (var1.length == 0) {
         throw new IllegalArgumentException();
      } else {
         int var3 = 0;

         int var2;
         for(var2 = 0; var3 < var1.length; ++var3) {
            var2 += getBit(var1[var3], var0) << var1.length - var3 - 1;
         }

         return var2;
      }
   }

   private static String getMessage(byte[] var0, int var1, int var2) {
      StringBuilder var13 = new StringBuilder();
      int var7 = var1;
      int var4 = 0;
      int var6 = -1;

      int var5;
      for(int var8 = 0; var7 < var1 + var2; var8 = var5) {
         label46: {
            label45: {
               char var3 = SETS[var4].charAt(var0[var7]);
               var5 = var4;
               switch (var3) {
                  case '\ufff0':
                  case '\ufff1':
                  case '\ufff2':
                  case '\ufff3':
                  case '\ufff4':
                     var8 = var3 - '\ufff0';
                     var6 = 1;
                     var5 = var4;
                     var4 = var8;
                     break label46;
                  case '\ufff5':
                     var6 = 2;
                     break;
                  case '\ufff6':
                     var6 = 3;
                     break;
                  case '\ufff7':
                     var5 = 0;
                     break label45;
                  case '\ufff8':
                     var5 = 1;
                  case '\ufff9':
                     break label45;
                  case '\ufffa':
                  default:
                     var13.append(var3);
                     var5 = var8;
                     break label46;
                  case '\ufffb':
                     ++var7;
                     byte var14 = var0[var7];
                     ++var7;
                     byte var9 = var0[var7];
                     ++var7;
                     byte var10 = var0[var7];
                     ++var7;
                     byte var11 = var0[var7];
                     ++var7;
                     byte var12 = var0[var7];
                     var13.append((new DecimalFormat("000000000")).format((long)((var14 << 24) + (var9 << 18) + (var10 << 12) + (var11 << 6) + var12)));
                     var5 = var8;
                     break label46;
               }

               var5 = var4;
               var4 = 0;
               break label46;
            }

            var6 = -1;
            var4 = var5;
            var5 = var8;
         }

         if (var6 == 0) {
            var4 = var5;
         }

         ++var7;
         --var6;
      }

      while(var13.length() > 0 && var13.charAt(var13.length() - 1) == '￼') {
         var13.setLength(var13.length() - 1);
      }

      return var13.toString();
   }

   private static int getPostCode2(byte[] var0) {
      return getInt(var0, new byte[]{33, 34, 35, 36, 25, 26, 27, 28, 29, 30, 19, 20, 21, 22, 23, 24, 13, 14, 15, 16, 17, 18, 7, 8, 9, 10, 11, 12, 1, 2});
   }

   private static int getPostCode2Length(byte[] var0) {
      return getInt(var0, new byte[]{39, 40, 41, 42, 31, 32});
   }

   private static String getPostCode3(byte[] var0) {
      String[] var1 = SETS;
      return String.valueOf(new char[]{var1[0].charAt(getInt(var0, new byte[]{39, 40, 41, 42, 31, 32})), var1[0].charAt(getInt(var0, new byte[]{33, 34, 35, 36, 25, 26})), var1[0].charAt(getInt(var0, new byte[]{27, 28, 29, 30, 19, 20})), var1[0].charAt(getInt(var0, new byte[]{21, 22, 23, 24, 13, 14})), var1[0].charAt(getInt(var0, new byte[]{15, 16, 17, 18, 7, 8})), var1[0].charAt(getInt(var0, new byte[]{9, 10, 11, 12, 1, 2}))});
   }

   private static int getServiceClass(byte[] var0) {
      return getInt(var0, new byte[]{55, 56, 57, 58, 59, 60, 49, 50, 51, 52});
   }
}
