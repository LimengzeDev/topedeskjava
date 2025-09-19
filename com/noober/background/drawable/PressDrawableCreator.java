package com.noober.background.drawable;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import com.noober.background.R;

public class PressDrawableCreator implements ICreateDrawable {
   private GradientDrawable drawable;
   private TypedArray pressTa;
   private TypedArray typedArray;

   PressDrawableCreator(GradientDrawable var1, TypedArray var2, TypedArray var3) {
      this.drawable = var1;
      this.pressTa = var3;
      this.typedArray = var2;
   }

   public Drawable create() throws Exception {
      StateListDrawable var3 = new StateListDrawable();

      for(int var1 = 0; var1 < this.pressTa.getIndexCount(); ++var1) {
         int var2 = this.pressTa.getIndex(var1);
         GradientDrawable var4;
         if (var2 == R.styleable.background_press_bl_pressed_color) {
            var2 = this.pressTa.getColor(var2, 0);
            var4 = DrawableFactory.getDrawable(this.typedArray);
            var4.setColor(var2);
            var3.addState(new int[]{16842919}, var4);
         } else if (var2 == R.styleable.background_press_bl_unpressed_color) {
            var2 = this.pressTa.getColor(var2, 0);
            this.drawable.setColor(var2);
            var4 = this.drawable;
            var3.addState(new int[]{-16842919}, var4);
         }
      }

      return var3;
   }
}
