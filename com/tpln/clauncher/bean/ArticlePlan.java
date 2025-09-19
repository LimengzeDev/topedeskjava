package com.tpln.clauncher.bean;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJn\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0011\u0010\u000eR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0012\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0013\u0010\u000eR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0014\u0010\u000eR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0015\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006*"},
   d2 = {"Lcom/tpln/clauncher/bean/ArticlePlan;", "Ljava/io/Serializable;", "completeNoteStatus", "", "completeArticleStatus", "planReadTime", "", "completeReadTime", "planReadNum", "completeReadNum", "planNoteNum", "completeNoteNum", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCompleteArticleStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCompleteNoteNum", "getCompleteNoteStatus", "getCompleteReadNum", "getCompleteReadTime", "getPlanNoteNum", "getPlanReadNum", "getPlanReadTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tpln/clauncher/bean/ArticlePlan;", "equals", "", "other", "", "hashCode", "toString", "", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ArticlePlan implements Serializable {
   private final Integer completeArticleStatus;
   private final Integer completeNoteNum;
   private final Integer completeNoteStatus;
   private final Integer completeReadNum;
   private final Integer completeReadTime;
   private final Integer planNoteNum;
   private final Integer planReadNum;
   private final Long planReadTime;

   public ArticlePlan() {
      this((Integer)null, (Integer)null, (Long)null, (Integer)null, (Integer)null, (Integer)null, (Integer)null, (Integer)null, 255, (DefaultConstructorMarker)null);
   }

   public ArticlePlan(Integer var1, Integer var2, Long var3, Integer var4, Integer var5, Integer var6, Integer var7, Integer var8) {
      this.completeNoteStatus = var1;
      this.completeArticleStatus = var2;
      this.planReadTime = var3;
      this.completeReadTime = var4;
      this.planReadNum = var5;
      this.completeReadNum = var6;
      this.planNoteNum = var7;
      this.completeNoteNum = var8;
   }

   // $FF: synthetic method
   public ArticlePlan(Integer var1, Integer var2, Long var3, Integer var4, Integer var5, Integer var6, Integer var7, Integer var8, int var9, DefaultConstructorMarker var10) {
      var10 = null;
      if ((var9 & 1) != 0) {
         var1 = null;
      }

      if ((var9 & 2) != 0) {
         var2 = null;
      }

      if ((var9 & 4) != 0) {
         var3 = null;
      }

      if ((var9 & 8) != 0) {
         var4 = null;
      }

      if ((var9 & 16) != 0) {
         var5 = null;
      }

      if ((var9 & 32) != 0) {
         var6 = null;
      }

      if ((var9 & 64) != 0) {
         var7 = null;
      }

      if ((var9 & 128) != 0) {
         var8 = var10;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   // $FF: synthetic method
   public static ArticlePlan copy$default(ArticlePlan var0, Integer var1, Integer var2, Long var3, Integer var4, Integer var5, Integer var6, Integer var7, Integer var8, int var9, Object var10) {
      if ((var9 & 1) != 0) {
         var1 = var0.completeNoteStatus;
      }

      if ((var9 & 2) != 0) {
         var2 = var0.completeArticleStatus;
      }

      if ((var9 & 4) != 0) {
         var3 = var0.planReadTime;
      }

      if ((var9 & 8) != 0) {
         var4 = var0.completeReadTime;
      }

      if ((var9 & 16) != 0) {
         var5 = var0.planReadNum;
      }

      if ((var9 & 32) != 0) {
         var6 = var0.completeReadNum;
      }

      if ((var9 & 64) != 0) {
         var7 = var0.planNoteNum;
      }

      if ((var9 & 128) != 0) {
         var8 = var0.completeNoteNum;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public final Integer component1() {
      return this.completeNoteStatus;
   }

   public final Integer component2() {
      return this.completeArticleStatus;
   }

   public final Long component3() {
      return this.planReadTime;
   }

   public final Integer component4() {
      return this.completeReadTime;
   }

   public final Integer component5() {
      return this.planReadNum;
   }

   public final Integer component6() {
      return this.completeReadNum;
   }

   public final Integer component7() {
      return this.planNoteNum;
   }

   public final Integer component8() {
      return this.completeNoteNum;
   }

   public final ArticlePlan copy(Integer var1, Integer var2, Long var3, Integer var4, Integer var5, Integer var6, Integer var7, Integer var8) {
      return new ArticlePlan(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ArticlePlan)) {
         return false;
      } else {
         ArticlePlan var2 = (ArticlePlan)var1;
         if (!Intrinsics.areEqual(this.completeNoteStatus, var2.completeNoteStatus)) {
            return false;
         } else if (!Intrinsics.areEqual(this.completeArticleStatus, var2.completeArticleStatus)) {
            return false;
         } else if (!Intrinsics.areEqual(this.planReadTime, var2.planReadTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.completeReadTime, var2.completeReadTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.planReadNum, var2.planReadNum)) {
            return false;
         } else if (!Intrinsics.areEqual(this.completeReadNum, var2.completeReadNum)) {
            return false;
         } else if (!Intrinsics.areEqual(this.planNoteNum, var2.planNoteNum)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.completeNoteNum, var2.completeNoteNum);
         }
      }
   }

   public final Integer getCompleteArticleStatus() {
      return this.completeArticleStatus;
   }

   public final Integer getCompleteNoteNum() {
      return this.completeNoteNum;
   }

   public final Integer getCompleteNoteStatus() {
      return this.completeNoteStatus;
   }

   public final Integer getCompleteReadNum() {
      return this.completeReadNum;
   }

   public final Integer getCompleteReadTime() {
      return this.completeReadTime;
   }

   public final Integer getPlanNoteNum() {
      return this.planNoteNum;
   }

   public final Integer getPlanReadNum() {
      return this.planReadNum;
   }

   public final Long getPlanReadTime() {
      return this.planReadTime;
   }

   public int hashCode() {
      Integer var9 = this.completeNoteStatus;
      int var8 = 0;
      int var1;
      if (var9 == null) {
         var1 = 0;
      } else {
         var1 = var9.hashCode();
      }

      var9 = this.completeArticleStatus;
      int var2;
      if (var9 == null) {
         var2 = 0;
      } else {
         var2 = var9.hashCode();
      }

      Long var10 = this.planReadTime;
      int var3;
      if (var10 == null) {
         var3 = 0;
      } else {
         var3 = var10.hashCode();
      }

      var9 = this.completeReadTime;
      int var4;
      if (var9 == null) {
         var4 = 0;
      } else {
         var4 = var9.hashCode();
      }

      var9 = this.planReadNum;
      int var5;
      if (var9 == null) {
         var5 = 0;
      } else {
         var5 = var9.hashCode();
      }

      var9 = this.completeReadNum;
      int var6;
      if (var9 == null) {
         var6 = 0;
      } else {
         var6 = var9.hashCode();
      }

      var9 = this.planNoteNum;
      int var7;
      if (var9 == null) {
         var7 = 0;
      } else {
         var7 = var9.hashCode();
      }

      var9 = this.completeNoteNum;
      if (var9 != null) {
         var8 = var9.hashCode();
      }

      return ((((((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7) * 31 + var8;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ArticlePlan(completeNoteStatus=");
      var1.append(this.completeNoteStatus);
      var1.append(", completeArticleStatus=");
      var1.append(this.completeArticleStatus);
      var1.append(", planReadTime=");
      var1.append(this.planReadTime);
      var1.append(", completeReadTime=");
      var1.append(this.completeReadTime);
      var1.append(", planReadNum=");
      var1.append(this.planReadNum);
      var1.append(", completeReadNum=");
      var1.append(this.completeReadNum);
      var1.append(", planNoteNum=");
      var1.append(this.planNoteNum);
      var1.append(", completeNoteNum=");
      var1.append(this.completeNoteNum);
      var1.append(')');
      return var1.toString();
   }
}
