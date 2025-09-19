package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

public class MaterialToolbar extends Toolbar {
   private static final int DEF_STYLE_RES;
   private Integer navigationIconTint;

   static {
      DEF_STYLE_RES = R.style.Widget_MaterialComponents_Toolbar;
   }

   public MaterialToolbar(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public MaterialToolbar(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.toolbarStyle);
   }

   public MaterialToolbar(Context var1, AttributeSet var2, int var3) {
      int var4 = DEF_STYLE_RES;
      super(MaterialThemeOverlay.wrap(var1, var2, var3, var4), var2, var3);
      var1 = this.getContext();
      TypedArray var5 = ThemeEnforcement.obtainStyledAttributes(var1, var2, R.styleable.MaterialToolbar, var3, var4);
      if (var5.hasValue(R.styleable.MaterialToolbar_navigationIconTint)) {
         this.setNavigationIconTint(var5.getColor(R.styleable.MaterialToolbar_navigationIconTint, -1));
      }

      var5.recycle();
      this.initBackground(var1);
   }

   private void initBackground(Context var1) {
      Drawable var3 = this.getBackground();
      if (var3 == null || var3 instanceof ColorDrawable) {
         MaterialShapeDrawable var4 = new MaterialShapeDrawable();
         int var2;
         if (var3 != null) {
            var2 = ((ColorDrawable)var3).getColor();
         } else {
            var2 = 0;
         }

         var4.setFillColor(ColorStateList.valueOf(var2));
         var4.initializeElevationOverlay(var1);
         var4.setElevation(ViewCompat.getElevation(this));
         ViewCompat.setBackground(this, var4);
      }
   }

   private Drawable maybeTintNavigationIcon(Drawable var1) {
      Drawable var2 = var1;
      if (var1 != null) {
         var2 = var1;
         if (this.navigationIconTint != null) {
            var2 = DrawableCompat.wrap(var1);
            DrawableCompat.setTint(var2, this.navigationIconTint);
         }
      }

      return var2;
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      MaterialShapeUtils.setParentAbsoluteElevation(this);
   }

   public void setElevation(float var1) {
      super.setElevation(var1);
      MaterialShapeUtils.setElevation(this, var1);
   }

   public void setNavigationIcon(Drawable var1) {
      super.setNavigationIcon(this.maybeTintNavigationIcon(var1));
   }

   public void setNavigationIconTint(int var1) {
      this.navigationIconTint = var1;
      Drawable var2 = this.getNavigationIcon();
      if (var2 != null) {
         this.setNavigationIcon(var2);
      }

   }
}
