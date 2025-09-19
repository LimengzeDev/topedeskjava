package com.tpln.clauncher.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"},
   d2 = {"Lcom/tpln/clauncher/bean/PopWindowBean;", "", "showPopWindow", "", "(Z)V", "getShowPopWindow", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PopWindowBean {
   private final boolean showPopWindow;

   public PopWindowBean() {
      this(false, 1, (DefaultConstructorMarker)null);
   }

   public PopWindowBean(boolean var1) {
      this.showPopWindow = var1;
   }

   // $FF: synthetic method
   public PopWindowBean(boolean var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = false;
      }

      this(var1);
   }

   // $FF: synthetic method
   public static PopWindowBean copy$default(PopWindowBean var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = var0.showPopWindow;
      }

      return var0.copy(var1);
   }

   public final boolean component1() {
      return this.showPopWindow;
   }

   public final PopWindowBean copy(boolean var1) {
      return new PopWindowBean(var1);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof PopWindowBean)) {
         return false;
      } else {
         PopWindowBean var2 = (PopWindowBean)var1;
         return this.showPopWindow == var2.showPopWindow;
      }
   }

   public final boolean getShowPopWindow() {
      return this.showPopWindow;
   }

   public int hashCode() {
      byte var2 = this.showPopWindow;
      byte var1 = var2;
      if (var2 != 0) {
         var1 = 1;
      }

      return var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("PopWindowBean(showPopWindow=");
      var1.append(this.showPopWindow);
      var1.append(')');
      return var1.toString();
   }
}
