package com.tpln.clauncher.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b6\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B¹\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0014J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010:\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003J\u0011\u0010;\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00104J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÂ\u0001\u0010F\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010GJ\t\u0010H\u001a\u00020IHÖ\u0001J\u0013\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010MHÖ\u0003J\t\u0010N\u001a\u00020IHÖ\u0001J\t\u0010O\u001a\u00020\u0003HÖ\u0001J\u0019\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020IHÖ\u0001R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0016\"\u0004\b&\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0016\"\u0004\b(\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0016\"\u0004\b,\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0016\"\u0004\b.\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u0010\u0018R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0016\"\u0004\b2\u0010\u0018R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u00107\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u0006U"},
   d2 = {"Lcom/tpln/clauncher/bean/SubjectPlan;", "Landroid/os/Parcelable;", "pressId", "", "pressName", "pressCode", "unitId", "unitName", "sprintUnit", "moduleCode", "resourceId", "resourceName", "subjectType", "moduleInfoVos", "", "Lcom/tpln/clauncher/bean/ModuleInfoVo;", "moduleInfoVosSel", "userResourcePlanId", "", "unitPracticeId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;Ljava/lang/String;)V", "getModuleCode", "()Ljava/lang/String;", "setModuleCode", "(Ljava/lang/String;)V", "getModuleInfoVos", "()Ljava/util/List;", "setModuleInfoVos", "(Ljava/util/List;)V", "getModuleInfoVosSel", "setModuleInfoVosSel", "getPressCode", "setPressCode", "getPressId", "setPressId", "getPressName", "setPressName", "getResourceId", "setResourceId", "getResourceName", "setResourceName", "getSprintUnit", "setSprintUnit", "getSubjectType", "setSubjectType", "getUnitId", "setUnitId", "getUnitName", "setUnitName", "getUnitPracticeId", "setUnitPracticeId", "getUserResourcePlanId", "()Ljava/lang/Long;", "setUserResourcePlanId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;Ljava/lang/String;)Lcom/tpln/clauncher/bean/SubjectPlan;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SubjectPlan implements Parcelable {
   public static final Parcelable.Creator<SubjectPlan> CREATOR = (Parcelable.Creator)(new Creator());
   private String moduleCode;
   private List<ModuleInfoVo> moduleInfoVos;
   private List<ModuleInfoVo> moduleInfoVosSel;
   private String pressCode;
   private String pressId;
   private String pressName;
   private String resourceId;
   private String resourceName;
   private String sprintUnit;
   private String subjectType;
   private String unitId;
   private String unitName;
   private String unitPracticeId;
   private Long userResourcePlanId;

   public SubjectPlan() {
      this((String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (List)null, (List)null, (Long)null, (String)null, 16383, (DefaultConstructorMarker)null);
   }

   public SubjectPlan(String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, List<ModuleInfoVo> var11, List<ModuleInfoVo> var12, Long var13, String var14) {
      this.pressId = var1;
      this.pressName = var2;
      this.pressCode = var3;
      this.unitId = var4;
      this.unitName = var5;
      this.sprintUnit = var6;
      this.moduleCode = var7;
      this.resourceId = var8;
      this.resourceName = var9;
      this.subjectType = var10;
      this.moduleInfoVos = var11;
      this.moduleInfoVosSel = var12;
      this.userResourcePlanId = var13;
      this.unitPracticeId = var14;
   }

   // $FF: synthetic method
   public SubjectPlan(String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, List var11, List var12, Long var13, String var14, int var15, DefaultConstructorMarker var16) {
      var16 = null;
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

      if ((var15 & 4096) != 0) {
         var13 = null;
      }

      if ((var15 & 8192) != 0) {
         var14 = var16;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14);
   }

   // $FF: synthetic method
   public static SubjectPlan copy$default(SubjectPlan var0, String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, List var11, List var12, Long var13, String var14, int var15, Object var16) {
      if ((var15 & 1) != 0) {
         var1 = var0.pressId;
      }

      if ((var15 & 2) != 0) {
         var2 = var0.pressName;
      }

      if ((var15 & 4) != 0) {
         var3 = var0.pressCode;
      }

      if ((var15 & 8) != 0) {
         var4 = var0.unitId;
      }

      if ((var15 & 16) != 0) {
         var5 = var0.unitName;
      }

      if ((var15 & 32) != 0) {
         var6 = var0.sprintUnit;
      }

      if ((var15 & 64) != 0) {
         var7 = var0.moduleCode;
      }

      if ((var15 & 128) != 0) {
         var8 = var0.resourceId;
      }

      if ((var15 & 256) != 0) {
         var9 = var0.resourceName;
      }

      if ((var15 & 512) != 0) {
         var10 = var0.subjectType;
      }

      if ((var15 & 1024) != 0) {
         var11 = var0.moduleInfoVos;
      }

      if ((var15 & 2048) != 0) {
         var12 = var0.moduleInfoVosSel;
      }

      if ((var15 & 4096) != 0) {
         var13 = var0.userResourcePlanId;
      }

      if ((var15 & 8192) != 0) {
         var14 = var0.unitPracticeId;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14);
   }

   public final String component1() {
      return this.pressId;
   }

   public final String component10() {
      return this.subjectType;
   }

   public final List<ModuleInfoVo> component11() {
      return this.moduleInfoVos;
   }

   public final List<ModuleInfoVo> component12() {
      return this.moduleInfoVosSel;
   }

   public final Long component13() {
      return this.userResourcePlanId;
   }

   public final String component14() {
      return this.unitPracticeId;
   }

   public final String component2() {
      return this.pressName;
   }

   public final String component3() {
      return this.pressCode;
   }

   public final String component4() {
      return this.unitId;
   }

   public final String component5() {
      return this.unitName;
   }

   public final String component6() {
      return this.sprintUnit;
   }

   public final String component7() {
      return this.moduleCode;
   }

   public final String component8() {
      return this.resourceId;
   }

   public final String component9() {
      return this.resourceName;
   }

   public final SubjectPlan copy(String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, List<ModuleInfoVo> var11, List<ModuleInfoVo> var12, Long var13, String var14) {
      return new SubjectPlan(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14);
   }

   public int describeContents() {
      return 0;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof SubjectPlan)) {
         return false;
      } else {
         SubjectPlan var2 = (SubjectPlan)var1;
         if (!Intrinsics.areEqual(this.pressId, var2.pressId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.pressName, var2.pressName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.pressCode, var2.pressCode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.unitId, var2.unitId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.unitName, var2.unitName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.sprintUnit, var2.sprintUnit)) {
            return false;
         } else if (!Intrinsics.areEqual(this.moduleCode, var2.moduleCode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.resourceId, var2.resourceId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.resourceName, var2.resourceName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.subjectType, var2.subjectType)) {
            return false;
         } else if (!Intrinsics.areEqual(this.moduleInfoVos, var2.moduleInfoVos)) {
            return false;
         } else if (!Intrinsics.areEqual(this.moduleInfoVosSel, var2.moduleInfoVosSel)) {
            return false;
         } else if (!Intrinsics.areEqual(this.userResourcePlanId, var2.userResourcePlanId)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.unitPracticeId, var2.unitPracticeId);
         }
      }
   }

   public final String getModuleCode() {
      return this.moduleCode;
   }

   public final List<ModuleInfoVo> getModuleInfoVos() {
      return this.moduleInfoVos;
   }

   public final List<ModuleInfoVo> getModuleInfoVosSel() {
      return this.moduleInfoVosSel;
   }

   public final String getPressCode() {
      return this.pressCode;
   }

   public final String getPressId() {
      return this.pressId;
   }

   public final String getPressName() {
      return this.pressName;
   }

   public final String getResourceId() {
      return this.resourceId;
   }

   public final String getResourceName() {
      return this.resourceName;
   }

   public final String getSprintUnit() {
      return this.sprintUnit;
   }

   public final String getSubjectType() {
      return this.subjectType;
   }

   public final String getUnitId() {
      return this.unitId;
   }

   public final String getUnitName() {
      return this.unitName;
   }

   public final String getUnitPracticeId() {
      return this.unitPracticeId;
   }

   public final Long getUserResourcePlanId() {
      return this.userResourcePlanId;
   }

   public int hashCode() {
      String var15 = this.pressId;
      int var14 = 0;
      int var1;
      if (var15 == null) {
         var1 = 0;
      } else {
         var1 = var15.hashCode();
      }

      var15 = this.pressName;
      int var2;
      if (var15 == null) {
         var2 = 0;
      } else {
         var2 = var15.hashCode();
      }

      var15 = this.pressCode;
      int var3;
      if (var15 == null) {
         var3 = 0;
      } else {
         var3 = var15.hashCode();
      }

      var15 = this.unitId;
      int var4;
      if (var15 == null) {
         var4 = 0;
      } else {
         var4 = var15.hashCode();
      }

      var15 = this.unitName;
      int var5;
      if (var15 == null) {
         var5 = 0;
      } else {
         var5 = var15.hashCode();
      }

      var15 = this.sprintUnit;
      int var6;
      if (var15 == null) {
         var6 = 0;
      } else {
         var6 = var15.hashCode();
      }

      var15 = this.moduleCode;
      int var7;
      if (var15 == null) {
         var7 = 0;
      } else {
         var7 = var15.hashCode();
      }

      var15 = this.resourceId;
      int var8;
      if (var15 == null) {
         var8 = 0;
      } else {
         var8 = var15.hashCode();
      }

      var15 = this.resourceName;
      int var9;
      if (var15 == null) {
         var9 = 0;
      } else {
         var9 = var15.hashCode();
      }

      var15 = this.subjectType;
      int var10;
      if (var15 == null) {
         var10 = 0;
      } else {
         var10 = var15.hashCode();
      }

      List var16 = this.moduleInfoVos;
      int var11;
      if (var16 == null) {
         var11 = 0;
      } else {
         var11 = var16.hashCode();
      }

      var16 = this.moduleInfoVosSel;
      int var12;
      if (var16 == null) {
         var12 = 0;
      } else {
         var12 = var16.hashCode();
      }

      Long var17 = this.userResourcePlanId;
      int var13;
      if (var17 == null) {
         var13 = 0;
      } else {
         var13 = var17.hashCode();
      }

      var15 = this.unitPracticeId;
      if (var15 != null) {
         var14 = var15.hashCode();
      }

      return ((((((((((((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7) * 31 + var8) * 31 + var9) * 31 + var10) * 31 + var11) * 31 + var12) * 31 + var13) * 31 + var14;
   }

   public final void setModuleCode(String var1) {
      this.moduleCode = var1;
   }

   public final void setModuleInfoVos(List<ModuleInfoVo> var1) {
      this.moduleInfoVos = var1;
   }

   public final void setModuleInfoVosSel(List<ModuleInfoVo> var1) {
      this.moduleInfoVosSel = var1;
   }

   public final void setPressCode(String var1) {
      this.pressCode = var1;
   }

   public final void setPressId(String var1) {
      this.pressId = var1;
   }

   public final void setPressName(String var1) {
      this.pressName = var1;
   }

   public final void setResourceId(String var1) {
      this.resourceId = var1;
   }

   public final void setResourceName(String var1) {
      this.resourceName = var1;
   }

   public final void setSprintUnit(String var1) {
      this.sprintUnit = var1;
   }

   public final void setSubjectType(String var1) {
      this.subjectType = var1;
   }

   public final void setUnitId(String var1) {
      this.unitId = var1;
   }

   public final void setUnitName(String var1) {
      this.unitName = var1;
   }

   public final void setUnitPracticeId(String var1) {
      this.unitPracticeId = var1;
   }

   public final void setUserResourcePlanId(Long var1) {
      this.userResourcePlanId = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("SubjectPlan(pressId=");
      var1.append(this.pressId);
      var1.append(", pressName=");
      var1.append(this.pressName);
      var1.append(", pressCode=");
      var1.append(this.pressCode);
      var1.append(", unitId=");
      var1.append(this.unitId);
      var1.append(", unitName=");
      var1.append(this.unitName);
      var1.append(", sprintUnit=");
      var1.append(this.sprintUnit);
      var1.append(", moduleCode=");
      var1.append(this.moduleCode);
      var1.append(", resourceId=");
      var1.append(this.resourceId);
      var1.append(", resourceName=");
      var1.append(this.resourceName);
      var1.append(", subjectType=");
      var1.append(this.subjectType);
      var1.append(", moduleInfoVos=");
      var1.append(this.moduleInfoVos);
      var1.append(", moduleInfoVosSel=");
      var1.append(this.moduleInfoVosSel);
      var1.append(", userResourcePlanId=");
      var1.append(this.userResourcePlanId);
      var1.append(", unitPracticeId=");
      var1.append(this.unitPracticeId);
      var1.append(')');
      return var1.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "out");
      var1.writeString(this.pressId);
      var1.writeString(this.pressName);
      var1.writeString(this.pressCode);
      var1.writeString(this.unitId);
      var1.writeString(this.unitName);
      var1.writeString(this.sprintUnit);
      var1.writeString(this.moduleCode);
      var1.writeString(this.resourceId);
      var1.writeString(this.resourceName);
      var1.writeString(this.subjectType);
      List var3 = this.moduleInfoVos;
      Iterator var4;
      if (var3 == null) {
         var1.writeInt(0);
      } else {
         var1.writeInt(1);
         var1.writeInt(var3.size());
         var4 = var3.iterator();

         while(var4.hasNext()) {
            ((ModuleInfoVo)var4.next()).writeToParcel(var1, var2);
         }
      }

      var3 = this.moduleInfoVosSel;
      if (var3 == null) {
         var1.writeInt(0);
      } else {
         var1.writeInt(1);
         var1.writeInt(var3.size());
         var4 = var3.iterator();

         while(var4.hasNext()) {
            ((ModuleInfoVo)var4.next()).writeToParcel(var1, var2);
         }
      }

      Long var5 = this.userResourcePlanId;
      if (var5 == null) {
         var1.writeInt(0);
      } else {
         var1.writeInt(1);
         var1.writeLong(var5);
      }

      var1.writeString(this.unitPracticeId);
   }

   @Metadata(
      k = 3,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Creator implements Parcelable.Creator<SubjectPlan> {
      public final SubjectPlan createFromParcel(Parcel var1) {
         Intrinsics.checkNotNullParameter(var1, "parcel");
         String var11 = var1.readString();
         String var8 = var1.readString();
         String var9 = var1.readString();
         String var6 = var1.readString();
         String var14 = var1.readString();
         String var12 = var1.readString();
         String var10 = var1.readString();
         String var15 = var1.readString();
         String var13 = var1.readString();
         String var7 = var1.readString();
         int var2;
         int var3;
         ArrayList var4;
         ArrayList var5;
         if (var1.readInt() == 0) {
            var4 = null;
         } else {
            var3 = var1.readInt();
            var5 = new ArrayList(var3);
            var2 = 0;

            while(true) {
               var4 = var5;
               if (var2 == var3) {
                  break;
               }

               var5.add(ModuleInfoVo.CREATOR.createFromParcel(var1));
               ++var2;
            }
         }

         List var16 = (List)var4;
         if (var1.readInt() == 0) {
            var4 = null;
         } else {
            var3 = var1.readInt();
            var5 = new ArrayList(var3);
            var2 = 0;

            while(true) {
               var4 = var5;
               if (var2 == var3) {
                  break;
               }

               var5.add(ModuleInfoVo.CREATOR.createFromParcel(var1));
               ++var2;
            }
         }

         List var17 = (List)var4;
         Long var18;
         if (var1.readInt() == 0) {
            var18 = null;
         } else {
            var18 = var1.readLong();
         }

         return new SubjectPlan(var11, var8, var9, var6, var14, var12, var10, var15, var13, var7, var16, var17, var18, var1.readString());
      }

      public final SubjectPlan[] newArray(int var1) {
         return new SubjectPlan[var1];
      }
   }
}
