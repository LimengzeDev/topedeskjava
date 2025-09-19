package com.tpln.clauncher.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b?\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B«\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0013\u001a\u00020\f\u0012\u0006\u0010\u0014\u001a\u00020\f¢\u0006\u0002\u0010\u0015J\u0010\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010<\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010=\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010>\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u0017J\t\u0010?\u001a\u00020\fHÆ\u0003J\t\u0010@\u001a\u00020\fHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010(J\u0011\u0010D\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u0010\u0010E\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010G\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003J¸\u0001\u0010I\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010JJ\u0013\u0010K\u001a\u00020L2\b\u0010M\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010N\u001a\u00020\fHÖ\u0001J\t\u0010O\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0014\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010\u0019R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b%\u0010\u0017\"\u0004\b&\u0010\u0019R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010+\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b,\u0010\u0017\"\u0004\b-\u0010\u0019R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b.\u0010\u0017\"\u0004\b/\u0010\u0019R\u001e\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010+\u001a\u0004\b0\u0010(\"\u0004\b1\u0010*R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001c\"\u0004\b3\u0010\u001eR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010+\u001a\u0004\b4\u0010(\"\u0004\b5\u0010*R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0011\u0010\u0013\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b:\u0010 ¨\u0006P"},
   d2 = {"Lcom/tpln/clauncher/bean/WeekPlanRecent;", "", "planId", "", "startTime", "", "endTime", "subjectPlanId", "subjectPlans", "", "Lcom/tpln/clauncher/bean/SubjectPlanRecent;", "month", "", "seq", "monthPlanNum", "monthPlanCompletedRate", "planProgress", "completeStatus", "remind", "unreadComment", "haveComment", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;II)V", "getCompleteStatus", "()Ljava/lang/Integer;", "setCompleteStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getEndTime", "()Ljava/lang/String;", "setEndTime", "(Ljava/lang/String;)V", "getHaveComment", "()I", "getMonth", "setMonth", "getMonthPlanCompletedRate", "setMonthPlanCompletedRate", "getMonthPlanNum", "setMonthPlanNum", "getPlanId", "()Ljava/lang/Long;", "setPlanId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getPlanProgress", "setPlanProgress", "getRemind", "setRemind", "getSeq", "setSeq", "getStartTime", "setStartTime", "getSubjectPlanId", "setSubjectPlanId", "getSubjectPlans", "()Ljava/util/List;", "setSubjectPlans", "(Ljava/util/List;)V", "getUnreadComment", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;II)Lcom/tpln/clauncher/bean/WeekPlanRecent;", "equals", "", "other", "hashCode", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class WeekPlanRecent {
   private Integer completeStatus;
   private String endTime;
   private final int haveComment;
   private Integer month;
   private String monthPlanCompletedRate;
   private Integer monthPlanNum;
   private Long planId;
   private Integer planProgress;
   private Integer remind;
   private Long seq;
   private String startTime;
   private Long subjectPlanId;
   private List<SubjectPlanRecent> subjectPlans;
   private final int unreadComment;

   public WeekPlanRecent(Long var1, String var2, String var3, Long var4, List<SubjectPlanRecent> var5, Integer var6, Long var7, Integer var8, String var9, Integer var10, Integer var11, Integer var12, int var13, int var14) {
      this.planId = var1;
      this.startTime = var2;
      this.endTime = var3;
      this.subjectPlanId = var4;
      this.subjectPlans = var5;
      this.month = var6;
      this.seq = var7;
      this.monthPlanNum = var8;
      this.monthPlanCompletedRate = var9;
      this.planProgress = var10;
      this.completeStatus = var11;
      this.remind = var12;
      this.unreadComment = var13;
      this.haveComment = var14;
   }

   // $FF: synthetic method
   public WeekPlanRecent(Long var1, String var2, String var3, Long var4, List var5, Integer var6, Long var7, Integer var8, String var9, Integer var10, Integer var11, Integer var12, int var13, int var14, int var15, DefaultConstructorMarker var16) {
      if ((var15 & 1) != 0) {
         var1 = null;
      }

      if ((var15 & 2) != 0) {
         var2 = null;
      }

      if ((var15 & 4) != 0) {
         var3 = null;
      }

      if ((var15 & 8) != 0) {
         var4 = null;
      }

      if ((var15 & 16) != 0) {
         var5 = null;
      }

      if ((var15 & 32) != 0) {
         var6 = null;
      }

      if ((var15 & 64) != 0) {
         var7 = null;
      }

      if ((var15 & 128) != 0) {
         var8 = null;
      }

      if ((var15 & 256) != 0) {
         var9 = null;
      }

      if ((var15 & 512) != 0) {
         var10 = null;
      }

      if ((var15 & 1024) != 0) {
         var11 = null;
      }

      if ((var15 & 2048) != 0) {
         var12 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14);
   }

   // $FF: synthetic method
   public static WeekPlanRecent copy$default(WeekPlanRecent var0, Long var1, String var2, String var3, Long var4, List var5, Integer var6, Long var7, Integer var8, String var9, Integer var10, Integer var11, Integer var12, int var13, int var14, int var15, Object var16) {
      if ((var15 & 1) != 0) {
         var1 = var0.planId;
      }

      if ((var15 & 2) != 0) {
         var2 = var0.startTime;
      }

      if ((var15 & 4) != 0) {
         var3 = var0.endTime;
      }

      if ((var15 & 8) != 0) {
         var4 = var0.subjectPlanId;
      }

      if ((var15 & 16) != 0) {
         var5 = var0.subjectPlans;
      }

      if ((var15 & 32) != 0) {
         var6 = var0.month;
      }

      if ((var15 & 64) != 0) {
         var7 = var0.seq;
      }

      if ((var15 & 128) != 0) {
         var8 = var0.monthPlanNum;
      }

      if ((var15 & 256) != 0) {
         var9 = var0.monthPlanCompletedRate;
      }

      if ((var15 & 512) != 0) {
         var10 = var0.planProgress;
      }

      if ((var15 & 1024) != 0) {
         var11 = var0.completeStatus;
      }

      if ((var15 & 2048) != 0) {
         var12 = var0.remind;
      }

      if ((var15 & 4096) != 0) {
         var13 = var0.unreadComment;
      }

      if ((var15 & 8192) != 0) {
         var14 = var0.haveComment;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14);
   }

   public final Long component1() {
      return this.planId;
   }

   public final Integer component10() {
      return this.planProgress;
   }

   public final Integer component11() {
      return this.completeStatus;
   }

   public final Integer component12() {
      return this.remind;
   }

   public final int component13() {
      return this.unreadComment;
   }

   public final int component14() {
      return this.haveComment;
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

   public final List<SubjectPlanRecent> component5() {
      return this.subjectPlans;
   }

   public final Integer component6() {
      return this.month;
   }

   public final Long component7() {
      return this.seq;
   }

   public final Integer component8() {
      return this.monthPlanNum;
   }

   public final String component9() {
      return this.monthPlanCompletedRate;
   }

   public final WeekPlanRecent copy(Long var1, String var2, String var3, Long var4, List<SubjectPlanRecent> var5, Integer var6, Long var7, Integer var8, String var9, Integer var10, Integer var11, Integer var12, int var13, int var14) {
      return new WeekPlanRecent(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof WeekPlanRecent)) {
         return false;
      } else {
         WeekPlanRecent var2 = (WeekPlanRecent)var1;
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
         } else if (!Intrinsics.areEqual(this.month, var2.month)) {
            return false;
         } else if (!Intrinsics.areEqual(this.seq, var2.seq)) {
            return false;
         } else if (!Intrinsics.areEqual(this.monthPlanNum, var2.monthPlanNum)) {
            return false;
         } else if (!Intrinsics.areEqual(this.monthPlanCompletedRate, var2.monthPlanCompletedRate)) {
            return false;
         } else if (!Intrinsics.areEqual(this.planProgress, var2.planProgress)) {
            return false;
         } else if (!Intrinsics.areEqual(this.completeStatus, var2.completeStatus)) {
            return false;
         } else if (!Intrinsics.areEqual(this.remind, var2.remind)) {
            return false;
         } else if (this.unreadComment != var2.unreadComment) {
            return false;
         } else {
            return this.haveComment == var2.haveComment;
         }
      }
   }

   public final Integer getCompleteStatus() {
      return this.completeStatus;
   }

   public final String getEndTime() {
      return this.endTime;
   }

   public final int getHaveComment() {
      return this.haveComment;
   }

   public final Integer getMonth() {
      return this.month;
   }

   public final String getMonthPlanCompletedRate() {
      return this.monthPlanCompletedRate;
   }

   public final Integer getMonthPlanNum() {
      return this.monthPlanNum;
   }

   public final Long getPlanId() {
      return this.planId;
   }

   public final Integer getPlanProgress() {
      return this.planProgress;
   }

   public final Integer getRemind() {
      return this.remind;
   }

   public final Long getSeq() {
      return this.seq;
   }

   public final String getStartTime() {
      return this.startTime;
   }

   public final Long getSubjectPlanId() {
      return this.subjectPlanId;
   }

   public final List<SubjectPlanRecent> getSubjectPlans() {
      return this.subjectPlans;
   }

   public final int getUnreadComment() {
      return this.unreadComment;
   }

   public int hashCode() {
      Long var13 = this.planId;
      int var12 = 0;
      int var1;
      if (var13 == null) {
         var1 = 0;
      } else {
         var1 = var13.hashCode();
      }

      String var14 = this.startTime;
      int var2;
      if (var14 == null) {
         var2 = 0;
      } else {
         var2 = var14.hashCode();
      }

      var14 = this.endTime;
      int var3;
      if (var14 == null) {
         var3 = 0;
      } else {
         var3 = var14.hashCode();
      }

      var13 = this.subjectPlanId;
      int var4;
      if (var13 == null) {
         var4 = 0;
      } else {
         var4 = var13.hashCode();
      }

      List var15 = this.subjectPlans;
      int var5;
      if (var15 == null) {
         var5 = 0;
      } else {
         var5 = var15.hashCode();
      }

      Integer var16 = this.month;
      int var6;
      if (var16 == null) {
         var6 = 0;
      } else {
         var6 = var16.hashCode();
      }

      var13 = this.seq;
      int var7;
      if (var13 == null) {
         var7 = 0;
      } else {
         var7 = var13.hashCode();
      }

      var16 = this.monthPlanNum;
      int var8;
      if (var16 == null) {
         var8 = 0;
      } else {
         var8 = var16.hashCode();
      }

      var14 = this.monthPlanCompletedRate;
      int var9;
      if (var14 == null) {
         var9 = 0;
      } else {
         var9 = var14.hashCode();
      }

      var16 = this.planProgress;
      int var10;
      if (var16 == null) {
         var10 = 0;
      } else {
         var10 = var16.hashCode();
      }

      var16 = this.completeStatus;
      int var11;
      if (var16 == null) {
         var11 = 0;
      } else {
         var11 = var16.hashCode();
      }

      var16 = this.remind;
      if (var16 != null) {
         var12 = var16.hashCode();
      }

      return ((((((((((((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7) * 31 + var8) * 31 + var9) * 31 + var10) * 31 + var11) * 31 + var12) * 31 + this.unreadComment) * 31 + this.haveComment;
   }

   public final void setCompleteStatus(Integer var1) {
      this.completeStatus = var1;
   }

   public final void setEndTime(String var1) {
      this.endTime = var1;
   }

   public final void setMonth(Integer var1) {
      this.month = var1;
   }

   public final void setMonthPlanCompletedRate(String var1) {
      this.monthPlanCompletedRate = var1;
   }

   public final void setMonthPlanNum(Integer var1) {
      this.monthPlanNum = var1;
   }

   public final void setPlanId(Long var1) {
      this.planId = var1;
   }

   public final void setPlanProgress(Integer var1) {
      this.planProgress = var1;
   }

   public final void setRemind(Integer var1) {
      this.remind = var1;
   }

   public final void setSeq(Long var1) {
      this.seq = var1;
   }

   public final void setStartTime(String var1) {
      this.startTime = var1;
   }

   public final void setSubjectPlanId(Long var1) {
      this.subjectPlanId = var1;
   }

   public final void setSubjectPlans(List<SubjectPlanRecent> var1) {
      this.subjectPlans = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("WeekPlanRecent(planId=");
      var1.append(this.planId);
      var1.append(", startTime=");
      var1.append(this.startTime);
      var1.append(", endTime=");
      var1.append(this.endTime);
      var1.append(", subjectPlanId=");
      var1.append(this.subjectPlanId);
      var1.append(", subjectPlans=");
      var1.append(this.subjectPlans);
      var1.append(", month=");
      var1.append(this.month);
      var1.append(", seq=");
      var1.append(this.seq);
      var1.append(", monthPlanNum=");
      var1.append(this.monthPlanNum);
      var1.append(", monthPlanCompletedRate=");
      var1.append(this.monthPlanCompletedRate);
      var1.append(", planProgress=");
      var1.append(this.planProgress);
      var1.append(", completeStatus=");
      var1.append(this.completeStatus);
      var1.append(", remind=");
      var1.append(this.remind);
      var1.append(", unreadComment=");
      var1.append(this.unreadComment);
      var1.append(", haveComment=");
      var1.append(this.haveComment);
      var1.append(')');
      return var1.toString();
   }
}
