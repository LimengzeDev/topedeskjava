package com.bumptech.glide.integration.ktx;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"},
   d2 = {"Lcom/bumptech/glide/integration/ktx/Placeholder;", "ResourceT", "Lcom/bumptech/glide/integration/ktx/GlideFlowInstant;", "status", "Lcom/bumptech/glide/integration/ktx/Status;", "placeholder", "Landroid/graphics/drawable/Drawable;", "(Lcom/bumptech/glide/integration/ktx/Status;Landroid/graphics/drawable/Drawable;)V", "getPlaceholder", "()Landroid/graphics/drawable/Drawable;", "getStatus", "()Lcom/bumptech/glide/integration/ktx/Status;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "glide_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class Placeholder<ResourceT> extends GlideFlowInstant<ResourceT> {
   private final Drawable placeholder;
   private final Status status;

   public Placeholder(Status var1, Drawable var2) {
      Intrinsics.checkNotNullParameter(var1, "status");
      super((DefaultConstructorMarker)null);
      this.status = var1;
      this.placeholder = var2;
      var1 = this.getStatus();
      int var5 = Placeholder.WhenMappings.$EnumSwitchMapping$0[var1.ordinal()];
      boolean var4 = true;
      boolean var3;
      if (var5 != 1) {
         var3 = var4;
         if (var5 != 2) {
            var3 = var4;
            if (var5 != 3) {
               if (var5 != 4) {
                  throw new NoWhenBranchMatchedException();
               }

               var3 = var4;
            }
         }
      } else {
         var3 = false;
      }

      if (!var3) {
         throw new IllegalArgumentException("Failed requirement.".toString());
      }
   }

   // $FF: synthetic method
   public static Placeholder copy$default(Placeholder var0, Status var1, Drawable var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.getStatus();
      }

      if ((var3 & 2) != 0) {
         var2 = var0.placeholder;
      }

      return var0.copy(var1, var2);
   }

   public final Status component1() {
      return this.getStatus();
   }

   public final Drawable component2() {
      return this.placeholder;
   }

   public final Placeholder<ResourceT> copy(Status var1, Drawable var2) {
      Intrinsics.checkNotNullParameter(var1, "status");
      return new Placeholder(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Placeholder)) {
         return false;
      } else {
         Placeholder var2 = (Placeholder)var1;
         if (this.getStatus() != var2.getStatus()) {
            return false;
         } else {
            return Intrinsics.areEqual(this.placeholder, var2.placeholder);
         }
      }
   }

   public final Drawable getPlaceholder() {
      return this.placeholder;
   }

   public Status getStatus() {
      return this.status;
   }

   public int hashCode() {
      int var2 = this.getStatus().hashCode();
      Drawable var3 = this.placeholder;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      return var2 * 31 + var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Placeholder(status=");
      var1.append(this.getStatus());
      var1.append(", placeholder=");
      var1.append(this.placeholder);
      var1.append(')');
      return var1.toString();
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[Status.values().length];
         var0[Status.SUCCEEDED.ordinal()] = 1;
         var0[Status.CLEARED.ordinal()] = 2;
         var0[Status.RUNNING.ordinal()] = 3;
         var0[Status.FAILED.ordinal()] = 4;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
