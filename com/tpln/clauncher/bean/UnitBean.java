package com.tpln.clauncher.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"},
   d2 = {"Lcom/tpln/clauncher/bean/UnitBean;", "", "pressId", "", "pressName", "subjectType", "unitId", "unitName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPressId", "()Ljava/lang/String;", "getPressName", "getSubjectType", "getUnitId", "getUnitName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class UnitBean {
   private final String pressId;
   private final String pressName;
   private final String subjectType;
   private final String unitId;
   private final String unitName;

   public UnitBean(String var1, String var2, String var3, String var4, String var5) {
      Intrinsics.checkNotNullParameter(var1, "pressId");
      Intrinsics.checkNotNullParameter(var2, "pressName");
      Intrinsics.checkNotNullParameter(var3, "subjectType");
      Intrinsics.checkNotNullParameter(var4, "unitId");
      Intrinsics.checkNotNullParameter(var5, "unitName");
      super();
      this.pressId = var1;
      this.pressName = var2;
      this.subjectType = var3;
      this.unitId = var4;
      this.unitName = var5;
   }

   // $FF: synthetic method
   public static UnitBean copy$default(UnitBean var0, String var1, String var2, String var3, String var4, String var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = var0.pressId;
      }

      if ((var6 & 2) != 0) {
         var2 = var0.pressName;
      }

      if ((var6 & 4) != 0) {
         var3 = var0.subjectType;
      }

      if ((var6 & 8) != 0) {
         var4 = var0.unitId;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.unitName;
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   public final String component1() {
      return this.pressId;
   }

   public final String component2() {
      return this.pressName;
   }

   public final String component3() {
      return this.subjectType;
   }

   public final String component4() {
      return this.unitId;
   }

   public final String component5() {
      return this.unitName;
   }

   public final UnitBean copy(String var1, String var2, String var3, String var4, String var5) {
      Intrinsics.checkNotNullParameter(var1, "pressId");
      Intrinsics.checkNotNullParameter(var2, "pressName");
      Intrinsics.checkNotNullParameter(var3, "subjectType");
      Intrinsics.checkNotNullParameter(var4, "unitId");
      Intrinsics.checkNotNullParameter(var5, "unitName");
      return new UnitBean(var1, var2, var3, var4, var5);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof UnitBean)) {
         return false;
      } else {
         UnitBean var2 = (UnitBean)var1;
         if (!Intrinsics.areEqual(this.pressId, var2.pressId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.pressName, var2.pressName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.subjectType, var2.subjectType)) {
            return false;
         } else if (!Intrinsics.areEqual(this.unitId, var2.unitId)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.unitName, var2.unitName);
         }
      }
   }

   public final String getPressId() {
      return this.pressId;
   }

   public final String getPressName() {
      return this.pressName;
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

   public int hashCode() {
      return (((this.pressId.hashCode() * 31 + this.pressName.hashCode()) * 31 + this.subjectType.hashCode()) * 31 + this.unitId.hashCode()) * 31 + this.unitName.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("UnitBean(pressId=");
      var1.append(this.pressId);
      var1.append(", pressName=");
      var1.append(this.pressName);
      var1.append(", subjectType=");
      var1.append(this.subjectType);
      var1.append(", unitId=");
      var1.append(this.unitId);
      var1.append(", unitName=");
      var1.append(this.unitName);
      var1.append(')');
      return var1.toString();
   }
}
