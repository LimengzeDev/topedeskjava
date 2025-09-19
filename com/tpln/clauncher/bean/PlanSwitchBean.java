package com.tpln.clauncher.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"},
   d2 = {"Lcom/tpln/clauncher/bean/PlanSwitchBean;", "", "lastMenu", "Lcom/tpln/clauncher/bean/PlanMenuVo;", "currentMenu", "nextMenu", "(Lcom/tpln/clauncher/bean/PlanMenuVo;Lcom/tpln/clauncher/bean/PlanMenuVo;Lcom/tpln/clauncher/bean/PlanMenuVo;)V", "getCurrentMenu", "()Lcom/tpln/clauncher/bean/PlanMenuVo;", "getLastMenu", "getNextMenu", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PlanSwitchBean {
   private final PlanMenuVo currentMenu;
   private final PlanMenuVo lastMenu;
   private final PlanMenuVo nextMenu;

   public PlanSwitchBean() {
      this((PlanMenuVo)null, (PlanMenuVo)null, (PlanMenuVo)null, 7, (DefaultConstructorMarker)null);
   }

   public PlanSwitchBean(PlanMenuVo var1, PlanMenuVo var2, PlanMenuVo var3) {
      this.lastMenu = var1;
      this.currentMenu = var2;
      this.nextMenu = var3;
   }

   // $FF: synthetic method
   public PlanSwitchBean(PlanMenuVo var1, PlanMenuVo var2, PlanMenuVo var3, int var4, DefaultConstructorMarker var5) {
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
   public static PlanSwitchBean copy$default(PlanSwitchBean var0, PlanMenuVo var1, PlanMenuVo var2, PlanMenuVo var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.lastMenu;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.currentMenu;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.nextMenu;
      }

      return var0.copy(var1, var2, var3);
   }

   public final PlanMenuVo component1() {
      return this.lastMenu;
   }

   public final PlanMenuVo component2() {
      return this.currentMenu;
   }

   public final PlanMenuVo component3() {
      return this.nextMenu;
   }

   public final PlanSwitchBean copy(PlanMenuVo var1, PlanMenuVo var2, PlanMenuVo var3) {
      return new PlanSwitchBean(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof PlanSwitchBean)) {
         return false;
      } else {
         PlanSwitchBean var2 = (PlanSwitchBean)var1;
         if (!Intrinsics.areEqual(this.lastMenu, var2.lastMenu)) {
            return false;
         } else if (!Intrinsics.areEqual(this.currentMenu, var2.currentMenu)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.nextMenu, var2.nextMenu);
         }
      }
   }

   public final PlanMenuVo getCurrentMenu() {
      return this.currentMenu;
   }

   public final PlanMenuVo getLastMenu() {
      return this.lastMenu;
   }

   public final PlanMenuVo getNextMenu() {
      return this.nextMenu;
   }

   public int hashCode() {
      PlanMenuVo var4 = this.lastMenu;
      int var3 = 0;
      int var1;
      if (var4 == null) {
         var1 = 0;
      } else {
         var1 = var4.hashCode();
      }

      var4 = this.currentMenu;
      int var2;
      if (var4 == null) {
         var2 = 0;
      } else {
         var2 = var4.hashCode();
      }

      var4 = this.nextMenu;
      if (var4 != null) {
         var3 = var4.hashCode();
      }

      return (var1 * 31 + var2) * 31 + var3;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("PlanSwitchBean(lastMenu=");
      var1.append(this.lastMenu);
      var1.append(", currentMenu=");
      var1.append(this.currentMenu);
      var1.append(", nextMenu=");
      var1.append(this.nextMenu);
      var1.append(')');
      return var1.toString();
   }
}
