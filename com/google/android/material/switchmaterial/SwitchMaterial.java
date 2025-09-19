package com.google.android.material.switchmaterial;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.elevation.ElevationOverlayProvider;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

public class SwitchMaterial extends SwitchCompat {
   private static final int DEF_STYLE_RES;
   private static final int[][] ENABLED_CHECKED_STATES;
   private final ElevationOverlayProvider elevationOverlayProvider;
   private ColorStateList materialThemeColorsThumbTintList;
   private ColorStateList materialThemeColorsTrackTintList;
   private boolean useMaterialThemeColors;

   static {
      DEF_STYLE_RES = R.style.Widget_MaterialComponents_CompoundButton_Switch;
      ENABLED_CHECKED_STATES = new int[][]{{16842910, 16842912}, {16842910, -16842912}, {-16842910, 16842912}, {-16842910, -16842912}};
   }

   public SwitchMaterial(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public SwitchMaterial(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.switchStyle);
   }

   public SwitchMaterial(Context var1, AttributeSet var2, int var3) {
      int var4 = DEF_STYLE_RES;
      super(MaterialThemeOverlay.wrap(var1, var2, var3, var4), var2, var3);
      var1 = this.getContext();
      this.elevationOverlayProvider = new ElevationOverlayProvider(var1);
      TypedArray var5 = ThemeEnforcement.obtainStyledAttributes(var1, var2, R.styleable.SwitchMaterial, var3, var4);
      this.useMaterialThemeColors = var5.getBoolean(R.styleable.SwitchMaterial_useMaterialThemeColors, false);
      var5.recycle();
   }

   private ColorStateList getMaterialThemeColorsThumbTintList() {
      if (this.materialThemeColorsThumbTintList == null) {
         int var5 = MaterialColors.getColor(this, R.attr.colorSurface);
         int var3 = MaterialColors.getColor(this, R.attr.colorControlActivated);
         float var2 = this.getResources().getDimension(R.dimen.mtrl_switch_thumb_elevation);
         float var1 = var2;
         if (this.elevationOverlayProvider.isThemeElevationOverlayEnabled()) {
            var1 = var2 + ViewUtils.getParentAbsoluteElevation(this);
         }

         int var4 = this.elevationOverlayProvider.compositeOverlayIfNeeded(var5, var1);
         int[][] var7 = ENABLED_CHECKED_STATES;
         int[] var6 = new int[var7.length];
         var6[0] = MaterialColors.layer(var5, var3, 1.0F);
         var6[1] = var4;
         var6[2] = MaterialColors.layer(var5, var3, 0.38F);
         var6[3] = var4;
         this.materialThemeColorsThumbTintList = new ColorStateList(var7, var6);
      }

      return this.materialThemeColorsThumbTintList;
   }

   private ColorStateList getMaterialThemeColorsTrackTintList() {
      if (this.materialThemeColorsTrackTintList == null) {
         int[][] var5 = ENABLED_CHECKED_STATES;
         int[] var4 = new int[var5.length];
         int var1 = MaterialColors.getColor(this, R.attr.colorSurface);
         int var2 = MaterialColors.getColor(this, R.attr.colorControlActivated);
         int var3 = MaterialColors.getColor(this, R.attr.colorOnSurface);
         var4[0] = MaterialColors.layer(var1, var2, 0.54F);
         var4[1] = MaterialColors.layer(var1, var3, 0.32F);
         var4[2] = MaterialColors.layer(var1, var2, 0.12F);
         var4[3] = MaterialColors.layer(var1, var3, 0.12F);
         this.materialThemeColorsTrackTintList = new ColorStateList(var5, var4);
      }

      return this.materialThemeColorsTrackTintList;
   }

   public boolean isUseMaterialThemeColors() {
      return this.useMaterialThemeColors;
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      if (this.useMaterialThemeColors && this.getThumbTintList() == null) {
         this.setThumbTintList(this.getMaterialThemeColorsThumbTintList());
      }

      if (this.useMaterialThemeColors && this.getTrackTintList() == null) {
         this.setTrackTintList(this.getMaterialThemeColorsTrackTintList());
      }

   }

   public void setUseMaterialThemeColors(boolean var1) {
      this.useMaterialThemeColors = var1;
      if (var1) {
         this.setThumbTintList(this.getMaterialThemeColorsThumbTintList());
         this.setTrackTintList(this.getMaterialThemeColorsTrackTintList());
      } else {
         this.setThumbTintList((ColorStateList)null);
         this.setTrackTintList((ColorStateList)null);
      }

   }
}
