package com.bumptech.glide;

import com.bumptech.glide.request.transition.TransitionFactory;
import com.bumptech.glide.request.transition.ViewPropertyTransition;

public final class GenericTransitionOptions<TranscodeType> extends TransitionOptions<GenericTransitionOptions<TranscodeType>, TranscodeType> {
   public static <TranscodeType> GenericTransitionOptions<TranscodeType> with(int var0) {
      return (GenericTransitionOptions)(new GenericTransitionOptions()).transition(var0);
   }

   public static <TranscodeType> GenericTransitionOptions<TranscodeType> with(TransitionFactory<? super TranscodeType> var0) {
      return (GenericTransitionOptions)(new GenericTransitionOptions()).transition(var0);
   }

   public static <TranscodeType> GenericTransitionOptions<TranscodeType> with(ViewPropertyTransition.Animator var0) {
      return (GenericTransitionOptions)(new GenericTransitionOptions()).transition(var0);
   }

   public static <TranscodeType> GenericTransitionOptions<TranscodeType> withNoTransition() {
      return (GenericTransitionOptions)(new GenericTransitionOptions()).dontTransition();
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof GenericTransitionOptions && super.equals(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public int hashCode() {
      return super.hashCode();
   }
}
