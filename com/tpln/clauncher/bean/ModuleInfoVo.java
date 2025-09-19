package com.tpln.clauncher.bean;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b,\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0002\u0010\u000eJ\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\t\u0010/\u001a\u00020\bHÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\"J\t\u00101\u001a\u00020\u000bHÆ\u0003J\t\u00102\u001a\u00020\u000bHÆ\u0003Jr\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u00104J\t\u00105\u001a\u00020\u000bHÖ\u0001J\u0013\u00106\u001a\u00020\b2\b\u00107\u001a\u0004\u0018\u000108HÖ\u0003J\t\u00109\u001a\u00020\u000bHÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001J\u0019\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u000bHÖ\u0001R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\r\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001a\"\u0004\b'\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0010\"\u0004\b)\u0010\u0012¨\u0006@"},
   d2 = {"Lcom/tpln/clauncher/bean/ModuleInfoVo;", "Landroid/os/Parcelable;", "resourceId", "", "moduleCode", "moduleName", "modulePathCode", "selected", "", "disabled", "planArticleNum", "", "maxNumber", "minNumber", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Integer;II)V", "getDisabled", "()Z", "setDisabled", "(Z)V", "getMaxNumber", "()I", "setMaxNumber", "(I)V", "getMinNumber", "setMinNumber", "getModuleCode", "()Ljava/lang/String;", "setModuleCode", "(Ljava/lang/String;)V", "getModuleName", "setModuleName", "getModulePathCode", "setModulePathCode", "getPlanArticleNum", "()Ljava/lang/Integer;", "setPlanArticleNum", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getResourceId", "setResourceId", "getSelected", "setSelected", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Integer;II)Lcom/tpln/clauncher/bean/ModuleInfoVo;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ModuleInfoVo implements Parcelable {
   public static final Parcelable.Creator<ModuleInfoVo> CREATOR = (Parcelable.Creator)(new Creator());
   private boolean disabled;
   private int maxNumber;
   private int minNumber;
   private String moduleCode;
   private String moduleName;
   private String modulePathCode;
   private Integer planArticleNum;
   private String resourceId;
   private boolean selected;

   public ModuleInfoVo() {
      this((String)null, (String)null, (String)null, (String)null, false, false, (Integer)null, 0, 0, 511, (DefaultConstructorMarker)null);
   }

   public ModuleInfoVo(String var1, String var2, String var3, String var4, boolean var5, boolean var6, Integer var7, int var8, int var9) {
      this.resourceId = var1;
      this.moduleCode = var2;
      this.moduleName = var3;
      this.modulePathCode = var4;
      this.selected = var5;
      this.disabled = var6;
      this.planArticleNum = var7;
      this.maxNumber = var8;
      this.minNumber = var9;
   }

   // $FF: synthetic method
   public ModuleInfoVo(String var1, String var2, String var3, String var4, boolean var5, boolean var6, Integer var7, int var8, int var9, int var10, DefaultConstructorMarker var11) {
      var11 = null;
      if ((var10 & 1) != 0) {
         var1 = null;
      }

      if ((var10 & 2) != 0) {
         var2 = null;
      }

      if ((var10 & 4) != 0) {
         var3 = null;
      }

      if ((var10 & 8) != 0) {
         var4 = null;
      }

      byte var12 = 1;
      if ((var10 & 16) != 0) {
         var5 = true;
      }

      if ((var10 & 32) != 0) {
         var6 = false;
      }

      if ((var10 & 64) != 0) {
         var7 = var11;
      }

      if ((var10 & 128) != 0) {
         var8 = 999;
      }

      if ((var10 & 256) != 0) {
         var9 = var12;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   // $FF: synthetic method
   public static ModuleInfoVo copy$default(ModuleInfoVo var0, String var1, String var2, String var3, String var4, boolean var5, boolean var6, Integer var7, int var8, int var9, int var10, Object var11) {
      if ((var10 & 1) != 0) {
         var1 = var0.resourceId;
      }

      if ((var10 & 2) != 0) {
         var2 = var0.moduleCode;
      }

      if ((var10 & 4) != 0) {
         var3 = var0.moduleName;
      }

      if ((var10 & 8) != 0) {
         var4 = var0.modulePathCode;
      }

      if ((var10 & 16) != 0) {
         var5 = var0.selected;
      }

      if ((var10 & 32) != 0) {
         var6 = var0.disabled;
      }

      if ((var10 & 64) != 0) {
         var7 = var0.planArticleNum;
      }

      if ((var10 & 128) != 0) {
         var8 = var0.maxNumber;
      }

      if ((var10 & 256) != 0) {
         var9 = var0.minNumber;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9);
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

   public final boolean component5() {
      return this.selected;
   }

   public final boolean component6() {
      return this.disabled;
   }

   public final Integer component7() {
      return this.planArticleNum;
   }

   public final int component8() {
      return this.maxNumber;
   }

   public final int component9() {
      return this.minNumber;
   }

   public final ModuleInfoVo copy(String var1, String var2, String var3, String var4, boolean var5, boolean var6, Integer var7, int var8, int var9) {
      return new ModuleInfoVo(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public int describeContents() {
      return 0;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ModuleInfoVo)) {
         return false;
      } else {
         ModuleInfoVo var2 = (ModuleInfoVo)var1;
         if (!Intrinsics.areEqual(this.resourceId, var2.resourceId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.moduleCode, var2.moduleCode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.moduleName, var2.moduleName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.modulePathCode, var2.modulePathCode)) {
            return false;
         } else if (this.selected != var2.selected) {
            return false;
         } else if (this.disabled != var2.disabled) {
            return false;
         } else if (!Intrinsics.areEqual(this.planArticleNum, var2.planArticleNum)) {
            return false;
         } else if (this.maxNumber != var2.maxNumber) {
            return false;
         } else {
            return this.minNumber == var2.minNumber;
         }
      }
   }

   public final boolean getDisabled() {
      return this.disabled;
   }

   public final int getMaxNumber() {
      return this.maxNumber;
   }

   public final int getMinNumber() {
      return this.minNumber;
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

   public final boolean getSelected() {
      return this.selected;
   }

   public int hashCode() {
      String var9 = this.resourceId;
      int var7 = 0;
      int var1;
      if (var9 == null) {
         var1 = 0;
      } else {
         var1 = var9.hashCode();
      }

      var9 = this.moduleCode;
      int var2;
      if (var9 == null) {
         var2 = 0;
      } else {
         var2 = var9.hashCode();
      }

      var9 = this.moduleName;
      int var3;
      if (var9 == null) {
         var3 = 0;
      } else {
         var3 = var9.hashCode();
      }

      var9 = this.modulePathCode;
      int var4;
      if (var9 == null) {
         var4 = 0;
      } else {
         var4 = var9.hashCode();
      }

      byte var8 = this.selected;
      byte var6 = 1;
      byte var5 = var8;
      if (var8 != 0) {
         var5 = 1;
      }

      var8 = this.disabled;
      if (var8 == 0) {
         var6 = var8;
      }

      Integer var10 = this.planArticleNum;
      if (var10 != null) {
         var7 = var10.hashCode();
      }

      return (((((((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7) * 31 + this.maxNumber) * 31 + this.minNumber;
   }

   public final void setDisabled(boolean var1) {
      this.disabled = var1;
   }

   public final void setMaxNumber(int var1) {
      this.maxNumber = var1;
   }

   public final void setMinNumber(int var1) {
      this.minNumber = var1;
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

   public final void setSelected(boolean var1) {
      this.selected = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ModuleInfoVo(resourceId=");
      var1.append(this.resourceId);
      var1.append(", moduleCode=");
      var1.append(this.moduleCode);
      var1.append(", moduleName=");
      var1.append(this.moduleName);
      var1.append(", modulePathCode=");
      var1.append(this.modulePathCode);
      var1.append(", selected=");
      var1.append(this.selected);
      var1.append(", disabled=");
      var1.append(this.disabled);
      var1.append(", planArticleNum=");
      var1.append(this.planArticleNum);
      var1.append(", maxNumber=");
      var1.append(this.maxNumber);
      var1.append(", minNumber=");
      var1.append(this.minNumber);
      var1.append(')');
      return var1.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "out");
      var1.writeString(this.resourceId);
      var1.writeString(this.moduleCode);
      var1.writeString(this.moduleName);
      var1.writeString(this.modulePathCode);
      var1.writeInt(this.selected);
      var1.writeInt(this.disabled);
      Integer var3 = this.planArticleNum;
      if (var3 == null) {
         var2 = 0;
      } else {
         var1.writeInt(1);
         var2 = var3;
      }

      var1.writeInt(var2);
      var1.writeInt(this.maxNumber);
      var1.writeInt(this.minNumber);
   }

   @Metadata(
      k = 3,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Creator implements Parcelable.Creator<ModuleInfoVo> {
      public final ModuleInfoVo createFromParcel(Parcel var1) {
         Intrinsics.checkNotNullParameter(var1, "parcel");
         String var7 = var1.readString();
         String var9 = var1.readString();
         String var8 = var1.readString();
         String var6 = var1.readString();
         int var2 = var1.readInt();
         boolean var4 = false;
         boolean var3;
         if (var2 != 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var1.readInt() != 0) {
            var4 = true;
         }

         Integer var5;
         if (var1.readInt() == 0) {
            var5 = null;
         } else {
            var5 = var1.readInt();
         }

         return new ModuleInfoVo(var7, var9, var8, var6, var3, var4, var5, var1.readInt(), var1.readInt());
      }

      public final ModuleInfoVo[] newArray(int var1) {
         return new ModuleInfoVo[var1];
      }
   }
}
