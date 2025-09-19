package com.tpln.desktop_login.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r¨\u0006#"},
   d2 = {"Lcom/tpln/desktop_login/bean/GradeInfo;", "", "startAge", "", "realGradeId", "", "endAge", "studySection", "realGradeName", "(ILjava/lang/String;IILjava/lang/String;)V", "getEndAge", "()I", "setEndAge", "(I)V", "getRealGradeId", "()Ljava/lang/String;", "setRealGradeId", "(Ljava/lang/String;)V", "getRealGradeName", "setRealGradeName", "getStartAge", "setStartAge", "getStudySection", "setStudySection", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class GradeInfo {
   private int endAge;
   private String realGradeId;
   private String realGradeName;
   private int startAge;
   private int studySection;

   public GradeInfo() {
      this(0, (String)null, 0, 0, (String)null, 31, (DefaultConstructorMarker)null);
   }

   public GradeInfo(int var1, String var2, int var3, int var4, String var5) {
      Intrinsics.checkNotNullParameter(var2, "realGradeId");
      Intrinsics.checkNotNullParameter(var5, "realGradeName");
      super();
      this.startAge = var1;
      this.realGradeId = var2;
      this.endAge = var3;
      this.studySection = var4;
      this.realGradeName = var5;
   }

   // $FF: synthetic method
   public GradeInfo(int var1, String var2, int var3, int var4, String var5, int var6, DefaultConstructorMarker var7) {
      byte var8 = 0;
      if ((var6 & 1) != 0) {
         var1 = 0;
      }

      if ((var6 & 2) != 0) {
         var2 = "";
      }

      if ((var6 & 4) != 0) {
         var3 = 0;
      }

      if ((var6 & 8) != 0) {
         var4 = var8;
      }

      if ((var6 & 16) != 0) {
         var5 = "";
      }

      this(var1, var2, var3, var4, var5);
   }

   // $FF: synthetic method
   public static GradeInfo copy$default(GradeInfo var0, int var1, String var2, int var3, int var4, String var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = var0.startAge;
      }

      if ((var6 & 2) != 0) {
         var2 = var0.realGradeId;
      }

      if ((var6 & 4) != 0) {
         var3 = var0.endAge;
      }

      if ((var6 & 8) != 0) {
         var4 = var0.studySection;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.realGradeName;
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   public final int component1() {
      return this.startAge;
   }

   public final String component2() {
      return this.realGradeId;
   }

   public final int component3() {
      return this.endAge;
   }

   public final int component4() {
      return this.studySection;
   }

   public final String component5() {
      return this.realGradeName;
   }

   public final GradeInfo copy(int var1, String var2, int var3, int var4, String var5) {
      Intrinsics.checkNotNullParameter(var2, "realGradeId");
      Intrinsics.checkNotNullParameter(var5, "realGradeName");
      return new GradeInfo(var1, var2, var3, var4, var5);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof GradeInfo)) {
         return false;
      } else {
         GradeInfo var2 = (GradeInfo)var1;
         if (this.startAge != var2.startAge) {
            return false;
         } else if (!Intrinsics.areEqual(this.realGradeId, var2.realGradeId)) {
            return false;
         } else if (this.endAge != var2.endAge) {
            return false;
         } else if (this.studySection != var2.studySection) {
            return false;
         } else {
            return Intrinsics.areEqual(this.realGradeName, var2.realGradeName);
         }
      }
   }

   public final int getEndAge() {
      return this.endAge;
   }

   public final String getRealGradeId() {
      return this.realGradeId;
   }

   public final String getRealGradeName() {
      return this.realGradeName;
   }

   public final int getStartAge() {
      return this.startAge;
   }

   public final int getStudySection() {
      return this.studySection;
   }

   public int hashCode() {
      return (((this.startAge * 31 + this.realGradeId.hashCode()) * 31 + this.endAge) * 31 + this.studySection) * 31 + this.realGradeName.hashCode();
   }

   public final void setEndAge(int var1) {
      this.endAge = var1;
   }

   public final void setRealGradeId(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.realGradeId = var1;
   }

   public final void setRealGradeName(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.realGradeName = var1;
   }

   public final void setStartAge(int var1) {
      this.startAge = var1;
   }

   public final void setStudySection(int var1) {
      this.studySection = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("GradeInfo(startAge=");
      var1.append(this.startAge);
      var1.append(", realGradeId=");
      var1.append(this.realGradeId);
      var1.append(", endAge=");
      var1.append(this.endAge);
      var1.append(", studySection=");
      var1.append(this.studySection);
      var1.append(", realGradeName=");
      var1.append(this.realGradeName);
      var1.append(')');
      return var1.toString();
   }
}
