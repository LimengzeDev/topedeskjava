package com.tpln.view.widget.behavior;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tpln.view.R;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0007\b\u0016¢\u0006\u0002\u0010\u0003B\u0017\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0016J \u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0016J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\nR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"},
   d2 = {"Lcom/tpln/view/widget/behavior/HeightFollowBehavior;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;", "Landroid/view/View;", "()V", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "dependencyViewId", "", "heightOffset", "layoutDependsOn", "", "parent", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "child", "dependency", "onDependentViewChanged", "setDependencyViewId", "", "setHeightOffset", "Companion", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class HeightFollowBehavior extends CoordinatorLayout.Behavior<View> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private int dependencyViewId;
   private int heightOffset;

   public HeightFollowBehavior() {
      this.dependencyViewId = -1;
   }

   public HeightFollowBehavior(Context var1, AttributeSet var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "attrs");
      super(var1, var2);
      this.dependencyViewId = -1;
      TypedArray var3 = var1.obtainStyledAttributes(var2, R.styleable.HeightFollowBehavior);
      Intrinsics.checkNotNullExpressionValue(var3, "context.obtainStyledAttr…ble.HeightFollowBehavior)");
      this.dependencyViewId = var3.getResourceId(R.styleable.HeightFollowBehavior_dependencyViewId, -1);
      this.heightOffset = (int)var3.getDimension(R.styleable.HeightFollowBehavior_heightOffset, 0.0F);
      var3.recycle();
   }

   public boolean layoutDependsOn(CoordinatorLayout var1, View var2, View var3) {
      Intrinsics.checkNotNullParameter(var1, "parent");
      Intrinsics.checkNotNullParameter(var2, "child");
      Intrinsics.checkNotNullParameter(var3, "dependency");
      boolean var4;
      if (this.dependencyViewId > 0 && var3.getId() == this.dependencyViewId) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   public boolean onDependentViewChanged(CoordinatorLayout var1, View var2, View var3) {
      Intrinsics.checkNotNullParameter(var1, "parent");
      Intrinsics.checkNotNullParameter(var2, "child");
      Intrinsics.checkNotNullParameter(var3, "dependency");
      if (this.dependencyViewId > 0 && var3.getId() == this.dependencyViewId) {
         int var5 = (int)(var3.getY() - var2.getY());
         int var4 = this.heightOffset;
         ViewGroup.LayoutParams var6 = var2.getLayoutParams();
         Objects.requireNonNull(var6, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
         CoordinatorLayout.LayoutParams var7 = (CoordinatorLayout.LayoutParams)var6;
         var7.gravity = 48;
         var7.height = var5 + var4;
         var2.setLayoutParams((ViewGroup.LayoutParams)var7);
         return true;
      } else {
         return false;
      }
   }

   public final void setDependencyViewId(int var1) {
      this.dependencyViewId = var1;
   }

   public final void setHeightOffset(int var1) {
      this.heightOffset = var1;
   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"},
      d2 = {"Lcom/tpln/view/widget/behavior/HeightFollowBehavior$Companion;", "", "()V", "from", "Lcom/tpln/view/widget/behavior/HeightFollowBehavior;", "view", "Landroid/view/View;", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final HeightFollowBehavior from(View var1) {
         Intrinsics.checkNotNullParameter(var1, "view");
         ViewGroup.LayoutParams var2 = var1.getLayoutParams();
         if (var2 instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior var3 = ((CoordinatorLayout.LayoutParams)var2).getBehavior();
            if (var3 instanceof HeightFollowBehavior) {
               return (HeightFollowBehavior)var3;
            } else {
               throw new IllegalArgumentException("The view is not associated with HeightFollowBehavior".toString());
            }
         } else {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout".toString());
         }
      }
   }
}
