package com.tpln.clauncher.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000bJ>\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"},
   d2 = {"Lcom/tpln/clauncher/bean/WeekPlanProductInfoVo;", "", "subjectType", "", "subjectName", "", "allowShow", "", "expired", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getAllowShow", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getExpired", "getSubjectName", "()Ljava/lang/String;", "getSubjectType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/tpln/clauncher/bean/WeekPlanProductInfoVo;", "equals", "other", "hashCode", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class WeekPlanProductInfoVo {
   private final Boolean allowShow;
   private final Boolean expired;
   private final String subjectName;
   private final Integer subjectType;

   public WeekPlanProductInfoVo() {
      this((Integer)null, (String)null, (Boolean)null, (Boolean)null, 15, (DefaultConstructorMarker)null);
   }

   public WeekPlanProductInfoVo(Integer var1, String var2, Boolean var3, Boolean var4) {
      this.subjectType = var1;
      this.subjectName = var2;
      this.allowShow = var3;
      this.expired = var4;
   }

   // $FF: synthetic method
   public WeekPlanProductInfoVo(Integer var1, String var2, Boolean var3, Boolean var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 1) != 0) {
         var1 = null;
      }

      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static WeekPlanProductInfoVo copy$default(WeekPlanProductInfoVo var0, Integer var1, String var2, Boolean var3, Boolean var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.subjectType;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.subjectName;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.allowShow;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.expired;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   public final Integer component1() {
      return this.subjectType;
   }

   public final String component2() {
      return this.subjectName;
   }

   public final Boolean component3() {
      return this.allowShow;
   }

   public final Boolean component4() {
      return this.expired;
   }

   public final WeekPlanProductInfoVo copy(Integer var1, String var2, Boolean var3, Boolean var4) {
      return new WeekPlanProductInfoVo(var1, var2, var3, var4);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof WeekPlanProductInfoVo)) {
         return false;
      } else {
         WeekPlanProductInfoVo var2 = (WeekPlanProductInfoVo)var1;
         if (!Intrinsics.areEqual(this.subjectType, var2.subjectType)) {
            return false;
         } else if (!Intrinsics.areEqual(this.subjectName, var2.subjectName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.allowShow, var2.allowShow)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.expired, var2.expired);
         }
      }
   }

   public final Boolean getAllowShow() {
      return this.allowShow;
   }

   public final Boolean getExpired() {
      return this.expired;
   }

   public final String getSubjectName() {
      return this.subjectName;
   }

   public final Integer getSubjectType() {
      return this.subjectType;
   }

   public int hashCode() {
      Integer var5 = this.subjectType;
      int var4 = 0;
      int var1;
      if (var5 == null) {
         var1 = 0;
      } else {
         var1 = var5.hashCode();
      }

      String var6 = this.subjectName;
      int var2;
      if (var6 == null) {
         var2 = 0;
      } else {
         var2 = var6.hashCode();
      }

      Boolean var7 = this.allowShow;
      int var3;
      if (var7 == null) {
         var3 = 0;
      } else {
         var3 = var7.hashCode();
      }

      var7 = this.expired;
      if (var7 != null) {
         var4 = var7.hashCode();
      }

      return ((var1 * 31 + var2) * 31 + var3) * 31 + var4;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("WeekPlanProductInfoVo(subjectType=");
      var1.append(this.subjectType);
      var1.append(", subjectName=");
      var1.append(this.subjectName);
      var1.append(", allowShow=");
      var1.append(this.allowShow);
      var1.append(", expired=");
      var1.append(this.expired);
      var1.append(')');
      return var1.toString();
   }
}
