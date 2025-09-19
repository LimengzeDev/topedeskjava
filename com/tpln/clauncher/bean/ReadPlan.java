package com.tpln.clauncher.bean;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JJ\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0006HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014¨\u0006$"},
   d2 = {"Lcom/tpln/clauncher/bean/ReadPlan;", "Ljava/io/Serializable;", "hasExercisePlan", "", "hasArticlePlan", "completeReadPlanStatus", "", "exercisePlan", "Lcom/tpln/clauncher/bean/ExercisePlan;", "articlePlan", "Lcom/tpln/clauncher/bean/ArticlePlan;", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/tpln/clauncher/bean/ExercisePlan;Lcom/tpln/clauncher/bean/ArticlePlan;)V", "getArticlePlan", "()Lcom/tpln/clauncher/bean/ArticlePlan;", "getCompleteReadPlanStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getExercisePlan", "()Lcom/tpln/clauncher/bean/ExercisePlan;", "getHasArticlePlan", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHasExercisePlan", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/tpln/clauncher/bean/ExercisePlan;Lcom/tpln/clauncher/bean/ArticlePlan;)Lcom/tpln/clauncher/bean/ReadPlan;", "equals", "other", "", "hashCode", "toString", "", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ReadPlan implements Serializable {
   private final ArticlePlan articlePlan;
   private final Integer completeReadPlanStatus;
   private final ExercisePlan exercisePlan;
   private final Boolean hasArticlePlan;
   private final Boolean hasExercisePlan;

   public ReadPlan() {
      this((Boolean)null, (Boolean)null, (Integer)null, (ExercisePlan)null, (ArticlePlan)null, 31, (DefaultConstructorMarker)null);
   }

   public ReadPlan(Boolean var1, Boolean var2, Integer var3, ExercisePlan var4, ArticlePlan var5) {
      this.hasExercisePlan = var1;
      this.hasArticlePlan = var2;
      this.completeReadPlanStatus = var3;
      this.exercisePlan = var4;
      this.articlePlan = var5;
   }

   // $FF: synthetic method
   public ReadPlan(Boolean var1, Boolean var2, Integer var3, ExercisePlan var4, ArticlePlan var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 1) != 0) {
         var1 = null;
      }

      if ((var6 & 2) != 0) {
         var2 = null;
      }

      if ((var6 & 4) != 0) {
         var3 = null;
      }

      if ((var6 & 8) != 0) {
         var4 = null;
      }

      if ((var6 & 16) != 0) {
         var5 = null;
      }

      this(var1, var2, var3, var4, var5);
   }

   // $FF: synthetic method
   public static ReadPlan copy$default(ReadPlan var0, Boolean var1, Boolean var2, Integer var3, ExercisePlan var4, ArticlePlan var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = var0.hasExercisePlan;
      }

      if ((var6 & 2) != 0) {
         var2 = var0.hasArticlePlan;
      }

      if ((var6 & 4) != 0) {
         var3 = var0.completeReadPlanStatus;
      }

      if ((var6 & 8) != 0) {
         var4 = var0.exercisePlan;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.articlePlan;
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   public final Boolean component1() {
      return this.hasExercisePlan;
   }

   public final Boolean component2() {
      return this.hasArticlePlan;
   }

   public final Integer component3() {
      return this.completeReadPlanStatus;
   }

   public final ExercisePlan component4() {
      return this.exercisePlan;
   }

   public final ArticlePlan component5() {
      return this.articlePlan;
   }

   public final ReadPlan copy(Boolean var1, Boolean var2, Integer var3, ExercisePlan var4, ArticlePlan var5) {
      return new ReadPlan(var1, var2, var3, var4, var5);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ReadPlan)) {
         return false;
      } else {
         ReadPlan var2 = (ReadPlan)var1;
         if (!Intrinsics.areEqual(this.hasExercisePlan, var2.hasExercisePlan)) {
            return false;
         } else if (!Intrinsics.areEqual(this.hasArticlePlan, var2.hasArticlePlan)) {
            return false;
         } else if (!Intrinsics.areEqual(this.completeReadPlanStatus, var2.completeReadPlanStatus)) {
            return false;
         } else if (!Intrinsics.areEqual(this.exercisePlan, var2.exercisePlan)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.articlePlan, var2.articlePlan);
         }
      }
   }

   public final ArticlePlan getArticlePlan() {
      return this.articlePlan;
   }

   public final Integer getCompleteReadPlanStatus() {
      return this.completeReadPlanStatus;
   }

   public final ExercisePlan getExercisePlan() {
      return this.exercisePlan;
   }

   public final Boolean getHasArticlePlan() {
      return this.hasArticlePlan;
   }

   public final Boolean getHasExercisePlan() {
      return this.hasExercisePlan;
   }

   public int hashCode() {
      Boolean var6 = this.hasExercisePlan;
      int var5 = 0;
      int var1;
      if (var6 == null) {
         var1 = 0;
      } else {
         var1 = var6.hashCode();
      }

      var6 = this.hasArticlePlan;
      int var2;
      if (var6 == null) {
         var2 = 0;
      } else {
         var2 = var6.hashCode();
      }

      Integer var7 = this.completeReadPlanStatus;
      int var3;
      if (var7 == null) {
         var3 = 0;
      } else {
         var3 = var7.hashCode();
      }

      ExercisePlan var8 = this.exercisePlan;
      int var4;
      if (var8 == null) {
         var4 = 0;
      } else {
         var4 = var8.hashCode();
      }

      ArticlePlan var9 = this.articlePlan;
      if (var9 != null) {
         var5 = var9.hashCode();
      }

      return (((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ReadPlan(hasExercisePlan=");
      var1.append(this.hasExercisePlan);
      var1.append(", hasArticlePlan=");
      var1.append(this.hasArticlePlan);
      var1.append(", completeReadPlanStatus=");
      var1.append(this.completeReadPlanStatus);
      var1.append(", exercisePlan=");
      var1.append(this.exercisePlan);
      var1.append(", articlePlan=");
      var1.append(this.articlePlan);
      var1.append(')');
      return var1.toString();
   }
}
