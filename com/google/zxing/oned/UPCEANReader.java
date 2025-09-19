package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitArray;
import java.util.Arrays;
import java.util.Map;

public abstract class UPCEANReader extends OneDReader {
   static final int[] END_PATTERN = new int[]{1, 1, 1, 1, 1, 1};
   static final int[][] L_AND_G_PATTERNS;
   static final int[][] L_PATTERNS;
   private static final float MAX_AVG_VARIANCE = 0.48F;
   private static final float MAX_INDIVIDUAL_VARIANCE = 0.7F;
   static final int[] MIDDLE_PATTERN = new int[]{1, 1, 1, 1, 1};
   static final int[] START_END_PATTERN = new int[]{1, 1, 1};
   private final StringBuilder decodeRowStringBuffer = new StringBuilder(20);
   private final EANManufacturerOrgSupport eanManSupport = new EANManufacturerOrgSupport();
   private final UPCEANExtensionSupport extensionReader = new UPCEANExtensionSupport();

   static {
      int var0 = 10;
      int[][] var2 = new int[][]{{3, 2, 1, 1}, {2, 2, 2, 1}, {2, 1, 2, 2}, {1, 4, 1, 1}, {1, 1, 3, 2}, {1, 2, 3, 1}, {1, 1, 1, 4}, {1, 3, 1, 2}, {1, 2, 1, 3}, {3, 1, 1, 2}};
      L_PATTERNS = var2;
      int[][] var3 = new int[20][];
      L_AND_G_PATTERNS = var3;
      System.arraycopy(var2, 0, var3, 0, 10);

      while(var0 < 20) {
         int[] var4 = L_PATTERNS[var0 - 10];
         int[] var5 = new int[var4.length];

         for(int var1 = 0; var1 < var4.length; ++var1) {
            var5[var1] = var4[var4.length - var1 - 1];
         }

         L_AND_G_PATTERNS[var0] = var5;
         ++var0;
      }

   }

   protected UPCEANReader() {
   }

   static boolean checkStandardUPCEANChecksum(CharSequence var0) throws FormatException {
      int var1 = var0.length();
      if (var1 == 0) {
         return false;
      } else {
         --var1;
         int var2 = Character.digit(var0.charAt(var1), 10);
         return getStandardUPCEANChecksum(var0.subSequence(0, var1)) == var2;
      }
   }

   static int decodeDigit(BitArray var0, int[] var1, int var2, int[][] var3) throws NotFoundException {
      recordPattern(var0, var2, var1);
      int var8 = var3.length;
      float var5 = 0.48F;
      int var7 = -1;

      float var4;
      for(var2 = 0; var2 < var8; var5 = var4) {
         float var6 = patternMatchVariance(var1, var3[var2], 0.7F);
         var4 = var5;
         if (var6 < var5) {
            var7 = var2;
            var4 = var6;
         }

         ++var2;
      }

      if (var7 >= 0) {
         return var7;
      } else {
         throw NotFoundException.getNotFoundInstance();
      }
   }

   static int[] findGuardPattern(BitArray var0, int var1, boolean var2, int[] var3) throws NotFoundException {
      return findGuardPattern(var0, var1, var2, var3, new int[var3.length]);
   }

   private static int[] findGuardPattern(BitArray var0, int var1, boolean var2, int[] var3, int[] var4) throws NotFoundException {
      int var8 = var0.getSize();
      if (var2) {
         var1 = var0.getNextUnset(var1);
      } else {
         var1 = var0.getNextSet(var1);
      }

      int var9 = var3.length;
      int var7 = 0;
      int var5 = var1;
      int var6 = var1;

      for(var1 = var7; var6 < var8; ++var6) {
         if (var0.get(var6) != var2) {
            int var10002 = var4[var1]++;
         } else {
            if (var1 == var9 - 1) {
               if (patternMatchVariance(var4, var3, 0.7F) < 0.48F) {
                  return new int[]{var5, var6};
               }

               var5 += var4[0] + var4[1];
               var7 = var1 - 1;
               System.arraycopy(var4, 2, var4, 0, var7);
               var4[var7] = 0;
               var4[var1] = 0;
               --var1;
            } else {
               ++var1;
            }

            var4[var1] = 1;
            var2 ^= true;
         }
      }

      throw NotFoundException.getNotFoundInstance();
   }

   static int[] findStartGuardPattern(BitArray var0) throws NotFoundException {
      int[] var6 = new int[START_END_PATTERN.length];
      int[] var5 = null;
      boolean var4 = false;
      int var1 = 0;

      while(!var4) {
         var5 = START_END_PATTERN;
         Arrays.fill(var6, 0, var5.length, 0);
         var5 = findGuardPattern(var0, var1, false, var5, var6);
         int var2 = var5[0];
         var1 = var5[1];
         int var3 = var2 - (var1 - var2);
         if (var3 >= 0) {
            var4 = var0.isRange(var3, var2, false);
         }
      }

      return var5;
   }

   static int getStandardUPCEANChecksum(CharSequence var0) throws FormatException {
      int var3 = var0.length();
      int var1 = var3 - 1;

      int var2;
      for(var2 = 0; var1 >= 0; var1 -= 2) {
         int var4 = var0.charAt(var1) - 48;
         if (var4 < 0 || var4 > 9) {
            throw FormatException.getFormatInstance();
         }

         var2 += var4;
      }

      var1 = var2 * 3;

      for(var2 = var3 - 2; var2 >= 0; var2 -= 2) {
         var3 = var0.charAt(var2) - 48;
         if (var3 < 0 || var3 > 9) {
            throw FormatException.getFormatInstance();
         }

         var1 += var3;
      }

      return (1000 - var1) % 10;
   }

   boolean checkChecksum(String var1) throws FormatException {
      return checkStandardUPCEANChecksum(var1);
   }

   int[] decodeEnd(BitArray var1, int var2) throws NotFoundException {
      return findGuardPattern(var1, var2, false, START_END_PATTERN);
   }

   protected abstract int decodeMiddle(BitArray var1, int[] var2, StringBuilder var3) throws NotFoundException;

   public Result decodeRow(int var1, BitArray var2, Map<DecodeHintType, ?> var3) throws NotFoundException, ChecksumException, FormatException {
      return this.decodeRow(var1, var2, findStartGuardPattern(var2), var3);
   }

   public Result decodeRow(int var1, BitArray var2, int[] var3, Map<DecodeHintType, ?> var4) throws NotFoundException, ChecksumException, FormatException {
      Object var12 = null;
      ResultPointCallback var11;
      if (var4 == null) {
         var11 = null;
      } else {
         var11 = (ResultPointCallback)var4.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
      }

      boolean var9 = true;
      if (var11 != null) {
         var11.foundPossibleResultPoint(new ResultPoint((float)(var3[0] + var3[1]) / 2.0F, (float)var1));
      }

      StringBuilder var13 = this.decodeRowStringBuffer;
      var13.setLength(0);
      int var8 = this.decodeMiddle(var2, var3, var13);
      if (var11 != null) {
         var11.foundPossibleResultPoint(new ResultPoint((float)var8, (float)var1));
      }

      int[] var14 = this.decodeEnd(var2, var8);
      if (var11 != null) {
         var11.foundPossibleResultPoint(new ResultPoint((float)(var14[0] + var14[1]) / 2.0F, (float)var1));
      }

      int var10 = var14[1];
      var8 = var10 - var14[0] + var10;
      if (var8 < var2.getSize() && var2.isRange(var10, var8, false)) {
         String var21 = var13.toString();
         if (var21.length() < 8) {
            throw FormatException.getFormatInstance();
         } else if (this.checkChecksum(var21)) {
            float var7 = (float)(var3[1] + var3[0]) / 2.0F;
            float var6 = (float)(var14[1] + var14[0]) / 2.0F;
            BarcodeFormat var22 = this.getBarcodeFormat();
            float var5 = (float)var1;
            Result var19 = new Result(var21, (byte[])null, new ResultPoint[]{new ResultPoint(var7, var5), new ResultPoint(var6, var5)}, var22);

            try {
               Result var16 = this.extensionReader.decodeRow(var1, var2, var14[1]);
               var19.putMetadata(ResultMetadataType.UPC_EAN_EXTENSION, var16.getText());
               var19.putAllMetadata(var16.getResultMetadata());
               var19.addResultPoints(var16.getResultPoints());
               var1 = var16.getText().length();
            } catch (ReaderException var15) {
               var1 = 0;
            }

            int[] var18;
            if (var4 == null) {
               var18 = (int[])var12;
            } else {
               var18 = (int[])var4.get(DecodeHintType.ALLOWED_EAN_EXTENSIONS);
            }

            if (var18 != null) {
               var10 = var18.length;
               var8 = 0;

               boolean var17;
               while(true) {
                  if (var8 >= var10) {
                     var17 = false;
                     break;
                  }

                  if (var1 == var18[var8]) {
                     var17 = var9;
                     break;
                  }

                  ++var8;
               }

               if (!var17) {
                  throw NotFoundException.getNotFoundInstance();
               }
            }

            if (var22 == BarcodeFormat.EAN_13 || var22 == BarcodeFormat.UPC_A) {
               String var20 = this.eanManSupport.lookupCountryIdentifier(var21);
               if (var20 != null) {
                  var19.putMetadata(ResultMetadataType.POSSIBLE_COUNTRY, var20);
               }
            }

            return var19;
         } else {
            throw ChecksumException.getChecksumInstance();
         }
      } else {
         throw NotFoundException.getNotFoundInstance();
      }
   }

   abstract BarcodeFormat getBarcodeFormat();
}
