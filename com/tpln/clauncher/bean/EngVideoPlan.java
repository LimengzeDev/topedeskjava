package com.tpln.clauncher.bean;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"},
   d2 = {"Lcom/tpln/clauncher/bean/EngVideoPlan;", "Ljava/io/Serializable;", "hasVideoPlan", "", "completeVideoPlanStatus", "", "userVideoPlan", "Lcom/tpln/clauncher/bean/UserEngVideoPlan;", "(Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/tpln/clauncher/bean/UserEngVideoPlan;)V", "getCompleteVideoPlanStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHasVideoPlan", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUserVideoPlan", "()Lcom/tpln/clauncher/bean/UserEngVideoPlan;", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/tpln/clauncher/bean/UserEngVideoPlan;)Lcom/tpln/clauncher/bean/EngVideoPlan;", "equals", "other", "", "hashCode", "toString", "", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class EngVideoPlan implements Serializable {
   private final Integer completeVideoPlanStatus;
   private final Boolean hasVideoPlan;
   private final UserEngVideoPlan userVideoPlan;

   public EngVideoPlan() {
      this((Boolean)null, (Integer)null, (UserEngVideoPlan)null, 7, (DefaultConstructorMarker)null);
   }

   public EngVideoPlan(Boolean var1, Integer var2, UserEngVideoPlan var3) {
      this.hasVideoPlan = var1;
      this.completeVideoPlanStatus = var2;
      this.userVideoPlan = var3;
   }

   // $FF: synthetic method
   public EngVideoPlan(Boolean var1, Integer var2, UserEngVideoPlan var3, int var4, DefaultConstructorMarker var5) {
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
   public static EngVideoPlan copy$default(EngVideoPlan var0, Boolean var1, Integer var2, UserEngVideoPlan var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.hasVideoPlan;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.completeVideoPlanStatus;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.userVideoPlan;
      }

      return var0.copy(var1, var2, var3);
   }

   public final Boolean component1() {
      return this.hasVideoPlan;
   }

   public final Integer component2() {
      return this.completeVideoPlanStatus;
   }

   public final UserEngVideoPlan component3() {
      return this.userVideoPlan;
   }

   public final EngVideoPlan copy(Boolean var1, Integer var2, UserEngVideoPlan var3) {
      return new EngVideoPlan(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof EngVideoPlan)) {
         return false;
      } else {
         EngVideoPlan var2 = (EngVideoPlan)var1;
         if (!Intrinsics.areEqual(this.hasVideoPlan, var2.hasVideoPlan)) {
            return false;
         } else if (!Intrinsics.areEqual(this.completeVideoPlanStatus, var2.completeVideoPlanStatus)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.userVideoPlan, var2.userVideoPlan);
         }
      }
   }

   public final Integer getCompleteVideoPlanStatus() {
      return this.completeVideoPlanStatus;
   }

   public final Boolean getHasVideoPlan() {
      return this.hasVideoPlan;
   }

   public final UserEngVideoPlan getUserVideoPlan() {
      return this.userVideoPlan;
   }

   public int hashCode() {
      Boolean var4 = this.hasVideoPlan;
      int var3 = 0;
      int var1;
      if (var4 == null) {
         var1 = 0;
      } else {
         var1 = var4.hashCode();
      }

      Integer var5 = this.completeVideoPlanStatus;
      int var2;
      if (var5 == null) {
         var2 = 0;
      } else {
         var2 = var5.hashCode();
      }

      UserEngVideoPlan var6 = this.userVideoPlan;
      if (var6 != null) {
         var3 = var6.hashCode();
      }

      return (var1 * 31 + var2) * 31 + var3;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("EngVideoPlan(hasVideoPlan=");
      var1.append(this.hasVideoPlan);
      var1.append(", completeVideoPlanStatus=");
      var1.append(this.completeVideoPlanStatus);
      var1.append(", userVideoPlan=");
      var1.append(this.userVideoPlan);
      var1.append(')');
      return var1.toString();
   }
}
