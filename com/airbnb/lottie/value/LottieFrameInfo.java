package com.airbnb.lottie.value;

public class LottieFrameInfo<T> {
   private float endFrame;
   private T endValue;
   private float interpolatedKeyframeProgress;
   private float linearKeyframeProgress;
   private float overallProgress;
   private float startFrame;
   private T startValue;

   public float getEndFrame() {
      return this.endFrame;
   }

   public T getEndValue() {
      return this.endValue;
   }

   public float getInterpolatedKeyframeProgress() {
      return this.interpolatedKeyframeProgress;
   }

   public float getLinearKeyframeProgress() {
      return this.linearKeyframeProgress;
   }

   public float getOverallProgress() {
      return this.overallProgress;
   }

   public float getStartFrame() {
      return this.startFrame;
   }

   public T getStartValue() {
      return this.startValue;
   }

   public LottieFrameInfo<T> set(float var1, float var2, T var3, T var4, float var5, float var6, float var7) {
      this.startFrame = var1;
      this.endFrame = var2;
      this.startValue = var3;
      this.endValue = var4;
      this.linearKeyframeProgress = var5;
      this.interpolatedKeyframeProgress = var6;
      this.overallProgress = var7;
      return this;
   }
}
