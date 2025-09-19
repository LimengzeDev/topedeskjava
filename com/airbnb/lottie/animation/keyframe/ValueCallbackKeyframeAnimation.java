package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.Collections;

public class ValueCallbackKeyframeAnimation<K, A> extends BaseKeyframeAnimation<K, A> {
   private final A valueCallbackValue;

   public ValueCallbackKeyframeAnimation(LottieValueCallback<A> var1) {
      this(var1, (Object)null);
   }

   public ValueCallbackKeyframeAnimation(LottieValueCallback<A> var1, A var2) {
      super(Collections.emptyList());
      this.setValueCallback(var1);
      this.valueCallbackValue = var2;
   }

   float getEndProgress() {
      return 1.0F;
   }

   public A getValue() {
      LottieValueCallback var2 = this.valueCallback;
      Object var1 = this.valueCallbackValue;
      return var2.getValueInternal(0.0F, 0.0F, var1, var1, this.getProgress(), this.getProgress(), this.getProgress());
   }

   A getValue(Keyframe<K> var1, float var2) {
      return this.getValue();
   }

   public void notifyListeners() {
      if (this.valueCallback != null) {
         super.notifyListeners();
      }

   }

   public void setProgress(float var1) {
      this.progress = var1;
   }
}
