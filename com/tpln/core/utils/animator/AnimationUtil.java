package com.tpln.core.utils.animator;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J6\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rJ6\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rJ6\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rJ\"\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rJ6\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r¨\u0006\u0013"},
   d2 = {"Lcom/tpln/core/utils/animator/AnimationUtil;", "", "()V", "alpha", "Landroid/animation/ObjectAnimator;", "view", "Landroid/view/View;", "from", "", "to", "durationTime", "", "repeatCounts", "", "rotation", "scaleX", "shake", "Landroid/animation/AnimatorSet;", "translationX", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class AnimationUtil {
   // $FF: synthetic method
   public static ObjectAnimator alpha$default(AnimationUtil var0, View var1, float var2, float var3, long var4, int var6, int var7, Object var8) {
      if ((var7 & 2) != 0) {
         var2 = 1.0F;
      }

      if ((var7 & 4) != 0) {
         var3 = 0.0F;
      }

      if ((var7 & 8) != 0) {
         var4 = 1000L;
      }

      if ((var7 & 16) != 0) {
         var6 = 1;
      }

      return var0.alpha(var1, var2, var3, var4, var6);
   }

   // $FF: synthetic method
   public static ObjectAnimator rotation$default(AnimationUtil var0, View var1, float var2, float var3, long var4, int var6, int var7, Object var8) {
      if ((var7 & 2) != 0) {
         var2 = 0.0F;
      }

      if ((var7 & 4) != 0) {
         var3 = 360.0F;
      }

      if ((var7 & 8) != 0) {
         var4 = 1000L;
      }

      if ((var7 & 16) != 0) {
         var6 = 1;
      }

      return var0.rotation(var1, var2, var3, var4, var6);
   }

   // $FF: synthetic method
   public static ObjectAnimator scaleX$default(AnimationUtil var0, View var1, float var2, float var3, long var4, int var6, int var7, Object var8) {
      if ((var7 & 2) != 0) {
         var2 = 1.0F;
      }

      if ((var7 & 4) != 0) {
         var3 = 0.0F;
      }

      if ((var7 & 8) != 0) {
         var4 = 1000L;
      }

      if ((var7 & 16) != 0) {
         var6 = 1;
      }

      return var0.scaleX(var1, var2, var3, var4, var6);
   }

   // $FF: synthetic method
   public static AnimatorSet shake$default(AnimationUtil var0, View var1, long var2, int var4, int var5, Object var6) {
      if ((var5 & 2) != 0) {
         var2 = 1000L;
      }

      if ((var5 & 4) != 0) {
         var4 = -1;
      }

      return var0.shake(var1, var2, var4);
   }

   // $FF: synthetic method
   public static ObjectAnimator translationX$default(AnimationUtil var0, View var1, float var2, float var3, long var4, int var6, int var7, Object var8) {
      if ((var7 & 2) != 0) {
         var2 = 1.0F;
      }

      if ((var7 & 4) != 0) {
         var3 = 0.0F;
      }

      if ((var7 & 8) != 0) {
         var4 = 1000L;
      }

      if ((var7 & 16) != 0) {
         var6 = 1;
      }

      return var0.translationX(var1, var2, var3, var4, var6);
   }

   public final ObjectAnimator alpha(View var1, float var2, float var3, long var4, int var6) {
      Intrinsics.checkNotNullParameter(var1, "view");
      ObjectAnimator var7 = ObjectAnimator.ofFloat(var1, "alpha", new float[]{var2, var3});
      var7.setDuration(var4);
      var7.setRepeatCount(var6);
      var7.start();
      Intrinsics.checkNotNullExpressionValue(var7, "ofFloat(view, \"alpha\", f…nts\n        start()\n    }");
      return var7;
   }

   public final ObjectAnimator rotation(View var1, float var2, float var3, long var4, int var6) {
      Intrinsics.checkNotNullParameter(var1, "view");
      ObjectAnimator var7 = ObjectAnimator.ofFloat(var1, "rotation", new float[]{var2, var3});
      var7.setDuration(var4);
      var7.setRepeatCount(var6);
      var7.start();
      Intrinsics.checkNotNullExpressionValue(var7, "ofFloat(view, \"rotation\"…        start()\n        }");
      return var7;
   }

   public final ObjectAnimator scaleX(View var1, float var2, float var3, long var4, int var6) {
      Intrinsics.checkNotNullParameter(var1, "view");
      ObjectAnimator var7 = ObjectAnimator.ofFloat(var1, "scaleX", new float[]{var2, var3});
      var7.setDuration(var4);
      var7.setRepeatCount(var6);
      var7.start();
      Intrinsics.checkNotNullExpressionValue(var7, "ofFloat(view, \"scaleX\", …nts\n        start()\n    }");
      return var7;
   }

   public final AnimatorSet shake(View var1, long var2, int var4) {
      Intrinsics.checkNotNullParameter(var1, "view");
      AnimatorSet var6 = new AnimatorSet();
      ObjectAnimator var5 = ObjectAnimator.ofFloat(var1, "rotation", new float[]{0.0F, 90.0F, 0.0F});
      var5.setRepeatCount(var4);
      ObjectAnimator var7 = ObjectAnimator.ofFloat(var1, "scaleX", new float[]{1.0F, 0.5F, 1.0F});
      var7.setRepeatCount(var4);
      var6.playTogether(new Animator[]{(Animator)var5, (Animator)var7});
      var6.setDuration(var2);
      var6.start();
      return var6;
   }

   public final ObjectAnimator translationX(View var1, float var2, float var3, long var4, int var6) {
      Intrinsics.checkNotNullParameter(var1, "view");
      ObjectAnimator var7 = ObjectAnimator.ofFloat(var1, "translationX", new float[]{var2, var3});
      var7.setDuration(var4);
      var7.setRepeatCount(var6);
      var7.start();
      Intrinsics.checkNotNullExpressionValue(var7, "ofFloat(view, \"translati…nts\n        start()\n    }");
      return var7;
   }
}
