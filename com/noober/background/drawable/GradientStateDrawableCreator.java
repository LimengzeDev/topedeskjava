package com.noober.background.drawable;

import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import com.noober.background.R;

public class GradientStateDrawableCreator implements ICreateDrawable {
   private TypedArray typedArray;

   public GradientStateDrawableCreator(TypedArray var1) {
      this.typedArray = var1;
   }

   private void setSelectorDrawable(StateListDrawable var1, int var2) throws Exception {
      GradientDrawable var3 = DrawableFactory.getDrawable(this.typedArray, var2);
      var1.addState(new int[]{var2}, var3);
   }

   public StateListDrawable create() throws Exception {
      StateListDrawable var1 = new StateListDrawable();
      if (this.typedArray.hasValue(R.styleable.background_bl_checkable_gradient_startColor) && this.typedArray.hasValue(R.styleable.background_bl_unCheckable_gradient_startColor)) {
         this.setSelectorDrawable(var1, 16842911);
         this.setSelectorDrawable(var1, -16842911);
      }

      if (this.typedArray.hasValue(R.styleable.background_bl_checked_gradient_startColor) && this.typedArray.hasValue(R.styleable.background_bl_unChecked_gradient_startColor)) {
         this.setSelectorDrawable(var1, 16842912);
         this.setSelectorDrawable(var1, -16842912);
      }

      if (this.typedArray.hasValue(R.styleable.background_bl_enabled_gradient_startColor) && this.typedArray.hasValue(R.styleable.background_bl_unEnabled_gradient_startColor)) {
         this.setSelectorDrawable(var1, 16842910);
         this.setSelectorDrawable(var1, -16842910);
      }

      if (this.typedArray.hasValue(R.styleable.background_bl_selected_gradient_startColor) && this.typedArray.hasValue(R.styleable.background_bl_unSelected_gradient_startColor)) {
         this.setSelectorDrawable(var1, 16842913);
         this.setSelectorDrawable(var1, -16842913);
      }

      if (this.typedArray.hasValue(R.styleable.background_bl_pressed_gradient_startColor) && this.typedArray.hasValue(R.styleable.background_bl_unPressed_gradient_startColor)) {
         this.setSelectorDrawable(var1, 16842919);
         this.setSelectorDrawable(var1, -16842919);
      }

      if (this.typedArray.hasValue(R.styleable.background_bl_focused_gradient_startColor) && this.typedArray.hasValue(R.styleable.background_bl_unFocused_gradient_startColor)) {
         this.setSelectorDrawable(var1, 16842908);
         this.setSelectorDrawable(var1, -16842908);
      }

      return var1;
   }
}
