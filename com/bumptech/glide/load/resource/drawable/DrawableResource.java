package com.bumptech.glide.load.resource.drawable;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.util.Preconditions;

public abstract class DrawableResource<T extends Drawable> implements Resource<T>, Initializable {
   protected final T drawable;

   public DrawableResource(T var1) {
      this.drawable = (Drawable)Preconditions.checkNotNull(var1);
   }

   public final T get() {
      Drawable.ConstantState var1 = this.drawable.getConstantState();
      return var1 == null ? this.drawable : var1.newDrawable();
   }

   public void initialize() {
      Drawable var1 = this.drawable;
      if (var1 instanceof BitmapDrawable) {
         ((BitmapDrawable)var1).getBitmap().prepareToDraw();
      } else if (var1 instanceof GifDrawable) {
         ((GifDrawable)var1).getFirstFrame().prepareToDraw();
      }

   }
}
