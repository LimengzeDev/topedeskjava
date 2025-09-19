package com.bumptech.glide.request.transition;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;

public abstract class BitmapContainerTransitionFactory<R> implements TransitionFactory<R> {
   private final TransitionFactory<Drawable> realFactory;

   public BitmapContainerTransitionFactory(TransitionFactory<Drawable> var1) {
      this.realFactory = var1;
   }

   public Transition<R> build(DataSource var1, boolean var2) {
      return new BitmapGlideAnimation(this, this.realFactory.build(var1, var2));
   }

   protected abstract Bitmap getBitmap(R var1);

   private final class BitmapGlideAnimation implements Transition<R> {
      final BitmapContainerTransitionFactory this$0;
      private final Transition<Drawable> transition;

      BitmapGlideAnimation(BitmapContainerTransitionFactory var1, Transition var2) {
         this.this$0 = var1;
         this.transition = var2;
      }

      public boolean transition(R var1, Transition.ViewAdapter var2) {
         BitmapDrawable var3 = new BitmapDrawable(var2.getView().getResources(), this.this$0.getBitmap(var1));
         return this.transition.transition(var3, var2);
      }
   }
}
