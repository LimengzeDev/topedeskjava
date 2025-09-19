package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Comparator;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

final class GeneralRange<T> implements Serializable {
   private final Comparator<? super T> comparator;
   private final boolean hasLowerBound;
   private final boolean hasUpperBound;
   private final BoundType lowerBoundType;
   @NullableDecl
   private final T lowerEndpoint;
   @MonotonicNonNullDecl
   private transient GeneralRange<T> reverse;
   private final BoundType upperBoundType;
   @NullableDecl
   private final T upperEndpoint;

   private GeneralRange(Comparator<? super T> var1, boolean var2, @NullableDecl T var3, BoundType var4, boolean var5, @NullableDecl T var6, BoundType var7) {
      this.comparator = (Comparator)Preconditions.checkNotNull(var1);
      this.hasLowerBound = var2;
      this.hasUpperBound = var5;
      this.lowerEndpoint = var3;
      this.lowerBoundType = (BoundType)Preconditions.checkNotNull(var4);
      this.upperEndpoint = var6;
      this.upperBoundType = (BoundType)Preconditions.checkNotNull(var7);
      if (var2) {
         var1.compare(var3, var3);
      }

      if (var5) {
         var1.compare(var6, var6);
      }

      if (var2 && var5) {
         int var8 = var1.compare(var3, var6);
         boolean var9 = true;
         if (var8 <= 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkArgument(var2, "lowerEndpoint (%s) > upperEndpoint (%s)", var3, var6);
         if (var8 == 0) {
            boolean var10;
            if (var4 != BoundType.OPEN) {
               var10 = true;
            } else {
               var10 = false;
            }

            if (var7 == BoundType.OPEN) {
               var9 = false;
            }

            Preconditions.checkArgument(var10 | var9);
         }
      }

   }

   static <T> GeneralRange<T> all(Comparator<? super T> var0) {
      return new GeneralRange(var0, false, (Object)null, BoundType.OPEN, false, (Object)null, BoundType.OPEN);
   }

   static <T> GeneralRange<T> downTo(Comparator<? super T> var0, @NullableDecl T var1, BoundType var2) {
      return new GeneralRange(var0, true, var1, var2, false, (Object)null, BoundType.OPEN);
   }

   static <T extends Comparable> GeneralRange<T> from(Range<T> var0) {
      boolean var1 = var0.hasLowerBound();
      Comparable var4 = null;
      Comparable var2;
      if (var1) {
         var2 = var0.lowerEndpoint();
      } else {
         var2 = null;
      }

      BoundType var3;
      if (var0.hasLowerBound()) {
         var3 = var0.lowerBoundType();
      } else {
         var3 = BoundType.OPEN;
      }

      if (var0.hasUpperBound()) {
         var4 = var0.upperEndpoint();
      }

      BoundType var5;
      if (var0.hasUpperBound()) {
         var5 = var0.upperBoundType();
      } else {
         var5 = BoundType.OPEN;
      }

      return new GeneralRange(Ordering.natural(), var0.hasLowerBound(), var2, var3, var0.hasUpperBound(), var4, var5);
   }

   static <T> GeneralRange<T> range(Comparator<? super T> var0, @NullableDecl T var1, BoundType var2, @NullableDecl T var3, BoundType var4) {
      return new GeneralRange(var0, true, var1, var2, true, var3, var4);
   }

   static <T> GeneralRange<T> upTo(Comparator<? super T> var0, @NullableDecl T var1, BoundType var2) {
      return new GeneralRange(var0, false, (Object)null, BoundType.OPEN, true, var1, var2);
   }

   Comparator<? super T> comparator() {
      return this.comparator;
   }

   boolean contains(@NullableDecl T var1) {
      boolean var2;
      if (!this.tooLow(var1) && !this.tooHigh(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean equals(@NullableDecl Object var1) {
      boolean var4 = var1 instanceof GeneralRange;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         GeneralRange var5 = (GeneralRange)var1;
         var2 = var3;
         if (this.comparator.equals(var5.comparator)) {
            var2 = var3;
            if (this.hasLowerBound == var5.hasLowerBound) {
               var2 = var3;
               if (this.hasUpperBound == var5.hasUpperBound) {
                  var2 = var3;
                  if (this.getLowerBoundType().equals(var5.getLowerBoundType())) {
                     var2 = var3;
                     if (this.getUpperBoundType().equals(var5.getUpperBoundType())) {
                        var2 = var3;
                        if (Objects.equal(this.getLowerEndpoint(), var5.getLowerEndpoint())) {
                           var2 = var3;
                           if (Objects.equal(this.getUpperEndpoint(), var5.getUpperEndpoint())) {
                              var2 = true;
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var2;
   }

   BoundType getLowerBoundType() {
      return this.lowerBoundType;
   }

   T getLowerEndpoint() {
      return this.lowerEndpoint;
   }

   BoundType getUpperBoundType() {
      return this.upperBoundType;
   }

   T getUpperEndpoint() {
      return this.upperEndpoint;
   }

   boolean hasLowerBound() {
      return this.hasLowerBound;
   }

   boolean hasUpperBound() {
      return this.hasUpperBound;
   }

   public int hashCode() {
      return Objects.hashCode(new Object[]{this.comparator, this.getLowerEndpoint(), this.getLowerBoundType(), this.getUpperEndpoint(), this.getUpperBoundType()});
   }

   GeneralRange<T> intersect(GeneralRange<T> var1) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkArgument(this.comparator.equals(var1.comparator));
      boolean var4 = this.hasLowerBound;
      Object var6 = this.getLowerEndpoint();
      BoundType var9 = this.getLowerBoundType();
      int var2;
      boolean var3;
      BoundType var7;
      Object var8;
      if (!this.hasLowerBound()) {
         var3 = var1.hasLowerBound;
         var8 = var1.getLowerEndpoint();
         var7 = var1.getLowerBoundType();
      } else {
         var3 = var4;
         var8 = var6;
         var7 = var9;
         if (var1.hasLowerBound()) {
            label53: {
               var2 = this.comparator.compare(this.getLowerEndpoint(), var1.getLowerEndpoint());
               if (var2 >= 0) {
                  var3 = var4;
                  var8 = var6;
                  var7 = var9;
                  if (var2 != 0) {
                     break label53;
                  }

                  var3 = var4;
                  var8 = var6;
                  var7 = var9;
                  if (var1.getLowerBoundType() != BoundType.OPEN) {
                     break label53;
                  }
               }

               var8 = var1.getLowerEndpoint();
               var7 = var1.getLowerBoundType();
               var3 = var4;
            }
         }
      }

      boolean var5 = this.hasUpperBound;
      Object var11 = this.getUpperEndpoint();
      BoundType var10 = this.getUpperBoundType();
      if (!this.hasUpperBound()) {
         var4 = var1.hasUpperBound;
         var6 = var1.getUpperEndpoint();
         var9 = var1.getUpperBoundType();
      } else {
         var4 = var5;
         var6 = var11;
         var9 = var10;
         if (var1.hasUpperBound()) {
            label44: {
               var2 = this.comparator.compare(this.getUpperEndpoint(), var1.getUpperEndpoint());
               if (var2 <= 0) {
                  var4 = var5;
                  var6 = var11;
                  var9 = var10;
                  if (var2 != 0) {
                     break label44;
                  }

                  var4 = var5;
                  var6 = var11;
                  var9 = var10;
                  if (var1.getUpperBoundType() != BoundType.OPEN) {
                     break label44;
                  }
               }

               var6 = var1.getUpperEndpoint();
               var9 = var1.getUpperBoundType();
               var4 = var5;
            }
         }
      }

      BoundType var12;
      if (var3 && var4) {
         var2 = this.comparator.compare(var8, var6);
         if (var2 > 0 || var2 == 0 && var7 == BoundType.OPEN && var9 == BoundType.OPEN) {
            var7 = BoundType.OPEN;
            var12 = BoundType.CLOSED;
            var8 = var6;
            return new GeneralRange(this.comparator, var3, var8, var7, var4, var6, var12);
         }
      }

      var12 = var9;
      return new GeneralRange(this.comparator, var3, var8, var7, var4, var6, var12);
   }

   boolean isEmpty() {
      boolean var1;
      if ((!this.hasUpperBound() || !this.tooLow(this.getUpperEndpoint())) && (!this.hasLowerBound() || !this.tooHigh(this.getLowerEndpoint()))) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   GeneralRange<T> reverse() {
      GeneralRange var2 = this.reverse;
      GeneralRange var1 = var2;
      if (var2 == null) {
         var1 = new GeneralRange(Ordering.from(this.comparator).reverse(), this.hasUpperBound, this.getUpperEndpoint(), this.getUpperBoundType(), this.hasLowerBound, this.getLowerEndpoint(), this.getLowerBoundType());
         var1.reverse = this;
         this.reverse = var1;
      }

      return var1;
   }

   public String toString() {
      StringBuilder var3 = new StringBuilder();
      var3.append(this.comparator);
      var3.append(":");
      byte var1;
      if (this.lowerBoundType == BoundType.CLOSED) {
         var1 = 91;
      } else {
         var1 = 40;
      }

      var3.append((char)var1);
      Object var2;
      if (this.hasLowerBound) {
         var2 = this.lowerEndpoint;
      } else {
         var2 = "-∞";
      }

      var3.append(var2);
      var3.append(',');
      if (this.hasUpperBound) {
         var2 = this.upperEndpoint;
      } else {
         var2 = "∞";
      }

      var3.append(var2);
      if (this.upperBoundType == BoundType.CLOSED) {
         var1 = 93;
      } else {
         var1 = 41;
      }

      var3.append((char)var1);
      return var3.toString();
   }

   boolean tooHigh(@NullableDecl T var1) {
      boolean var5 = this.hasUpperBound();
      boolean var4 = false;
      if (!var5) {
         return false;
      } else {
         Object var6 = this.getUpperEndpoint();
         int var3 = this.comparator.compare(var1, var6);
         boolean var2;
         if (var3 > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         boolean var7;
         if (var3 == 0) {
            var7 = true;
         } else {
            var7 = false;
         }

         if (this.getUpperBoundType() == BoundType.OPEN) {
            var4 = true;
         }

         return var7 & var4 | var2;
      }
   }

   boolean tooLow(@NullableDecl T var1) {
      boolean var5 = this.hasLowerBound();
      boolean var4 = false;
      if (!var5) {
         return false;
      } else {
         Object var6 = this.getLowerEndpoint();
         int var3 = this.comparator.compare(var1, var6);
         boolean var2;
         if (var3 < 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         boolean var7;
         if (var3 == 0) {
            var7 = true;
         } else {
            var7 = false;
         }

         if (this.getLowerBoundType() == BoundType.OPEN) {
            var4 = true;
         }

         return var7 & var4 | var2;
      }
   }
}
