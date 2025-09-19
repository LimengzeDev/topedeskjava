package com.bumptech.glide;

import com.bumptech.glide.request.transition.NoTransition;
import com.bumptech.glide.request.transition.TransitionFactory;
import com.bumptech.glide.request.transition.ViewAnimationFactory;
import com.bumptech.glide.request.transition.ViewPropertyAnimationFactory;
import com.bumptech.glide.request.transition.ViewPropertyTransition;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;

public abstract class TransitionOptions<CHILD extends TransitionOptions<CHILD, TranscodeType>, TranscodeType> implements Cloneable {
   private TransitionFactory<? super TranscodeType> transitionFactory = NoTransition.getFactory();

   private CHILD self() {
      return this;
   }

   public final CHILD clone() {
      try {
         TransitionOptions var1 = (TransitionOptions)super.clone();
         return var1;
      } catch (CloneNotSupportedException var2) {
         throw new RuntimeException(var2);
      }
   }

   public final CHILD dontTransition() {
      return this.transition(NoTransition.getFactory());
   }

   public boolean equals(Object var1) {
      if (var1 instanceof TransitionOptions) {
         TransitionOptions var2 = (TransitionOptions)var1;
         return Util.bothNullOrEqual(this.transitionFactory, var2.transitionFactory);
      } else {
         return false;
      }
   }

   final TransitionFactory<? super TranscodeType> getTransitionFactory() {
      return this.transitionFactory;
   }

   public int hashCode() {
      TransitionFactory var2 = this.transitionFactory;
      int var1;
      if (var2 != null) {
         var1 = var2.hashCode();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public final CHILD transition(int var1) {
      return this.transition((TransitionFactory)(new ViewAnimationFactory(var1)));
   }

   public final CHILD transition(TransitionFactory<? super TranscodeType> var1) {
      this.transitionFactory = (TransitionFactory)Preconditions.checkNotNull(var1);
      return this.self();
   }

   public final CHILD transition(ViewPropertyTransition.Animator var1) {
      return this.transition((TransitionFactory)(new ViewPropertyAnimationFactory(var1)));
   }
}
