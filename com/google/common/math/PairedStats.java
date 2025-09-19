package com.google.common.math;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class PairedStats implements Serializable {
   private static final int BYTES = 88;
   private static final long serialVersionUID = 0L;
   private final double sumOfProductsOfDeltas;
   private final Stats xStats;
   private final Stats yStats;

   PairedStats(Stats var1, Stats var2, double var3) {
      this.xStats = var1;
      this.yStats = var2;
      this.sumOfProductsOfDeltas = var3;
   }

   private static double ensureInUnitRange(double var0) {
      if (var0 >= 1.0) {
         return 1.0;
      } else {
         return var0 <= -1.0 ? -1.0 : var0;
      }
   }

   private static double ensurePositive(double var0) {
      return var0 > 0.0 ? var0 : Double.MIN_VALUE;
   }

   public static PairedStats fromByteArray(byte[] var0) {
      Preconditions.checkNotNull(var0);
      boolean var1;
      if (var0.length == 88) {
         var1 = true;
      } else {
         var1 = false;
      }

      Preconditions.checkArgument(var1, "Expected PairedStats.BYTES = %s, got %s", 88, var0.length);
      ByteBuffer var2 = ByteBuffer.wrap(var0).order(ByteOrder.LITTLE_ENDIAN);
      return new PairedStats(Stats.readFrom(var2), Stats.readFrom(var2), var2.getDouble());
   }

   public long count() {
      return this.xStats.count();
   }

   public boolean equals(@NullableDecl Object var1) {
      boolean var3 = false;
      if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         PairedStats var4 = (PairedStats)var1;
         boolean var2 = var3;
         if (this.xStats.equals(var4.xStats)) {
            var2 = var3;
            if (this.yStats.equals(var4.yStats)) {
               var2 = var3;
               if (Double.doubleToLongBits(this.sumOfProductsOfDeltas) == Double.doubleToLongBits(var4.sumOfProductsOfDeltas)) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public int hashCode() {
      return Objects.hashCode(new Object[]{this.xStats, this.yStats, this.sumOfProductsOfDeltas});
   }

   public LinearTransformation leastSquaresFit() {
      long var3 = this.count();
      boolean var6 = true;
      boolean var5;
      if (var3 > 1L) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkState(var5);
      if (Double.isNaN(this.sumOfProductsOfDeltas)) {
         return LinearTransformation.forNaN();
      } else {
         double var1 = this.xStats.sumOfSquaresOfDeltas();
         if (var1 > 0.0) {
            return this.yStats.sumOfSquaresOfDeltas() > 0.0 ? LinearTransformation.mapping(this.xStats.mean(), this.yStats.mean()).withSlope(this.sumOfProductsOfDeltas / var1) : LinearTransformation.horizontal(this.yStats.mean());
         } else {
            if (this.yStats.sumOfSquaresOfDeltas() > 0.0) {
               var5 = var6;
            } else {
               var5 = false;
            }

            Preconditions.checkState(var5);
            return LinearTransformation.vertical(this.xStats.mean());
         }
      }
   }

   public double pearsonsCorrelationCoefficient() {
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
         double var1 = this.xStats().sumOfSquaresOfDeltas();
         double var3 = this.yStats().sumOfSquaresOfDeltas();
         if (var1 > 0.0) {
            var5 = true;
         } else {
            var5 = false;
         }

         Preconditions.checkState(var5);
         if (var3 > 0.0) {
            var5 = var6;
         } else {
            var5 = false;
         }

         Preconditions.checkState(var5);
         var1 = ensurePositive(var1 * var3);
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

   public double sampleCovariance() {
      boolean var1;
      if (this.count() > 1L) {
         var1 = true;
      } else {
         var1 = false;
      }

      Preconditions.checkState(var1);
      return this.sumOfProductsOfDeltas / (double)(this.count() - 1L);
   }

   double sumOfProductsOfDeltas() {
      return this.sumOfProductsOfDeltas;
   }

   public byte[] toByteArray() {
      ByteBuffer var1 = ByteBuffer.allocate(88).order(ByteOrder.LITTLE_ENDIAN);
      this.xStats.writeTo(var1);
      this.yStats.writeTo(var1);
      var1.putDouble(this.sumOfProductsOfDeltas);
      return var1.array();
   }

   public String toString() {
      return this.count() > 0L ? MoreObjects.toStringHelper(this).add("xStats", this.xStats).add("yStats", this.yStats).add("populationCovariance", this.populationCovariance()).toString() : MoreObjects.toStringHelper(this).add("xStats", this.xStats).add("yStats", this.yStats).toString();
   }

   public Stats xStats() {
      return this.xStats;
   }

   public Stats yStats() {
      return this.yStats;
   }
}
