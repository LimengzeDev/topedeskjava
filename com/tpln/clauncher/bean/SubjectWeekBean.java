package com.tpln.clauncher.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0003¢\u0006\u0002\u0010\u0015J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\t\u0010/\u001a\u00020\tHÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\tHÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J¥\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0003HÆ\u0001J\u0013\u0010;\u001a\u00020\t2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u001a\u0010\u000f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u001a\u0010\u0010\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010 \"\u0004\b'\u0010\"R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0017R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0017¨\u0006@"},
   d2 = {"Lcom/tpln/clauncher/bean/SubjectWeekBean;", "", "pressCode", "", "pressId", "pressName", "resourceId", "resourceName", "showModuleV2", "", "sprintUnit", "moduleCode", "subjectType", "unitId", "unitName", "selected", "temporarySelected", "moduleList", "", "Lcom/tpln/clauncher/bean/SubjectModuleBean;", "unitPracticeId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/List;Ljava/lang/String;)V", "getModuleCode", "()Ljava/lang/String;", "getModuleList", "()Ljava/util/List;", "getPressCode", "getPressId", "getPressName", "getResourceId", "getResourceName", "getSelected", "()Z", "setSelected", "(Z)V", "getShowModuleV2", "getSprintUnit", "getSubjectType", "getTemporarySelected", "setTemporarySelected", "getUnitId", "getUnitName", "getUnitPracticeId", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SubjectWeekBean {
   private final String moduleCode;
   private final List<SubjectModuleBean> moduleList;
   private final String pressCode;
   private final String pressId;
   private final String pressName;
   private final String resourceId;
   private final String resourceName;
   private boolean selected;
   private final boolean showModuleV2;
   private final String sprintUnit;
   private final String subjectType;
   private boolean temporarySelected;
   private final String unitId;
   private final String unitName;
   private final String unitPracticeId;

   public SubjectWeekBean(String var1, String var2, String var3, String var4, String var5, boolean var6, String var7, String var8, String var9, String var10, String var11, boolean var12, boolean var13, List<SubjectModuleBean> var14, String var15) {
      Intrinsics.checkNotNullParameter(var1, "pressCode");
      Intrinsics.checkNotNullParameter(var2, "pressId");
      Intrinsics.checkNotNullParameter(var3, "pressName");
      Intrinsics.checkNotNullParameter(var4, "resourceId");
      Intrinsics.checkNotNullParameter(var5, "resourceName");
      Intrinsics.checkNotNullParameter(var7, "sprintUnit");
      Intrinsics.checkNotNullParameter(var8, "moduleCode");
      Intrinsics.checkNotNullParameter(var9, "subjectType");
      Intrinsics.checkNotNullParameter(var10, "unitId");
      Intrinsics.checkNotNullParameter(var11, "unitName");
      Intrinsics.checkNotNullParameter(var14, "moduleList");
      Intrinsics.checkNotNullParameter(var15, "unitPracticeId");
      super();
      this.pressCode = var1;
      this.pressId = var2;
      this.pressName = var3;
      this.resourceId = var4;
      this.resourceName = var5;
      this.showModuleV2 = var6;
      this.sprintUnit = var7;
      this.moduleCode = var8;
      this.subjectType = var9;
      this.unitId = var10;
      this.unitName = var11;
      this.selected = var12;
      this.temporarySelected = var13;
      this.moduleList = var14;
      this.unitPracticeId = var15;
   }

   // $FF: synthetic method
   public SubjectWeekBean(String var1, String var2, String var3, String var4, String var5, boolean var6, String var7, String var8, String var9, String var10, String var11, boolean var12, boolean var13, List var14, String var15, int var16, DefaultConstructorMarker var17) {
      if ((var16 & 2048) != 0) {
         var12 = false;
      }

      if ((var16 & 4096) != 0) {
         var13 = false;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
   }

   // $FF: synthetic method
   public static SubjectWeekBean copy$default(SubjectWeekBean var0, String var1, String var2, String var3, String var4, String var5, boolean var6, String var7, String var8, String var9, String var10, String var11, boolean var12, boolean var13, List var14, String var15, int var16, Object var17) {
      if ((var16 & 1) != 0) {
         var1 = var0.pressCode;
      }

      if ((var16 & 2) != 0) {
         var2 = var0.pressId;
      }

      if ((var16 & 4) != 0) {
         var3 = var0.pressName;
      }

      if ((var16 & 8) != 0) {
         var4 = var0.resourceId;
      }

      if ((var16 & 16) != 0) {
         var5 = var0.resourceName;
      }

      if ((var16 & 32) != 0) {
         var6 = var0.showModuleV2;
      }

      if ((var16 & 64) != 0) {
         var7 = var0.sprintUnit;
      }

      if ((var16 & 128) != 0) {
         var8 = var0.moduleCode;
      }

      if ((var16 & 256) != 0) {
         var9 = var0.subjectType;
      }

      if ((var16 & 512) != 0) {
         var10 = var0.unitId;
      }

      if ((var16 & 1024) != 0) {
         var11 = var0.unitName;
      }

      if ((var16 & 2048) != 0) {
         var12 = var0.selected;
      }

      if ((var16 & 4096) != 0) {
         var13 = var0.temporarySelected;
      }

      if ((var16 & 8192) != 0) {
         var14 = var0.moduleList;
      }

      if ((var16 & 16384) != 0) {
         var15 = var0.unitPracticeId;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
   }

   public final String component1() {
      return this.pressCode;
   }

   public final String component10() {
      return this.unitId;
   }

   public final String component11() {
      return this.unitName;
   }

   public final boolean component12() {
      return this.selected;
   }

   public final boolean component13() {
      return this.temporarySelected;
   }

   public final List<SubjectModuleBean> component14() {
      return this.moduleList;
   }

   public final String component15() {
      return this.unitPracticeId;
   }

   public final String component2() {
      return this.pressId;
   }

   public final String component3() {
      return this.pressName;
   }

   public final String component4() {
      return this.resourceId;
   }

   public final String component5() {
      return this.resourceName;
   }

   public final boolean component6() {
      return this.showModuleV2;
   }

   public final String component7() {
      return this.sprintUnit;
   }

   public final String component8() {
      return this.moduleCode;
   }

   public final String component9() {
      return this.subjectType;
   }

   public final SubjectWeekBean copy(String var1, String var2, String var3, String var4, String var5, boolean var6, String var7, String var8, String var9, String var10, String var11, boolean var12, boolean var13, List<SubjectModuleBean> var14, String var15) {
      Intrinsics.checkNotNullParameter(var1, "pressCode");
      Intrinsics.checkNotNullParameter(var2, "pressId");
      Intrinsics.checkNotNullParameter(var3, "pressName");
      Intrinsics.checkNotNullParameter(var4, "resourceId");
      Intrinsics.checkNotNullParameter(var5, "resourceName");
      Intrinsics.checkNotNullParameter(var7, "sprintUnit");
      Intrinsics.checkNotNullParameter(var8, "moduleCode");
      Intrinsics.checkNotNullParameter(var9, "subjectType");
      Intrinsics.checkNotNullParameter(var10, "unitId");
      Intrinsics.checkNotNullParameter(var11, "unitName");
      Intrinsics.checkNotNullParameter(var14, "moduleList");
      Intrinsics.checkNotNullParameter(var15, "unitPracticeId");
      return new SubjectWeekBean(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof SubjectWeekBean)) {
         return false;
      } else {
         SubjectWeekBean var2 = (SubjectWeekBean)var1;
         if (!Intrinsics.areEqual(this.pressCode, var2.pressCode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.pressId, var2.pressId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.pressName, var2.pressName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.resourceId, var2.resourceId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.resourceName, var2.resourceName)) {
            return false;
         } else if (this.showModuleV2 != var2.showModuleV2) {
            return false;
         } else if (!Intrinsics.areEqual(this.sprintUnit, var2.sprintUnit)) {
            return false;
         } else if (!Intrinsics.areEqual(this.moduleCode, var2.moduleCode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.subjectType, var2.subjectType)) {
            return false;
         } else if (!Intrinsics.areEqual(this.unitId, var2.unitId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.unitName, var2.unitName)) {
            return false;
         } else if (this.selected != var2.selected) {
            return false;
         } else if (this.temporarySelected != var2.temporarySelected) {
            return false;
         } else if (!Intrinsics.areEqual(this.moduleList, var2.moduleList)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.unitPracticeId, var2.unitPracticeId);
         }
      }
   }

   public final String getModuleCode() {
      return this.moduleCode;
   }

   public final List<SubjectModuleBean> getModuleList() {
      return this.moduleList;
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

   public final boolean getSelected() {
      return this.selected;
   }

   public final boolean getShowModuleV2() {
      return this.showModuleV2;
   }

   public final String getSprintUnit() {
      return this.sprintUnit;
   }

   public final String getSubjectType() {
      return this.subjectType;
   }

   public final boolean getTemporarySelected() {
      return this.temporarySelected;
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

   public int hashCode() {
      int var9 = this.pressCode.hashCode();
      int var6 = this.pressId.hashCode();
      int var8 = this.pressName.hashCode();
      int var7 = this.resourceId.hashCode();
      int var5 = this.resourceName.hashCode();
      byte var2 = this.showModuleV2;
      byte var3 = 1;
      byte var1 = var2;
      if (var2 != 0) {
         var1 = 1;
      }

      int var13 = this.sprintUnit.hashCode();
      int var10 = this.moduleCode.hashCode();
      int var11 = this.subjectType.hashCode();
      int var14 = this.unitId.hashCode();
      int var12 = this.unitName.hashCode();
      byte var4 = this.selected;
      var2 = var4;
      if (var4 != 0) {
         var2 = 1;
      }

      var4 = this.temporarySelected;
      if (var4 == 0) {
         var3 = var4;
      }

      return (((((((((((((var9 * 31 + var6) * 31 + var8) * 31 + var7) * 31 + var5) * 31 + var1) * 31 + var13) * 31 + var10) * 31 + var11) * 31 + var14) * 31 + var12) * 31 + var2) * 31 + var3) * 31 + this.moduleList.hashCode()) * 31 + this.unitPracticeId.hashCode();
   }

   public final void setSelected(boolean var1) {
      this.selected = var1;
   }

   public final void setTemporarySelected(boolean var1) {
      this.temporarySelected = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("SubjectWeekBean(pressCode=");
      var1.append(this.pressCode);
      var1.append(", pressId=");
      var1.append(this.pressId);
      var1.append(", pressName=");
      var1.append(this.pressName);
      var1.append(", resourceId=");
      var1.append(this.resourceId);
      var1.append(", resourceName=");
      var1.append(this.resourceName);
      var1.append(", showModuleV2=");
      var1.append(this.showModuleV2);
      var1.append(", sprintUnit=");
      var1.append(this.sprintUnit);
      var1.append(", moduleCode=");
      var1.append(this.moduleCode);
      var1.append(", subjectType=");
      var1.append(this.subjectType);
      var1.append(", unitId=");
      var1.append(this.unitId);
      var1.append(", unitName=");
      var1.append(this.unitName);
      var1.append(", selected=");
      var1.append(this.selected);
      var1.append(", temporarySelected=");
      var1.append(this.temporarySelected);
      var1.append(", moduleList=");
      var1.append(this.moduleList);
      var1.append(", unitPracticeId=");
      var1.append(this.unitPracticeId);
      var1.append(')');
      return var1.toString();
   }
}
