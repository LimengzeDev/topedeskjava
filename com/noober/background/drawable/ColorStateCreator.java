package com.noober.background.drawable;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import com.noober.background.R;

public class ColorStateCreator implements ICreateColorState {
   private int[] colors = new int[0];
   private int index;
   private int[][] states = new int[0][];
   private TypedArray textTa;

   ColorStateCreator(TypedArray var1) {
      this.textTa = var1;
   }

   private void setStateColor(TypedArray var1, int var2, int var3) {
      int[][] var5 = this.states;
      int var4 = this.index;
      var5[var4] = new int[]{var3};
      this.colors[var4] = var1.getColor(var2, 0);
      ++this.index;
   }

   public ColorStateList create() {
      this.states = new int[this.textTa.getIndexCount()][];
      this.colors = new int[this.textTa.getIndexCount()];

      for(int var1 = 0; var1 < this.textTa.getIndexCount(); ++var1) {
         int var2 = this.textTa.getIndex(var1);
         if (var2 == R.styleable.text_selector_bl_checkable_textColor) {
            this.setStateColor(this.textTa, var2, 16842911);
         } else if (var2 == R.styleable.text_selector_bl_unCheckable_textColor) {
            this.setStateColor(this.textTa, var2, -16842911);
         } else if (var2 == R.styleable.text_selector_bl_checked_textColor) {
            this.setStateColor(this.textTa, var2, 16842912);
         } else if (var2 == R.styleable.text_selector_bl_unChecked_textColor) {
            this.setStateColor(this.textTa, var2, -16842912);
         } else if (var2 == R.styleable.text_selector_bl_enabled_textColor) {
            this.setStateColor(this.textTa, var2, 16842910);
         } else if (var2 == R.styleable.text_selector_bl_unEnabled_textColor) {
            this.setStateColor(this.textTa, var2, -16842910);
         } else if (var2 == R.styleable.text_selector_bl_selected_textColor) {
            this.setStateColor(this.textTa, var2, 16842913);
         } else if (var2 == R.styleable.text_selector_bl_unSelected_textColor) {
            this.setStateColor(this.textTa, var2, -16842913);
         } else if (var2 == R.styleable.text_selector_bl_pressed_textColor) {
            this.setStateColor(this.textTa, var2, 16842919);
         } else if (var2 == R.styleable.text_selector_bl_unPressed_textColor) {
            this.setStateColor(this.textTa, var2, -16842919);
         } else if (var2 == R.styleable.text_selector_bl_focused_textColor) {
            this.setStateColor(this.textTa, var2, 16842908);
         } else if (var2 == R.styleable.text_selector_bl_unFocused_textColor) {
            this.setStateColor(this.textTa, var2, -16842908);
         } else if (var2 == R.styleable.text_selector_bl_activated_textColor) {
            this.setStateColor(this.textTa, var2, 16843518);
         } else if (var2 == R.styleable.text_selector_bl_unActivated_textColor) {
            this.setStateColor(this.textTa, var2, -16842914);
         } else if (var2 == R.styleable.text_selector_bl_active_textColor) {
            this.setStateColor(this.textTa, var2, 16842914);
         } else if (var2 == R.styleable.text_selector_bl_unActive_textColor) {
            this.setStateColor(this.textTa, var2, -16843518);
         } else if (var2 == R.styleable.text_selector_bl_expanded_textColor) {
            this.setStateColor(this.textTa, var2, 16842920);
         } else if (var2 == R.styleable.text_selector_bl_unExpanded_textColor) {
            this.setStateColor(this.textTa, var2, -16842920);
         }
      }

      return new ColorStateList(this.states, this.colors);
   }
}
