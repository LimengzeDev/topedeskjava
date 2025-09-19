package com.tpln.sensors;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"},
   d2 = {"Lcom/tpln/sensors/SensorsOutput;", "", "pointList", "", "Lcom/tpln/sensors/Point;", "(Ljava/util/List;)V", "getPointList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sensors_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SensorsOutput {
   private final List<Point> pointList;

   public SensorsOutput(List<Point> var1) {
      Intrinsics.checkNotNullParameter(var1, "pointList");
      super();
      this.pointList = var1;
   }

   // $FF: synthetic method
   public static SensorsOutput copy$default(SensorsOutput var0, List var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = var0.pointList;
      }

      return var0.copy(var1);
   }

   public final List<Point> component1() {
      return this.pointList;
   }

   public final SensorsOutput copy(List<Point> var1) {
      Intrinsics.checkNotNullParameter(var1, "pointList");
      return new SensorsOutput(var1);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof SensorsOutput)) {
         return false;
      } else {
         SensorsOutput var2 = (SensorsOutput)var1;
         return Intrinsics.areEqual(this.pointList, var2.pointList);
      }
   }

   public final List<Point> getPointList() {
      return this.pointList;
   }

   public int hashCode() {
      return this.pointList.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("SensorsOutput(pointList=");
      var1.append(this.pointList);
      var1.append(')');
      return var1.toString();
   }
}
