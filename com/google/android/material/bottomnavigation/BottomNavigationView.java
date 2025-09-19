package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

public class BottomNavigationView extends FrameLayout {
   private static final int DEF_STYLE_RES;
   private static final int MENU_PRESENTER_ID = 1;
   private ColorStateList itemRippleColor;
   private final MenuBuilder menu;
   private MenuInflater menuInflater;
   final BottomNavigationMenuView menuView;
   private final BottomNavigationPresenter presenter;
   private OnNavigationItemReselectedListener reselectedListener;
   private OnNavigationItemSelectedListener selectedListener;

   static {
      DEF_STYLE_RES = R.style.Widget_Design_BottomNavigationView;
   }

   public BottomNavigationView(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public BottomNavigationView(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.bottomNavigationStyle);
   }

   public BottomNavigationView(Context var1, AttributeSet var2, int var3) {
      super(MaterialThemeOverlay.wrap(var1, var2, var3, DEF_STYLE_RES), var2, var3);
      BottomNavigationPresenter var7 = new BottomNavigationPresenter();
      this.presenter = var7;
      Context var4 = this.getContext();
      BottomNavigationMenu var5 = new BottomNavigationMenu(var4);
      this.menu = var5;
      BottomNavigationMenuView var6 = new BottomNavigationMenuView(var4);
      this.menuView = var6;
      FrameLayout.LayoutParams var8 = new FrameLayout.LayoutParams(-2, -2);
      var8.gravity = 17;
      var6.setLayoutParams(var8);
      var7.setBottomNavigationMenuView(var6);
      var7.setId(1);
      var6.setPresenter(var7);
      var5.addMenuPresenter(var7);
      var7.initForMenu(this.getContext(), var5);
      TintTypedArray var10 = ThemeEnforcement.obtainTintedStyledAttributes(var4, var2, R.styleable.BottomNavigationView, var3, R.style.Widget_Design_BottomNavigationView, R.styleable.BottomNavigationView_itemTextAppearanceInactive, R.styleable.BottomNavigationView_itemTextAppearanceActive);
      if (var10.hasValue(R.styleable.BottomNavigationView_itemIconTint)) {
         var6.setIconTintList(var10.getColorStateList(R.styleable.BottomNavigationView_itemIconTint));
      } else {
         var6.setIconTintList(var6.createDefaultColorStateList(16842808));
      }

      this.setItemIconSize(var10.getDimensionPixelSize(R.styleable.BottomNavigationView_itemIconSize, this.getResources().getDimensionPixelSize(R.dimen.design_bottom_navigation_icon_size)));
      if (var10.hasValue(R.styleable.BottomNavigationView_itemTextAppearanceInactive)) {
         this.setItemTextAppearanceInactive(var10.getResourceId(R.styleable.BottomNavigationView_itemTextAppearanceInactive, 0));
      }

      if (var10.hasValue(R.styleable.BottomNavigationView_itemTextAppearanceActive)) {
         this.setItemTextAppearanceActive(var10.getResourceId(R.styleable.BottomNavigationView_itemTextAppearanceActive, 0));
      }

      if (var10.hasValue(R.styleable.BottomNavigationView_itemTextColor)) {
         this.setItemTextColor(var10.getColorStateList(R.styleable.BottomNavigationView_itemTextColor));
      }

      if (this.getBackground() == null || this.getBackground() instanceof ColorDrawable) {
         ViewCompat.setBackground(this, this.createMaterialShapeDrawableBackground(var4));
      }

      if (var10.hasValue(R.styleable.BottomNavigationView_elevation)) {
         this.setElevation((float)var10.getDimensionPixelSize(R.styleable.BottomNavigationView_elevation, 0));
      }

      ColorStateList var9 = MaterialResources.getColorStateList(var4, var10, R.styleable.BottomNavigationView_backgroundTint);
      DrawableCompat.setTintList(this.getBackground().mutate(), var9);
      this.setLabelVisibilityMode(var10.getInteger(R.styleable.BottomNavigationView_labelVisibilityMode, -1));
      this.setItemHorizontalTranslationEnabled(var10.getBoolean(R.styleable.BottomNavigationView_itemHorizontalTranslationEnabled, true));
      var3 = var10.getResourceId(R.styleable.BottomNavigationView_itemBackground, 0);
      if (var3 != 0) {
         var6.setItemBackgroundRes(var3);
      } else {
         this.setItemRippleColor(MaterialResources.getColorStateList(var4, var10, R.styleable.BottomNavigationView_itemRippleColor));
      }

      if (var10.hasValue(R.styleable.BottomNavigationView_menu)) {
         this.inflateMenu(var10.getResourceId(R.styleable.BottomNavigationView_menu, 0));
      }

      var10.recycle();
      this.addView(var6, var8);
      if (this.shouldDrawCompatibilityTopDivider()) {
         this.addCompatibilityTopDivider(var4);
      }

      var5.setCallback(new MenuBuilder.Callback(this) {
         final BottomNavigationView this$0;

         {
            this.this$0 = var1;
         }

         public boolean onMenuItemSelected(MenuBuilder var1, MenuItem var2) {
            OnNavigationItemReselectedListener var4 = this.this$0.reselectedListener;
            boolean var3 = true;
            if (var4 != null && var2.getItemId() == this.this$0.getSelectedItemId()) {
               this.this$0.reselectedListener.onNavigationItemReselected(var2);
               return true;
            } else {
               if (this.this$0.selectedListener == null || this.this$0.selectedListener.onNavigationItemSelected(var2)) {
                  var3 = false;
               }

               return var3;
            }
         }

         public void onMenuModeChange(MenuBuilder var1) {
         }
      });
      this.applyWindowInsets();
   }

   private void addCompatibilityTopDivider(Context var1) {
      View var2 = new View(var1);
      var2.setBackgroundColor(ContextCompat.getColor(var1, R.color.design_bottom_navigation_shadow_color));
      var2.setLayoutParams(new FrameLayout.LayoutParams(-1, this.getResources().getDimensionPixelSize(R.dimen.design_bottom_navigation_shadow_height)));
      this.addView(var2);
   }

   private void applyWindowInsets() {
      ViewUtils.doOnApplyWindowInsets(this, new ViewUtils.OnApplyWindowInsetsListener(this) {
         final BottomNavigationView this$0;

         {
            this.this$0 = var1;
         }

         public WindowInsetsCompat onApplyWindowInsets(View var1, WindowInsetsCompat var2, ViewUtils.RelativePadding var3) {
            var3.bottom += var2.getSystemWindowInsetBottom();
            int var5 = ViewCompat.getLayoutDirection(var1);
            boolean var4 = true;
            if (var5 != 1) {
               var4 = false;
            }

            int var6 = var2.getSystemWindowInsetLeft();
            var5 = var2.getSystemWindowInsetRight();
            int var8 = var3.start;
            int var7;
            if (var4) {
               var7 = var5;
            } else {
               var7 = var6;
            }

            var3.start = var8 + var7;
            var7 = var3.end;
            if (var4) {
               var5 = var6;
            }

            var3.end = var7 + var5;
            var3.applyToView(var1);
            return var2;
         }
      });
   }

   private MaterialShapeDrawable createMaterialShapeDrawableBackground(Context var1) {
      MaterialShapeDrawable var3 = new MaterialShapeDrawable();
      Drawable var2 = this.getBackground();
      if (var2 instanceof ColorDrawable) {
         var3.setFillColor(ColorStateList.valueOf(((ColorDrawable)var2).getColor()));
      }

      var3.initializeElevationOverlay(var1);
      return var3;
   }

   private MenuInflater getMenuInflater() {
      if (this.menuInflater == null) {
         this.menuInflater = new SupportMenuInflater(this.getContext());
      }

      return this.menuInflater;
   }

   private boolean shouldDrawCompatibilityTopDivider() {
      boolean var1;
      if (VERSION.SDK_INT < 21 && !(this.getBackground() instanceof MaterialShapeDrawable)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public BadgeDrawable getBadge(int var1) {
      return this.menuView.getBadge(var1);
   }

   public Drawable getItemBackground() {
      return this.menuView.getItemBackground();
   }

   @Deprecated
   public int getItemBackgroundResource() {
      return this.menuView.getItemBackgroundRes();
   }

   public int getItemIconSize() {
      return this.menuView.getItemIconSize();
   }

   public ColorStateList getItemIconTintList() {
      return this.menuView.getIconTintList();
   }

   public ColorStateList getItemRippleColor() {
      return this.itemRippleColor;
   }

   public int getItemTextAppearanceActive() {
      return this.menuView.getItemTextAppearanceActive();
   }

   public int getItemTextAppearanceInactive() {
      return this.menuView.getItemTextAppearanceInactive();
   }

   public ColorStateList getItemTextColor() {
      return this.menuView.getItemTextColor();
   }

   public int getLabelVisibilityMode() {
      return this.menuView.getLabelVisibilityMode();
   }

   public int getMaxItemCount() {
      return 5;
   }

   public Menu getMenu() {
      return this.menu;
   }

   public BadgeDrawable getOrCreateBadge(int var1) {
      return this.menuView.getOrCreateBadge(var1);
   }

   public int getSelectedItemId() {
      return this.menuView.getSelectedItemId();
   }

   public void inflateMenu(int var1) {
      this.presenter.setUpdateSuspended(true);
      this.getMenuInflater().inflate(var1, this.menu);
      this.presenter.setUpdateSuspended(false);
      this.presenter.updateMenuView(true);
   }

   public boolean isItemHorizontalTranslationEnabled() {
      return this.menuView.isItemHorizontalTranslationEnabled();
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      MaterialShapeUtils.setParentAbsoluteElevation(this);
   }

   protected void onRestoreInstanceState(Parcelable var1) {
      if (!(var1 instanceof SavedState)) {
         super.onRestoreInstanceState(var1);
      } else {
         SavedState var2 = (SavedState)var1;
         super.onRestoreInstanceState(var2.getSuperState());
         this.menu.restorePresenterStates(var2.menuPresenterState);
      }
   }

   protected Parcelable onSaveInstanceState() {
      SavedState var1 = new SavedState(super.onSaveInstanceState());
      var1.menuPresenterState = new Bundle();
      this.menu.savePresenterStates(var1.menuPresenterState);
      return var1;
   }

   public void removeBadge(int var1) {
      this.menuView.removeBadge(var1);
   }

   public void setElevation(float var1) {
      if (VERSION.SDK_INT >= 21) {
         super.setElevation(var1);
      }

      MaterialShapeUtils.setElevation(this, var1);
   }

   public void setItemBackground(Drawable var1) {
      this.menuView.setItemBackground(var1);
      this.itemRippleColor = null;
   }

   public void setItemBackgroundResource(int var1) {
      this.menuView.setItemBackgroundRes(var1);
      this.itemRippleColor = null;
   }

   public void setItemHorizontalTranslationEnabled(boolean var1) {
      if (this.menuView.isItemHorizontalTranslationEnabled() != var1) {
         this.menuView.setItemHorizontalTranslationEnabled(var1);
         this.presenter.updateMenuView(false);
      }

   }

   public void setItemIconSize(int var1) {
      this.menuView.setItemIconSize(var1);
   }

   public void setItemIconSizeRes(int var1) {
      this.setItemIconSize(this.getResources().getDimensionPixelSize(var1));
   }

   public void setItemIconTintList(ColorStateList var1) {
      this.menuView.setIconTintList(var1);
   }

   public void setItemOnTouchListener(int var1, View.OnTouchListener var2) {
      this.menuView.setItemOnTouchListener(var1, var2);
   }

   public void setItemRippleColor(ColorStateList var1) {
      if (this.itemRippleColor == var1) {
         if (var1 == null && this.menuView.getItemBackground() != null) {
            this.menuView.setItemBackground((Drawable)null);
         }

      } else {
         this.itemRippleColor = var1;
         if (var1 == null) {
            this.menuView.setItemBackground((Drawable)null);
         } else {
            var1 = RippleUtils.convertToRippleDrawableColor(var1);
            if (VERSION.SDK_INT >= 21) {
               this.menuView.setItemBackground(new RippleDrawable(var1, (Drawable)null, (Drawable)null));
            } else {
               GradientDrawable var2 = new GradientDrawable();
               var2.setCornerRadius(1.0E-5F);
               Drawable var3 = DrawableCompat.wrap(var2);
               DrawableCompat.setTintList(var3, var1);
               this.menuView.setItemBackground(var3);
            }
         }

      }
   }

   public void setItemTextAppearanceActive(int var1) {
      this.menuView.setItemTextAppearanceActive(var1);
   }

   public void setItemTextAppearanceInactive(int var1) {
      this.menuView.setItemTextAppearanceInactive(var1);
   }

   public void setItemTextColor(ColorStateList var1) {
      this.menuView.setItemTextColor(var1);
   }

   public void setLabelVisibilityMode(int var1) {
      if (this.menuView.getLabelVisibilityMode() != var1) {
         this.menuView.setLabelVisibilityMode(var1);
         this.presenter.updateMenuView(false);
      }

   }

   public void setOnNavigationItemReselectedListener(OnNavigationItemReselectedListener var1) {
      this.reselectedListener = var1;
   }

   public void setOnNavigationItemSelectedListener(OnNavigationItemSelectedListener var1) {
      this.selectedListener = var1;
   }

   public void setSelectedItemId(int var1) {
      MenuItem var2 = this.menu.findItem(var1);
      if (var2 != null && !this.menu.performItemAction(var2, this.presenter, 0)) {
         var2.setChecked(true);
      }

   }

   public interface OnNavigationItemReselectedListener {
      void onNavigationItemReselected(MenuItem var1);
   }

   public interface OnNavigationItemSelectedListener {
      boolean onNavigationItemSelected(MenuItem var1);
   }

   static class SavedState extends AbsSavedState {
      public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() {
         public SavedState createFromParcel(Parcel var1) {
            return new SavedState(var1, (ClassLoader)null);
         }

         public SavedState createFromParcel(Parcel var1, ClassLoader var2) {
            return new SavedState(var1, var2);
         }

         public SavedState[] newArray(int var1) {
            return new SavedState[var1];
         }
      };
      Bundle menuPresenterState;

      public SavedState(Parcel var1, ClassLoader var2) {
         super(var1, var2);
         ClassLoader var3 = var2;
         if (var2 == null) {
            var3 = this.getClass().getClassLoader();
         }

         this.readFromParcel(var1, var3);
      }

      public SavedState(Parcelable var1) {
         super(var1);
      }

      private void readFromParcel(Parcel var1, ClassLoader var2) {
         this.menuPresenterState = var1.readBundle(var2);
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeBundle(this.menuPresenterState);
      }
   }
}
