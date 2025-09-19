package com.tpln.webview;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"},
   d2 = {"Lcom/tpln/webview/AndroidBug5497Workaround;", "", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "frameLayoutParams", "Landroid/widget/FrameLayout$LayoutParams;", "mChildOfContent", "Landroid/view/View;", "usableHeightPrevious", "", "computeUsableHeight", "possiblyResizeChildOfContent", "", "Companion", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class AndroidBug5497Workaround {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final FrameLayout.LayoutParams frameLayoutParams;
   private final View mChildOfContent;
   private int usableHeightPrevious;

   // $FF: synthetic method
   public static void $r8$lambda$3kxdFjNh093c04NrtH2_rNMLyhk(AndroidBug5497Workaround var0) {
      _init_$lambda-0(var0);
   }

   private AndroidBug5497Workaround(Activity var1) {
      View var2 = var1.findViewById(16908290);
      Objects.requireNonNull(var2, "null cannot be cast to non-null type android.widget.FrameLayout");
      var2 = ((FrameLayout)var2).getChildAt(0);
      Intrinsics.checkNotNullExpressionValue(var2, "content.getChildAt(0)");
      this.mChildOfContent = var2;
      var2.getViewTreeObserver().addOnGlobalLayoutListener(new AndroidBug5497Workaround$$ExternalSyntheticLambda0(this));
      ViewGroup.LayoutParams var3 = var2.getLayoutParams();
      Objects.requireNonNull(var3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
      this.frameLayoutParams = (FrameLayout.LayoutParams)var3;
   }

   // $FF: synthetic method
   public AndroidBug5497Workaround(Activity var1, DefaultConstructorMarker var2) {
      this(var1);
   }

   private static final void _init_$lambda_0/* $FF was: _init_$lambda-0*/(AndroidBug5497Workaround var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.possiblyResizeChildOfContent();
   }

   private final int computeUsableHeight() {
      Rect var1 = new Rect();
      this.mChildOfContent.getWindowVisibleDisplayFrame(var1);
      return var1.bottom;
   }

   private final void possiblyResizeChildOfContent() {
      int var3 = this.computeUsableHeight();
      if (var3 != this.usableHeightPrevious) {
         int var1 = this.mChildOfContent.getRootView().getHeight();
         int var2 = var1 - var3;
         if (var2 > var1 / 4) {
            this.frameLayoutParams.height = var1 - var2;
         } else {
            this.frameLayoutParams.height = var1;
         }

         this.mChildOfContent.requestLayout();
         this.usableHeightPrevious = var3;
      }

   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"},
      d2 = {"Lcom/tpln/webview/AndroidBug5497Workaround$Companion;", "", "()V", "assistActivity", "", "activity", "Landroid/app/Activity;", "webview_release"},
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

      public final void assistActivity(Activity var1) {
         Intrinsics.checkNotNullParameter(var1, "activity");
         new AndroidBug5497Workaround(var1, (DefaultConstructorMarker)null);
      }
   }
}
