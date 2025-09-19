package com.noober.background.drawable;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import com.noober.background.R;
import com.noober.background.common.MultiSelector;
import com.noober.background.common.ResourceUtils;
import org.xmlpull.v1.XmlPullParserException;

public class MultiSelectorDrawableCreator implements ICreateDrawable {
   private Context context;
   private GradientDrawable gradientDrawable;
   private TypedArray selectorTa;
   TypedArray typedArray;

   public MultiSelectorDrawableCreator(Context var1, TypedArray var2, TypedArray var3) {
      this.selectorTa = var2;
      this.context = var1;
      this.typedArray = var3;
   }

   private void addState(StateListDrawable var1, int var2) {
      String var4 = this.selectorTa.getString(var2);
      if (var4 != null) {
         String[] var6 = var4.split(",");
         if (var6.length < 2) {
            throw new IllegalArgumentException("Attributes and drawable must be set at the same time");
         }

         Object var10 = null;
         int[] var5 = new int[var6.length - 1];

         for(var2 = 0; var2 < var6.length; ++var2) {
            String var7 = var6[var2];
            if (var2 == var6.length - 1) {
               int var3 = ResourceUtils.getColor(this.context, var7);
               if (this.typedArray.getIndexCount() > 0) {
                  try {
                     this.gradientDrawable = DrawableFactory.getDrawable(this.typedArray);
                  } catch (XmlPullParserException var9) {
                     var9.printStackTrace();
                  }
               }

               GradientDrawable var11 = this.gradientDrawable;
               if (var11 != null && var3 != -1) {
                  var11.setColor(var3);
                  var10 = this.gradientDrawable;
               } else {
                  var10 = ResourceUtils.getDrawable(this.context, var7);
               }

               if (var10 == null) {
                  throw new IllegalArgumentException("cannot find drawable from the last attribute");
               }
            } else {
               MultiSelector var8 = MultiSelector.getMultiAttr(var7.replace("-", ""));
               if (var8 == null) {
                  throw new IllegalArgumentException("the attribute of bl_multi_selector only support state_checkable, state_checked, state_enabled, state_selected, state_pressed, state_focused, state_hovered, state_activated");
               }

               if (var7.contains("-")) {
                  var5[var2] = -var8.id;
               } else {
                  var5[var2] = var8.id;
               }
            }
         }

         var1.addState(var5, (Drawable)var10);
      }

   }

   public Drawable create() {
      StateListDrawable var3 = new StateListDrawable();

      for(int var1 = 0; var1 < this.selectorTa.getIndexCount(); ++var1) {
         int var2 = this.selectorTa.getIndex(var1);
         if (var2 == R.styleable.background_multi_selector_bl_multi_selector1) {
            this.addState(var3, var2);
         } else if (var2 == R.styleable.background_multi_selector_bl_multi_selector2) {
            this.addState(var3, var2);
         } else if (var2 == R.styleable.background_multi_selector_bl_multi_selector3) {
            this.addState(var3, var2);
         } else if (var2 == R.styleable.background_multi_selector_bl_multi_selector4) {
            this.addState(var3, var2);
         } else if (var2 == R.styleable.background_multi_selector_bl_multi_selector5) {
            this.addState(var3, var2);
         } else if (var2 == R.styleable.background_multi_selector_bl_multi_selector6) {
            this.addState(var3, var2);
         }
      }

      return var3;
   }
}
