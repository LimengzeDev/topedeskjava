package com.tpln.clauncher.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"},
   d2 = {"Lcom/tpln/clauncher/bean/SubjectItemBean;", "", "pressCode", "", "pressId", "pressName", "subjectType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPressCode", "()Ljava/lang/String;", "getPressId", "getPressName", "getSubjectType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SubjectItemBean {
   private final String pressCode;
   private final String pressId;
   private final String pressName;
   private final String subjectType;

   public SubjectItemBean(String var1, String var2, String var3, String var4) {
      Intrinsics.checkNotNullParameter(var1, "pressCode");
      Intrinsics.checkNotNullParameter(var2, "pressId");
      Intrinsics.checkNotNullParameter(var3, "pressName");
      Intrinsics.checkNotNullParameter(var4, "subjectType");
      super();
      this.pressCode = var1;
      this.pressId = var2;
      this.pressName = var3;
      this.subjectType = var4;
   }

   // $FF: synthetic method
   public static SubjectItemBean copy$default(SubjectItemBean var0, String var1, String var2, String var3, String var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.pressCode;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.pressId;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.pressName;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.subjectType;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   public final String component1() {
      return this.pressCode;
   }

   public final String component2() {
      return this.pressId;
   }

   public final String component3() {
      return this.pressName;
   }

   public final String component4() {
      return this.subjectType;
   }

   public final SubjectItemBean copy(String var1, String var2, String var3, String var4) {
      Intrinsics.checkNotNullParameter(var1, "pressCode");
      Intrinsics.checkNotNullParameter(var2, "pressId");
      Intrinsics.checkNotNullParameter(var3, "pressName");
      Intrinsics.checkNotNullParameter(var4, "subjectType");
      return new SubjectItemBean(var1, var2, var3, var4);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof SubjectItemBean)) {
         return false;
      } else {
         SubjectItemBean var2 = (SubjectItemBean)var1;
         if (!Intrinsics.areEqual(this.pressCode, var2.pressCode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.pressId, var2.pressId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.pressName, var2.pressName)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.subjectType, var2.subjectType);
         }
      }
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

   public final String getSubjectType() {
      return this.subjectType;
   }

   public int hashCode() {
      return ((this.pressCode.hashCode() * 31 + this.pressId.hashCode()) * 31 + this.pressName.hashCode()) * 31 + this.subjectType.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("SubjectItemBean(pressCode=");
      var1.append(this.pressCode);
      var1.append(", pressId=");
      var1.append(this.pressId);
      var1.append(", pressName=");
      var1.append(this.pressName);
      var1.append(", subjectType=");
      var1.append(this.subjectType);
      var1.append(')');
      return var1.toString();
   }
}
