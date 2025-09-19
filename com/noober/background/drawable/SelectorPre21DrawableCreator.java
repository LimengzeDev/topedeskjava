package com.noober.background.drawable;

import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import com.noober.background.R;

public class SelectorPre21DrawableCreator implements ICreateDrawable {
   private TypedArray typedArray;

   public SelectorPre21DrawableCreator(TypedArray var1) {
      this.typedArray = var1;
   }

   private void setSelectorDrawable(StateListDrawable var1, int var2, int var3, int var4) throws Exception {
      if (this.typedArray.hasValue(var2) || this.typedArray.hasValue(var3)) {
         GradientDrawable var5 = DrawableFactory.getDrawable(this.typedArray);
         if (this.typedArray.hasValue(var2)) {
            var5.setColor(this.typedArray.getColor(var2, 0));
         }

         if (this.typedArray.hasValue(var3)) {
            var5.setStroke(this.typedArray.getDimensionPixelSize(R.styleable.background_bl_stroke_width, 0), this.typedArray.getColor(var3, 0), this.typedArray.getDimension(R.styleable.background_bl_stroke_dashWidth, 0.0F), this.typedArray.getDimension(R.styleable.background_bl_stroke_dashGap, 0.0F));
         }

         var1.addState(new int[]{var4}, var5);
      }

   }

   public StateListDrawable create() throws Exception {
      StateListDrawable var1 = new StateListDrawable();
      this.setSelectorDrawable(var1, R.styleable.background_bl_checkable_solid_color, R.styleable.background_bl_checkable_stroke_color, 16842911);
      this.setSelectorDrawable(var1, R.styleable.background_bl_unCheckable_solid_color, R.styleable.background_bl_unCheckable_stroke_color, -16842911);
      this.setSelectorDrawable(var1, R.styleable.background_bl_checked_solid_color, R.styleable.background_bl_checked_stroke_color, 16842912);
      this.setSelectorDrawable(var1, R.styleable.background_bl_unChecked_solid_color, R.styleable.background_bl_unChecked_stroke_color, -16842912);
      this.setSelectorDrawable(var1, R.styleable.background_bl_enabled_solid_color, R.styleable.background_bl_enabled_stroke_color, 16842910);
      this.setSelectorDrawable(var1, R.styleable.background_bl_unEnabled_solid_color, R.styleable.background_bl_unEnabled_stroke_color, -16842910);
      this.setSelectorDrawable(var1, R.styleable.background_bl_selected_solid_color, R.styleable.background_bl_selected_stroke_color, 16842913);
      this.setSelectorDrawable(var1, R.styleable.background_bl_unSelected_solid_color, R.styleable.background_bl_unSelected_stroke_color, -16842913);
      this.setSelectorDrawable(var1, R.styleable.background_bl_pressed_solid_color, R.styleable.background_bl_pressed_stroke_color, 16842919);
      this.setSelectorDrawable(var1, R.styleable.background_bl_unPressed_solid_color, R.styleable.background_bl_unPressed_stroke_color, -16842919);
      this.setSelectorDrawable(var1, R.styleable.background_bl_focused_solid_color, R.styleable.background_bl_focused_stroke_color, 16842908);
      this.setSelectorDrawable(var1, R.styleable.background_bl_unFocused_solid_color, R.styleable.background_bl_unFocused_stroke_color, -16842908);
      return var1;
   }
}
