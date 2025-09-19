package com.bumptech.glide.request.transition;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

public class BitmapTransitionFactory extends BitmapContainerTransitionFactory<Bitmap> {
   public BitmapTransitionFactory(TransitionFactory<Drawable> var1) {
      super(var1);
   }

   protected Bitmap getBitmap(Bitmap var1) {
      return var1;
   }
}
