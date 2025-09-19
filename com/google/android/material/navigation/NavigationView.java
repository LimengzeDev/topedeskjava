package com.google.android.material.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.View.MeasureSpec;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R;
import com.google.android.material.internal.ContextUtils;
import com.google.android.material.internal.NavigationMenu;
import com.google.android.material.internal.NavigationMenuPresenter;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

public class NavigationView extends ScrimInsetsFrameLayout {
   private static final int[] CHECKED_STATE_SET = new int[]{16842912};
   private static final int DEF_STYLE_RES;
   private static final int[] DISABLED_STATE_SET = new int[]{-16842910};
   private static final int PRESENTER_NAVIGATION_VIEW_ID = 1;
   OnNavigationItemSelectedListener listener;
   private final int maxWidth;
   private final NavigationMenu menu;
   private MenuInflater menuInflater;
   private ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
   private final NavigationMenuPresenter presenter;
   private final int[] tmpLocation;

   static {
      DEF_STYLE_RES = R.style.Widget_Design_NavigationView;
   }

   public NavigationView(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public NavigationView(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.navigationViewStyle);
   }

   public NavigationView(Context var1, AttributeSet var2, int var3) {
      int var4 = DEF_STYLE_RES;
      super(MaterialThemeOverlay.wrap(var1, var2, var3, var4), var2, var3);
      NavigationMenuPresenter var10 = new NavigationMenuPresenter();
      this.presenter = var10;
      this.tmpLocation = new int[2];
      Context var9 = this.getContext();
      NavigationMenu var11 = new NavigationMenu(var9);
      this.menu = var11;
      TintTypedArray var8 = ThemeEnforcement.obtainTintedStyledAttributes(var9, var2, R.styleable.NavigationView, var3, var4);
      if (var8.hasValue(R.styleable.NavigationView_android_background)) {
         ViewCompat.setBackground(this, var8.getDrawable(R.styleable.NavigationView_android_background));
      }

      Drawable var12;
      if (this.getBackground() == null || this.getBackground() instanceof ColorDrawable) {
         ShapeAppearanceModel var14 = ShapeAppearanceModel.builder(var9, var2, var3, var4).build();
         var12 = this.getBackground();
         MaterialShapeDrawable var15 = new MaterialShapeDrawable(var14);
         if (var12 instanceof ColorDrawable) {
            var15.setFillColor(ColorStateList.valueOf(((ColorDrawable)var12).getColor()));
         }

         var15.initializeElevationOverlay(var9);
         ViewCompat.setBackground(this, var15);
      }

      if (var8.hasValue(R.styleable.NavigationView_elevation)) {
         this.setElevation((float)var8.getDimensionPixelSize(R.styleable.NavigationView_elevation, 0));
      }

      this.setFitsSystemWindows(var8.getBoolean(R.styleable.NavigationView_android_fitsSystemWindows, false));
      this.maxWidth = var8.getDimensionPixelSize(R.styleable.NavigationView_android_maxWidth, 0);
      ColorStateList var16;
      if (var8.hasValue(R.styleable.NavigationView_itemIconTint)) {
         var16 = var8.getColorStateList(R.styleable.NavigationView_itemIconTint);
      } else {
         var16 = this.createDefaultColorStateList(16842808);
      }

      boolean var17;
      if (var8.hasValue(R.styleable.NavigationView_itemTextAppearance)) {
         var4 = var8.getResourceId(R.styleable.NavigationView_itemTextAppearance, 0);
         var17 = true;
      } else {
         var4 = 0;
         var17 = false;
      }

      if (var8.hasValue(R.styleable.NavigationView_itemIconSize)) {
         this.setItemIconSize(var8.getDimensionPixelSize(R.styleable.NavigationView_itemIconSize, 0));
      }

      ColorStateList var13 = null;
      if (var8.hasValue(R.styleable.NavigationView_itemTextColor)) {
         var13 = var8.getColorStateList(R.styleable.NavigationView_itemTextColor);
      }

      ColorStateList var6 = var13;
      if (!var17) {
         var6 = var13;
         if (var13 == null) {
            var6 = this.createDefaultColorStateList(16842806);
         }
      }

      Drawable var7 = var8.getDrawable(R.styleable.NavigationView_itemBackground);
      var12 = var7;
      if (var7 == null) {
         var12 = var7;
         if (this.hasShapeAppearance(var8)) {
            var12 = this.createDefaultItemBackground(var8);
         }
      }

      if (var8.hasValue(R.styleable.NavigationView_itemHorizontalPadding)) {
         var10.setItemHorizontalPadding(var8.getDimensionPixelSize(R.styleable.NavigationView_itemHorizontalPadding, 0));
      }

      int var5 = var8.getDimensionPixelSize(R.styleable.NavigationView_itemIconPadding, 0);
      this.setItemMaxLines(var8.getInt(R.styleable.NavigationView_itemMaxLines, 1));
      var11.setCallback(new MenuBuilder.Callback(this) {
         final NavigationView this$0;

         {
            this.this$0 = var1;
         }

         public boolean onMenuItemSelected(MenuBuilder var1, MenuItem var2) {
            boolean var3;
            if (this.this$0.listener != null && this.this$0.listener.onNavigationItemSelected(var2)) {
               var3 = true;
            } else {
               var3 = false;
            }

            return var3;
         }

         public void onMenuModeChange(MenuBuilder var1) {
         }
      });
      var10.setId(1);
      var10.initForMenu(var9, var11);
      var10.setItemIconTintList(var16);
      var10.setOverScrollMode(this.getOverScrollMode());
      if (var17) {
         var10.setItemTextAppearance(var4);
      }

      var10.setItemTextColor(var6);
      var10.setItemBackground(var12);
      var10.setItemIconPadding(var5);
      var11.addMenuPresenter(var10);
      this.addView((View)var10.getMenuView(this));
      if (var8.hasValue(R.styleable.NavigationView_menu)) {
         this.inflateMenu(var8.getResourceId(R.styleable.NavigationView_menu, 0));
      }

      if (var8.hasValue(R.styleable.NavigationView_headerLayout)) {
         this.inflateHeaderView(var8.getResourceId(R.styleable.NavigationView_headerLayout, 0));
      }

      var8.recycle();
      this.setupInsetScrimsListener();
   }

   private ColorStateList createDefaultColorStateList(int var1) {
      TypedValue var5 = new TypedValue();
      if (!this.getContext().getTheme().resolveAttribute(var1, var5, true)) {
         return null;
      } else {
         ColorStateList var4 = AppCompatResources.getColorStateList(this.getContext(), var5.resourceId);
         if (!this.getContext().getTheme().resolveAttribute(androidx.appcompat.R.attr.colorPrimary, var5, true)) {
            return null;
         } else {
            var1 = var5.data;
            int var2 = var4.getDefaultColor();
            int[] var6 = DISABLED_STATE_SET;
            int[] var7 = CHECKED_STATE_SET;
            int[] var8 = EMPTY_STATE_SET;
            int var3 = var4.getColorForState(var6, var2);
            return new ColorStateList(new int[][]{var6, var7, var8}, new int[]{var3, var1, var2});
         }
      }
   }

   private final Drawable createDefaultItemBackground(TintTypedArray var1) {
      int var2 = var1.getResourceId(R.styleable.NavigationView_itemShapeAppearance, 0);
      int var3 = var1.getResourceId(R.styleable.NavigationView_itemShapeAppearanceOverlay, 0);
      MaterialShapeDrawable var4 = new MaterialShapeDrawable(ShapeAppearanceModel.builder(this.getContext(), var2, var3).build());
      var4.setFillColor(MaterialResources.getColorStateList(this.getContext(), var1, R.styleable.NavigationView_itemShapeFillColor));
      return new InsetDrawable(var4, var1.getDimensionPixelSize(R.styleable.NavigationView_itemShapeInsetStart, 0), var1.getDimensionPixelSize(R.styleable.NavigationView_itemShapeInsetTop, 0), var1.getDimensionPixelSize(R.styleable.NavigationView_itemShapeInsetEnd, 0), var1.getDimensionPixelSize(R.styleable.NavigationView_itemShapeInsetBottom, 0));
   }

   private MenuInflater getMenuInflater() {
      if (this.menuInflater == null) {
         this.menuInflater = new SupportMenuInflater(this.getContext());
      }

      return this.menuInflater;
   }

   private boolean hasShapeAppearance(TintTypedArray var1) {
      boolean var2;
      if (!var1.hasValue(R.styleable.NavigationView_itemShapeAppearance) && !var1.hasValue(R.styleable.NavigationView_itemShapeAppearanceOverlay)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private void setupInsetScrimsListener() {
      this.onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener(this) {
         final NavigationView this$0;

         {
            this.this$0 = var1;
         }

         public void onGlobalLayout() {
            NavigationView var5 = this.this$0;
            var5.getLocationOnScreen(var5.tmpLocation);
            int[] var6 = this.this$0.tmpLocation;
            boolean var4 = true;
            boolean var3;
            if (var6[1] == 0) {
               var3 = true;
            } else {
               var3 = false;
            }

            this.this$0.presenter.setBehindStatusBar(var3);
            this.this$0.setDrawTopInsetForeground(var3);
            Activity var7 = ContextUtils.getActivity(this.this$0.getContext());
            if (var7 != null && VERSION.SDK_INT >= 21) {
               boolean var1;
               if (var7.findViewById(16908290).getHeight() == this.this$0.getHeight()) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               boolean var2;
               if (Color.alpha(var7.getWindow().getNavigationBarColor()) != 0) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               var5 = this.this$0;
               if (var1 && var2) {
                  var3 = var4;
               } else {
                  var3 = false;
               }

               var5.setDrawBottomInsetForeground(var3);
            }

         }
      };
      this.getViewTreeObserver().addOnGlobalLayoutListener(this.onGlobalLayoutListener);
   }

   public void addHeaderView(View var1) {
      this.presenter.addHeaderView(var1);
   }

   public MenuItem getCheckedItem() {
      return this.presenter.getCheckedItem();
   }

   public int getHeaderCount() {
      return this.presenter.getHeaderCount();
   }

   public View getHeaderView(int var1) {
      return this.presenter.getHeaderView(var1);
   }

   public Drawable getItemBackground() {
      return this.presenter.getItemBackground();
   }

   public int getItemHorizontalPadding() {
      return this.presenter.getItemHorizontalPadding();
   }

   public int getItemIconPadding() {
      return this.presenter.getItemIconPadding();
   }

   public ColorStateList getItemIconTintList() {
      return this.presenter.getItemTintList();
   }

   public int getItemMaxLines() {
      return this.presenter.getItemMaxLines();
   }

   public ColorStateList getItemTextColor() {
      return this.presenter.getItemTextColor();
   }

   public Menu getMenu() {
      return this.menu;
   }

   public View inflateHeaderView(int var1) {
      return this.presenter.inflateHeaderView(var1);
   }

   public void inflateMenu(int var1) {
      this.presenter.setUpdateSuspended(true);
      this.getMenuInflater().inflate(var1, this.menu);
      this.presenter.setUpdateSuspended(false);
      this.presenter.updateMenuView(false);
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      MaterialShapeUtils.setParentAbsoluteElevation(this);
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      if (VERSION.SDK_INT < 16) {
         this.getViewTreeObserver().removeGlobalOnLayoutListener(this.onGlobalLayoutListener);
      } else {
         this.getViewTreeObserver().removeOnGlobalLayoutListener(this.onGlobalLayoutListener);
      }

   }

   protected void onInsetsChanged(WindowInsetsCompat var1) {
      this.presenter.dispatchApplyWindowInsets(var1);
   }

   protected void onMeasure(int var1, int var2) {
      int var3 = MeasureSpec.getMode(var1);
      if (var3 != Integer.MIN_VALUE) {
         if (var3 == 0) {
            var1 = MeasureSpec.makeMeasureSpec(this.maxWidth, 1073741824);
         }
      } else {
         var1 = MeasureSpec.makeMeasureSpec(Math.min(MeasureSpec.getSize(var1), this.maxWidth), 1073741824);
      }

      super.onMeasure(var1, var2);
   }

   protected void onRestoreInstanceState(Parcelable var1) {
      if (!(var1 instanceof SavedState)) {
         super.onRestoreInstanceState(var1);
      } else {
         SavedState var2 = (SavedState)var1;
         super.onRestoreInstanceState(var2.getSuperState());
         this.menu.restorePresenterStates(var2.menuState);
      }
   }

   protected Parcelable onSaveInstanceState() {
      SavedState var1 = new SavedState(super.onSaveInstanceState());
      var1.menuState = new Bundle();
      this.menu.savePresenterStates(var1.menuState);
      return var1;
   }

   public void removeHeaderView(View var1) {
      this.presenter.removeHeaderView(var1);
   }

   public void setCheckedItem(int var1) {
      MenuItem var2 = this.menu.findItem(var1);
      if (var2 != null) {
         this.presenter.setCheckedItem((MenuItemImpl)var2);
      }

   }

   public void setCheckedItem(MenuItem var1) {
      var1 = this.menu.findItem(var1.getItemId());
      if (var1 != null) {
         this.presenter.setCheckedItem((MenuItemImpl)var1);
      } else {
         throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
      }
   }

   public void setElevation(float var1) {
      if (VERSION.SDK_INT >= 21) {
         super.setElevation(var1);
      }

      MaterialShapeUtils.setElevation(this, var1);
   }

   public void setItemBackground(Drawable var1) {
      this.presenter.setItemBackground(var1);
   }

   public void setItemBackgroundResource(int var1) {
      this.setItemBackground(ContextCompat.getDrawable(this.getContext(), var1));
   }

   public void setItemHorizontalPadding(int var1) {
      this.presenter.setItemHorizontalPadding(var1);
   }

   public void setItemHorizontalPaddingResource(int var1) {
      this.presenter.setItemHorizontalPadding(this.getResources().getDimensionPixelSize(var1));
   }

   public void setItemIconPadding(int var1) {
      this.presenter.setItemIconPadding(var1);
   }

   public void setItemIconPaddingResource(int var1) {
      this.presenter.setItemIconPadding(this.getResources().getDimensionPixelSize(var1));
   }

   public void setItemIconSize(int var1) {
      this.presenter.setItemIconSize(var1);
   }

   public void setItemIconTintList(ColorStateList var1) {
      this.presenter.setItemIconTintList(var1);
   }

   public void setItemMaxLines(int var1) {
      this.presenter.setItemMaxLines(var1);
   }

   public void setItemTextAppearance(int var1) {
      this.presenter.setItemTextAppearance(var1);
   }

   public void setItemTextColor(ColorStateList var1) {
      this.presenter.setItemTextColor(var1);
   }

   public void setNavigationItemSelectedListener(OnNavigationItemSelectedListener var1) {
      this.listener = var1;
   }

   public void setOverScrollMode(int var1) {
      super.setOverScrollMode(var1);
      NavigationMenuPresenter var2 = this.presenter;
      if (var2 != null) {
         var2.setOverScrollMode(var1);
      }

   }

   public interface OnNavigationItemSelectedListener {
      boolean onNavigationItemSelected(MenuItem var1);
   }

   public static class SavedState extends AbsSavedState {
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
      public Bundle menuState;

      public SavedState(Parcel var1, ClassLoader var2) {
         super(var1, var2);
         this.menuState = var1.readBundle(var2);
      }

      public SavedState(Parcelable var1) {
         super(var1);
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeBundle(this.menuState);
      }
   }
}
