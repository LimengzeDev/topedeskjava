package com.noober.background.drawable;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import com.noober.background.R;

public class SelectorDrawableCreator implements ICreateDrawable {
   private TypedArray selectorTa;
   private TypedArray typedArray;

   public SelectorDrawableCreator(TypedArray var1, TypedArray var2) {
      this.typedArray = var1;
      this.selectorTa = var2;
   }

   private void setSelectorDrawable(TypedArray var1, TypedArray var2, StateListDrawable var3, int var4, int var5) throws Exception {
      int var6;
      Drawable var11;
      label34: {
         label37: {
            try {
               var6 = var2.getColor(var4, 0);
            } catch (Exception var9) {
               var6 = 0;
               break label37;
            }

            if (var6 != 0) {
               var11 = null;
               break label34;
            }

            Drawable var7;
            try {
               var7 = var2.getDrawable(var4);
            } catch (Exception var8) {
               break label37;
            }

            var11 = var7;
            break label34;
         }

         var11 = var2.getDrawable(var4);
      }

      if (var11 == null && var6 != 0) {
         GradientDrawable var10 = DrawableFactory.getDrawable(var1);
         var10.setColor(var6);
         var3.addState(new int[]{var5}, var10);
      } else {
         var3.addState(new int[]{var5}, var11);
      }

   }

   public Drawable create() throws Exception {
      StateListDrawable var3 = new StateListDrawable();

      for(int var1 = 0; var1 < this.selectorTa.getIndexCount(); ++var1) {
         int var2 = this.selectorTa.getIndex(var1);
         if (var2 == R.styleable.background_selector_bl_checkable_drawable) {
            this.setSelectorDrawable(this.typedArray, this.selectorTa, var3, var2, 16842911);
         } else if (var2 == R.styleable.background_selector_bl_unCheckable_drawable) {
            this.setSelectorDrawable(this.typedArray, this.selectorTa, var3, var2, -16842911);
         } else if (var2 == R.styleable.background_selector_bl_checked_drawable) {
            this.setSelectorDrawable(this.typedArray, this.selectorTa, var3, var2, 16842912);
         } else if (var2 == R.styleable.background_selector_bl_unChecked_drawable) {
            this.setSelectorDrawable(this.typedArray, this.selectorTa, var3, var2, -16842912);
         } else if (var2 == R.styleable.background_selector_bl_enabled_drawable) {
            this.setSelectorDrawable(this.typedArray, this.selectorTa, var3, var2, 16842910);
         } else if (var2 == R.styleable.background_selector_bl_unEnabled_drawable) {
            this.setSelectorDrawable(this.typedArray, this.selectorTa, var3, var2, -16842910);
         } else if (var2 == R.styleable.background_selector_bl_selected_drawable) {
            this.setSelectorDrawable(this.typedArray, this.selectorTa, var3, var2, 16842913);
         } else if (var2 == R.styleable.background_selector_bl_unSelected_drawable) {
            this.setSelectorDrawable(this.typedArray, this.selectorTa, var3, var2, -16842913);
         } else if (var2 == R.styleable.background_selector_bl_pressed_drawable) {
            this.setSelectorDrawable(this.typedArray, this.selectorTa, var3, var2, 16842919);
         } else if (var2 == R.styleable.background_selector_bl_unPressed_drawable) {
            this.setSelectorDrawable(this.typedArray, this.selectorTa, var3, var2, -16842919);
         } else if (var2 == R.styleable.background_selector_bl_focused_drawable) {
            this.setSelectorDrawable(this.typedArray, this.selectorTa, var3, var2, 16842908);
         } else if (var2 == R.styleable.background_selector_bl_unFocused_drawable) {
            this.setSelectorDrawable(this.typedArray, this.selectorTa, var3, var2, -16842908);
         } else if (var2 == R.styleable.background_selector_bl_focused_hovered) {
            this.setSelectorDrawable(this.typedArray, this.selectorTa, var3, var2, 16843623);
         } else if (var2 == R.styleable.background_selector_bl_unFocused_hovered) {
            this.setSelectorDrawable(this.typedArray, this.selectorTa, var3, var2, -16843623);
         } else if (var2 == R.styleable.background_selector_bl_focused_activated) {
            this.setSelectorDrawable(this.typedArray, this.selectorTa, var3, var2, 16843518);
         } else if (var2 == R.styleable.background_selector_bl_unFocused_activated) {
            this.setSelectorDrawable(this.typedArray, this.selectorTa, var3, var2, -16843518);
         }
      }

      return var3;
   }
}
