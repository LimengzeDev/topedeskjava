package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import androidx.core.util.Preconditions;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.animation.MotionSpec;
import java.util.ArrayList;
import java.util.List;

abstract class BaseMotionStrategy implements MotionStrategy {
   private final Context context;
   private MotionSpec defaultMotionSpec;
   private final ExtendedFloatingActionButton fab;
   private final ArrayList<Animator.AnimatorListener> listeners = new ArrayList();
   private MotionSpec motionSpec;
   private final AnimatorTracker tracker;

   BaseMotionStrategy(ExtendedFloatingActionButton var1, AnimatorTracker var2) {
      this.fab = var1;
      this.context = var1.getContext();
      this.tracker = var2;
   }

   public final void addAnimationListener(Animator.AnimatorListener var1) {
      this.listeners.add(var1);
   }

   public AnimatorSet createAnimator() {
      return this.createAnimator(this.getCurrentMotionSpec());
   }

   AnimatorSet createAnimator(MotionSpec var1) {
      ArrayList var2 = new ArrayList();
      if (var1.hasPropertyValues("opacity")) {
         var2.add(var1.getAnimator("opacity", this.fab, View.ALPHA));
      }

      if (var1.hasPropertyValues("scale")) {
         var2.add(var1.getAnimator("scale", this.fab, View.SCALE_Y));
         var2.add(var1.getAnimator("scale", this.fab, View.SCALE_X));
      }

      if (var1.hasPropertyValues("width")) {
         var2.add(var1.getAnimator("width", this.fab, ExtendedFloatingActionButton.WIDTH));
      }

      if (var1.hasPropertyValues("height")) {
         var2.add(var1.getAnimator("height", this.fab, ExtendedFloatingActionButton.HEIGHT));
      }

      if (var1.hasPropertyValues("paddingStart")) {
         var2.add(var1.getAnimator("paddingStart", this.fab, ExtendedFloatingActionButton.PADDING_START));
      }

      if (var1.hasPropertyValues("paddingEnd")) {
         var2.add(var1.getAnimator("paddingEnd", this.fab, ExtendedFloatingActionButton.PADDING_END));
      }

      if (var1.hasPropertyValues("labelOpacity")) {
         var2.add(var1.getAnimator("labelOpacity", this.fab, new Property<ExtendedFloatingActionButton, Float>(this, Float.class, "LABEL_OPACITY_PROPERTY") {
            final BaseMotionStrategy this$0;

            {
               this.this$0 = var1;
            }

            public Float get(ExtendedFloatingActionButton var1) {
               int var2 = Color.alpha(var1.originalTextCsl.getColorForState(var1.getDrawableState(), this.this$0.fab.originalTextCsl.getDefaultColor()));
               return AnimationUtils.lerp(0.0F, 1.0F, (float)Color.alpha(var1.getCurrentTextColor()) / 255.0F / (float)var2);
            }

            public void set(ExtendedFloatingActionButton var1, Float var2) {
               int var3 = var1.originalTextCsl.getColorForState(var1.getDrawableState(), this.this$0.fab.originalTextCsl.getDefaultColor());
               ColorStateList var4 = ColorStateList.valueOf(Color.argb((int)(AnimationUtils.lerp(0.0F, (float)Color.alpha(var3) / 255.0F, var2) * 255.0F), Color.red(var3), Color.green(var3), Color.blue(var3)));
               if (var2 == 1.0F) {
                  var1.silentlyUpdateTextColor(var1.originalTextCsl);
               } else {
                  var1.silentlyUpdateTextColor(var4);
               }

            }
         }));
      }

      AnimatorSet var3 = new AnimatorSet();
      AnimatorSetCompat.playTogether(var3, var2);
      return var3;
   }

   public final MotionSpec getCurrentMotionSpec() {
      MotionSpec var1 = this.motionSpec;
      if (var1 != null) {
         return var1;
      } else {
         if (this.defaultMotionSpec == null) {
            this.defaultMotionSpec = MotionSpec.createFromResource(this.context, this.getDefaultMotionSpecResource());
         }

         return (MotionSpec)Preconditions.checkNotNull(this.defaultMotionSpec);
      }
   }

   public final List<Animator.AnimatorListener> getListeners() {
      return this.listeners;
   }

   public MotionSpec getMotionSpec() {
      return this.motionSpec;
   }

   public void onAnimationCancel() {
      this.tracker.clear();
   }

   public void onAnimationEnd() {
      this.tracker.clear();
   }

   public void onAnimationStart(Animator var1) {
      this.tracker.onNextAnimationStart(var1);
   }

   public final void removeAnimationListener(Animator.AnimatorListener var1) {
      this.listeners.remove(var1);
   }

   public final void setMotionSpec(MotionSpec var1) {
      this.motionSpec = var1;
   }
}
