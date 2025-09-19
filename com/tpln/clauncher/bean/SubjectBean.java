package com.tpln.clauncher.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"},
   d2 = {"Lcom/tpln/clauncher/bean/SubjectBean;", "", "weeklyPlanBookInfos", "", "Lcom/tpln/clauncher/bean/SubjectItemBean;", "subjectType", "", "(Ljava/util/List;Ljava/lang/String;)V", "getSubjectType", "()Ljava/lang/String;", "getWeeklyPlanBookInfos", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SubjectBean {
   private final String subjectType;
   private final List<SubjectItemBean> weeklyPlanBookInfos;

   public SubjectBean(List<SubjectItemBean> var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "weeklyPlanBookInfos");
      Intrinsics.checkNotNullParameter(var2, "subjectType");
      super();
      this.weeklyPlanBookInfos = var1;
      this.subjectType = var2;
   }

   // $FF: synthetic method
   public static SubjectBean copy$default(SubjectBean var0, List var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.weeklyPlanBookInfos;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.subjectType;
      }

      return var0.copy(var1, var2);
   }

   public final List<SubjectItemBean> component1() {
      return this.weeklyPlanBookInfos;
   }

   public final String component2() {
      return this.subjectType;
   }

   public final SubjectBean copy(List<SubjectItemBean> var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "weeklyPlanBookInfos");
      Intrinsics.checkNotNullParameter(var2, "subjectType");
      return new SubjectBean(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof SubjectBean)) {
         return false;
      } else {
         SubjectBean var2 = (SubjectBean)var1;
         if (!Intrinsics.areEqual(this.weeklyPlanBookInfos, var2.weeklyPlanBookInfos)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.subjectType, var2.subjectType);
         }
      }
   }

   public final String getSubjectType() {
      return this.subjectType;
   }

   public final List<SubjectItemBean> getWeeklyPlanBookInfos() {
      return this.weeklyPlanBookInfos;
   }

   public int hashCode() {
      return this.weeklyPlanBookInfos.hashCode() * 31 + this.subjectType.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("SubjectBean(weeklyPlanBookInfos=");
      var1.append(this.weeklyPlanBookInfos);
      var1.append(", subjectType=");
      var1.append(this.subjectType);
      var1.append(')');
      return var1.toString();
   }
}
