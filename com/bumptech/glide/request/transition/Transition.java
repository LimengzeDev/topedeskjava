package com.bumptech.glide.request.transition;

import android.graphics.drawable.Drawable;
import android.view.View;

public interface Transition<R> {
   boolean transition(R var1, ViewAdapter var2);

   public interface ViewAdapter {
      Drawable getCurrentDrawable();

      View getView();

      void setDrawable(Drawable var1);
   }
}
