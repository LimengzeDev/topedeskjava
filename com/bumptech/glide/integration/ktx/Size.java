package com.bumptech.glide.integration.ktx;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"},
   d2 = {"Lcom/bumptech/glide/integration/ktx/Size;", "", "width", "", "height", "(II)V", "getHeight", "()I", "getWidth", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "glide_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class Size {
   private final int height;
   private final int width;

   public Size(int var1, int var2) {
      this.width = var1;
      this.height = var2;
      if (FlowsKt.isValidGlideDimension(var1)) {
         if (!FlowsKt.isValidGlideDimension(var2)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
         }
      } else {
         throw new IllegalArgumentException("Failed requirement.".toString());
      }
   }

   // $FF: synthetic method
   public static Size copy$default(Size var0, int var1, int var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.width;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.height;
      }

      return var0.copy(var1, var2);
   }

   public final int component1() {
      return this.width;
   }

   public final int component2() {
      return this.height;
   }

   public final Size copy(int var1, int var2) {
      return new Size(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Size)) {
         return false;
      } else {
         Size var2 = (Size)var1;
         if (this.width != var2.width) {
            return false;
         } else {
            return this.height == var2.height;
         }
      }
   }

   public final int getHeight() {
      return this.height;
   }

   public final int getWidth() {
      return this.width;
   }

   public int hashCode() {
      return this.width * 31 + this.height;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Size(width=");
      var1.append(this.width);
      var1.append(", height=");
      var1.append(this.height);
      var1.append(')');
      return var1.toString();
   }
}
