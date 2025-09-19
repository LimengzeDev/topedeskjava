package com.tpln.clauncher.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"},
   d2 = {"Lcom/tpln/clauncher/bean/AllWeekPlan;", "", "yearList", "", "Lcom/tpln/clauncher/bean/YearWeekInfo;", "(Ljava/util/List;)V", "getYearList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AllWeekPlan {
   private final List<YearWeekInfo> yearList;

   public AllWeekPlan() {
      this((List)null, 1, (DefaultConstructorMarker)null);
   }

   public AllWeekPlan(List<YearWeekInfo> var1) {
      this.yearList = var1;
   }

   // $FF: synthetic method
   public AllWeekPlan(List var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      this(var1);
   }

   // $FF: synthetic method
   public static AllWeekPlan copy$default(AllWeekPlan var0, List var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = var0.yearList;
      }

      return var0.copy(var1);
   }

   public final List<YearWeekInfo> component1() {
      return this.yearList;
   }

   public final AllWeekPlan copy(List<YearWeekInfo> var1) {
      return new AllWeekPlan(var1);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof AllWeekPlan)) {
         return false;
      } else {
         AllWeekPlan var2 = (AllWeekPlan)var1;
         return Intrinsics.areEqual(this.yearList, var2.yearList);
      }
   }

   public final List<YearWeekInfo> getYearList() {
      return this.yearList;
   }

   public int hashCode() {
      List var2 = this.yearList;
      int var1;
      if (var2 == null) {
         var1 = 0;
      } else {
         var1 = var2.hashCode();
      }

      return var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("AllWeekPlan(yearList=");
      var1.append(this.yearList);
      var1.append(')');
      return var1.toString();
   }
}
