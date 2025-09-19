package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.transition.TransitionValues;
import android.transition.Visibility;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.AnimatorSetCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

abstract class MaterialVisibility<P extends VisibilityAnimatorProvider> extends Visibility {
   private final List<VisibilityAnimatorProvider> additionalAnimatorProviders = new ArrayList();
   private final P primaryAnimatorProvider;
   private VisibilityAnimatorProvider secondaryAnimatorProvider;

   protected MaterialVisibility(P var1, VisibilityAnimatorProvider var2) {
      this.primaryAnimatorProvider = var1;
      this.secondaryAnimatorProvider = var2;
      this.setInterpolator(AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
   }

   private static void addAnimatorIfNeeded(List<Animator> var0, VisibilityAnimatorProvider var1, ViewGroup var2, View var3, boolean var4) {
      if (var1 != null) {
         Animator var5;
         if (var4) {
            var5 = var1.createAppear(var2, var3);
         } else {
            var5 = var1.createDisappear(var2, var3);
         }

         if (var5 != null) {
            var0.add(var5);
         }

      }
   }

   private Animator createAnimator(ViewGroup var1, View var2, boolean var3) {
      AnimatorSet var5 = new AnimatorSet();
      ArrayList var6 = new ArrayList();
      addAnimatorIfNeeded(var6, this.primaryAnimatorProvider, var1, var2, var3);
      addAnimatorIfNeeded(var6, this.secondaryAnimatorProvider, var1, var2, var3);
      Iterator var4 = this.additionalAnimatorProviders.iterator();

      while(var4.hasNext()) {
         addAnimatorIfNeeded(var6, (VisibilityAnimatorProvider)var4.next(), var1, var2, var3);
      }

      AnimatorSetCompat.playTogether(var5, var6);
      return var5;
   }

   public void addAdditionalAnimatorProvider(VisibilityAnimatorProvider var1) {
      this.additionalAnimatorProviders.add(var1);
   }

   public void clearAdditionalAnimatorProvider() {
      this.additionalAnimatorProviders.clear();
   }

   public P getPrimaryAnimatorProvider() {
      return this.primaryAnimatorProvider;
   }

   public VisibilityAnimatorProvider getSecondaryAnimatorProvider() {
      return this.secondaryAnimatorProvider;
   }

   public Animator onAppear(ViewGroup var1, View var2, TransitionValues var3, TransitionValues var4) {
      return this.createAnimator(var1, var2, true);
   }

   public Animator onDisappear(ViewGroup var1, View var2, TransitionValues var3, TransitionValues var4) {
      return this.createAnimator(var1, var2, false);
   }

   public boolean removeAdditionalAnimatorProvider(VisibilityAnimatorProvider var1) {
      return this.additionalAnimatorProviders.remove(var1);
   }

   public void setSecondaryAnimatorProvider(VisibilityAnimatorProvider var1) {
      this.secondaryAnimatorProvider = var1;
   }
}
