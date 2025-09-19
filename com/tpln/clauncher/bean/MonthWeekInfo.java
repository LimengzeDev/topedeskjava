package com.tpln.clauncher.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J6\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006!"},
   d2 = {"Lcom/tpln/clauncher/bean/MonthWeekInfo;", "", "month", "", "weekMenuList", "", "Lcom/tpln/clauncher/bean/WeekPlanInfo;", "current", "", "(Ljava/lang/Integer;Ljava/util/List;Z)V", "getCurrent", "()Z", "setCurrent", "(Z)V", "getMonth", "()Ljava/lang/Integer;", "setMonth", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getWeekMenuList", "()Ljava/util/List;", "setWeekMenuList", "(Ljava/util/List;)V", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/util/List;Z)Lcom/tpln/clauncher/bean/MonthWeekInfo;", "equals", "other", "hashCode", "toString", "", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class MonthWeekInfo {
   private boolean current;
   private Integer month;
   private List<WeekPlanInfo> weekMenuList;

   public MonthWeekInfo() {
      this((Integer)null, (List)null, false, 7, (DefaultConstructorMarker)null);
   }

   public MonthWeekInfo(Integer var1, List<WeekPlanInfo> var2, boolean var3) {
      this.month = var1;
      this.weekMenuList = var2;
      this.current = var3;
   }

   // $FF: synthetic method
   public MonthWeekInfo(Integer var1, List var2, boolean var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 1) != 0) {
         var1 = null;
      }

      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = false;
      }

      this(var1, var2, var3);
   }

   // $FF: synthetic method
   public static MonthWeekInfo copy$default(MonthWeekInfo var0, Integer var1, List var2, boolean var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.month;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.weekMenuList;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.current;
      }

      return var0.copy(var1, var2, var3);
   }

   public final Integer component1() {
      return this.month;
   }

   public final List<WeekPlanInfo> component2() {
      return this.weekMenuList;
   }

   public final boolean component3() {
      return this.current;
   }

   public final MonthWeekInfo copy(Integer var1, List<WeekPlanInfo> var2, boolean var3) {
      return new MonthWeekInfo(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof MonthWeekInfo)) {
         return false;
      } else {
         MonthWeekInfo var2 = (MonthWeekInfo)var1;
         if (!Intrinsics.areEqual(this.month, var2.month)) {
            return false;
         } else if (!Intrinsics.areEqual(this.weekMenuList, var2.weekMenuList)) {
            return false;
         } else {
            return this.current == var2.current;
         }
      }
   }

   public final boolean getCurrent() {
      return this.current;
   }

   public final Integer getMonth() {
      return this.month;
   }

   public final List<WeekPlanInfo> getWeekMenuList() {
      return this.weekMenuList;
   }

   public int hashCode() {
      Integer var5 = this.month;
      int var2 = 0;
      int var1;
      if (var5 == null) {
         var1 = 0;
      } else {
         var1 = var5.hashCode();
      }

      List var6 = this.weekMenuList;
      if (var6 != null) {
         var2 = var6.hashCode();
      }

      byte var4 = this.current;
      byte var3 = var4;
      if (var4 != 0) {
         var3 = 1;
      }

      return (var1 * 31 + var2) * 31 + var3;
   }

   public final void setCurrent(boolean var1) {
      this.current = var1;
   }

   public final void setMonth(Integer var1) {
      this.month = var1;
   }

   public final void setWeekMenuList(List<WeekPlanInfo> var1) {
      this.weekMenuList = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("MonthWeekInfo(month=");
      var1.append(this.month);
      var1.append(", weekMenuList=");
      var1.append(this.weekMenuList);
      var1.append(", current=");
      var1.append(this.current);
      var1.append(')');
      return var1.toString();
   }
}
