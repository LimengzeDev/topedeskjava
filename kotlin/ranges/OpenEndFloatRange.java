package kotlin.ranges;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005J\u0011\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0096\u0002J\u0013\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\fH\u0016J\u0018\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0002H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u000e\u0010\u0006\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\t¨\u0006\u0019"},
   d2 = {"Lkotlin/ranges/OpenEndFloatRange;", "Lkotlin/ranges/OpenEndRange;", "", "start", "endExclusive", "(FF)V", "_endExclusive", "_start", "getEndExclusive", "()Ljava/lang/Float;", "getStart", "contains", "", "value", "equals", "other", "", "hashCode", "", "isEmpty", "lessThanOrEquals", "a", "b", "toString", "", "kotlin-stdlib"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
final class OpenEndFloatRange implements OpenEndRange<Float> {
   private final float _endExclusive;
   private final float _start;

   public OpenEndFloatRange(float var1, float var2) {
      this._start = var1;
      this._endExclusive = var2;
   }

   private final boolean lessThanOrEquals(float var1, float var2) {
      boolean var3;
      if (var1 <= var2) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public boolean contains(float var1) {
      boolean var2;
      if (var1 >= this._start && var1 < this._endExclusive) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean equals(Object var1) {
      boolean var4 = var1 instanceof OpenEndFloatRange;
      boolean var5 = true;
      if (var4) {
         if (this.isEmpty()) {
            var4 = var5;
            if (((OpenEndFloatRange)var1).isEmpty()) {
               return var4;
            }
         }

         float var2 = this._start;
         OpenEndFloatRange var6 = (OpenEndFloatRange)var1;
         boolean var3;
         if (var2 == var6._start) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            if (this._endExclusive == var6._endExclusive) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (var3) {
               var4 = var5;
               return var4;
            }
         }
      }

      var4 = false;
      return var4;
   }

   public Float getEndExclusive() {
      return this._endExclusive;
   }

   public Float getStart() {
      return this._start;
   }

   public int hashCode() {
      int var1;
      if (this.isEmpty()) {
         var1 = -1;
      } else {
         var1 = Float.valueOf(this._start).hashCode() * 31 + Float.valueOf(this._endExclusive).hashCode();
      }

      return var1;
   }

   public boolean isEmpty() {
      boolean var1;
      if (!(this._start < this._endExclusive)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this._start);
      var1.append("..<");
      var1.append(this._endExclusive);
      return var1.toString();
   }
}
