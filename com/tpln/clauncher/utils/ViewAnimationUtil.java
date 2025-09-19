package com.tpln.clauncher.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J8\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"},
   d2 = {"Lcom/tpln/clauncher/utils/ViewAnimationUtil;", "", "()V", "mViewAnimationListener", "Lcom/tpln/clauncher/utils/ViewAnimationUtil$ViewAnimationListener;", "editAreaAnimator", "", "view", "Landroid/view/View;", "translationFromY", "", "translationToY", "scalingFromRatio", "scalingToRatio", "doEnd", "", "setViewAnimationListener", "mmViewAnimationListener", "ViewAnimationListener", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ViewAnimationUtil {
   public static final ViewAnimationUtil INSTANCE = new ViewAnimationUtil();
   private static ViewAnimationListener mViewAnimationListener;

   private ViewAnimationUtil() {
   }

   public final void editAreaAnimator(View var1, float var2, float var3, float var4, float var5, boolean var6) {
      ObjectAnimator var9 = ObjectAnimator.ofFloat(var1, "translationY", new float[]{var2, var3});
      ObjectAnimator var7 = ObjectAnimator.ofFloat(var1, "scaleX", new float[]{var4, var5});
      ObjectAnimator var8 = ObjectAnimator.ofFloat(var1, "scaleY", new float[]{var4, var5});
      AnimatorSet var10 = new AnimatorSet();
      var10.setDuration((long)300);
      Intrinsics.checkNotNullExpressionValue(var9, "animTY");
      Animator var12 = (Animator)var9;
      Intrinsics.checkNotNullExpressionValue(var7, "animTSX");
      Animator var11 = (Animator)var7;
      Intrinsics.checkNotNullExpressionValue(var8, "animTSY");
      var10.playTogether(new Animator[]{var12, var11, (Animator)var8});
      var10.addListener((Animator.AnimatorListener)(new AnimatorListenerAdapter(var6) {
         final boolean $doEnd;

         {
            this.$doEnd = var1;
         }

         public void onAnimationEnd(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animation");
            super.onAnimationEnd(var1);
            if (this.$doEnd) {
               ViewAnimationListener var2 = ViewAnimationUtil.mViewAnimationListener;
               if (var2 != null) {
                  var2.endAnimation();
               }
            }

         }
      }));
      var10.start();
   }

   public final void setViewAnimationListener(ViewAnimationListener var1) {
      mViewAnimationListener = var1;
   }

   @Metadata(
      d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"},
      d2 = {"Lcom/tpln/clauncher/utils/ViewAnimationUtil$ViewAnimationListener;", "", "endAnimation", "", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public interface ViewAnimationListener {
      void endAnimation();
   }
}
