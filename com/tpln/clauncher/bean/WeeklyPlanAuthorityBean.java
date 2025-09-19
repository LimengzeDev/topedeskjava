package com.tpln.clauncher.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J,\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"},
   d2 = {"Lcom/tpln/clauncher/bean/WeeklyPlanAuthorityBean;", "", "showWeeklyPlan", "", "weekPlanProductInfoVo", "", "Lcom/tpln/clauncher/bean/WeekPlanProductInfoVo;", "(Ljava/lang/Boolean;Ljava/util/List;)V", "getShowWeeklyPlan", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getWeekPlanProductInfoVo", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/util/List;)Lcom/tpln/clauncher/bean/WeeklyPlanAuthorityBean;", "equals", "other", "hashCode", "", "toString", "", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class WeeklyPlanAuthorityBean {
   private final Boolean showWeeklyPlan;
   private final List<WeekPlanProductInfoVo> weekPlanProductInfoVo;

   public WeeklyPlanAuthorityBean() {
      this((Boolean)null, (List)null, 3, (DefaultConstructorMarker)null);
   }

   public WeeklyPlanAuthorityBean(Boolean var1, List<WeekPlanProductInfoVo> var2) {
      this.showWeeklyPlan = var1;
      this.weekPlanProductInfoVo = var2;
   }

   // $FF: synthetic method
   public WeeklyPlanAuthorityBean(Boolean var1, List var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = null;
      }

      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   // $FF: synthetic method
   public static WeeklyPlanAuthorityBean copy$default(WeeklyPlanAuthorityBean var0, Boolean var1, List var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.showWeeklyPlan;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.weekPlanProductInfoVo;
      }

      return var0.copy(var1, var2);
   }

   public final Boolean component1() {
      return this.showWeeklyPlan;
   }

   public final List<WeekPlanProductInfoVo> component2() {
      return this.weekPlanProductInfoVo;
   }

   public final WeeklyPlanAuthorityBean copy(Boolean var1, List<WeekPlanProductInfoVo> var2) {
      return new WeeklyPlanAuthorityBean(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof WeeklyPlanAuthorityBean)) {
         return false;
      } else {
         WeeklyPlanAuthorityBean var2 = (WeeklyPlanAuthorityBean)var1;
         if (!Intrinsics.areEqual(this.showWeeklyPlan, var2.showWeeklyPlan)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.weekPlanProductInfoVo, var2.weekPlanProductInfoVo);
         }
      }
   }

   public final Boolean getShowWeeklyPlan() {
      return this.showWeeklyPlan;
   }

   public final List<WeekPlanProductInfoVo> getWeekPlanProductInfoVo() {
      return this.weekPlanProductInfoVo;
   }

   public int hashCode() {
      Boolean var3 = this.showWeeklyPlan;
      int var2 = 0;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      List var4 = this.weekPlanProductInfoVo;
      if (var4 != null) {
         var2 = var4.hashCode();
      }

      return var1 * 31 + var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("WeeklyPlanAuthorityBean(showWeeklyPlan=");
      var1.append(this.showWeeklyPlan);
      var1.append(", weekPlanProductInfoVo=");
      var1.append(this.weekPlanProductInfoVo);
      var1.append(')');
      return var1.toString();
   }
}
