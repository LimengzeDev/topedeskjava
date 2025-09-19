package com.google.android.material.checkbox;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.widget.CompoundButtonCompat;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

public class MaterialCheckBox extends AppCompatCheckBox {
   private static final int DEF_STYLE_RES;
   private static final int[][] ENABLED_CHECKED_STATES;
   private ColorStateList materialThemeColorsTintList;
   private boolean useMaterialThemeColors;

   static {
      DEF_STYLE_RES = R.style.Widget_MaterialComponents_CompoundButton_CheckBox;
      ENABLED_CHECKED_STATES = new int[][]{{16842910, 16842912}, {16842910, -16842912}, {-16842910, 16842912}, {-16842910, -16842912}};
   }

   public MaterialCheckBox(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public MaterialCheckBox(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.checkboxStyle);
   }

   public MaterialCheckBox(Context var1, AttributeSet var2, int var3) {
      int var4 = DEF_STYLE_RES;
      super(MaterialThemeOverlay.wrap(var1, var2, var3, var4), var2, var3);
      var1 = this.getContext();
      TypedArray var5 = ThemeEnforcement.obtainStyledAttributes(var1, var2, R.styleable.MaterialCheckBox, var3, var4);
      if (var5.hasValue(R.styleable.MaterialCheckBox_buttonTint)) {
         CompoundButtonCompat.setButtonTintList(this, MaterialResources.getColorStateList(var1, var5, R.styleable.MaterialCheckBox_buttonTint));
      }

      this.useMaterialThemeColors = var5.getBoolean(R.styleable.MaterialCheckBox_useMaterialThemeColors, false);
      var5.recycle();
   }

   private ColorStateList getMaterialThemeColorsTintList() {
      if (this.materialThemeColorsTintList == null) {
         int[][] var4 = ENABLED_CHECKED_STATES;
         int[] var5 = new int[var4.length];
         int var2 = MaterialColors.getColor(this, R.attr.colorControlActivated);
         int var1 = MaterialColors.getColor(this, R.attr.colorSurface);
         int var3 = MaterialColors.getColor(this, R.attr.colorOnSurface);
         var5[0] = MaterialColors.layer(var1, var2, 1.0F);
         var5[1] = MaterialColors.layer(var1, var3, 0.54F);
         var5[2] = MaterialColors.layer(var1, var3, 0.38F);
         var5[3] = MaterialColors.layer(var1, var3, 0.38F);
         this.materialThemeColorsTintList = new ColorStateList(var4, var5);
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
