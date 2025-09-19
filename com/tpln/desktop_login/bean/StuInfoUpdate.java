package com.tpln.desktop_login.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\u0003HÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0005\"\u0004\b\u0006\u0010\u0004¨\u0006\u000f"},
   d2 = {"Lcom/tpln/desktop_login/bean/StuInfoUpdate;", "", "isChild", "", "(I)V", "()I", "setChild", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class StuInfoUpdate {
   private int isChild;

   public StuInfoUpdate() {
      this(0, 1, (DefaultConstructorMarker)null);
   }

   public StuInfoUpdate(int var1) {
      this.isChild = var1;
   }

   // $FF: synthetic method
   public StuInfoUpdate(int var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = 0;
      }

      this(var1);
   }

   // $FF: synthetic method
   public static StuInfoUpdate copy$default(StuInfoUpdate var0, int var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = var0.isChild;
      }

      return var0.copy(var1);
   }

   public final int component1() {
      return this.isChild;
   }

   public final StuInfoUpdate copy(int var1) {
      return new StuInfoUpdate(var1);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof StuInfoUpdate)) {
         return false;
      } else {
         StuInfoUpdate var2 = (StuInfoUpdate)var1;
         return this.isChild == var2.isChild;
      }
   }

   public int hashCode() {
      return this.isChild;
   }

   public final int isChild() {
      return this.isChild;
   }

   public final void setChild(int var1) {
      this.isChild = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("StuInfoUpdate(isChild=");
      var1.append(this.isChild);
      var1.append(')');
      return var1.toString();
   }
}
