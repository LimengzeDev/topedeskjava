package com.tpln.clauncher.bean;

import com.tope.db.tables.ApplicationEntity$$ExternalSyntheticBackport0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\fHÆ\u0003J\t\u0010%\u001a\u00020\u000eHÆ\u0003Ja\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010'\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020\u0005HÖ\u0001J\t\u0010+\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001b¨\u0006,"},
   d2 = {"Lcom/tpln/clauncher/bean/Plan;", "Lcom/tpln/clauncher/bean/IPlan;", "id", "", "pid", "", "sort", "dailyPlanIcon", "", "dailyPlanIconOrigin", "planName", "dailyPlans", "", "isSelected", "", "(JIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "getDailyPlanIcon", "()Ljava/lang/String;", "getDailyPlanIconOrigin", "getDailyPlans", "()Ljava/util/List;", "getId", "()J", "()Z", "setSelected", "(Z)V", "getPid", "()I", "getPlanName", "getSort", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class Plan implements IPlan {
   private final String dailyPlanIcon;
   private final String dailyPlanIconOrigin;
   private final List<Plan> dailyPlans;
   private final long id;
   private boolean isSelected;
   private final int pid;
   private final String planName;
   private final int sort;

   public Plan(long var1, int var3, int var4, String var5, String var6, String var7, List<Plan> var8, boolean var9) {
      Intrinsics.checkNotNullParameter(var5, "dailyPlanIcon");
      Intrinsics.checkNotNullParameter(var6, "dailyPlanIconOrigin");
      Intrinsics.checkNotNullParameter(var7, "planName");
      super();
      this.id = var1;
      this.pid = var3;
      this.sort = var4;
      this.dailyPlanIcon = var5;
      this.dailyPlanIconOrigin = var6;
      this.planName = var7;
      this.dailyPlans = var8;
      this.isSelected = var9;
   }

   // $FF: synthetic method
   public Plan(long var1, int var3, int var4, String var5, String var6, String var7, List var8, boolean var9, int var10, DefaultConstructorMarker var11) {
      if ((var10 & 128) != 0) {
         var9 = false;
      }

      this(var1, var3, var4, var5, var6, var7, var8, var9);
   }

   // $FF: synthetic method
   public static Plan copy$default(Plan var0, long var1, int var3, int var4, String var5, String var6, String var7, List var8, boolean var9, int var10, Object var11) {
      if ((var10 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var10 & 2) != 0) {
         var3 = var0.pid;
      }

      if ((var10 & 4) != 0) {
         var4 = var0.sort;
      }

      if ((var10 & 8) != 0) {
         var5 = var0.dailyPlanIcon;
      }

      if ((var10 & 16) != 0) {
         var6 = var0.dailyPlanIconOrigin;
      }

      if ((var10 & 32) != 0) {
         var7 = var0.planName;
      }

      if ((var10 & 64) != 0) {
         var8 = var0.dailyPlans;
      }

      if ((var10 & 128) != 0) {
         var9 = var0.isSelected;
      }

      return var0.copy(var1, var3, var4, var5, var6, var7, var8, var9);
   }

   public final long component1() {
      return this.id;
   }

   public final int component2() {
      return this.pid;
   }

   public final int component3() {
      return this.sort;
   }

   public final String component4() {
      return this.dailyPlanIcon;
   }

   public final String component5() {
      return this.dailyPlanIconOrigin;
   }

   public final String component6() {
      return this.planName;
   }

   public final List<Plan> component7() {
      return this.dailyPlans;
   }

   public final boolean component8() {
      return this.isSelected;
   }

   public final Plan copy(long var1, int var3, int var4, String var5, String var6, String var7, List<Plan> var8, boolean var9) {
      Intrinsics.checkNotNullParameter(var5, "dailyPlanIcon");
      Intrinsics.checkNotNullParameter(var6, "dailyPlanIconOrigin");
      Intrinsics.checkNotNullParameter(var7, "planName");
      return new Plan(var1, var3, var4, var5, var6, var7, var8, var9);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Plan)) {
         return false;
      } else {
         Plan var2 = (Plan)var1;
         if (this.id != var2.id) {
            return false;
         } else if (this.pid != var2.pid) {
            return false;
         } else if (this.sort != var2.sort) {
            return false;
         } else if (!Intrinsics.areEqual(this.dailyPlanIcon, var2.dailyPlanIcon)) {
            return false;
         } else if (!Intrinsics.areEqual(this.dailyPlanIconOrigin, var2.dailyPlanIconOrigin)) {
            return false;
         } else if (!Intrinsics.areEqual(this.planName, var2.planName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.dailyPlans, var2.dailyPlans)) {
            return false;
         } else {
            return this.isSelected == var2.isSelected;
         }
      }
   }

   public final String getDailyPlanIcon() {
      return this.dailyPlanIcon;
   }

   public final String getDailyPlanIconOrigin() {
      return this.dailyPlanIconOrigin;
   }

   public final List<Plan> getDailyPlans() {
      return this.dailyPlans;
   }

   public final long getId() {
      return this.id;
   }

   public final int getPid() {
      return this.pid;
   }

   public final String getPlanName() {
      return this.planName;
   }

   public final int getSort() {
      return this.sort;
   }

   public int hashCode() {
      int var6 = ApplicationEntity$$ExternalSyntheticBackport0.m(this.id);
      int var4 = this.pid;
      int var8 = this.sort;
      int var9 = this.dailyPlanIcon.hashCode();
      int var5 = this.dailyPlanIconOrigin.hashCode();
      int var7 = this.planName.hashCode();
      List var10 = this.dailyPlans;
      int var1;
      if (var10 == null) {
         var1 = 0;
      } else {
         var1 = var10.hashCode();
      }

      byte var3 = this.isSelected;
      byte var2 = var3;
      if (var3 != 0) {
         var2 = 1;
      }

      return ((((((var6 * 31 + var4) * 31 + var8) * 31 + var9) * 31 + var5) * 31 + var7) * 31 + var1) * 31 + var2;
   }

   public final boolean isSelected() {
      return this.isSelected;
   }

   public final void setSelected(boolean var1) {
      this.isSelected = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Plan(id=");
      var1.append(this.id);
      var1.append(", pid=");
      var1.append(this.pid);
      var1.append(", sort=");
      var1.append(this.sort);
      var1.append(", dailyPlanIcon=");
      var1.append(this.dailyPlanIcon);
      var1.append(", dailyPlanIconOrigin=");
      var1.append(this.dailyPlanIconOrigin);
      var1.append(", planName=");
      var1.append(this.planName);
      var1.append(", dailyPlans=");
      var1.append(this.dailyPlans);
      var1.append(", isSelected=");
      var1.append(this.isSelected);
      var1.append(')');
      return var1.toString();
   }
}
