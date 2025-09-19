package com.tpln.clauncher.bean;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jb\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020\bHÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001e\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u000fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014¨\u0006."},
   d2 = {"Lcom/tpln/clauncher/bean/ModuleInfoRecent;", "Ljava/io/Serializable;", "resourceId", "", "moduleCode", "moduleName", "modulePathCode", "completeStatus", "", "planArticleNum", "unitPracticeId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getCompleteStatus", "()Ljava/lang/Integer;", "setCompleteStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getModuleCode", "()Ljava/lang/String;", "setModuleCode", "(Ljava/lang/String;)V", "getModuleName", "setModuleName", "getModulePathCode", "setModulePathCode", "getPlanArticleNum", "setPlanArticleNum", "getResourceId", "setResourceId", "getUnitPracticeId", "setUnitPracticeId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/tpln/clauncher/bean/ModuleInfoRecent;", "equals", "", "other", "", "hashCode", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ModuleInfoRecent implements Serializable {
   private Integer completeStatus;
   private String moduleCode;
   private String moduleName;
   private String modulePathCode;
   private Integer planArticleNum;
   private String resourceId;
   private String unitPracticeId;

   public ModuleInfoRecent() {
      this((String)null, (String)null, (String)null, (String)null, (Integer)null, (Integer)null, (String)null, 127, (DefaultConstructorMarker)null);
   }

   public ModuleInfoRecent(String var1, String var2, String var3, String var4, Integer var5, Integer var6, String var7) {
      this.resourceId = var1;
      this.moduleCode = var2;
      this.moduleName = var3;
      this.modulePathCode = var4;
      this.completeStatus = var5;
      this.planArticleNum = var6;
      this.unitPracticeId = var7;
   }

   // $FF: synthetic method
   public ModuleInfoRecent(String var1, String var2, String var3, String var4, Integer var5, Integer var6, String var7, int var8, DefaultConstructorMarker var9) {
      if ((var8 & 1) != 0) {
         var1 = null;
      }

      if ((var8 & 2) != 0) {
         var2 = null;
      }

      if ((var8 & 4) != 0) {
         var3 = null;
      }

      if ((var8 & 8) != 0) {
         var4 = null;
      }

      if ((var8 & 16) != 0) {
         var5 = null;
      }

      if ((var8 & 32) != 0) {
         var6 = null;
      }

      if ((var8 & 64) != 0) {
         var7 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7);
   }

   // $FF: synthetic method
   public static ModuleInfoRecent copy$default(ModuleInfoRecent var0, String var1, String var2, String var3, String var4, Integer var5, Integer var6, String var7, int var8, Object var9) {
      if ((var8 & 1) != 0) {
         var1 = var0.resourceId;
      }

      if ((var8 & 2) != 0) {
         var2 = var0.moduleCode;
      }

      if ((var8 & 4) != 0) {
         var3 = var0.moduleName;
      }

      if ((var8 & 8) != 0) {
         var4 = var0.modulePathCode;
      }

      if ((var8 & 16) != 0) {
         var5 = var0.completeStatus;
      }

      if ((var8 & 32) != 0) {
         var6 = var0.planArticleNum;
      }

      if ((var8 & 64) != 0) {
         var7 = var0.unitPracticeId;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7);
   }

   public final String component1() {
      return this.resourceId;
   }

   public final String component2() {
      return this.moduleCode;
   }

   public final String component3() {
      return this.moduleName;
   }

   public final String component4() {
      return this.modulePathCode;
   }

   public final Integer component5() {
      return this.completeStatus;
   }

   public final Integer component6() {
      return this.planArticleNum;
   }

   public final String component7() {
      return this.unitPracticeId;
   }

   public final ModuleInfoRecent copy(String var1, String var2, String var3, String var4, Integer var5, Integer var6, String var7) {
      return new ModuleInfoRecent(var1, var2, var3, var4, var5, var6, var7);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ModuleInfoRecent)) {
         return false;
      } else {
         ModuleInfoRecent var2 = (ModuleInfoRecent)var1;
         if (!Intrinsics.areEqual(this.resourceId, var2.resourceId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.moduleCode, var2.moduleCode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.moduleName, var2.moduleName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.modulePathCode, var2.modulePathCode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.completeStatus, var2.completeStatus)) {
            return false;
         } else if (!Intrinsics.areEqual(this.planArticleNum, var2.planArticleNum)) {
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

   public final String getModuleName() {
      return this.moduleName;
   }

   public final String getModulePathCode() {
      return this.modulePathCode;
   }

   public final Integer getPlanArticleNum() {
      return this.planArticleNum;
   }

   public final String getResourceId() {
      return this.resourceId;
   }

   public final String getUnitPracticeId() {
      return this.unitPracticeId;
   }

   public int hashCode() {
      String var8 = this.resourceId;
      int var7 = 0;
      int var1;
      if (var8 == null) {
         var1 = 0;
      } else {
         var1 = var8.hashCode();
      }

      var8 = this.moduleCode;
      int var2;
      if (var8 == null) {
         var2 = 0;
      } else {
         var2 = var8.hashCode();
      }

      var8 = this.moduleName;
      int var3;
      if (var8 == null) {
         var3 = 0;
      } else {
         var3 = var8.hashCode();
      }

      var8 = this.modulePathCode;
      int var4;
      if (var8 == null) {
         var4 = 0;
      } else {
         var4 = var8.hashCode();
      }

      Integer var9 = this.completeStatus;
      int var5;
      if (var9 == null) {
         var5 = 0;
      } else {
         var5 = var9.hashCode();
      }

      var9 = this.planArticleNum;
      int var6;
      if (var9 == null) {
         var6 = 0;
      } else {
         var6 = var9.hashCode();
      }

      var8 = this.unitPracticeId;
      if (var8 != null) {
         var7 = var8.hashCode();
      }

      return (((((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7;
   }

   public final void setCompleteStatus(Integer var1) {
      this.completeStatus = var1;
   }

   public final void setModuleCode(String var1) {
      this.moduleCode = var1;
   }

   public final void setModuleName(String var1) {
      this.moduleName = var1;
   }

   public final void setModulePathCode(String var1) {
      this.modulePathCode = var1;
   }

   public final void setPlanArticleNum(Integer var1) {
      this.planArticleNum = var1;
   }

   public final void setResourceId(String var1) {
      this.resourceId = var1;
   }

   public final void setUnitPracticeId(String var1) {
      this.unitPracticeId = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ModuleInfoRecent(resourceId=");
      var1.append(this.resourceId);
      var1.append(", moduleCode=");
      var1.append(this.moduleCode);
      var1.append(", moduleName=");
      var1.append(this.moduleName);
      var1.append(", modulePathCode=");
      var1.append(this.modulePathCode);
      var1.append(", completeStatus=");
      var1.append(this.completeStatus);
      var1.append(", planArticleNum=");
      var1.append(this.planArticleNum);
      var1.append(", unitPracticeId=");
      var1.append(this.unitPracticeId);
      var1.append(')');
      return var1.toString();
   }
}
