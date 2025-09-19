package com.bumptech.glide.integration.ktx;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"},
   d2 = {"Lcom/bumptech/glide/integration/ktx/ImmediateGlideSize;", "Lcom/bumptech/glide/integration/ktx/ResolvableGlideSize;", "size", "Lcom/bumptech/glide/integration/ktx/Size;", "(Lcom/bumptech/glide/integration/ktx/Size;)V", "getSize", "()Lcom/bumptech/glide/integration/ktx/Size;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "glide_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ImmediateGlideSize extends ResolvableGlideSize {
   private final Size size;

   public ImmediateGlideSize(Size var1) {
      Intrinsics.checkNotNullParameter(var1, "size");
      super((DefaultConstructorMarker)null);
      this.size = var1;
   }

   // $FF: synthetic method
   public static ImmediateGlideSize copy$default(ImmediateGlideSize var0, Size var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = var0.size;
      }

      return var0.copy(var1);
   }

   public final Size component1() {
      return this.size;
   }

   public final ImmediateGlideSize copy(Size var1) {
      Intrinsics.checkNotNullParameter(var1, "size");
      return new ImmediateGlideSize(var1);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ImmediateGlideSize)) {
         return false;
      } else {
         ImmediateGlideSize var2 = (ImmediateGlideSize)var1;
         return Intrinsics.areEqual(this.size, var2.size);
      }
   }

   public final Size getSize() {
      return this.size;
   }

   public int hashCode() {
      return this.size.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ImmediateGlideSize(size=");
      var1.append(this.size);
      var1.append(')');
      return var1.toString();
   }
}
