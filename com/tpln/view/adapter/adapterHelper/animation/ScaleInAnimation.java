package com.tpln.view.adapter.adapterHelper.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0011\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/animation/ScaleInAnimation;", "Lcom/tpln/view/adapter/adapterHelper/animation/BaseAnimation;", "mFrom", "", "(F)V", "animators", "", "Landroid/animation/Animator;", "view", "Landroid/view/View;", "(Landroid/view/View;)[Landroid/animation/Animator;", "Companion", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ScaleInAnimation implements BaseAnimation {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final float DEFAULT_SCALE_FROM = 0.5F;
   private final float mFrom;

   public ScaleInAnimation() {
      this(0.0F, 1, (DefaultConstructorMarker)null);
   }

   public ScaleInAnimation(float var1) {
      this.mFrom = var1;
   }

   // $FF: synthetic method
   public ScaleInAnimation(float var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = 0.5F;
      }

      this(var1);
   }

   public Animator[] animators(View var1) {
      Intrinsics.checkNotNullParameter(var1, "view");
      ObjectAnimator var2 = ObjectAnimator.ofFloat(var1, "scaleX", new float[]{this.mFrom, 1.0F});
      var2.setDuration(300L);
      var2.setInterpolator((TimeInterpolator)(new DecelerateInterpolator()));
      ObjectAnimator var3 = ObjectAnimator.ofFloat(var1, "scaleY", new float[]{this.mFrom, 1.0F});
      var3.setDuration(300L);
      var3.setInterpolator((TimeInterpolator)(new DecelerateInterpolator()));
      Intrinsics.checkNotNullExpressionValue(var2, "scaleX");
      Animator var4 = (Animator)var2;
      Intrinsics.checkNotNullExpressionValue(var3, "scaleY");
      return new Animator[]{var4, (Animator)var3};
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"},
      d2 = {"Lcom/tpln/view/adapter/adapterHelper/animation/ScaleInAnimation$Companion;", "", "()V", "DEFAULT_SCALE_FROM", "", "view_release"},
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
   }
}
