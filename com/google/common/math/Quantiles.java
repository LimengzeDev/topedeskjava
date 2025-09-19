package com.google.common.math;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Doubles;
import com.google.common.primitives.Ints;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class Quantiles {
   private static void checkIndex(int var0, int var1) {
      if (var0 < 0 || var0 > var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Quantile indexes must be between 0 and the scale, which is ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   private static int chooseNextSelection(int[] var0, int var1, int var2, int var3, int var4) {
      if (var1 == var2) {
         return var1;
      } else {
         var4 += var3;
         int var5 = var4 >>> 1;

         while(var2 > var1 + 1) {
            var3 = var1 + var2 >>> 1;
            if (var0[var3] > var5) {
               var2 = var3;
            } else {
               if (var0[var3] >= var5) {
                  return var3;
               }

               var1 = var3;
            }
         }

         if (var4 - var0[var1] - var0[var2] > 0) {
            return var2;
         } else {
            return var1;
         }
      }
   }

   private static boolean containsNaN(double... var0) {
      int var2 = var0.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         if (Double.isNaN(var0[var1])) {
            return true;
         }
      }

      return false;
   }

   private static double interpolate(double var0, double var2, double var4, double var6) {
      if (var0 == Double.NEGATIVE_INFINITY) {
         return var2 == Double.POSITIVE_INFINITY ? Double.NaN : Double.NEGATIVE_INFINITY;
      } else {
         return var2 == Double.POSITIVE_INFINITY ? Double.POSITIVE_INFINITY : var0 + (var2 - var0) * var4 / var6;
      }
   }

   private static double[] intsToDoubles(int[] var0) {
      int var2 = var0.length;
      double[] var3 = new double[var2];

      for(int var1 = 0; var1 < var2; ++var1) {
         var3[var1] = (double)var0[var1];
      }

      return var3;
   }

   private static double[] longsToDoubles(long[] var0) {
      int var2 = var0.length;
      double[] var3 = new double[var2];

      for(int var1 = 0; var1 < var2; ++var1) {
         var3[var1] = (double)var0[var1];
      }

      return var3;
   }

   public static ScaleAndIndex median() {
      return scale(2).index(1);
   }

   private static void movePivotToStartOfSlice(double[] var0, int var1, int var2) {
      boolean var5 = true;
      int var6 = var1 + var2 >>> 1;
      boolean var3;
      if (var0[var2] < var0[var6]) {
         var3 = true;
      } else {
         var3 = false;
      }

      boolean var4;
      if (var0[var6] < var0[var1]) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (!(var0[var2] < var0[var1])) {
         var5 = false;
      }

      if (var3 == var4) {
         swap(var0, var6, var1);
      } else if (var3 != var5) {
         swap(var0, var1, var2);
      }

   }

   private static int partition(double[] var0, int var1, int var2) {
      movePivotToStartOfSlice(var0, var1, var2);
      double var3 = var0[var1];

      int var5;
      int var6;
      for(var6 = var2; var2 > var1; var6 = var5) {
         var5 = var6;
         if (var0[var2] > var3) {
            swap(var0, var6, var2);
            var5 = var6 - 1;
         }

         --var2;
      }

      swap(var0, var1, var6);
      return var6;
   }

   public static Scale percentiles() {
      return scale(100);
   }

   public static Scale quartiles() {
      return scale(4);
   }

   public static Scale scale(int var0) {
      return new Scale(var0);
   }

   private static void selectAllInPlace(int[] var0, int var1, int var2, double[] var3, int var4, int var5) {
      int var8 = chooseNextSelection(var0, var1, var2, var4, var5);
      int var7 = var0[var8];
      selectInPlace(var7, var3, var4, var5);

      int var6;
      for(var6 = var8 - 1; var6 >= var1 && var0[var6] == var7; --var6) {
      }

      if (var6 >= var1) {
         selectAllInPlace(var0, var1, var6, var3, var4, var7 - 1);
      }

      for(var1 = var8 + 1; var1 <= var2 && var0[var1] == var7; ++var1) {
      }

      if (var1 <= var2) {
         selectAllInPlace(var0, var1, var2, var3, var7 + 1, var5);
      }

   }

   private static void selectInPlace(int var0, double[] var1, int var2, int var3) {
      int var4 = var2;
      int var5 = var3;
      if (var0 == var2) {
         var0 = var2 + 1;

         for(var5 = var2; var0 <= var3; var5 = var4) {
            var4 = var5;
            if (var1[var5] > var1[var0]) {
               var4 = var0;
            }

            ++var0;
         }

         if (var5 != var2) {
            swap(var1, var5, var2);
         }

      } else {
         while(var5 > var4) {
            var3 = partition(var1, var4, var5);
            var2 = var5;
            if (var3 >= var0) {
               var2 = var3 - 1;
            }

            var5 = var2;
            if (var3 <= var0) {
               var4 = var3 + 1;
               var5 = var2;
            }
         }

      }
   }

   private static void swap(double[] var0, int var1, int var2) {
      double var3 = var0[var1];
      var0[var1] = var0[var2];
      var0[var2] = var3;
   }

   public static final class Scale {
      private final int scale;

      private Scale(int var1) {
         boolean var2;
         if (var1 > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkArgument(var2, "Quantile scale must be positive");
         this.scale = var1;
      }

      // $FF: synthetic method
      Scale(int var1, Object var2) {
         this(var1);
      }

      public ScaleAndIndex index(int var1) {
         return new ScaleAndIndex(this.scale, var1);
      }

      public ScaleAndIndexes indexes(Collection<Integer> var1) {
         return new ScaleAndIndexes(this.scale, Ints.toArray(var1));
      }

      public ScaleAndIndexes indexes(int... var1) {
         return new ScaleAndIndexes(this.scale, (int[])var1.clone());
      }
   }

   public static final class ScaleAndIndex {
      private final int index;
      private final int scale;

      private ScaleAndIndex(int var1, int var2) {
         Quantiles.checkIndex(var2, var1);
         this.scale = var1;
         this.index = var2;
      }

      // $FF: synthetic method
      ScaleAndIndex(int var1, int var2, Object var3) {
         this(var1, var2);
      }

      public double compute(Collection<? extends Number> var1) {
         return this.computeInPlace(Doubles.toArray(var1));
      }

      public double compute(double... var1) {
         return this.computeInPlace((double[])var1.clone());
      }

      public double compute(int... var1) {
         return this.computeInPlace(Quantiles.intsToDoubles(var1));
      }

      public double compute(long... var1) {
         return this.computeInPlace(Quantiles.longsToDoubles(var1));
      }

      public double computeInPlace(double... var1) {
         boolean var5;
         if (var1.length > 0) {
            var5 = true;
         } else {
            var5 = false;
         }

         Preconditions.checkArgument(var5, "Cannot calculate quantiles of an empty dataset");
         if (Quantiles.containsNaN(var1)) {
            return Double.NaN;
         } else {
            long var6 = (long)this.index * (long)(var1.length - 1);
            int var3 = (int)LongMath.divide(var6, (long)this.scale, RoundingMode.DOWN);
            int var2 = (int)(var6 - (long)var3 * (long)this.scale);
            Quantiles.selectInPlace(var3, var1, 0, var1.length - 1);
            if (var2 == 0) {
               return var1[var3];
            } else {
               int var4 = var3 + 1;
               Quantiles.selectInPlace(var4, var1, var4, var1.length - 1);
               return Quantiles.interpolate(var1[var3], var1[var4], (double)var2, (double)this.scale);
            }
         }
      }
   }

   public static final class ScaleAndIndexes {
      private final int[] indexes;
      private final int scale;

      private ScaleAndIndexes(int var1, int[] var2) {
         int var4 = var2.length;

         for(int var3 = 0; var3 < var4; ++var3) {
            Quantiles.checkIndex(var2[var3], var1);
         }

         this.scale = var1;
         this.indexes = var2;
      }

      // $FF: synthetic method
      ScaleAndIndexes(int var1, int[] var2, Object var3) {
         this(var1, var2);
      }

      public Map<Integer, Double> compute(Collection<? extends Number> var1) {
         return this.computeInPlace(Doubles.toArray(var1));
      }

      public Map<Integer, Double> compute(double... var1) {
         return this.computeInPlace((double[])var1.clone());
      }

      public Map<Integer, Double> compute(int... var1) {
         return this.computeInPlace(Quantiles.intsToDoubles(var1));
      }

      public Map<Integer, Double> compute(long... var1) {
         return this.computeInPlace(Quantiles.longsToDoubles(var1));
      }

      public Map<Integer, Double> computeInPlace(double... var1) {
         int var3 = var1.length;
         int var4 = 0;
         int var2 = 0;
         boolean var10;
         if (var3 > 0) {
            var10 = true;
         } else {
            var10 = false;
         }

         Preconditions.checkArgument(var10, "Cannot calculate quantiles of an empty dataset");
         if (!Quantiles.containsNaN(var1)) {
            int[] var13 = this.indexes;
            int[] var16 = new int[var13.length];
            int[] var12 = new int[var13.length];
            var13 = new int[var13.length * 2];
            var3 = 0;
            var2 = 0;

            while(true) {
               int[] var14 = this.indexes;
               if (var3 >= var14.length) {
                  Arrays.sort(var13, 0, var2);
                  Quantiles.selectAllInPlace(var13, 0, var2 - 1, var1, 0, var1.length - 1);
                  HashMap var17 = new HashMap();
                  var2 = var4;

                  while(true) {
                     var13 = this.indexes;
                     if (var2 >= var13.length) {
                        return Collections.unmodifiableMap(var17);
                     }

                     var4 = var16[var2];
                     var3 = var12[var2];
                     if (var3 == 0) {
                        var17.put(var13[var2], var1[var4]);
                     } else {
                        var17.put(var13[var2], Quantiles.interpolate(var1[var4], var1[var4 + 1], (double)var3, (double)this.scale));
                     }

                     ++var2;
                  }
               }

               long var8 = (long)var14[var3] * (long)(var1.length - 1);
               int var7 = (int)LongMath.divide(var8, (long)this.scale, RoundingMode.DOWN);
               int var6 = (int)(var8 - (long)var7 * (long)this.scale);
               var16[var3] = var7;
               var12[var3] = var6;
               var13[var2] = var7;
               int var5 = var2 + 1;
               var2 = var5;
               if (var6 != 0) {
                  var13[var5] = var7 + 1;
                  var2 = var5 + 1;
               }

               ++var3;
            }
         } else {
            HashMap var11 = new HashMap();
            int[] var15 = this.indexes;

            for(var3 = var15.length; var2 < var3; ++var2) {
               var11.put(var15[var2], Double.NaN);
            }

            return Collections.unmodifiableMap(var11);
         }
      }
   }
}
