package com.tpln.clauncher.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"},
   d2 = {"Lcom/tpln/clauncher/bean/PlanWarehousePermissionsBean;", "", "showWeeklyPlan", "", "weekPlanProductInfoVo", "", "Lcom/tpln/clauncher/bean/WeekPlanProductInfoVo;", "(ZLjava/util/List;)V", "getShowWeeklyPlan", "()Z", "getWeekPlanProductInfoVo", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PlanWarehousePermissionsBean {
   private final boolean showWeeklyPlan;
   private final List<WeekPlanProductInfoVo> weekPlanProductInfoVo;

   public PlanWarehousePermissionsBean(boolean var1, List<WeekPlanProductInfoVo> var2) {
      Intrinsics.checkNotNullParameter(var2, "weekPlanProductInfoVo");
      super();
      this.showWeeklyPlan = var1;
      this.weekPlanProductInfoVo = var2;
   }

   // $FF: synthetic method
   public static PlanWarehousePermissionsBean copy$default(PlanWarehousePermissionsBean var0, boolean var1, List var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.showWeeklyPlan;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.weekPlanProductInfoVo;
      }

      return var0.copy(var1, var2);
   }

   public final boolean component1() {
      return this.showWeeklyPlan;
   }

   public final List<WeekPlanProductInfoVo> component2() {
      return this.weekPlanProductInfoVo;
   }

   public final PlanWarehousePermissionsBean copy(boolean var1, List<WeekPlanProductInfoVo> var2) {
      Intrinsics.checkNotNullParameter(var2, "weekPlanProductInfoVo");
      return new PlanWarehousePermissionsBean(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof PlanWarehousePermissionsBean)) {
         return false;
      } else {
         PlanWarehousePermissionsBean var2 = (PlanWarehousePermissionsBean)var1;
         if (this.showWeeklyPlan != var2.showWeeklyPlan) {
            return false;
         } else {
            return Intrinsics.areEqual(this.weekPlanProductInfoVo, var2.weekPlanProductInfoVo);
         }
      }
   }

   public final boolean getShowWeeklyPlan() {
      return this.showWeeklyPlan;
   }

   public final List<WeekPlanProductInfoVo> getWeekPlanProductInfoVo() {
      return this.weekPlanProductInfoVo;
   }

   public int hashCode() {
      byte var2 = this.showWeeklyPlan;
      byte var1 = var2;
      if (var2 != 0) {
         var1 = 1;
      }

      return var1 * 31 + this.weekPlanProductInfoVo.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("PlanWarehousePermissionsBean(showWeeklyPlan=");
      var1.append(this.showWeeklyPlan);
      var1.append(", weekPlanProductInfoVo=");
      var1.append(this.weekPlanProductInfoVo);
      var1.append(')');
      return var1.toString();
   }
}
