package com.tpln.clauncher.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0007\"\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"},
   d2 = {"Lcom/tpln/clauncher/bean/ChosenDay;", "", "name", "", "isSelected", "", "(Ljava/lang/String;Z)V", "()Z", "setSelected", "(Z)V", "getName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ChosenDay {
   private boolean isSelected;
   private final String name;

   public ChosenDay(String var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      super();
      this.name = var1;
      this.isSelected = var2;
   }

   // $FF: synthetic method
   public ChosenDay(String var1, boolean var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      this(var1, var2);
   }

   // $FF: synthetic method
   public static ChosenDay copy$default(ChosenDay var0, String var1, boolean var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.name;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.isSelected;
      }

      return var0.copy(var1, var2);
   }

   public final String component1() {
      return this.name;
   }

   public final boolean component2() {
      return this.isSelected;
   }

   public final ChosenDay copy(String var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return new ChosenDay(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ChosenDay)) {
         return false;
      } else {
         ChosenDay var2 = (ChosenDay)var1;
         if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
         } else {
            return this.isSelected == var2.isSelected;
         }
      }
   }

   public final String getName() {
      return this.name;
   }

   public int hashCode() {
      int var3 = this.name.hashCode();
      byte var2 = this.isSelected;
      byte var1 = var2;
      if (var2 != 0) {
         var1 = 1;
      }

      return var3 * 31 + var1;
   }

   public final boolean isSelected() {
      return this.isSelected;
   }

   public final void setSelected(boolean var1) {
      this.isSelected = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ChosenDay(name=");
      var1.append(this.name);
      var1.append(", isSelected=");
      var1.append(this.isSelected);
      var1.append(')');
      return var1.toString();
   }
}
