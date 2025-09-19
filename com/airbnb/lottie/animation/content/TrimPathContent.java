package com.airbnb.lottie.animation.content;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;

public class TrimPathContent implements Content, BaseKeyframeAnimation.AnimationListener {
   private final BaseKeyframeAnimation<?, Float> endAnimation;
   private final boolean hidden;
   private final List<BaseKeyframeAnimation.AnimationListener> listeners = new ArrayList();
   private final String name;
   private final BaseKeyframeAnimation<?, Float> offsetAnimation;
   private final BaseKeyframeAnimation<?, Float> startAnimation;
   private final ShapeTrimPath.Type type;

   public TrimPathContent(BaseLayer var1, ShapeTrimPath var2) {
      this.name = var2.getName();
      this.hidden = var2.isHidden();
      this.type = var2.getType();
      BaseKeyframeAnimation var4 = var2.getStart().createAnimation();
      this.startAnimation = var4;
      BaseKeyframeAnimation var3 = var2.getEnd().createAnimation();
      this.endAnimation = var3;
      BaseKeyframeAnimation var5 = var2.getOffset().createAnimation();
      this.offsetAnimation = var5;
      var1.addAnimation(var4);
      var1.addAnimation(var3);
      var1.addAnimation(var5);
      var4.addUpdateListener(this);
      var3.addUpdateListener(this);
      var5.addUpdateListener(this);
   }

   void addListener(BaseKeyframeAnimation.AnimationListener var1) {
      this.listeners.add(var1);
   }

   public BaseKeyframeAnimation<?, Float> getEnd() {
      return this.endAnimation;
   }

   public String getName() {
      return this.name;
   }

   public BaseKeyframeAnimation<?, Float> getOffset() {
      return this.offsetAnimation;
   }

   public BaseKeyframeAnimation<?, Float> getStart() {
      return this.startAnimation;
   }

   ShapeTrimPath.Type getType() {
      return this.type;
   }

   public boolean isHidden() {
      return this.hidden;
   }

   public void onValueChanged() {
      for(int var1 = 0; var1 < this.listeners.size(); ++var1) {
         ((BaseKeyframeAnimation.AnimationListener)this.listeners.get(var1)).onValueChanged();
      }

   }

   public void setContents(List<Content> var1, List<Content> var2) {
   }
}
