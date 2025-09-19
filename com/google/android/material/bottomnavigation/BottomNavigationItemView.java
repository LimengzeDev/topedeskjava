package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.R;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.badge.BadgeUtils;

public class BottomNavigationItemView extends FrameLayout implements MenuView.ItemView {
   private static final int[] CHECKED_STATE_SET = new int[]{16842912};
   public static final int INVALID_ITEM_POSITION = -1;
   private BadgeDrawable badgeDrawable;
   private final int defaultMargin;
   private ImageView icon;
   private ColorStateList iconTint;
   private boolean isShifting;
   private MenuItemImpl itemData;
   private int itemPosition;
   private final ViewGroup labelGroup;
   private int labelVisibilityMode;
   private final TextView largeLabel;
   private Drawable originalIconDrawable;
   private float scaleDownFactor;
   private float scaleUpFactor;
   private float shiftAmount;
   private final TextView smallLabel;
   private Drawable wrappedIconDrawable;

   public BottomNavigationItemView(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public BottomNavigationItemView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public BottomNavigationItemView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.itemPosition = -1;
      Resources var7 = this.getResources();
      LayoutInflater.from(var1).inflate(R.layout.design_bottom_navigation_item, this, true);
      this.setBackgroundResource(R.drawable.design_bottom_navigation_item_background);
      this.defaultMargin = var7.getDimensionPixelSize(R.dimen.design_bottom_navigation_margin);
      this.icon = (ImageView)this.findViewById(R.id.icon);
      ViewGroup var4 = (ViewGroup)this.findViewById(R.id.labelGroup);
      this.labelGroup = var4;
      TextView var5 = (TextView)this.findViewById(R.id.smallLabel);
      this.smallLabel = var5;
      TextView var8 = (TextView)this.findViewById(R.id.largeLabel);
      this.largeLabel = var8;
      var4.setTag(R.id.mtrl_view_tag_bottom_padding, var4.getPaddingBottom());
      ViewCompat.setImportantForAccessibility(var5, 2);
      ViewCompat.setImportantForAccessibility(var8, 2);
      this.setFocusable(true);
      this.calculateTextScaleFactors(var5.getTextSize(), var8.getTextSize());
      ImageView var6 = this.icon;
      if (var6 != null) {
         var6.addOnLayoutChangeListener(new View.OnLayoutChangeListener(this) {
            final BottomNavigationItemView this$0;

            {
               this.this$0 = var1;
            }

            public void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
               if (this.this$0.icon.getVisibility() == 0) {
                  BottomNavigationItemView var10 = this.this$0;
                  var10.tryUpdateBadgeBounds(var10.icon);
               }

            }
         });
      }

   }

   private void calculateTextScaleFactors(float var1, float var2) {
      this.shiftAmount = var1 - var2;
      this.scaleUpFactor = var2 * 1.0F / var1;
      this.scaleDownFactor = var1 * 1.0F / var2;
   }

   private FrameLayout getCustomParentForBadge(View var1) {
      ImageView var4 = this.icon;
      Object var3 = null;
      FrameLayout var2 = (FrameLayout)var3;
      if (var1 == var4) {
         var2 = (FrameLayout)var3;
         if (BadgeUtils.USE_COMPAT_PARENT) {
            var2 = (FrameLayout)this.icon.getParent();
         }
      }

      return var2;
   }

   private int getItemVisiblePosition() {
      ViewGroup var5 = (ViewGroup)this.getParent();
      int var4 = var5.indexOfChild(this);
      int var3 = 0;

      int var1;
      int var2;
      for(var2 = 0; var3 < var4; var2 = var1) {
         View var6 = var5.getChildAt(var3);
         var1 = var2;
         if (var6 instanceof BottomNavigationItemView) {
            var1 = var2;
            if (var6.getVisibility() == 0) {
               var1 = var2 + 1;
            }
         }

         ++var3;
      }

      return var2;
   }

   private boolean hasBadge() {
      boolean var1;
      if (this.badgeDrawable != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static void setViewLayoutParams(View var0, int var1, int var2) {
      FrameLayout.LayoutParams var3 = (FrameLayout.LayoutParams)var0.getLayoutParams();
      var3.topMargin = var1;
      var3.gravity = var2;
      var0.setLayoutParams(var3);
   }

   private static void setViewScaleValues(View var0, float var1, float var2, int var3) {
      var0.setScaleX(var1);
      var0.setScaleY(var2);
      var0.setVisibility(var3);
   }

   private void tryAttachBadgeToAnchor(View var1) {
      if (this.hasBadge()) {
         if (var1 != null) {
            this.setClipChildren(false);
            this.setClipToPadding(false);
            BadgeUtils.attachBadgeDrawable(this.badgeDrawable, var1, this.getCustomParentForBadge(var1));
         }

      }
   }

   private void tryRemoveBadgeFromAnchor(View var1) {
      if (this.hasBadge()) {
         if (var1 != null) {
            this.setClipChildren(true);
            this.setClipToPadding(true);
            BadgeUtils.detachBadgeDrawable(this.badgeDrawable, var1);
         }

         this.badgeDrawable = null;
      }
   }

   private void tryUpdateBadgeBounds(View var1) {
      if (this.hasBadge()) {
         BadgeUtils.setBadgeDrawableBounds(this.badgeDrawable, var1, this.getCustomParentForBadge(var1));
      }
   }

   private static void updateViewPaddingBottom(View var0, int var1) {
      var0.setPadding(var0.getPaddingLeft(), var0.getPaddingTop(), var0.getPaddingRight(), var1);
   }

   BadgeDrawable getBadge() {
      return this.badgeDrawable;
   }

   public MenuItemImpl getItemData() {
      return this.itemData;
   }

   public int getItemPosition() {
      return this.itemPosition;
   }

   public void initialize(MenuItemImpl var1, int var2) {
      this.itemData = var1;
      this.setCheckable(var1.isCheckable());
      this.setChecked(var1.isChecked());
      this.setEnabled(var1.isEnabled());
      this.setIcon(var1.getIcon());
      this.setTitle(var1.getTitle());
      this.setId(var1.getItemId());
      if (!TextUtils.isEmpty(var1.getContentDescription())) {
         this.setContentDescription(var1.getContentDescription());
      }

      CharSequence var3;
      if (!TextUtils.isEmpty(var1.getTooltipText())) {
         var3 = var1.getTooltipText();
      } else {
         var3 = var1.getTitle();
      }

      TooltipCompat.setTooltipText(this, var3);
      byte var4;
      if (var1.isVisible()) {
         var4 = 0;
      } else {
         var4 = 8;
      }

      this.setVisibility(var4);
   }

   public int[] onCreateDrawableState(int var1) {
      int[] var2 = super.onCreateDrawableState(var1 + 1);
      MenuItemImpl var3 = this.itemData;
      if (var3 != null && var3.isCheckable() && this.itemData.isChecked()) {
         mergeDrawableStates(var2, CHECKED_STATE_SET);
      }

      return var2;
   }

   public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo var1) {
      super.onInitializeAccessibilityNodeInfo(var1);
      BadgeDrawable var2 = this.badgeDrawable;
      if (var2 != null && var2.isVisible()) {
         CharSequence var5 = this.itemData.getTitle();
         if (!TextUtils.isEmpty(this.itemData.getContentDescription())) {
            var5 = this.itemData.getContentDescription();
         }

         StringBuilder var3 = new StringBuilder();
         var3.append(var5);
         var3.append(", ");
         var3.append(this.badgeDrawable.getContentDescription());
         var1.setContentDescription(var3.toString());
      }

      AccessibilityNodeInfoCompat var4 = AccessibilityNodeInfoCompat.wrap(var1);
      var4.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(0, 1, this.getItemVisiblePosition(), 1, false, this.isSelected()));
      if (this.isSelected()) {
         var4.setClickable(false);
         var4.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
      }

      var4.setRoleDescription(this.getResources().getString(R.string.item_view_role_description));
   }

   public boolean prefersCondensedTitle() {
      return false;
   }

   void removeBadge() {
      this.tryRemoveBadgeFromAnchor(this.icon);
   }

   void setBadge(BadgeDrawable var1) {
      this.badgeDrawable = var1;
      ImageView var2 = this.icon;
      if (var2 != null) {
         this.tryAttachBadgeToAnchor(var2);
      }

   }

   public void setCheckable(boolean var1) {
      this.refreshDrawableState();
   }

   public void setChecked(boolean var1) {
      TextView var4 = this.largeLabel;
      var4.setPivotX((float)(var4.getWidth() / 2));
      var4 = this.largeLabel;
      var4.setPivotY((float)var4.getBaseline());
      var4 = this.smallLabel;
      var4.setPivotX((float)(var4.getWidth() / 2));
      var4 = this.smallLabel;
      var4.setPivotY((float)var4.getBaseline());
      int var3 = this.labelVisibilityMode;
      float var2;
      ViewGroup var5;
      if (var3 != -1) {
         if (var3 != 0) {
            if (var3 != 1) {
               if (var3 == 2) {
                  setViewLayoutParams(this.icon, this.defaultMargin, 17);
                  this.largeLabel.setVisibility(8);
                  this.smallLabel.setVisibility(8);
               }
            } else {
               var5 = this.labelGroup;
               updateViewPaddingBottom(var5, (Integer)var5.getTag(R.id.mtrl_view_tag_bottom_padding));
               if (var1) {
                  setViewLayoutParams(this.icon, (int)((float)this.defaultMargin + this.shiftAmount), 49);
                  setViewScaleValues(this.largeLabel, 1.0F, 1.0F, 0);
                  var4 = this.smallLabel;
                  var2 = this.scaleUpFactor;
                  setViewScaleValues(var4, var2, var2, 4);
               } else {
                  setViewLayoutParams(this.icon, this.defaultMargin, 49);
                  var4 = this.largeLabel;
                  var2 = this.scaleDownFactor;
                  setViewScaleValues(var4, var2, var2, 4);
                  setViewScaleValues(this.smallLabel, 1.0F, 1.0F, 0);
               }
            }
         } else {
            if (var1) {
               setViewLayoutParams(this.icon, this.defaultMargin, 49);
               var5 = this.labelGroup;
               updateViewPaddingBottom(var5, (Integer)var5.getTag(R.id.mtrl_view_tag_bottom_padding));
               this.largeLabel.setVisibility(0);
            } else {
               setViewLayoutParams(this.icon, this.defaultMargin, 17);
               updateViewPaddingBottom(this.labelGroup, 0);
               this.largeLabel.setVisibility(4);
            }

            this.smallLabel.setVisibility(4);
         }
      } else if (this.isShifting) {
         if (var1) {
            setViewLayoutParams(this.icon, this.defaultMargin, 49);
            var5 = this.labelGroup;
            updateViewPaddingBottom(var5, (Integer)var5.getTag(R.id.mtrl_view_tag_bottom_padding));
            this.largeLabel.setVisibility(0);
         } else {
            setViewLayoutParams(this.icon, this.defaultMargin, 17);
            updateViewPaddingBottom(this.labelGroup, 0);
            this.largeLabel.setVisibility(4);
         }

         this.smallLabel.setVisibility(4);
      } else {
         var5 = this.labelGroup;
         updateViewPaddingBottom(var5, (Integer)var5.getTag(R.id.mtrl_view_tag_bottom_padding));
         if (var1) {
            setViewLayoutParams(this.icon, (int)((float)this.defaultMargin + this.shiftAmount), 49);
            setViewScaleValues(this.largeLabel, 1.0F, 1.0F, 0);
            var4 = this.smallLabel;
            var2 = this.scaleUpFactor;
            setViewScaleValues(var4, var2, var2, 4);
         } else {
            setViewLayoutParams(this.icon, this.defaultMargin, 49);
            var4 = this.largeLabel;
            var2 = this.scaleDownFactor;
            setViewScaleValues(var4, var2, var2, 4);
            setViewScaleValues(this.smallLabel, 1.0F, 1.0F, 0);
         }
      }

      this.refreshDrawableState();
      this.setSelected(var1);
   }

   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      this.smallLabel.setEnabled(var1);
      this.largeLabel.setEnabled(var1);
      this.icon.setEnabled(var1);
      if (var1) {
         ViewCompat.setPointerIcon(this, PointerIconCompat.getSystemIcon(this.getContext(), 1002));
      } else {
         ViewCompat.setPointerIcon(this, (PointerIconCompat)null);
      }

   }

   public void setIcon(Drawable var1) {
      if (var1 != this.originalIconDrawable) {
         this.originalIconDrawable = var1;
         Drawable var2 = var1;
         if (var1 != null) {
            Drawable.ConstantState var4 = var1.getConstantState();
            if (var4 != null) {
               var1 = var4.newDrawable();
            }

            var1 = DrawableCompat.wrap(var1).mutate();
            this.wrappedIconDrawable = var1;
            ColorStateList var3 = this.iconTint;
            var2 = var1;
            if (var3 != null) {
               DrawableCompat.setTintList(var1, var3);
               var2 = var1;
            }
         }

         this.icon.setImageDrawable(var2);
      }
   }

   public void setIconSize(int var1) {
      FrameLayout.LayoutParams var2 = (FrameLayout.LayoutParams)this.icon.getLayoutParams();
      var2.width = var1;
      var2.height = var1;
      this.icon.setLayoutParams(var2);
   }

   public void setIconTintList(ColorStateList var1) {
      this.iconTint = var1;
      if (this.itemData != null) {
         Drawable var2 = this.wrappedIconDrawable;
         if (var2 != null) {
            DrawableCompat.setTintList(var2, var1);
            this.wrappedIconDrawable.invalidateSelf();
         }
      }

   }

   public void setItemBackground(int var1) {
      Drawable var2;
      if (var1 == 0) {
         var2 = null;
      } else {
         var2 = ContextCompat.getDrawable(this.getContext(), var1);
      }

      this.setItemBackground(var2);
   }

   public void setItemBackground(Drawable var1) {
      Drawable var2 = var1;
      if (var1 != null) {
         var2 = var1;
         if (var1.getConstantState() != null) {
            var2 = var1.getConstantState().newDrawable().mutate();
         }
      }

      ViewCompat.setBackground(this, var2);
   }

   public void setItemPosition(int var1) {
      this.itemPosition = var1;
   }

   public void setLabelVisibilityMode(int var1) {
      if (this.labelVisibilityMode != var1) {
         this.labelVisibilityMode = var1;
         MenuItemImpl var2 = this.itemData;
         boolean var3;
         if (var2 != null) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            this.setChecked(var2.isChecked());
         }
      }

   }

   public void setShifting(boolean var1) {
      if (this.isShifting != var1) {
         this.isShifting = var1;
         MenuItemImpl var3 = this.itemData;
         boolean var2;
         if (var3 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            this.setChecked(var3.isChecked());
         }
      }

   }

   public void setShortcut(boolean var1, char var2) {
   }

   public void setTextAppearanceActive(int var1) {
      TextViewCompat.setTextAppearance(this.largeLabel, var1);
      this.calculateTextScaleFactors(this.smallLabel.getTextSize(), this.largeLabel.getTextSize());
   }

   public void setTextAppearanceInactive(int var1) {
      TextViewCompat.setTextAppearance(this.smallLabel, var1);
      this.calculateTextScaleFactors(this.smallLabel.getTextSize(), this.largeLabel.getTextSize());
   }

   public void setTextColor(ColorStateList var1) {
      if (var1 != null) {
         this.smallLabel.setTextColor(var1);
         this.largeLabel.setTextColor(var1);
      }

   }

   public void setTitle(CharSequence var1) {
      this.smallLabel.setText(var1);
      this.largeLabel.setText(var1);
      MenuItemImpl var2 = this.itemData;
      if (var2 == null || TextUtils.isEmpty(var2.getContentDescription())) {
         this.setContentDescription(var1);
      }

      MenuItemImpl var3 = this.itemData;
      CharSequence var4 = var1;
      if (var3 != null) {
         if (TextUtils.isEmpty(var3.getTooltipText())) {
            var4 = var1;
         } else {
            var4 = this.itemData.getTooltipText();
         }
      }

      TooltipCompat.setTooltipText(this, var4);
   }

   public boolean showsIcon() {
      return true;
   }
}
