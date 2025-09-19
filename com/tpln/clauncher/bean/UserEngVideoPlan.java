package com.tpln.clauncher.bean;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001b"},
   d2 = {"Lcom/tpln/clauncher/bean/UserEngVideoPlan;", "Ljava/io/Serializable;", "completeStatus", "", "planStudyTime", "", "planNum", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;)V", "getCompleteStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPlanNum", "getPlanStudyTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/tpln/clauncher/bean/UserEngVideoPlan;", "equals", "", "other", "", "hashCode", "toString", "", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class UserEngVideoPlan implements Serializable {
   private final Integer completeStatus;
   private final Integer planNum;
   private final Long planStudyTime;

   public UserEngVideoPlan() {
      this((Integer)null, (Long)null, (Integer)null, 7, (DefaultConstructorMarker)null);
   }

   public UserEngVideoPlan(Integer var1, Long var2, Integer var3) {
      this.completeStatus = var1;
      this.planStudyTime = var2;
      this.planNum = var3;
   }

   // $FF: synthetic method
   public UserEngVideoPlan(Integer var1, Long var2, Integer var3, int var4, DefaultConstructorMarker var5) {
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
   public static UserEngVideoPlan copy$default(UserEngVideoPlan var0, Integer var1, Long var2, Integer var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.completeStatus;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.planStudyTime;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.planNum;
      }

      return var0.copy(var1, var2, var3);
   }

   public final Integer component1() {
      return this.completeStatus;
   }

   public final Long component2() {
      return this.planStudyTime;
   }

   public final Integer component3() {
      return this.planNum;
   }

   public final UserEngVideoPlan copy(Integer var1, Long var2, Integer var3) {
      return new UserEngVideoPlan(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof UserEngVideoPlan)) {
         return false;
      } else {
         UserEngVideoPlan var2 = (UserEngVideoPlan)var1;
         if (!Intrinsics.areEqual(this.completeStatus, var2.completeStatus)) {
            return false;
         } else if (!Intrinsics.areEqual(this.planStudyTime, var2.planStudyTime)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.planNum, var2.planNum);
         }
      }
   }

   public final Integer getCompleteStatus() {
      return this.completeStatus;
   }

   public final Integer getPlanNum() {
      return this.planNum;
   }

   public final Long getPlanStudyTime() {
      return this.planStudyTime;
   }

   public int hashCode() {
      Integer var4 = this.completeStatus;
      int var3 = 0;
      int var1;
      if (var4 == null) {
         var1 = 0;
      } else {
         var1 = var4.hashCode();
      }

      Long var5 = this.planStudyTime;
      int var2;
      if (var5 == null) {
         var2 = 0;
      } else {
         var2 = var5.hashCode();
      }

      var4 = this.planNum;
      if (var4 != null) {
         var3 = var4.hashCode();
      }

      return (var1 * 31 + var2) * 31 + var3;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("UserEngVideoPlan(completeStatus=");
      var1.append(this.completeStatus);
      var1.append(", planStudyTime=");
      var1.append(this.planStudyTime);
      var1.append(", planNum=");
      var1.append(this.planNum);
      var1.append(')');
      return var1.toString();
   }
}
