package com.tpln.clauncher.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J6\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f"},
   d2 = {"Lcom/tpln/clauncher/bean/YearWeekInfo;", "", "year", "", "monthMenuList", "", "Lcom/tpln/clauncher/bean/MonthWeekInfo;", "current", "", "(Ljava/lang/Integer;Ljava/util/List;Z)V", "getCurrent", "()Z", "setCurrent", "(Z)V", "getMonthMenuList", "()Ljava/util/List;", "getYear", "()Ljava/lang/Integer;", "setYear", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/util/List;Z)Lcom/tpln/clauncher/bean/YearWeekInfo;", "equals", "other", "hashCode", "toString", "", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class YearWeekInfo {
   private boolean current;
   private final List<MonthWeekInfo> monthMenuList;
   private Integer year;

   public YearWeekInfo() {
      this((Integer)null, (List)null, false, 7, (DefaultConstructorMarker)null);
   }

   public YearWeekInfo(Integer var1, List<MonthWeekInfo> var2, boolean var3) {
      this.year = var1;
      this.monthMenuList = var2;
      this.current = var3;
   }

   // $FF: synthetic method
   public YearWeekInfo(Integer var1, List var2, boolean var3, int var4, DefaultConstructorMarker var5) {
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
   public static YearWeekInfo copy$default(YearWeekInfo var0, Integer var1, List var2, boolean var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.year;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.monthMenuList;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.current;
      }

      return var0.copy(var1, var2, var3);
   }

   public final Integer component1() {
      return this.year;
   }

   public final List<MonthWeekInfo> component2() {
      return this.monthMenuList;
   }

   public final boolean component3() {
      return this.current;
   }

   public final YearWeekInfo copy(Integer var1, List<MonthWeekInfo> var2, boolean var3) {
      return new YearWeekInfo(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof YearWeekInfo)) {
         return false;
      } else {
         YearWeekInfo var2 = (YearWeekInfo)var1;
         if (!Intrinsics.areEqual(this.year, var2.year)) {
            return false;
         } else if (!Intrinsics.areEqual(this.monthMenuList, var2.monthMenuList)) {
            return false;
         } else {
            return this.current == var2.current;
         }
      }
   }

   public final boolean getCurrent() {
      return this.current;
   }

   public final List<MonthWeekInfo> getMonthMenuList() {
      return this.monthMenuList;
   }

   public final Integer getYear() {
      return this.year;
   }

   public int hashCode() {
      Integer var5 = this.year;
      int var2 = 0;
      int var1;
      if (var5 == null) {
         var1 = 0;
      } else {
         var1 = var5.hashCode();
      }

      List var6 = this.monthMenuList;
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

   public final void setYear(Integer var1) {
      this.year = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("YearWeekInfo(year=");
      var1.append(this.year);
      var1.append(", monthMenuList=");
      var1.append(this.monthMenuList);
      var1.append(", current=");
      var1.append(this.current);
      var1.append(')');
      return var1.toString();
   }
}
