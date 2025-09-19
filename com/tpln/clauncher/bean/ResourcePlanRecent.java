package com.tpln.clauncher.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\bA\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BË\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0017J\u0010\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010>J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012HÆ\u0003J\u0010\u0010G\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010O\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010P\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0005HÆ\u0003JÔ\u0001\u0010R\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010SJ\u0013\u0010T\u001a\u00020U2\b\u0010V\u001a\u0004\u0018\u00010WHÖ\u0003J\t\u0010X\u001a\u00020\u000bHÖ\u0001J\t\u0010Y\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001e\"\u0004\b(\u0010 R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001e\"\u0004\b*\u0010 R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001e\"\u0004\b,\u0010 R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001e\"\u0004\b.\u0010 R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001e\"\u0004\b0\u0010 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001e\"\u0004\b2\u0010 R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b3\u0010\u0019\"\u0004\b4\u0010\u001bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001e\"\u0004\b6\u0010 R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001e\"\u0004\b8\u0010 R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u001e\"\u0004\b:\u0010 R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u001e\"\u0004\b<\u0010 R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010A\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006Z"},
   d2 = {"Lcom/tpln/clauncher/bean/ResourcePlanRecent;", "Ljava/io/Serializable;", "userResourcePlanId", "", "subjectType", "", "subjectName", "pressId", "pressCode", "pressName", "subjectPlanProgress", "", "unitId", "unitName", "resourceId", "resourceName", "moduleCode", "moduleInfos", "", "Lcom/tpln/clauncher/bean/ModuleInfoRecent;", "completeStatus", "sprintUnit", "unitPracticeId", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getCompleteStatus", "()Ljava/lang/Integer;", "setCompleteStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getModuleCode", "()Ljava/lang/String;", "setModuleCode", "(Ljava/lang/String;)V", "getModuleInfos", "()Ljava/util/List;", "setModuleInfos", "(Ljava/util/List;)V", "getPressCode", "setPressCode", "getPressId", "setPressId", "getPressName", "setPressName", "getResourceId", "setResourceId", "getResourceName", "setResourceName", "getSprintUnit", "setSprintUnit", "getSubjectName", "setSubjectName", "getSubjectPlanProgress", "setSubjectPlanProgress", "getSubjectType", "setSubjectType", "getUnitId", "setUnitId", "getUnitName", "setUnitName", "getUnitPracticeId", "setUnitPracticeId", "getUserResourcePlanId", "()Ljava/lang/Long;", "setUserResourcePlanId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/tpln/clauncher/bean/ResourcePlanRecent;", "equals", "", "other", "", "hashCode", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ResourcePlanRecent implements Serializable {
   private Integer completeStatus;
   private String moduleCode;
   private List<ModuleInfoRecent> moduleInfos;
   private String pressCode;
   private String pressId;
   private String pressName;
   private String resourceId;
   private String resourceName;
   private String sprintUnit;
   private String subjectName;
   private Integer subjectPlanProgress;
   private String subjectType;
   private String unitId;
   private String unitName;
   private String unitPracticeId;
   private Long userResourcePlanId;

   public ResourcePlanRecent() {
      this((Long)null, (String)null, (String)null, (String)null, (String)null, (String)null, (Integer)null, (String)null, (String)null, (String)null, (String)null, (String)null, (List)null, (Integer)null, (String)null, (String)null, 65535, (DefaultConstructorMarker)null);
   }

   public ResourcePlanRecent(Long var1, String var2, String var3, String var4, String var5, String var6, Integer var7, String var8, String var9, String var10, String var11, String var12, List<ModuleInfoRecent> var13, Integer var14, String var15, String var16) {
      this.userResourcePlanId = var1;
      this.subjectType = var2;
      this.subjectName = var3;
      this.pressId = var4;
      this.pressCode = var5;
      this.pressName = var6;
      this.subjectPlanProgress = var7;
      this.unitId = var8;
      this.unitName = var9;
      this.resourceId = var10;
      this.resourceName = var11;
      this.moduleCode = var12;
      this.moduleInfos = var13;
      this.completeStatus = var14;
      this.sprintUnit = var15;
      this.unitPracticeId = var16;
   }

   // $FF: synthetic method
   public ResourcePlanRecent(Long var1, String var2, String var3, String var4, String var5, String var6, Integer var7, String var8, String var9, String var10, String var11, String var12, List var13, Integer var14, String var15, String var16, int var17, DefaultConstructorMarker var18) {
      if ((var17 & 1) != 0) {
         var1 = null;
      }

      if ((var17 & 2) != 0) {
         var2 = null;
      }

      if ((var17 & 4) != 0) {
         var3 = null;
      }

      if ((var17 & 8) != 0) {
         var4 = null;
      }

      if ((var17 & 16) != 0) {
         var5 = null;
      }

      if ((var17 & 32) != 0) {
         var6 = null;
      }

      if ((var17 & 64) != 0) {
         var7 = null;
      }

      if ((var17 & 128) != 0) {
         var8 = null;
      }

      if ((var17 & 256) != 0) {
         var9 = null;
      }

      if ((var17 & 512) != 0) {
         var10 = null;
      }

      if ((var17 & 1024) != 0) {
         var11 = null;
      }

      if ((var17 & 2048) != 0) {
         var12 = null;
      }

      if ((var17 & 4096) != 0) {
         var13 = null;
      }

      if ((var17 & 8192) != 0) {
         var14 = null;
      }

      if ((var17 & 16384) != 0) {
         var15 = null;
      }

      if ((var17 & '耀') != 0) {
         var16 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16);
   }

   // $FF: synthetic method
   public static ResourcePlanRecent copy$default(ResourcePlanRecent var0, Long var1, String var2, String var3, String var4, String var5, String var6, Integer var7, String var8, String var9, String var10, String var11, String var12, List var13, Integer var14, String var15, String var16, int var17, Object var18) {
      if ((var17 & 1) != 0) {
         var1 = var0.userResourcePlanId;
      }

      if ((var17 & 2) != 0) {
         var2 = var0.subjectType;
      }

      if ((var17 & 4) != 0) {
         var3 = var0.subjectName;
      }

      if ((var17 & 8) != 0) {
         var4 = var0.pressId;
      }

      if ((var17 & 16) != 0) {
         var5 = var0.pressCode;
      }

      if ((var17 & 32) != 0) {
         var6 = var0.pressName;
      }

      if ((var17 & 64) != 0) {
         var7 = var0.subjectPlanProgress;
      }

      if ((var17 & 128) != 0) {
         var8 = var0.unitId;
      }

      if ((var17 & 256) != 0) {
         var9 = var0.unitName;
      }

      if ((var17 & 512) != 0) {
         var10 = var0.resourceId;
      }

      if ((var17 & 1024) != 0) {
         var11 = var0.resourceName;
      }

      if ((var17 & 2048) != 0) {
         var12 = var0.moduleCode;
      }

      if ((var17 & 4096) != 0) {
         var13 = var0.moduleInfos;
      }

      if ((var17 & 8192) != 0) {
         var14 = var0.completeStatus;
      }

      if ((var17 & 16384) != 0) {
         var15 = var0.sprintUnit;
      }

      if ((var17 & '耀') != 0) {
         var16 = var0.unitPracticeId;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16);
   }

   public final Long component1() {
      return this.userResourcePlanId;
   }

   public final String component10() {
      return this.resourceId;
   }

   public final String component11() {
      return this.resourceName;
   }

   public final String component12() {
      return this.moduleCode;
   }

   public final List<ModuleInfoRecent> component13() {
      return this.moduleInfos;
   }

   public final Integer component14() {
      return this.completeStatus;
   }

   public final String component15() {
      return this.sprintUnit;
   }

   public final String component16() {
      return this.unitPracticeId;
   }

   public final String component2() {
      return this.subjectType;
   }

   public final String component3() {
      return this.subjectName;
   }

   public final String component4() {
      return this.pressId;
   }

   public final String component5() {
      return this.pressCode;
   }

   public final String component6() {
      return this.pressName;
   }

   public final Integer component7() {
      return this.subjectPlanProgress;
   }

   public final String component8() {
      return this.unitId;
   }

   public final String component9() {
      return this.unitName;
   }

   public final ResourcePlanRecent copy(Long var1, String var2, String var3, String var4, String var5, String var6, Integer var7, String var8, String var9, String var10, String var11, String var12, List<ModuleInfoRecent> var13, Integer var14, String var15, String var16) {
      return new ResourcePlanRecent(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ResourcePlanRecent)) {
         return false;
      } else {
         ResourcePlanRecent var2 = (ResourcePlanRecent)var1;
         if (!Intrinsics.areEqual(this.userResourcePlanId, var2.userResourcePlanId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.subjectType, var2.subjectType)) {
            return false;
         } else if (!Intrinsics.areEqual(this.subjectName, var2.subjectName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.pressId, var2.pressId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.pressCode, var2.pressCode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.pressName, var2.pressName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.subjectPlanProgress, var2.subjectPlanProgress)) {
            return false;
         } else if (!Intrinsics.areEqual(this.unitId, var2.unitId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.unitName, var2.unitName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.resourceId, var2.resourceId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.resourceName, var2.resourceName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.moduleCode, var2.moduleCode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.moduleInfos, var2.moduleInfos)) {
            return false;
         } else if (!Intrinsics.areEqual(this.completeStatus, var2.completeStatus)) {
            return false;
         } else if (!Intrinsics.areEqual(this.sprintUnit, var2.sprintUnit)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.unitPracticeId, var2.unitPracticeId);
         }
      }
   }

   public final Integer getCompleteStatus() {
      return this.completeStatus;
   }

   public final String getModuleCode() {
      return this.moduleCode;
   }

   public final List<ModuleInfoRecent> getModuleInfos() {
      return this.moduleInfos;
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

   public final String getSubjectName() {
      return this.subjectName;
   }

   public final Integer getSubjectPlanProgress() {
      return this.subjectPlanProgress;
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
      Long var17 = this.userResourcePlanId;
      int var16 = 0;
      int var1;
      if (var17 == null) {
         var1 = 0;
      } else {
         var1 = var17.hashCode();
      }

      String var18 = this.subjectType;
      int var2;
      if (var18 == null) {
         var2 = 0;
      } else {
         var2 = var18.hashCode();
      }

      var18 = this.subjectName;
      int var3;
      if (var18 == null) {
         var3 = 0;
      } else {
         var3 = var18.hashCode();
      }

      var18 = this.pressId;
      int var4;
      if (var18 == null) {
         var4 = 0;
      } else {
         var4 = var18.hashCode();
      }

      var18 = this.pressCode;
      int var5;
      if (var18 == null) {
         var5 = 0;
      } else {
         var5 = var18.hashCode();
      }

      var18 = this.pressName;
      int var6;
      if (var18 == null) {
         var6 = 0;
      } else {
         var6 = var18.hashCode();
      }

      Integer var19 = this.subjectPlanProgress;
      int var7;
      if (var19 == null) {
         var7 = 0;
      } else {
         var7 = var19.hashCode();
      }

      var18 = this.unitId;
      int var8;
      if (var18 == null) {
         var8 = 0;
      } else {
         var8 = var18.hashCode();
      }

      var18 = this.unitName;
      int var9;
      if (var18 == null) {
         var9 = 0;
      } else {
         var9 = var18.hashCode();
      }

      var18 = this.resourceId;
      int var10;
      if (var18 == null) {
         var10 = 0;
      } else {
         var10 = var18.hashCode();
      }

      var18 = this.resourceName;
      int var11;
      if (var18 == null) {
         var11 = 0;
      } else {
         var11 = var18.hashCode();
      }

      var18 = this.moduleCode;
      int var12;
      if (var18 == null) {
         var12 = 0;
      } else {
         var12 = var18.hashCode();
      }

      List var20 = this.moduleInfos;
      int var13;
      if (var20 == null) {
         var13 = 0;
      } else {
         var13 = var20.hashCode();
      }

      var19 = this.completeStatus;
      int var14;
      if (var19 == null) {
         var14 = 0;
      } else {
         var14 = var19.hashCode();
      }

      var18 = this.sprintUnit;
      int var15;
      if (var18 == null) {
         var15 = 0;
      } else {
         var15 = var18.hashCode();
      }

      var18 = this.unitPracticeId;
      if (var18 != null) {
         var16 = var18.hashCode();
      }

      return ((((((((((((((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7) * 31 + var8) * 31 + var9) * 31 + var10) * 31 + var11) * 31 + var12) * 31 + var13) * 31 + var14) * 31 + var15) * 31 + var16;
   }

   public final void setCompleteStatus(Integer var1) {
      this.completeStatus = var1;
   }

   public final void setModuleCode(String var1) {
      this.moduleCode = var1;
   }

   public final void setModuleInfos(List<ModuleInfoRecent> var1) {
      this.moduleInfos = var1;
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

   public final void setSubjectName(String var1) {
      this.subjectName = var1;
   }

   public final void setSubjectPlanProgress(Integer var1) {
      this.subjectPlanProgress = var1;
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
      var1.append("ResourcePlanRecent(userResourcePlanId=");
      var1.append(this.userResourcePlanId);
      var1.append(", subjectType=");
      var1.append(this.subjectType);
      var1.append(", subjectName=");
      var1.append(this.subjectName);
      var1.append(", pressId=");
      var1.append(this.pressId);
      var1.append(", pressCode=");
      var1.append(this.pressCode);
      var1.append(", pressName=");
      var1.append(this.pressName);
      var1.append(", subjectPlanProgress=");
      var1.append(this.subjectPlanProgress);
      var1.append(", unitId=");
      var1.append(this.unitId);
      var1.append(", unitName=");
      var1.append(this.unitName);
      var1.append(", resourceId=");
      var1.append(this.resourceId);
      var1.append(", resourceName=");
      var1.append(this.resourceName);
      var1.append(", moduleCode=");
      var1.append(this.moduleCode);
      var1.append(", moduleInfos=");
      var1.append(this.moduleInfos);
      var1.append(", completeStatus=");
      var1.append(this.completeStatus);
      var1.append(", sprintUnit=");
      var1.append(this.sprintUnit);
      var1.append(", unitPracticeId=");
      var1.append(this.unitPracticeId);
      var1.append(')');
      return var1.toString();
   }
}
