package com.tpln.view.widget.pager;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"},
   d2 = {"Lcom/tpln/view/widget/pager/HomePagerConfigs;", "", "offscreenPageLimit", "", "isUserInputEnabled", "", "(IZ)V", "()Z", "getOffscreenPageLimit", "()I", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class HomePagerConfigs {
   private final boolean isUserInputEnabled;
   private final int offscreenPageLimit;

   public HomePagerConfigs() {
      this(0, false, 3, (DefaultConstructorMarker)null);
   }

   public HomePagerConfigs(int var1, boolean var2) {
      this.offscreenPageLimit = var1;
      this.isUserInputEnabled = var2;
   }

   // $FF: synthetic method
   public HomePagerConfigs(int var1, boolean var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = 0;
      }

      if ((var3 & 2) != 0) {
         var2 = false;
      }

      this(var1, var2);
   }

   // $FF: synthetic method
   public static HomePagerConfigs copy$default(HomePagerConfigs var0, int var1, boolean var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.offscreenPageLimit;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.isUserInputEnabled;
      }

      return var0.copy(var1, var2);
   }

   public final int component1() {
      return this.offscreenPageLimit;
   }

   public final boolean component2() {
      return this.isUserInputEnabled;
   }

   public final HomePagerConfigs copy(int var1, boolean var2) {
      return new HomePagerConfigs(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof HomePagerConfigs)) {
         return false;
      } else {
         HomePagerConfigs var2 = (HomePagerConfigs)var1;
         if (this.offscreenPageLimit != var2.offscreenPageLimit) {
            return false;
         } else {
            return this.isUserInputEnabled == var2.isUserInputEnabled;
         }
      }
   }

   public final int getOffscreenPageLimit() {
      return this.offscreenPageLimit;
   }

   public int hashCode() {
      int var3 = this.offscreenPageLimit;
      byte var2 = this.isUserInputEnabled;
      byte var1 = var2;
      if (var2 != 0) {
         var1 = 1;
      }

      return var3 * 31 + var1;
   }

   public final boolean isUserInputEnabled() {
      return this.isUserInputEnabled;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("HomePagerConfigs(offscreenPageLimit=");
      var1.append(this.offscreenPageLimit);
      var1.append(", isUserInputEnabled=");
      var1.append(this.isUserInputEnabled);
      var1.append(')');
      return var1.toString();
   }
}
