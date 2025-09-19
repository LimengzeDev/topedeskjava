package com.tpln.clauncher.bean;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ2\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\b¨\u0006\u0018"},
   d2 = {"Lcom/tpln/clauncher/bean/ExercisePlan;", "Ljava/io/Serializable;", "planExamNum", "", "completeStatus", "completeExamNum", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCompleteExamNum", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCompleteStatus", "getPlanExamNum", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tpln/clauncher/bean/ExercisePlan;", "equals", "", "other", "", "hashCode", "toString", "", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ExercisePlan implements Serializable {
   private final Integer completeExamNum;
   private final Integer completeStatus;
   private final Integer planExamNum;

   public ExercisePlan() {
      this((Integer)null, (Integer)null, (Integer)null, 7, (DefaultConstructorMarker)null);
   }

   public ExercisePlan(Integer var1, Integer var2, Integer var3) {
      this.planExamNum = var1;
      this.completeStatus = var2;
      this.completeExamNum = var3;
   }

   // $FF: synthetic method
   public ExercisePlan(Integer var1, Integer var2, Integer var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 1) != 0) {
         var1 = null;
      }

      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = null;
      }

      this(var1, var2, var3);
   }

   // $FF: synthetic method
   public static ExercisePlan copy$default(ExercisePlan var0, Integer var1, Integer var2, Integer var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.planExamNum;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.completeStatus;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.completeExamNum;
      }

      return var0.copy(var1, var2, var3);
   }

   public final Integer component1() {
      return this.planExamNum;
   }

   public final Integer component2() {
      return this.completeStatus;
   }

   public final Integer component3() {
      return this.completeExamNum;
   }

   public final ExercisePlan copy(Integer var1, Integer var2, Integer var3) {
      return new ExercisePlan(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ExercisePlan)) {
         return false;
      } else {
         ExercisePlan var2 = (ExercisePlan)var1;
         if (!Intrinsics.areEqual(this.planExamNum, var2.planExamNum)) {
            return false;
         } else if (!Intrinsics.areEqual(this.completeStatus, var2.completeStatus)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.completeExamNum, var2.completeExamNum);
         }
      }
   }

   public final Integer getCompleteExamNum() {
      return this.completeExamNum;
   }

   public final Integer getCompleteStatus() {
      return this.completeStatus;
   }

   public final Integer getPlanExamNum() {
      return this.planExamNum;
   }

   public int hashCode() {
      Integer var4 = this.planExamNum;
      int var3 = 0;
      int var1;
      if (var4 == null) {
         var1 = 0;
      } else {
         var1 = var4.hashCode();
      }

      var4 = this.completeStatus;
      int var2;
      if (var4 == null) {
         var2 = 0;
      } else {
         var2 = var4.hashCode();
      }

      var4 = this.completeExamNum;
      if (var4 != null) {
         var3 = var4.hashCode();
      }

      return (var1 * 31 + var2) * 31 + var3;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ExercisePlan(planExamNum=");
      var1.append(this.planExamNum);
      var1.append(", completeStatus=");
      var1.append(this.completeStatus);
      var1.append(", completeExamNum=");
      var1.append(this.completeExamNum);
      var1.append(')');
      return var1.toString();
   }
}
