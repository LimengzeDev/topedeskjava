package com.google.android.material.radiobutton;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.CompoundButtonCompat;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

public class MaterialRadioButton extends AppCompatRadioButton {
   private static final int DEF_STYLE_RES;
   private static final int[][] ENABLED_CHECKED_STATES;
   private ColorStateList materialThemeColorsTintList;
   private boolean useMaterialThemeColors;

   static {
      DEF_STYLE_RES = R.style.Widget_MaterialComponents_CompoundButton_RadioButton;
      ENABLED_CHECKED_STATES = new int[][]{{16842910, 16842912}, {16842910, -16842912}, {-16842910, 16842912}, {-16842910, -16842912}};
   }

   public MaterialRadioButton(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public MaterialRadioButton(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.radioButtonStyle);
   }

   public MaterialRadioButton(Context var1, AttributeSet var2, int var3) {
      int var4 = DEF_STYLE_RES;
      super(MaterialThemeOverlay.wrap(var1, var2, var3, var4), var2, var3);
      var1 = this.getContext();
      TypedArray var5 = ThemeEnforcement.obtainStyledAttributes(var1, var2, R.styleable.MaterialRadioButton, var3, var4);
      if (var5.hasValue(R.styleable.MaterialRadioButton_buttonTint)) {
         CompoundButtonCompat.setButtonTintList(this, MaterialResources.getColorStateList(var1, var5, R.styleable.MaterialRadioButton_buttonTint));
      }

      this.useMaterialThemeColors = var5.getBoolean(R.styleable.MaterialRadioButton_useMaterialThemeColors, false);
      var5.recycle();
   }

   private ColorStateList getMaterialThemeColorsTintList() {
      if (this.materialThemeColorsTintList == null) {
         int var1 = MaterialColors.getColor(this, R.attr.colorControlActivated);
         int var2 = MaterialColors.getColor(this, R.attr.colorOnSurface);
         int var3 = MaterialColors.getColor(this, R.attr.colorSurface);
         int[][] var5 = ENABLED_CHECKED_STATES;
         int[] var4 = new int[var5.length];
         var4[0] = MaterialColors.layer(var3, var1, 1.0F);
         var4[1] = MaterialColors.layer(var3, var2, 0.54F);
         var4[2] = MaterialColors.layer(var3, var2, 0.38F);
         var4[3] = MaterialColors.layer(var3, var2, 0.38F);
         this.materialThemeColorsTintList = new ColorStateList(var5, var4);
      }

      return this.materialThemeColorsTintList;
   }

   public boolean isUseMaterialThemeColors() {
      return this.useMaterialThemeColors;
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      if (this.useMaterialThemeColors && CompoundButtonCompat.getButtonTintList(this) == null) {
         this.setUseMaterialThemeColors(true);
      }

   }

   public void setUseMaterialThemeColors(boolean var1) {
      this.useMaterialThemeColors = var1;
      if (var1) {
         CompoundButtonCompat.setButtonTintList(this, this.getMaterialThemeColorsTintList());
      } else {
         CompoundButtonCompat.setButtonTintList(this, (ColorStateList)null);
      }

   }
}
