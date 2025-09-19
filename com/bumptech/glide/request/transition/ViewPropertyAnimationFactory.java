package com.bumptech.glide.request.transition;

import com.bumptech.glide.load.DataSource;

public class ViewPropertyAnimationFactory<R> implements TransitionFactory<R> {
   private ViewPropertyTransition<R> animation;
   private final ViewPropertyTransition.Animator animator;

   public ViewPropertyAnimationFactory(ViewPropertyTransition.Animator var1) {
      this.animator = var1;
   }

   public Transition<R> build(DataSource var1, boolean var2) {
      if (var1 != DataSource.MEMORY_CACHE && var2) {
         if (this.animation == null) {
            this.animation = new ViewPropertyTransition(this.animator);
         }

         return this.animation;
      } else {
         return NoTransition.get();
      }
   }
}
