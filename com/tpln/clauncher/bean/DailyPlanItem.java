package com.tpln.clauncher.bean;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b?\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010_\u001a\u00020\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0006\"\u0004\b\u0013\u0010\bR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0006\"\u0004\b\u0016\u0010\bR\u001a\u0010\u0017\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0006\"\u0004\b\u0019\u0010\bR\u001a\u0010\u001a\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\bR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0006\"\u0004\b\u001f\u0010\bR\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R\u001a\u0010)\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0006\"\u0004\b+\u0010\bR\u001a\u0010,\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0006\"\u0004\b.\u0010\bR\u001a\u0010/\u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010#\"\u0004\b1\u0010%R\u001a\u00102\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0006\"\u0004\b4\u0010\bR\u001a\u00105\u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010#\"\u0004\b7\u0010%R\u001a\u00108\u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010#\"\u0004\b:\u0010%R\u001a\u0010;\u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010#\"\u0004\b=\u0010%R\u001a\u0010>\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u0006\"\u0004\b@\u0010\bR\u001a\u0010A\u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010#\"\u0004\bC\u0010%R\u001a\u0010D\u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010#\"\u0004\bF\u0010%R\u001a\u0010G\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u0006\"\u0004\bI\u0010\bR\u001a\u0010J\u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010#\"\u0004\bL\u0010%R\u001a\u0010M\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010\u0006\"\u0004\bO\u0010\bR\u001a\u0010P\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\u0006\"\u0004\bR\u0010\bR\u001e\u0010S\u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u0010\n\u0002\u0010X\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001a\u0010Y\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010\u000f\"\u0004\b[\u0010\u0011R\u001a\u0010\\\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010\u000f\"\u0004\b^\u0010\u0011¨\u0006`"},
   d2 = {"Lcom/tpln/clauncher/bean/DailyPlanItem;", "Ljava/io/Serializable;", "()V", "dailyPlanIcon", "", "getDailyPlanIcon", "()Ljava/lang/String;", "setDailyPlanIcon", "(Ljava/lang/String;)V", "frequency", "getFrequency", "setFrequency", "id", "", "getId", "()J", "setId", "(J)V", "isRemindLate", "setRemindLate", "planDate", "getPlanDate", "setPlanDate", "planEndTime", "getPlanEndTime", "setPlanEndTime", "planExecutionTime", "getPlanExecutionTime", "setPlanExecutionTime", "planExperience", "getPlanExperience", "setPlanExperience", "planHistoryVisibleState", "", "getPlanHistoryVisibleState", "()I", "setPlanHistoryVisibleState", "(I)V", "planMark", "getPlanMark", "setPlanMark", "planName", "getPlanName", "setPlanName", "planPunchTime", "getPlanPunchTime", "setPlanPunchTime", "planSource", "getPlanSource", "setPlanSource", "planStartTime", "getPlanStartTime", "setPlanStartTime", "planStatus", "getPlanStatus", "setPlanStatus", "planVisibleStatus", "getPlanVisibleStatus", "setPlanVisibleStatus", "planWarnDelayTime", "getPlanWarnDelayTime", "setPlanWarnDelayTime", "planWarnEndTime", "getPlanWarnEndTime", "setPlanWarnEndTime", "planWarnMusicCode", "getPlanWarnMusicCode", "setPlanWarnMusicCode", "planWarnSwitch", "getPlanWarnSwitch", "setPlanWarnSwitch", "planWarnTime", "getPlanWarnTime", "setPlanWarnTime", "planWarnTimeScope", "getPlanWarnTimeScope", "setPlanWarnTimeScope", "rulePlanEndDate", "getRulePlanEndDate", "setRulePlanEndDate", "rulePlanStartDate", "getRulePlanStartDate", "setRulePlanStartDate", "updateMethod", "getUpdateMethod", "()Ljava/lang/Integer;", "setUpdateMethod", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "userId", "getUserId", "setUserId", "userPlanRuleId", "getUserPlanRuleId", "setUserPlanRuleId", "getTimeString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class DailyPlanItem implements Serializable {
   private String dailyPlanIcon = "";
   private String frequency = "";
   private long id;
   private String isRemindLate = "";
   private String planDate;
   private String planEndTime = "";
   private String planExecutionTime = "";
   private String planExperience;
   private int planHistoryVisibleState;
   private int planMark;
   private String planName = "";
   private String planPunchTime = "";
   private int planSource;
   private String planStartTime = "";
   private int planStatus;
   private int planVisibleStatus;
   private int planWarnDelayTime;
   private String planWarnEndTime = "";
   private int planWarnMusicCode;
   private int planWarnSwitch;
   private String planWarnTime = "";
   private int planWarnTimeScope;
   private String rulePlanEndDate = "";
   private String rulePlanStartDate = "";
   private Integer updateMethod = 0;
   private long userId;
   private long userPlanRuleId;

   public final String getDailyPlanIcon() {
      return this.dailyPlanIcon;
   }

   public final String getFrequency() {
      return this.frequency;
   }

   public final long getId() {
      return this.id;
   }

   public final String getPlanDate() {
      return this.planDate;
   }

   public final String getPlanEndTime() {
      return this.planEndTime;
   }

   public final String getPlanExecutionTime() {
      return this.planExecutionTime;
   }

   public final String getPlanExperience() {
      return this.planExperience;
   }

   public final int getPlanHistoryVisibleState() {
      return this.planHistoryVisibleState;
   }

   public final int getPlanMark() {
      return this.planMark;
   }

   public final String getPlanName() {
      return this.planName;
   }

   public final String getPlanPunchTime() {
      return this.planPunchTime;
   }

   public final int getPlanSource() {
      return this.planSource;
   }

   public final String getPlanStartTime() {
      return this.planStartTime;
   }

   public final int getPlanStatus() {
      return this.planStatus;
   }

   public final int getPlanVisibleStatus() {
      return this.planVisibleStatus;
   }

   public final int getPlanWarnDelayTime() {
      return this.planWarnDelayTime;
   }

   public final String getPlanWarnEndTime() {
      return this.planWarnEndTime;
   }

   public final int getPlanWarnMusicCode() {
      return this.planWarnMusicCode;
   }

   public final int getPlanWarnSwitch() {
      return this.planWarnSwitch;
   }

   public final String getPlanWarnTime() {
      return this.planWarnTime;
   }

   public final int getPlanWarnTimeScope() {
      return this.planWarnTimeScope;
   }

   public final String getRulePlanEndDate() {
      return this.rulePlanEndDate;
   }

   public final String getRulePlanStartDate() {
      return this.rulePlanStartDate;
   }

   public final String getTimeString() {
      if (Intrinsics.areEqual(this.planStartTime, this.planEndTime)) {
         return this.planStartTime;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.planStartTime);
         var1.append('-');
         var1.append(this.planEndTime);
         return var1.toString();
      }
   }

   public final Integer getUpdateMethod() {
      return this.updateMethod;
   }

   public final long getUserId() {
      return this.userId;
   }

   public final long getUserPlanRuleId() {
      return this.userPlanRuleId;
   }

   public final String isRemindLate() {
      return this.isRemindLate;
   }

   public final void setDailyPlanIcon(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.dailyPlanIcon = var1;
   }

   public final void setFrequency(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.frequency = var1;
   }

   public final void setId(long var1) {
      this.id = var1;
   }

   public final void setPlanDate(String var1) {
      this.planDate = var1;
   }

   public final void setPlanEndTime(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.planEndTime = var1;
   }

   public final void setPlanExecutionTime(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.planExecutionTime = var1;
   }

   public final void setPlanExperience(String var1) {
      this.planExperience = var1;
   }

   public final void setPlanHistoryVisibleState(int var1) {
      this.planHistoryVisibleState = var1;
   }

   public final void setPlanMark(int var1) {
      this.planMark = var1;
   }

   public final void setPlanName(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.planName = var1;
   }

   public final void setPlanPunchTime(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.planPunchTime = var1;
   }

   public final void setPlanSource(int var1) {
      this.planSource = var1;
   }

   public final void setPlanStartTime(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.planStartTime = var1;
   }

   public final void setPlanStatus(int var1) {
      this.planStatus = var1;
   }

   public final void setPlanVisibleStatus(int var1) {
      this.planVisibleStatus = var1;
   }

   public final void setPlanWarnDelayTime(int var1) {
      this.planWarnDelayTime = var1;
   }

   public final void setPlanWarnEndTime(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.planWarnEndTime = var1;
   }

   public final void setPlanWarnMusicCode(int var1) {
      this.planWarnMusicCode = var1;
   }

   public final void setPlanWarnSwitch(int var1) {
      this.planWarnSwitch = var1;
   }

   public final void setPlanWarnTime(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.planWarnTime = var1;
   }

   public final void setPlanWarnTimeScope(int var1) {
      this.planWarnTimeScope = var1;
   }

   public final void setRemindLate(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.isRemindLate = var1;
   }

   public final void setRulePlanEndDate(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.rulePlanEndDate = var1;
   }

   public final void setRulePlanStartDate(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.rulePlanStartDate = var1;
   }

   public final void setUpdateMethod(Integer var1) {
      this.updateMethod = var1;
   }

   public final void setUserId(long var1) {
      this.userId = var1;
   }

   public final void setUserPlanRuleId(long var1) {
      this.userPlanRuleId = var1;
   }
}
