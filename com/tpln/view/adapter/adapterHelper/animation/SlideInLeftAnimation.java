package com.tpln.view.adapter.adapterHelper.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\b¨\u0006\t"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/animation/SlideInLeftAnimation;", "Lcom/tpln/view/adapter/adapterHelper/animation/BaseAnimation;", "()V", "animators", "", "Landroid/animation/Animator;", "view", "Landroid/view/View;", "(Landroid/view/View;)[Landroid/animation/Animator;", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SlideInLeftAnimation implements BaseAnimation {
   public Animator[] animators(View var1) {
      Intrinsics.checkNotNullParameter(var1, "view");
      ObjectAnimator var2 = ObjectAnimator.ofFloat(var1, "translationX", new float[]{-((float)var1.getRootView().getWidth()), 0.0F});
      var2.setDuration(400L);
      var2.setInterpolator((TimeInterpolator)(new DecelerateInterpolator(1.8F)));
      Intrinsics.checkNotNullExpressionValue(var2, "animator");
      return new Animator[]{(Animator)var2};
   }
}
