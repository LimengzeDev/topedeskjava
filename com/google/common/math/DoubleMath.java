package com.google.common.math;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Booleans;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.Iterator;

public final class DoubleMath {
   private static final double LN_2 = Math.log(2.0);
   static final int MAX_FACTORIAL = 170;
   private static final double MAX_INT_AS_DOUBLE = 2.147483647E9;
   private static final double MAX_LONG_AS_DOUBLE_PLUS_ONE = 9.223372036854776E18;
   private static final double MIN_INT_AS_DOUBLE = -2.147483648E9;
   private static final double MIN_LONG_AS_DOUBLE = -9.223372036854776E18;
   static final double[] everySixteenthFactorial = new double[]{1.0, 2.0922789888E13, 2.631308369336935E35, 1.2413915592536073E61, 1.2688693218588417E89, 7.156945704626381E118, 9.916779348709496E149, 1.974506857221074E182, 3.856204823625804E215, 5.5502938327393044E249, 4.7147236359920616E284};

   private DoubleMath() {
   }

   private static double checkFinite(double var0) {
      Preconditions.checkArgument(DoubleUtils.isFinite(var0));
      return var0;
   }

   public static double factorial(int var0) {
      MathPreconditions.checkNonNegative("n", var0);
      if (var0 > 170) {
         return Double.POSITIVE_INFINITY;
      } else {
         double var1 = 1.0;
         int var3 = var0 & -16;

         while(true) {
            ++var3;
            if (var3 > var0) {
               return var1 * everySixteenthFactorial[var0 >> 4];
            }

            var1 *= (double)var3;
         }
      }
   }

   public static int fuzzyCompare(double var0, double var2, double var4) {
      if (fuzzyEquals(var0, var2, var4)) {
         return 0;
      } else if (var0 < var2) {
         return -1;
      } else {
         return var0 > var2 ? 1 : Booleans.compare(Double.isNaN(var0), Double.isNaN(var2));
      }
   }

   public static boolean fuzzyEquals(double var0, double var2, double var4) {
      MathPreconditions.checkNonNegative("tolerance", var4);
      boolean var6;
      if (Math.copySign(var0 - var2, 1.0) <= var4 || var0 == var2 || Double.isNaN(var0) && Double.isNaN(var2)) {
         var6 = true;
      } else {
         var6 = false;
      }

      return var6;
   }

   public static boolean isMathematicalInteger(double var0) {
      boolean var2;
      if (!DoubleUtils.isFinite(var0) || var0 != 0.0 && 52 - Long.numberOfTrailingZeros(DoubleUtils.getSignificand(var0)) > Math.getExponent(var0)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public static boolean isPowerOfTwo(double var0) {
      boolean var5 = false;
      boolean var4 = var5;
      if (var0 > 0.0) {
         var4 = var5;
         if (DoubleUtils.isFinite(var0)) {
            long var2 = DoubleUtils.getSignificand(var0);
            var4 = var5;
            if ((var2 & var2 - 1L) == 0L) {
               var4 = true;
            }
         }
      }

      return var4;
   }

   public static double log2(double var0) {
      return Math.log(var0) / LN_2;
   }

   public static int log2(double var0, RoundingMode var2) {
      boolean var4 = false;
      boolean var6 = false;
      boolean var7 = false;
      boolean var8;
      if (var0 > 0.0 && DoubleUtils.isFinite(var0)) {
         var8 = true;
      } else {
         var8 = false;
      }

      Preconditions.checkArgument(var8, "x must be positive and finite");
      int var5 = Math.getExponent(var0);
      if (!DoubleUtils.isNormal(var0)) {
         return log2(var0 * 4.503599627370496E15, var2) - 52;
      } else {
         boolean var3;
         label42: {
            var3 = var6;
            switch (null.$SwitchMap$java$math$RoundingMode[var2.ordinal()]) {
               case 1:
                  MathPreconditions.checkRoundingUnnecessary(isPowerOfTwo(var0));
                  var3 = var6;
               case 2:
                  break label42;
               case 3:
                  var3 = isPowerOfTwo(var0) ^ true;
                  break label42;
               case 4:
                  var3 = var4;
                  if (var5 < 0) {
                     var3 = true;
                  }

                  var8 = isPowerOfTwo(var0);
                  break;
               case 5:
                  var3 = var7;
                  if (var5 >= 0) {
                     var3 = true;
                  }

                  var8 = isPowerOfTwo(var0);
                  break;
               case 6:
               case 7:
               case 8:
                  var0 = DoubleUtils.scaleNormalize(var0);
                  var3 = var6;
                  if (var0 * var0 > 2.0) {
                     var3 = true;
                  }
                  break label42;
               default:
                  throw new AssertionError();
            }

            var3 &= var8 ^ true;
         }

         int var9 = var5;
         if (var3) {
            var9 = var5 + 1;
         }

         return var9;
      }
   }

   @Deprecated
   public static double mean(Iterable<? extends Number> var0) {
      return mean(var0.iterator());
   }

   @Deprecated
   public static double mean(Iterator<? extends Number> var0) {
      Preconditions.checkArgument(var0.hasNext(), "Cannot take mean of 0 values");
      double var1 = checkFinite(((Number)var0.next()).doubleValue());

      double var3;
      for(long var5 = 1L; var0.hasNext(); var1 += (var3 - var1) / (double)var5) {
         var3 = checkFinite(((Number)var0.next()).doubleValue());
         ++var5;
      }

      return var1;
   }

   @Deprecated
   public static double mean(double... var0) {
      int var4 = var0.length;
      int var3 = 1;
      boolean var7;
      if (var4 > 0) {
         var7 = true;
      } else {
         var7 = false;
      }

      Preconditions.checkArgument(var7, "Cannot take mean of 0 values");
      double var1 = checkFinite(var0[0]);

      for(long var5 = 1L; var3 < var0.length; ++var3) {
         checkFinite(var0[var3]);
         ++var5;
         var1 += (var0[var3] - var1) / (double)var5;
      }

      return var1;
   }

   @Deprecated
   public static double mean(int... var0) {
      int var2 = var0.length;
      int var1 = 0;
      boolean var3;
      if (var2 > 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3, "Cannot take mean of 0 values");

      long var4;
      for(var4 = 0L; var1 < var0.length; ++var1) {
         var4 += (long)var0[var1];
      }

      return (double)var4 / (double)var0.length;
   }

   @Deprecated
   public static double mean(long... var0) {
      int var4 = var0.length;
      int var3 = 1;
      boolean var7;
      if (var4 > 0) {
         var7 = true;
      } else {
         var7 = false;
      }

      Preconditions.checkArgument(var7, "Cannot take mean of 0 values");
      double var1 = (double)var0[0];

      for(long var5 = 1L; var3 < var0.length; ++var3) {
         ++var5;
         var1 += ((double)var0[var3] - var1) / (double)var5;
      }

      return var1;
   }

   static double roundIntermediate(double var0, RoundingMode var2) {
      if (DoubleUtils.isFinite(var0)) {
         double var3 = var0;
         switch (null.$SwitchMap$java$math$RoundingMode[var2.ordinal()]) {
            case 1:
               MathPreconditions.checkRoundingUnnecessary(isMathematicalInteger(var0));
               return var0;
            case 2:
               var3 = var0;
               if (!(var0 >= 0.0)) {
                  if (isMathematicalInteger(var0)) {
                     var3 = var0;
                  } else {
                     var3 = (double)((long)var0 - 1L);
                  }
               }

               return var3;
            case 3:
               var3 = var0;
               if (!(var0 <= 0.0)) {
                  if (isMathematicalInteger(var0)) {
                     var3 = var0;
                  } else {
                     var3 = (double)((long)var0 + 1L);
                  }
               }

               return var3;
            case 5:
               if (isMathematicalInteger(var0)) {
                  return var0;
               } else {
                  long var6 = (long)var0;
                  byte var5;
                  if (var0 > 0.0) {
                     var5 = 1;
                  } else {
                     var5 = -1;
                  }

                  var3 = (double)(var6 + (long)var5);
               }
            case 4:
               return var3;
            case 6:
               return Math.rint(var0);
            case 7:
               var3 = Math.rint(var0);
               if (Math.abs(var0 - var3) == 0.5) {
                  return var0 + Math.copySign(0.5, var0);
               }

               return var3;
            case 8:
               var3 = Math.rint(var0);
               if (Math.abs(var0 - var3) == 0.5) {
                  return var0;
               }

               return var3;
            default:
               throw new AssertionError();
         }
      } else {
         throw new ArithmeticException("input is infinite or NaN");
      }
   }

   public static BigInteger roundToBigInteger(double var0, RoundingMode var2) {
      var0 = roundIntermediate(var0, var2);
      boolean var4 = true;
      boolean var3;
      if (-9.223372036854776E18 - var0 < 1.0) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (!(var0 < 9.223372036854776E18)) {
         var4 = false;
      }

      if (var4 & var3) {
         return BigInteger.valueOf((long)var0);
      } else {
         int var7 = Math.getExponent(var0);
         BigInteger var5 = BigInteger.valueOf(DoubleUtils.getSignificand(var0)).shiftLeft(var7 - 52);
         BigInteger var6 = var5;
         if (var0 < 0.0) {
            var6 = var5.negate();
         }

         return var6;
      }
   }

   public static int roundToInt(double var0, RoundingMode var2) {
      double var3 = roundIntermediate(var0, var2);
      boolean var6 = true;
      boolean var5;
      if (var3 > -2.147483649E9) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (!(var3 < 2.147483648E9)) {
         var6 = false;
      }

      MathPreconditions.checkInRangeForRoundingInputs(var6 & var5, var0, var2);
      return (int)var3;
   }

   public static long roundToLong(double var0, RoundingMode var2) {
      double var3 = roundIntermediate(var0, var2);
      boolean var6 = true;
      boolean var5;
      if (-9.223372036854776E18 - var3 < 1.0) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (!(var3 < 9.223372036854776E18)) {
         var6 = false;
      }

      MathPreconditions.checkInRangeForRoundingInputs(var5 & var6, var0, var2);
      return (long)var3;
   }
}
