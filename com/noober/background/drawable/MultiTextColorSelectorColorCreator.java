package com.noober.background.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import com.noober.background.R;
import com.noober.background.common.MultiSelector;
import com.noober.background.common.ResourceUtils;

public class MultiTextColorSelectorColorCreator implements ICreateColorState {
   private int[] colors = new int[0];
   private Context context;
   private int index;
   private TypedArray selectorTa;
   private int[][] states = new int[0][];

   public MultiTextColorSelectorColorCreator(Context var1, TypedArray var2) {
      this.selectorTa = var2;
      this.context = var1;
   }

   private void addState(int var1) {
      String var3 = this.selectorTa.getString(var1);
      if (var3 != null) {
         String[] var4 = var3.split(",");
         if (var4.length < 2) {
            throw new IllegalArgumentException("Attributes and drawable must be set at the same time");
         }

         int[] var7 = new int[var4.length - 1];
         var1 = 0;

         int var2;
         for(var2 = 0; var1 < var4.length; ++var1) {
            String var6 = var4[var1];
            if (var1 == var4.length - 1) {
               var2 = ResourceUtils.getColor(this.context, var6);
               if (var2 == -1) {
                  throw new IllegalArgumentException("cannot find color from the last attribute");
               }
            } else {
               MultiSelector var5 = MultiSelector.getMultiAttr(var6.replace("-", ""));
               if (var5 == null) {
                  throw new IllegalArgumentException("the attribute of bl_multi_selector only support state_checkable, state_checked, state_enabled, state_selected, state_pressed, state_focused, state_hovered, state_activated");
               }

               if (var6.contains("-")) {
                  var7[var1] = -var5.id;
               } else {
                  var7[var1] = var5.id;
               }
            }
         }

         int[][] var8 = this.states;
         var1 = this.index;
         var8[var1] = var7;
         this.colors[var1] = var2;
         this.index = var1 + 1;
      }

   }

   public ColorStateList create() {
      this.states = new int[this.selectorTa.getIndexCount()][];
      this.colors = new int[this.selectorTa.getIndexCount()];

      for(int var1 = 0; var1 < this.selectorTa.getIndexCount(); ++var1) {
         int var2 = this.selectorTa.getIndex(var1);
         if (var2 == R.styleable.background_multi_selector_text_bl_multi_text_selector1) {
            this.addState(var2);
         } else if (var2 == R.styleable.background_multi_selector_text_bl_multi_text_selector2) {
            this.addState(var2);
         } else if (var2 == R.styleable.background_multi_selector_text_bl_multi_text_selector3) {
            this.addState(var2);
         } else if (var2 == R.styleable.background_multi_selector_text_bl_multi_text_selector4) {
            this.addState(var2);
         } else if (var2 == R.styleable.background_multi_selector_text_bl_multi_text_selector5) {
            this.addState(var2);
         } else if (var2 == R.styleable.background_multi_selector_text_bl_multi_text_selector6) {
            this.addState(var2);
         }
      }

      return new ColorStateList(this.states, this.colors);
   }
}
