package com.tpln.clauncher.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\t¢\u0006\u0002\u0010\u0011J\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010 J\u000b\u00104\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\tHÆ\u0003Jz\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u00107J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020\fHÖ\u0001J\t\u0010<\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b&\u0010\u001b\"\u0004\b'\u0010\u001dR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010\u0019R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006="},
   d2 = {"Lcom/tpln/clauncher/bean/WeekPlan;", "", "planId", "", "startTime", "", "endTime", "subjectPlanId", "subjectPlans", "", "Lcom/tpln/clauncher/bean/SubjectPlan;", "remind", "", "weeklyReadPlanParam", "Lcom/tpln/clauncher/bean/WeeklyReadPlanParam;", "englishWeeklyReadPlanParams", "Lcom/tpln/clauncher/bean/EnglishWeeklyReadPlanParam;", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/lang/Integer;Lcom/tpln/clauncher/bean/WeeklyReadPlanParam;Ljava/util/List;)V", "getEndTime", "()Ljava/lang/String;", "setEndTime", "(Ljava/lang/String;)V", "getEnglishWeeklyReadPlanParams", "()Ljava/util/List;", "setEnglishWeeklyReadPlanParams", "(Ljava/util/List;)V", "getPlanId", "()Ljava/lang/Long;", "setPlanId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getRemind", "()Ljava/lang/Integer;", "setRemind", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getStartTime", "setStartTime", "getSubjectPlanId", "setSubjectPlanId", "getSubjectPlans", "setSubjectPlans", "getWeeklyReadPlanParam", "()Lcom/tpln/clauncher/bean/WeeklyReadPlanParam;", "setWeeklyReadPlanParam", "(Lcom/tpln/clauncher/bean/WeeklyReadPlanParam;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/lang/Integer;Lcom/tpln/clauncher/bean/WeeklyReadPlanParam;Ljava/util/List;)Lcom/tpln/clauncher/bean/WeekPlan;", "equals", "", "other", "hashCode", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class WeekPlan {
   private String endTime;
   private List<EnglishWeeklyReadPlanParam> englishWeeklyReadPlanParams;
   private Long planId;
   private Integer remind;
   private String startTime;
   private Long subjectPlanId;
   private List<SubjectPlan> subjectPlans;
   private WeeklyReadPlanParam weeklyReadPlanParam;

   public WeekPlan() {
      this((Long)null, (String)null, (String)null, (Long)null, (List)null, (Integer)null, (WeeklyReadPlanParam)null, (List)null, 255, (DefaultConstructorMarker)null);
   }

   public WeekPlan(Long var1, String var2, String var3, Long var4, List<SubjectPlan> var5, Integer var6, WeeklyReadPlanParam var7, List<EnglishWeeklyReadPlanParam> var8) {
      this.planId = var1;
      this.startTime = var2;
      this.endTime = var3;
      this.subjectPlanId = var4;
      this.subjectPlans = var5;
      this.remind = var6;
      this.weeklyReadPlanParam = var7;
      this.englishWeeklyReadPlanParams = var8;
   }

   // $FF: synthetic method
   public WeekPlan(Long var1, String var2, String var3, Long var4, List var5, Integer var6, WeeklyReadPlanParam var7, List var8, int var9, DefaultConstructorMarker var10) {
      var10 = null;
      if ((var9 & 1) != 0) {
         var1 = null;
      }

      if ((var9 & 2) != 0) {
         var2 = null;
      }

      if ((var9 & 4) != 0) {
         var3 = null;
      }

      if ((var9 & 8) != 0) {
         var4 = null;
      }

      if ((var9 & 16) != 0) {
         var5 = null;
      }

      if ((var9 & 32) != 0) {
         var6 = null;
      }

      if ((var9 & 64) != 0) {
         var7 = null;
      }

      if ((var9 & 128) != 0) {
         var8 = var10;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   // $FF: synthetic method
   public static WeekPlan copy$default(WeekPlan var0, Long var1, String var2, String var3, Long var4, List var5, Integer var6, WeeklyReadPlanParam var7, List var8, int var9, Object var10) {
      if ((var9 & 1) != 0) {
         var1 = var0.planId;
      }

      if ((var9 & 2) != 0) {
         var2 = var0.startTime;
      }

      if ((var9 & 4) != 0) {
         var3 = var0.endTime;
      }

      if ((var9 & 8) != 0) {
         var4 = var0.subjectPlanId;
      }

      if ((var9 & 16) != 0) {
         var5 = var0.subjectPlans;
      }

      if ((var9 & 32) != 0) {
         var6 = var0.remind;
      }

      if ((var9 & 64) != 0) {
         var7 = var0.weeklyReadPlanParam;
      }

      if ((var9 & 128) != 0) {
         var8 = var0.englishWeeklyReadPlanParams;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public final Long component1() {
      return this.planId;
   }

   public final String component2() {
      return this.startTime;
   }

   public final String component3() {
      return this.endTime;
   }

   public final Long component4() {
      return this.subjectPlanId;
   }

   public final List<SubjectPlan> component5() {
      return this.subjectPlans;
   }

   public final Integer component6() {
      return this.remind;
   }

   public final WeeklyReadPlanParam component7() {
      return this.weeklyReadPlanParam;
   }

   public final List<EnglishWeeklyReadPlanParam> component8() {
      return this.englishWeeklyReadPlanParams;
   }

   public final WeekPlan copy(Long var1, String var2, String var3, Long var4, List<SubjectPlan> var5, Integer var6, WeeklyReadPlanParam var7, List<EnglishWeeklyReadPlanParam> var8) {
      return new WeekPlan(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof WeekPlan)) {
         return false;
      } else {
         WeekPlan var2 = (WeekPlan)var1;
         if (!Intrinsics.areEqual(this.planId, var2.planId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.startTime, var2.startTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.endTime, var2.endTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.subjectPlanId, var2.subjectPlanId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.subjectPlans, var2.subjectPlans)) {
            return false;
         } else if (!Intrinsics.areEqual(this.remind, var2.remind)) {
            return false;
         } else if (!Intrinsics.areEqual(this.weeklyReadPlanParam, var2.weeklyReadPlanParam)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.englishWeeklyReadPlanParams, var2.englishWeeklyReadPlanParams);
         }
      }
   }

   public final String getEndTime() {
      return this.endTime;
   }

   public final List<EnglishWeeklyReadPlanParam> getEnglishWeeklyReadPlanParams() {
      return this.englishWeeklyReadPlanParams;
   }

   public final Long getPlanId() {
      return this.planId;
   }

   public final Integer getRemind() {
      return this.remind;
   }

   public final String getStartTime() {
      return this.startTime;
   }

   public final Long getSubjectPlanId() {
      return this.subjectPlanId;
   }

   public final List<SubjectPlan> getSubjectPlans() {
      return this.subjectPlans;
   }

   public final WeeklyReadPlanParam getWeeklyReadPlanParam() {
      return this.weeklyReadPlanParam;
   }

   public int hashCode() {
      Long var9 = this.planId;
      int var8 = 0;
      int var1;
      if (var9 == null) {
         var1 = 0;
      } else {
         var1 = var9.hashCode();
      }

      String var10 = this.startTime;
      int var2;
      if (var10 == null) {
         var2 = 0;
      } else {
         var2 = var10.hashCode();
      }

      var10 = this.endTime;
      int var3;
      if (var10 == null) {
         var3 = 0;
      } else {
         var3 = var10.hashCode();
      }

      var9 = this.subjectPlanId;
      int var4;
      if (var9 == null) {
         var4 = 0;
      } else {
         var4 = var9.hashCode();
      }

      List var11 = this.subjectPlans;
      int var5;
      if (var11 == null) {
         var5 = 0;
      } else {
         var5 = var11.hashCode();
      }

      Integer var12 = this.remind;
      int var6;
      if (var12 == null) {
         var6 = 0;
      } else {
         var6 = var12.hashCode();
      }

      WeeklyReadPlanParam var13 = this.weeklyReadPlanParam;
      int var7;
      if (var13 == null) {
         var7 = 0;
      } else {
         var7 = var13.hashCode();
      }

      var11 = this.englishWeeklyReadPlanParams;
      if (var11 != null) {
         var8 = var11.hashCode();
      }

      return ((((((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7) * 31 + var8;
   }

   public final void setEndTime(String var1) {
      this.endTime = var1;
   }

   public final void setEnglishWeeklyReadPlanParams(List<EnglishWeeklyReadPlanParam> var1) {
      this.englishWeeklyReadPlanParams = var1;
   }

   public final void setPlanId(Long var1) {
      this.planId = var1;
   }

   public final void setRemind(Integer var1) {
      this.remind = var1;
   }

   public final void setStartTime(String var1) {
      this.startTime = var1;
   }

   public final void setSubjectPlanId(Long var1) {
      this.subjectPlanId = var1;
   }

   public final void setSubjectPlans(List<SubjectPlan> var1) {
      this.subjectPlans = var1;
   }

   public final void setWeeklyReadPlanParam(WeeklyReadPlanParam var1) {
      this.weeklyReadPlanParam = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("WeekPlan(planId=");
      var1.append(this.planId);
      var1.append(", startTime=");
      var1.append(this.startTime);
      var1.append(", endTime=");
      var1.append(this.endTime);
      var1.append(", subjectPlanId=");
      var1.append(this.subjectPlanId);
      var1.append(", subjectPlans=");
      var1.append(this.subjectPlans);
      var1.append(", remind=");
      var1.append(this.remind);
      var1.append(", weeklyReadPlanParam=");
      var1.append(this.weeklyReadPlanParam);
      var1.append(", englishWeeklyReadPlanParams=");
      var1.append(this.englishWeeklyReadPlanParams);
      var1.append(')');
      return var1.toString();
   }
}
