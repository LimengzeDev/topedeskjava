package com.tpln.view.theme;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"},
   d2 = {"Lcom/tpln/view/theme/ColorBean;", "", "id", "", "value", "remark", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getRemark", "getValue", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ColorBean {
   private final String id;
   private final String remark;
   private final String value;

   public ColorBean(String var1, String var2, String var3) {
      this.id = var1;
      this.value = var2;
      this.remark = var3;
   }

   // $FF: synthetic method
   public static ColorBean copy$default(ColorBean var0, String var1, String var2, String var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.value;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.remark;
      }

      return var0.copy(var1, var2, var3);
   }

   public final String component1() {
      return this.id;
   }

   public final String component2() {
      return this.value;
   }

   public final String component3() {
      return this.remark;
   }

   public final ColorBean copy(String var1, String var2, String var3) {
      return new ColorBean(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ColorBean)) {
         return false;
      } else {
         ColorBean var2 = (ColorBean)var1;
         if (!Intrinsics.areEqual((Object)this.id, (Object)var2.id)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.value, (Object)var2.value)) {
            return false;
         } else {
            return Intrinsics.areEqual((Object)this.remark, (Object)var2.remark);
         }
      }
   }

   public final String getId() {
      return this.id;
   }

   public final String getRemark() {
      return this.remark;
   }

   public final String getValue() {
      return this.value;
   }

   public int hashCode() {
      String var4 = this.id;
      int var3 = 0;
      int var1;
      if (var4 == null) {
         var1 = 0;
      } else {
         var1 = var4.hashCode();
      }

      var4 = this.value;
      int var2;
      if (var4 == null) {
         var2 = 0;
      } else {
         var2 = var4.hashCode();
      }

      var4 = this.remark;
      if (var4 != null) {
         var3 = var4.hashCode();
      }

      return (var1 * 31 + var2) * 31 + var3;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ColorBean(id=");
      var1.append(this.id);
      var1.append(", value=");
      var1.append(this.value);
      var1.append(", remark=");
      var1.append(this.remark);
      var1.append(')');
      return var1.toString();
   }
}
