package com.google.common.math;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Doubles;

public final class PairedStatsAccumulator {
   private double sumOfProductsOfDeltas = 0.0;
   private final StatsAccumulator xStats = new StatsAccumulator();
   private final StatsAccumulator yStats = new StatsAccumulator();

   private static double ensureInUnitRange(double var0) {
      if (var0 >= 1.0) {
         return 1.0;
      } else {
         return var0 <= -1.0 ? -1.0 : var0;
      }
   }

   private double ensurePositive(double var1) {
      return var1 > 0.0 ? var1 : Double.MIN_VALUE;
   }

   public void add(double var1, double var3) {
      this.xStats.add(var1);
      if (Doubles.isFinite(var1) && Doubles.isFinite(var3)) {
         if (this.xStats.count() > 1L) {
            this.sumOfProductsOfDeltas += (var1 - this.xStats.mean()) * (var3 - this.yStats.mean());
         }
      } else {
         this.sumOfProductsOfDeltas = Double.NaN;
      }

      this.yStats.add(var3);
   }

   public void addAll(PairedStats var1) {
      if (var1.count() != 0L) {
         this.xStats.addAll(var1.xStats());
         if (this.yStats.count() == 0L) {
            this.sumOfProductsOfDeltas = var1.sumOfProductsOfDeltas();
         } else {
            this.sumOfProductsOfDeltas += var1.sumOfProductsOfDeltas() + (var1.xStats().mean() - this.xStats.mean()) * (var1.yStats().mean() - this.yStats.mean()) * (double)var1.count();
         }

         this.yStats.addAll(var1.yStats());
      }
   }

   public long count() {
      return this.xStats.count();
   }

   public final LinearTransformation leastSquaresFit() {
      long var5 = this.count();
      boolean var4 = true;
      boolean var3;
      if (var5 > 1L) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkState(var3);
      if (Double.isNaN(this.sumOfProductsOfDeltas)) {
         return LinearTransformation.forNaN();
      } else {
         double var1 = this.xStats.sumOfSquaresOfDeltas();
         if (var1 > 0.0) {
            return this.yStats.sumOfSquaresOfDeltas() > 0.0 ? LinearTransformation.mapping(this.xStats.mean(), this.yStats.mean()).withSlope(this.sumOfProductsOfDeltas / var1) : LinearTransformation.horizontal(this.yStats.mean());
         } else {
            if (this.yStats.sumOfSquaresOfDeltas() > 0.0) {
               var3 = var4;
            } else {
               var3 = false;
            }

            Preconditions.checkState(var3);
            return LinearTransformation.vertical(this.xStats.mean());
         }
      }
   }

   public final double pearsonsCorrelationCoefficient() {
      long var7 = this.count();
      boolean var6 = true;
      boolean var5;
      if (var7 > 1L) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkState(var5);
      if (Double.isNaN(this.sumOfProductsOfDeltas)) {
         return Double.NaN;
      } else {
         double var3 = this.xStats.sumOfSquaresOfDeltas();
         double var1 = this.yStats.sumOfSquaresOfDeltas();
         if (var3 > 0.0) {
            var5 = true;
         } else {
            var5 = false;
         }

         Preconditions.checkState(var5);
         if (var1 > 0.0) {
            var5 = var6;
         } else {
            var5 = false;
         }

         Preconditions.checkState(var5);
         var1 = this.ensurePositive(var3 * var1);
         return ensureInUnitRange(this.sumOfProductsOfDeltas / Math.sqrt(var1));
      }
   }

   public double populationCovariance() {
      boolean var1;
      if (this.count() != 0L) {
         var1 = true;
      } else {
         var1 = false;
      }

      Preconditions.checkState(var1);
      return this.sumOfProductsOfDeltas / (double)this.count();
   }

   public final double sampleCovariance() {
      boolean var1;
      if (this.count() > 1L) {
         var1 = true;
      } else {
         var1 = false;
      }

      Preconditions.checkState(var1);
      return this.sumOfProductsOfDeltas / (double)(this.count() - 1L);
   }

   public PairedStats snapshot() {
      return new PairedStats(this.xStats.snapshot(), this.yStats.snapshot(), this.sumOfProductsOfDeltas);
   }

   public Stats xStats() {
      return this.xStats.snapshot();
   }

   public Stats yStats() {
      return this.yStats.snapshot();
   }
}
