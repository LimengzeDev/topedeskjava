package com.tpln.clauncher.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b<\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010\u0017J\u0010\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010?J\u000b\u0010D\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u0010\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010.J\u000b\u0010H\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010I\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010J\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010K\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010.J\u0011\u0010M\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003J\t\u0010N\u001a\u00020\u0005HÆ\u0003J¢\u0001\u0010O\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÆ\u0001¢\u0006\u0002\u0010PJ\u0013\u0010Q\u001a\u00020\n2\b\u0010R\u001a\u0004\u0018\u00010SHÖ\u0003J\t\u0010T\u001a\u00020\u0005HÖ\u0001J\t\u0010U\u001a\u00020\u0007HÖ\u0001R\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001e\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u00101\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u00101\u001a\u0004\b:\u0010.\"\u0004\b;\u00100R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u00101\u001a\u0004\b<\u0010.\"\u0004\b=\u00100R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010B\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006V"},
   d2 = {"Lcom/tpln/clauncher/bean/SubjectPlanRecent;", "Ljava/io/Serializable;", "userSubjectPlanId", "", "subjectType", "", "subjectName", "", "subjectPlanProgress", "allowModify", "", "allowModifyDate", "remainModifyTimes", "resourcePlans", "", "Lcom/tpln/clauncher/bean/ResourcePlanRecent;", "forceUpdateComplete", "readPlan", "Lcom/tpln/clauncher/bean/ReadPlan;", "engBookPlan", "Lcom/tpln/clauncher/bean/EngBookPlan;", "engVideoPlan", "Lcom/tpln/clauncher/bean/EngVideoPlan;", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;ILcom/tpln/clauncher/bean/ReadPlan;Lcom/tpln/clauncher/bean/EngBookPlan;Lcom/tpln/clauncher/bean/EngVideoPlan;)V", "getAllowModify", "()Ljava/lang/Boolean;", "setAllowModify", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getAllowModifyDate", "setAllowModifyDate", "getEngBookPlan", "()Lcom/tpln/clauncher/bean/EngBookPlan;", "setEngBookPlan", "(Lcom/tpln/clauncher/bean/EngBookPlan;)V", "getEngVideoPlan", "()Lcom/tpln/clauncher/bean/EngVideoPlan;", "setEngVideoPlan", "(Lcom/tpln/clauncher/bean/EngVideoPlan;)V", "getForceUpdateComplete", "()I", "getReadPlan", "()Lcom/tpln/clauncher/bean/ReadPlan;", "setReadPlan", "(Lcom/tpln/clauncher/bean/ReadPlan;)V", "getRemainModifyTimes", "()Ljava/lang/Integer;", "setRemainModifyTimes", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getResourcePlans", "()Ljava/util/List;", "setResourcePlans", "(Ljava/util/List;)V", "getSubjectName", "()Ljava/lang/String;", "setSubjectName", "(Ljava/lang/String;)V", "getSubjectPlanProgress", "setSubjectPlanProgress", "getSubjectType", "setSubjectType", "getUserSubjectPlanId", "()Ljava/lang/Long;", "setUserSubjectPlanId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;ILcom/tpln/clauncher/bean/ReadPlan;Lcom/tpln/clauncher/bean/EngBookPlan;Lcom/tpln/clauncher/bean/EngVideoPlan;)Lcom/tpln/clauncher/bean/SubjectPlanRecent;", "equals", "other", "", "hashCode", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SubjectPlanRecent implements Serializable {
   private Boolean allowModify;
   private Boolean allowModifyDate;
   private EngBookPlan engBookPlan;
   private EngVideoPlan engVideoPlan;
   private final int forceUpdateComplete;
   private ReadPlan readPlan;
   private Integer remainModifyTimes;
   private List<ResourcePlanRecent> resourcePlans;
   private String subjectName;
   private Integer subjectPlanProgress;
   private Integer subjectType;
   private Long userSubjectPlanId;

   public SubjectPlanRecent(Long var1, Integer var2, String var3, Integer var4, Boolean var5, Boolean var6, Integer var7, List<ResourcePlanRecent> var8, int var9, ReadPlan var10, EngBookPlan var11, EngVideoPlan var12) {
      this.userSubjectPlanId = var1;
      this.subjectType = var2;
      this.subjectName = var3;
      this.subjectPlanProgress = var4;
      this.allowModify = var5;
      this.allowModifyDate = var6;
      this.remainModifyTimes = var7;
      this.resourcePlans = var8;
      this.forceUpdateComplete = var9;
      this.readPlan = var10;
      this.engBookPlan = var11;
      this.engVideoPlan = var12;
   }

   // $FF: synthetic method
   public SubjectPlanRecent(Long var1, Integer var2, String var3, Integer var4, Boolean var5, Boolean var6, Integer var7, List var8, int var9, ReadPlan var10, EngBookPlan var11, EngVideoPlan var12, int var13, DefaultConstructorMarker var14) {
      if ((var13 & 1) != 0) {
         var1 = null;
      }

      if ((var13 & 2) != 0) {
         var2 = null;
      }

      if ((var13 & 4) != 0) {
         var3 = null;
      }

      if ((var13 & 8) != 0) {
         var4 = null;
      }

      if ((var13 & 16) != 0) {
         var5 = null;
      }

      if ((var13 & 32) != 0) {
         var6 = null;
      }

      if ((var13 & 64) != 0) {
         var7 = null;
      }

      if ((var13 & 128) != 0) {
         var8 = null;
      }

      if ((var13 & 512) != 0) {
         var10 = null;
      }

      if ((var13 & 1024) != 0) {
         var11 = null;
      }

      if ((var13 & 2048) != 0) {
         var12 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   // $FF: synthetic method
   public static SubjectPlanRecent copy$default(SubjectPlanRecent var0, Long var1, Integer var2, String var3, Integer var4, Boolean var5, Boolean var6, Integer var7, List var8, int var9, ReadPlan var10, EngBookPlan var11, EngVideoPlan var12, int var13, Object var14) {
      if ((var13 & 1) != 0) {
         var1 = var0.userSubjectPlanId;
      }

      if ((var13 & 2) != 0) {
         var2 = var0.subjectType;
      }

      if ((var13 & 4) != 0) {
         var3 = var0.subjectName;
      }

      if ((var13 & 8) != 0) {
         var4 = var0.subjectPlanProgress;
      }

      if ((var13 & 16) != 0) {
         var5 = var0.allowModify;
      }

      if ((var13 & 32) != 0) {
         var6 = var0.allowModifyDate;
      }

      if ((var13 & 64) != 0) {
         var7 = var0.remainModifyTimes;
      }

      if ((var13 & 128) != 0) {
         var8 = var0.resourcePlans;
      }

      if ((var13 & 256) != 0) {
         var9 = var0.forceUpdateComplete;
      }

      if ((var13 & 512) != 0) {
         var10 = var0.readPlan;
      }

      if ((var13 & 1024) != 0) {
         var11 = var0.engBookPlan;
      }

      if ((var13 & 2048) != 0) {
         var12 = var0.engVideoPlan;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   public final Long component1() {
      return this.userSubjectPlanId;
   }

   public final ReadPlan component10() {
      return this.readPlan;
   }

   public final EngBookPlan component11() {
      return this.engBookPlan;
   }

   public final EngVideoPlan component12() {
      return this.engVideoPlan;
   }

   public final Integer component2() {
      return this.subjectType;
   }

   public final String component3() {
      return this.subjectName;
   }

   public final Integer component4() {
      return this.subjectPlanProgress;
   }

   public final Boolean component5() {
      return this.allowModify;
   }

   public final Boolean component6() {
      return this.allowModifyDate;
   }

   public final Integer component7() {
      return this.remainModifyTimes;
   }

   public final List<ResourcePlanRecent> component8() {
      return this.resourcePlans;
   }

   public final int component9() {
      return this.forceUpdateComplete;
   }

   public final SubjectPlanRecent copy(Long var1, Integer var2, String var3, Integer var4, Boolean var5, Boolean var6, Integer var7, List<ResourcePlanRecent> var8, int var9, ReadPlan var10, EngBookPlan var11, EngVideoPlan var12) {
      return new SubjectPlanRecent(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof SubjectPlanRecent)) {
         return false;
      } else {
         SubjectPlanRecent var2 = (SubjectPlanRecent)var1;
         if (!Intrinsics.areEqual(this.userSubjectPlanId, var2.userSubjectPlanId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.subjectType, var2.subjectType)) {
            return false;
         } else if (!Intrinsics.areEqual(this.subjectName, var2.subjectName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.subjectPlanProgress, var2.subjectPlanProgress)) {
            return false;
         } else if (!Intrinsics.areEqual(this.allowModify, var2.allowModify)) {
            return false;
         } else if (!Intrinsics.areEqual(this.allowModifyDate, var2.allowModifyDate)) {
            return false;
         } else if (!Intrinsics.areEqual(this.remainModifyTimes, var2.remainModifyTimes)) {
            return false;
         } else if (!Intrinsics.areEqual(this.resourcePlans, var2.resourcePlans)) {
            return false;
         } else if (this.forceUpdateComplete != var2.forceUpdateComplete) {
            return false;
         } else if (!Intrinsics.areEqual(this.readPlan, var2.readPlan)) {
            return false;
         } else if (!Intrinsics.areEqual(this.engBookPlan, var2.engBookPlan)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.engVideoPlan, var2.engVideoPlan);
         }
      }
   }

   public final Boolean getAllowModify() {
      return this.allowModify;
   }

   public final Boolean getAllowModifyDate() {
      return this.allowModifyDate;
   }

   public final EngBookPlan getEngBookPlan() {
      return this.engBookPlan;
   }

   public final EngVideoPlan getEngVideoPlan() {
      return this.engVideoPlan;
   }

   public final int getForceUpdateComplete() {
      return this.forceUpdateComplete;
   }

   public final ReadPlan getReadPlan() {
      return this.readPlan;
   }

   public final Integer getRemainModifyTimes() {
      return this.remainModifyTimes;
   }

   public final List<ResourcePlanRecent> getResourcePlans() {
      return this.resourcePlans;
   }

   public final String getSubjectName() {
      return this.subjectName;
   }

   public final Integer getSubjectPlanProgress() {
      return this.subjectPlanProgress;
   }

   public final Integer getSubjectType() {
      return this.subjectType;
   }

   public final Long getUserSubjectPlanId() {
      return this.userSubjectPlanId;
   }

   public int hashCode() {
      Long var13 = this.userSubjectPlanId;
      int var11 = 0;
      int var1;
      if (var13 == null) {
         var1 = 0;
      } else {
         var1 = var13.hashCode();
      }

      Integer var14 = this.subjectType;
      int var2;
      if (var14 == null) {
         var2 = 0;
      } else {
         var2 = var14.hashCode();
      }

      String var15 = this.subjectName;
      int var3;
      if (var15 == null) {
         var3 = 0;
      } else {
         var3 = var15.hashCode();
      }

      var14 = this.subjectPlanProgress;
      int var4;
      if (var14 == null) {
         var4 = 0;
      } else {
         var4 = var14.hashCode();
      }

      Boolean var16 = this.allowModify;
      int var5;
      if (var16 == null) {
         var5 = 0;
      } else {
         var5 = var16.hashCode();
      }

      var16 = this.allowModifyDate;
      int var6;
      if (var16 == null) {
         var6 = 0;
      } else {
         var6 = var16.hashCode();
      }

      var14 = this.remainModifyTimes;
      int var7;
      if (var14 == null) {
         var7 = 0;
      } else {
         var7 = var14.hashCode();
      }

      List var17 = this.resourcePlans;
      int var8;
      if (var17 == null) {
         var8 = 0;
      } else {
         var8 = var17.hashCode();
      }

      int var12 = this.forceUpdateComplete;
      ReadPlan var18 = this.readPlan;
      int var9;
      if (var18 == null) {
         var9 = 0;
      } else {
         var9 = var18.hashCode();
      }

      EngBookPlan var19 = this.engBookPlan;
      int var10;
      if (var19 == null) {
         var10 = 0;
      } else {
         var10 = var19.hashCode();
      }

      EngVideoPlan var20 = this.engVideoPlan;
      if (var20 != null) {
         var11 = var20.hashCode();
      }

      return ((((((((((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7) * 31 + var8) * 31 + var12) * 31 + var9) * 31 + var10) * 31 + var11;
   }

   public final void setAllowModify(Boolean var1) {
      this.allowModify = var1;
   }

   public final void setAllowModifyDate(Boolean var1) {
      this.allowModifyDate = var1;
   }

   public final void setEngBookPlan(EngBookPlan var1) {
      this.engBookPlan = var1;
   }

   public final void setEngVideoPlan(EngVideoPlan var1) {
      this.engVideoPlan = var1;
   }

   public final void setReadPlan(ReadPlan var1) {
      this.readPlan = var1;
   }

   public final void setRemainModifyTimes(Integer var1) {
      this.remainModifyTimes = var1;
   }

   public final void setResourcePlans(List<ResourcePlanRecent> var1) {
      this.resourcePlans = var1;
   }

   public final void setSubjectName(String var1) {
      this.subjectName = var1;
   }

   public final void setSubjectPlanProgress(Integer var1) {
      this.subjectPlanProgress = var1;
   }

   public final void setSubjectType(Integer var1) {
      this.subjectType = var1;
   }

   public final void setUserSubjectPlanId(Long var1) {
      this.userSubjectPlanId = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("SubjectPlanRecent(userSubjectPlanId=");
      var1.append(this.userSubjectPlanId);
      var1.append(", subjectType=");
      var1.append(this.subjectType);
      var1.append(", subjectName=");
      var1.append(this.subjectName);
      var1.append(", subjectPlanProgress=");
      var1.append(this.subjectPlanProgress);
      var1.append(", allowModify=");
      var1.append(this.allowModify);
      var1.append(", allowModifyDate=");
      var1.append(this.allowModifyDate);
      var1.append(", remainModifyTimes=");
      var1.append(this.remainModifyTimes);
      var1.append(", resourcePlans=");
      var1.append(this.resourcePlans);
      var1.append(", forceUpdateComplete=");
      var1.append(this.forceUpdateComplete);
      var1.append(", readPlan=");
      var1.append(this.readPlan);
      var1.append(", engBookPlan=");
      var1.append(this.engBookPlan);
      var1.append(", engVideoPlan=");
      var1.append(this.engVideoPlan);
      var1.append(')');
      return var1.toString();
   }
}
