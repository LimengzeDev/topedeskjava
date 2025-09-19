package com.google.android.material.progressindicator;

import android.animation.Animator;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;

abstract class IndeterminateAnimatorDelegate<T extends Animator> {
   protected IndeterminateDrawable drawable;
   protected final int[] segmentColors;
   protected final float[] segmentPositions;

   protected IndeterminateAnimatorDelegate(int var1) {
      this.segmentPositions = new float[var1 * 2];
      this.segmentColors = new int[var1];
   }

   abstract void cancelAnimatorImmediately();

   protected float getFractionInRange(int var1, int var2, int var3) {
      return (float)(var1 - var2) / (float)var3;
   }

   public abstract void invalidateSpecValues();

   public abstract void registerAnimatorsCompleteCallback(Animatable2Compat.AnimationCallback var1);

   protected void registerDrawable(IndeterminateDrawable var1) {
      this.drawable = var1;
   }

   abstract void requestCancelAnimatorAfterCurrentCycle();

   abstract void startAnimator();

   public abstract void unregisterAnimatorsCompleteCallback();
}
