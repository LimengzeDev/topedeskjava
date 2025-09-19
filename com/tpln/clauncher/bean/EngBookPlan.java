package com.tpln.clauncher.bean;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"},
   d2 = {"Lcom/tpln/clauncher/bean/EngBookPlan;", "Ljava/io/Serializable;", "hasEngBookPlan", "", "completeStatus", "", "userEngBookPlan", "Lcom/tpln/clauncher/bean/UserEngBookPlan;", "(Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/tpln/clauncher/bean/UserEngBookPlan;)V", "getCompleteStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHasEngBookPlan", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUserEngBookPlan", "()Lcom/tpln/clauncher/bean/UserEngBookPlan;", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/tpln/clauncher/bean/UserEngBookPlan;)Lcom/tpln/clauncher/bean/EngBookPlan;", "equals", "other", "", "hashCode", "toString", "", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class EngBookPlan implements Serializable {
   private final Integer completeStatus;
   private final Boolean hasEngBookPlan;
   private final UserEngBookPlan userEngBookPlan;

   public EngBookPlan() {
      this((Boolean)null, (Integer)null, (UserEngBookPlan)null, 7, (DefaultConstructorMarker)null);
   }

   public EngBookPlan(Boolean var1, Integer var2, UserEngBookPlan var3) {
      this.hasEngBookPlan = var1;
      this.completeStatus = var2;
      this.userEngBookPlan = var3;
   }

   // $FF: synthetic method
   public EngBookPlan(Boolean var1, Integer var2, UserEngBookPlan var3, int var4, DefaultConstructorMarker var5) {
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
   public static EngBookPlan copy$default(EngBookPlan var0, Boolean var1, Integer var2, UserEngBookPlan var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.hasEngBookPlan;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.completeStatus;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.userEngBookPlan;
      }

      return var0.copy(var1, var2, var3);
   }

   public final Boolean component1() {
      return this.hasEngBookPlan;
   }

   public final Integer component2() {
      return this.completeStatus;
   }

   public final UserEngBookPlan component3() {
      return this.userEngBookPlan;
   }

   public final EngBookPlan copy(Boolean var1, Integer var2, UserEngBookPlan var3) {
      return new EngBookPlan(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof EngBookPlan)) {
         return false;
      } else {
         EngBookPlan var2 = (EngBookPlan)var1;
         if (!Intrinsics.areEqual(this.hasEngBookPlan, var2.hasEngBookPlan)) {
            return false;
         } else if (!Intrinsics.areEqual(this.completeStatus, var2.completeStatus)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.userEngBookPlan, var2.userEngBookPlan);
         }
      }
   }

   public final Integer getCompleteStatus() {
      return this.completeStatus;
   }

   public final Boolean getHasEngBookPlan() {
      return this.hasEngBookPlan;
   }

   public final UserEngBookPlan getUserEngBookPlan() {
      return this.userEngBookPlan;
   }

   public int hashCode() {
      Boolean var4 = this.hasEngBookPlan;
      int var3 = 0;
      int var1;
      if (var4 == null) {
         var1 = 0;
      } else {
         var1 = var4.hashCode();
      }

      Integer var5 = this.completeStatus;
      int var2;
      if (var5 == null) {
         var2 = 0;
      } else {
         var2 = var5.hashCode();
      }

      UserEngBookPlan var6 = this.userEngBookPlan;
      if (var6 != null) {
         var3 = var6.hashCode();
      }

      return (var1 * 31 + var2) * 31 + var3;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("EngBookPlan(hasEngBookPlan=");
      var1.append(this.hasEngBookPlan);
      var1.append(", completeStatus=");
      var1.append(this.completeStatus);
      var1.append(", userEngBookPlan=");
      var1.append(this.userEngBookPlan);
      var1.append(')');
      return var1.toString();
   }
}
