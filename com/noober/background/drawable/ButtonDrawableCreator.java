package com.noober.background.drawable;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import com.noober.background.R;

public class ButtonDrawableCreator implements ICreateDrawable {
   private TypedArray buttonTa;
   private TypedArray typedArray;

   public ButtonDrawableCreator(TypedArray var1, TypedArray var2) {
      this.typedArray = var1;
      this.buttonTa = var2;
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

      for(int var1 = 0; var1 < this.buttonTa.getIndexCount(); ++var1) {
         int var2 = this.buttonTa.getIndex(var1);
         if (var2 == R.styleable.background_button_drawable_bl_checked_button_drawable) {
            this.setSelectorDrawable(this.typedArray, this.buttonTa, var3, var2, 16842912);
         } else if (var2 == R.styleable.background_button_drawable_bl_unChecked_button_drawable) {
            this.setSelectorDrawable(this.typedArray, this.buttonTa, var3, var2, -16842912);
         }
      }

      return var3;
   }
}
