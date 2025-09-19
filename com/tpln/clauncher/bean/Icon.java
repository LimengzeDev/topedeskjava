package com.tpln.clauncher.bean;

import com.tope.db.tables.ApplicationEntity$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003JS\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\"\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0005HÖ\u0001J\t\u0010%\u001a\u00020\bHÖ\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017¨\u0006&"},
   d2 = {"Lcom/tpln/clauncher/bean/Icon;", "", "id", "", "pid", "", "sort", "dailyPlanIconOrigin", "", "dailyPlanIcon", "planName", "isSelected", "", "(JIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getDailyPlanIcon", "()Ljava/lang/String;", "getDailyPlanIconOrigin", "getId", "()J", "()Z", "setSelected", "(Z)V", "getPid", "()I", "getPlanName", "getSort", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class Icon {
   private final String dailyPlanIcon;
   private final String dailyPlanIconOrigin;
   private final long id;
   private boolean isSelected;
   private final int pid;
   private final String planName;
   private final int sort;

   public Icon(long var1, int var3, int var4, String var5, String var6, String var7, boolean var8) {
      Intrinsics.checkNotNullParameter(var7, "planName");
      super();
      this.id = var1;
      this.pid = var3;
      this.sort = var4;
      this.dailyPlanIconOrigin = var5;
      this.dailyPlanIcon = var6;
      this.planName = var7;
      this.isSelected = var8;
   }

   // $FF: synthetic method
   public Icon(long var1, int var3, int var4, String var5, String var6, String var7, boolean var8, int var9, DefaultConstructorMarker var10) {
      if ((var9 & 64) != 0) {
         var8 = false;
      }

      this(var1, var3, var4, var5, var6, var7, var8);
   }

   // $FF: synthetic method
   public static Icon copy$default(Icon var0, long var1, int var3, int var4, String var5, String var6, String var7, boolean var8, int var9, Object var10) {
      if ((var9 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var9 & 2) != 0) {
         var3 = var0.pid;
      }

      if ((var9 & 4) != 0) {
         var4 = var0.sort;
      }

      if ((var9 & 8) != 0) {
         var5 = var0.dailyPlanIconOrigin;
      }

      if ((var9 & 16) != 0) {
         var6 = var0.dailyPlanIcon;
      }

      if ((var9 & 32) != 0) {
         var7 = var0.planName;
      }

      if ((var9 & 64) != 0) {
         var8 = var0.isSelected;
      }

      return var0.copy(var1, var3, var4, var5, var6, var7, var8);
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
      return this.dailyPlanIconOrigin;
   }

   public final String component5() {
      return this.dailyPlanIcon;
   }

   public final String component6() {
      return this.planName;
   }

   public final boolean component7() {
      return this.isSelected;
   }

   public final Icon copy(long var1, int var3, int var4, String var5, String var6, String var7, boolean var8) {
      Intrinsics.checkNotNullParameter(var7, "planName");
      return new Icon(var1, var3, var4, var5, var6, var7, var8);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Icon)) {
         return false;
      } else {
         Icon var2 = (Icon)var1;
         if (this.id != var2.id) {
            return false;
         } else if (this.pid != var2.pid) {
            return false;
         } else if (this.sort != var2.sort) {
            return false;
         } else if (!Intrinsics.areEqual(this.dailyPlanIconOrigin, var2.dailyPlanIconOrigin)) {
            return false;
         } else if (!Intrinsics.areEqual(this.dailyPlanIcon, var2.dailyPlanIcon)) {
            return false;
         } else if (!Intrinsics.areEqual(this.planName, var2.planName)) {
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
      int var5 = ApplicationEntity$$ExternalSyntheticBackport0.m(this.id);
      int var6 = this.pid;
      int var7 = this.sort;
      String var9 = this.dailyPlanIconOrigin;
      int var2 = 0;
      int var1;
      if (var9 == null) {
         var1 = 0;
      } else {
         var1 = var9.hashCode();
      }

      var9 = this.dailyPlanIcon;
      if (var9 != null) {
         var2 = var9.hashCode();
      }

      int var8 = this.planName.hashCode();
      byte var4 = this.isSelected;
      byte var3 = var4;
      if (var4 != 0) {
         var3 = 1;
      }

      return (((((var5 * 31 + var6) * 31 + var7) * 31 + var1) * 31 + var2) * 31 + var8) * 31 + var3;
   }

   public final boolean isSelected() {
      return this.isSelected;
   }

   public final void setSelected(boolean var1) {
      this.isSelected = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Icon(id=");
      var1.append(this.id);
      var1.append(", pid=");
      var1.append(this.pid);
      var1.append(", sort=");
      var1.append(this.sort);
      var1.append(", dailyPlanIconOrigin=");
      var1.append(this.dailyPlanIconOrigin);
      var1.append(", dailyPlanIcon=");
      var1.append(this.dailyPlanIcon);
      var1.append(", planName=");
      var1.append(this.planName);
      var1.append(", isSelected=");
      var1.append(this.isSelected);
      var1.append(')');
      return var1.toString();
   }
}
