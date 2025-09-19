package com.google.android.material.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Build.VERSION;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;

public class MaterialButton extends AppCompatButton implements Checkable, Shapeable {
   private static final int[] CHECKABLE_STATE_SET = new int[]{16842911};
   private static final int[] CHECKED_STATE_SET = new int[]{16842912};
   private static final int DEF_STYLE_RES;
   public static final int ICON_GRAVITY_END = 3;
   public static final int ICON_GRAVITY_START = 1;
   public static final int ICON_GRAVITY_TEXT_END = 4;
   public static final int ICON_GRAVITY_TEXT_START = 2;
   public static final int ICON_GRAVITY_TEXT_TOP = 32;
   public static final int ICON_GRAVITY_TOP = 16;
   private static final String LOG_TAG = "MaterialButton";
   private boolean broadcasting;
   private boolean checked;
   private Drawable icon;
   private int iconGravity;
   private int iconLeft;
   private int iconPadding;
   private int iconSize;
   private ColorStateList iconTint;
   private PorterDuff.Mode iconTintMode;
   private int iconTop;
   private final MaterialButtonHelper materialButtonHelper;
   private final LinkedHashSet<OnCheckedChangeListener> onCheckedChangeListeners;
   private OnPressedChangeListener onPressedChangeListenerInternal;

   static {
      DEF_STYLE_RES = R.style.Widget_MaterialComponents_Button;
   }

   public MaterialButton(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public MaterialButton(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.materialButtonStyle);
   }

   public MaterialButton(Context var1, AttributeSet var2, int var3) {
      int var4 = DEF_STYLE_RES;
      super(MaterialThemeOverlay.wrap(var1, var2, var3, var4), var2, var3);
      this.onCheckedChangeListeners = new LinkedHashSet();
      boolean var5 = false;
      this.checked = false;
      this.broadcasting = false;
      Context var6 = this.getContext();
      TypedArray var7 = ThemeEnforcement.obtainStyledAttributes(var6, var2, R.styleable.MaterialButton, var3, var4);
      this.iconPadding = var7.getDimensionPixelSize(R.styleable.MaterialButton_iconPadding, 0);
      this.iconTintMode = ViewUtils.parseTintMode(var7.getInt(R.styleable.MaterialButton_iconTintMode, -1), Mode.SRC_IN);
      this.iconTint = MaterialResources.getColorStateList(this.getContext(), var7, R.styleable.MaterialButton_iconTint);
      this.icon = MaterialResources.getDrawable(this.getContext(), var7, R.styleable.MaterialButton_icon);
      this.iconGravity = var7.getInteger(R.styleable.MaterialButton_iconGravity, 1);
      this.iconSize = var7.getDimensionPixelSize(R.styleable.MaterialButton_iconSize, 0);
      MaterialButtonHelper var8 = new MaterialButtonHelper(this, ShapeAppearanceModel.builder(var6, var2, var3, var4).build());
      this.materialButtonHelper = var8;
      var8.loadFromAttributes(var7);
      var7.recycle();
      this.setCompoundDrawablePadding(this.iconPadding);
      if (this.icon != null) {
         var5 = true;
      }

      this.updateIcon(var5);
   }

   private String getA11yClassName() {
      Class var1;
      if (this.isCheckable()) {
         var1 = CompoundButton.class;
      } else {
         var1 = Button.class;
      }

      return var1.getName();
   }

   private int getTextHeight() {
      TextPaint var3 = this.getPaint();
      String var2 = this.getText().toString();
      String var1 = var2;
      if (this.getTransformationMethod() != null) {
         var1 = this.getTransformationMethod().getTransformation(var2, this).toString();
      }

      Rect var4 = new Rect();
      var3.getTextBounds(var1, 0, var1.length(), var4);
      return Math.min(var4.height(), this.getLayout().getHeight());
   }

   private int getTextWidth() {
      TextPaint var3 = this.getPaint();
      String var2 = this.getText().toString();
      String var1 = var2;
      if (this.getTransformationMethod() != null) {
         var1 = this.getTransformationMethod().getTransformation(var2, this).toString();
      }

      return Math.min((int)var3.measureText(var1), this.getLayout().getEllipsizedWidth());
   }

   private boolean isIconEnd() {
      int var1 = this.iconGravity;
      boolean var2;
      if (var1 != 3 && var1 != 4) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private boolean isIconStart() {
      int var1 = this.iconGravity;
      boolean var3 = true;
      boolean var2 = var3;
      if (var1 != 1) {
         if (var1 == 2) {
            var2 = var3;
         } else {
            var2 = false;
         }
      }

      return var2;
   }

   private boolean isIconTop() {
      int var1 = this.iconGravity;
      boolean var2;
      if (var1 != 16 && var1 != 32) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private boolean isLayoutRTL() {
      int var1 = ViewCompat.getLayoutDirection(this);
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   private boolean isUsingOriginalBackground() {
      MaterialButtonHelper var2 = this.materialButtonHelper;
      boolean var1;
      if (var2 != null && !var2.isBackgroundOverwritten()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void resetIconDrawable() {
      if (this.isIconStart()) {
         TextViewCompat.setCompoundDrawablesRelative(this, this.icon, (Drawable)null, (Drawable)null, (Drawable)null);
      } else if (this.isIconEnd()) {
         TextViewCompat.setCompoundDrawablesRelative(this, (Drawable)null, (Drawable)null, this.icon, (Drawable)null);
      } else if (this.isIconTop()) {
         TextViewCompat.setCompoundDrawablesRelative(this, (Drawable)null, this.icon, (Drawable)null, (Drawable)null);
      }

   }

   private void updateIcon(boolean var1) {
      Drawable var6 = this.icon;
      if (var6 != null) {
         var6 = DrawableCompat.wrap(var6).mutate();
         this.icon = var6;
         DrawableCompat.setTintList(var6, this.iconTint);
         PorterDuff.Mode var11 = this.iconTintMode;
         if (var11 != null) {
            DrawableCompat.setTintMode(this.icon, var11);
         }

         int var2 = this.iconSize;
         if (var2 == 0) {
            var2 = this.icon.getIntrinsicWidth();
         }

         int var3 = this.iconSize;
         if (var3 == 0) {
            var3 = this.icon.getIntrinsicHeight();
         }

         var6 = this.icon;
         int var4 = this.iconLeft;
         int var5 = this.iconTop;
         var6.setBounds(var4, var5, var2 + var4, var3 + var5);
      }

      if (var1) {
         this.resetIconDrawable();
      } else {
         boolean var9;
         label58: {
            Drawable[] var8 = TextViewCompat.getCompoundDrawablesRelative(this);
            boolean var10 = false;
            var6 = var8[0];
            Drawable var7 = var8[1];
            Drawable var12 = var8[2];
            if ((!this.isIconStart() || var6 == this.icon) && (!this.isIconEnd() || var12 == this.icon)) {
               var9 = var10;
               if (!this.isIconTop()) {
                  break label58;
               }

               var9 = var10;
               if (var7 == this.icon) {
                  break label58;
               }
            }

            var9 = true;
         }

         if (var9) {
            this.resetIconDrawable();
         }

      }
   }

   private void updateIconPosition(int var1, int var2) {
      if (this.icon != null && this.getLayout() != null) {
         int var3;
         if (!this.isIconStart() && !this.isIconEnd()) {
            if (this.isIconTop()) {
               this.iconLeft = 0;
               if (this.iconGravity == 16) {
                  this.iconTop = 0;
                  this.updateIcon(false);
                  return;
               }

               var3 = this.iconSize;
               var1 = var3;
               if (var3 == 0) {
                  var1 = this.icon.getIntrinsicHeight();
               }

               var1 = (var2 - this.getTextHeight() - this.getPaddingTop() - var1 - this.iconPadding - this.getPaddingBottom()) / 2;
               if (this.iconTop != var1) {
                  this.iconTop = var1;
                  this.updateIcon(false);
                  return;
               }
            }

            return;
         }

         this.iconTop = 0;
         var2 = this.iconGravity;
         boolean var4 = true;
         if (var2 != 1 && var2 != 3) {
            var3 = this.iconSize;
            var2 = var3;
            if (var3 == 0) {
               var2 = this.icon.getIntrinsicWidth();
            }

            var2 = (var1 - this.getTextWidth() - ViewCompat.getPaddingEnd(this) - var2 - this.iconPadding - ViewCompat.getPaddingStart(this)) / 2;
            boolean var5 = this.isLayoutRTL();
            if (this.iconGravity != 4) {
               var4 = false;
            }

            var1 = var2;
            if (var5 != var4) {
               var1 = -var2;
            }

            if (this.iconLeft != var1) {
               this.iconLeft = var1;
               this.updateIcon(false);
            }

            return;
         }

         this.iconLeft = 0;
         this.updateIcon(false);
      }

   }

   public void addOnCheckedChangeListener(OnCheckedChangeListener var1) {
      this.onCheckedChangeListeners.add(var1);
   }

   public void clearOnCheckedChangeListeners() {
      this.onCheckedChangeListeners.clear();
   }

   public ColorStateList getBackgroundTintList() {
      return this.getSupportBackgroundTintList();
   }

   public PorterDuff.Mode getBackgroundTintMode() {
      return this.getSupportBackgroundTintMode();
   }

   public int getCornerRadius() {
      int var1;
      if (this.isUsingOriginalBackground()) {
         var1 = this.materialButtonHelper.getCornerRadius();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public Drawable getIcon() {
      return this.icon;
   }

   public int getIconGravity() {
      return this.iconGravity;
   }

   public int getIconPadding() {
      return this.iconPadding;
   }

   public int getIconSize() {
      return this.iconSize;
   }

   public ColorStateList getIconTint() {
      return this.iconTint;
   }

   public PorterDuff.Mode getIconTintMode() {
      return this.iconTintMode;
   }

   public int getInsetBottom() {
      return this.materialButtonHelper.getInsetBottom();
   }

   public int getInsetTop() {
      return this.materialButtonHelper.getInsetTop();
   }

   public ColorStateList getRippleColor() {
      ColorStateList var1;
      if (this.isUsingOriginalBackground()) {
         var1 = this.materialButtonHelper.getRippleColor();
      } else {
         var1 = null;
      }

      return var1;
   }

   public ShapeAppearanceModel getShapeAppearanceModel() {
      if (this.isUsingOriginalBackground()) {
         return this.materialButtonHelper.getShapeAppearanceModel();
      } else {
         throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
      }
   }

   public ColorStateList getStrokeColor() {
      ColorStateList var1;
      if (this.isUsingOriginalBackground()) {
         var1 = this.materialButtonHelper.getStrokeColor();
      } else {
         var1 = null;
      }

      return var1;
   }

   public int getStrokeWidth() {
      int var1;
      if (this.isUsingOriginalBackground()) {
         var1 = this.materialButtonHelper.getStrokeWidth();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public ColorStateList getSupportBackgroundTintList() {
      return this.isUsingOriginalBackground() ? this.materialButtonHelper.getSupportBackgroundTintList() : super.getSupportBackgroundTintList();
   }

   public PorterDuff.Mode getSupportBackgroundTintMode() {
      return this.isUsingOriginalBackground() ? this.materialButtonHelper.getSupportBackgroundTintMode() : super.getSupportBackgroundTintMode();
   }

   public boolean isCheckable() {
      MaterialButtonHelper var2 = this.materialButtonHelper;
      boolean var1;
      if (var2 != null && var2.isCheckable()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isChecked() {
      return this.checked;
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      if (this.isUsingOriginalBackground()) {
         MaterialShapeUtils.setParentAbsoluteElevation(this, this.materialButtonHelper.getMaterialShapeDrawable());
      }

   }

   protected int[] onCreateDrawableState(int var1) {
      int[] var2 = super.onCreateDrawableState(var1 + 2);
      if (this.isCheckable()) {
         mergeDrawableStates(var2, CHECKABLE_STATE_SET);
      }

      if (this.isChecked()) {
         mergeDrawableStates(var2, CHECKED_STATE_SET);
      }

      return var2;
   }

   public void onInitializeAccessibilityEvent(AccessibilityEvent var1) {
      super.onInitializeAccessibilityEvent(var1);
      var1.setClassName(this.getA11yClassName());
      var1.setChecked(this.isChecked());
   }

   public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo var1) {
      super.onInitializeAccessibilityNodeInfo(var1);
      var1.setClassName(this.getA11yClassName());
      var1.setCheckable(this.isCheckable());
      var1.setChecked(this.isChecked());
      var1.setClickable(this.isClickable());
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
      if (VERSION.SDK_INT == 21) {
         MaterialButtonHelper var6 = this.materialButtonHelper;
         if (var6 != null) {
            var6.updateMaskBounds(var5 - var3, var4 - var2);
         }
      }

   }

   public void onRestoreInstanceState(Parcelable var1) {
      if (!(var1 instanceof SavedState)) {
         super.onRestoreInstanceState(var1);
      } else {
         SavedState var2 = (SavedState)var1;
         super.onRestoreInstanceState(var2.getSuperState());
         this.setChecked(var2.checked);
      }
   }

   public Parcelable onSaveInstanceState() {
      SavedState var1 = new SavedState(super.onSaveInstanceState());
      var1.checked = this.checked;
      return var1;
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      super.onSizeChanged(var1, var2, var3, var4);
      this.updateIconPosition(var1, var2);
   }

   protected void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
      super.onTextChanged(var1, var2, var3, var4);
      this.updateIconPosition(this.getMeasuredWidth(), this.getMeasuredHeight());
   }

   public boolean performClick() {
      this.toggle();
      return super.performClick();
   }

   public void removeOnCheckedChangeListener(OnCheckedChangeListener var1) {
      this.onCheckedChangeListeners.remove(var1);
   }

   public void setBackground(Drawable var1) {
      this.setBackgroundDrawable(var1);
   }

   public void setBackgroundColor(int var1) {
      if (this.isUsingOriginalBackground()) {
         this.materialButtonHelper.setBackgroundColor(var1);
      } else {
         super.setBackgroundColor(var1);
      }

   }

   public void setBackgroundDrawable(Drawable var1) {
      if (this.isUsingOriginalBackground()) {
         if (var1 != this.getBackground()) {
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.materialButtonHelper.setBackgroundOverwritten();
            super.setBackgroundDrawable(var1);
         } else {
            this.getBackground().setState(var1.getState());
         }
      } else {
         super.setBackgroundDrawable(var1);
      }

   }

   public void setBackgroundResource(int var1) {
      Drawable var2;
      if (var1 != 0) {
         var2 = AppCompatResources.getDrawable(this.getContext(), var1);
      } else {
         var2 = null;
      }

      this.setBackgroundDrawable(var2);
   }

   public void setBackgroundTintList(ColorStateList var1) {
      this.setSupportBackgroundTintList(var1);
   }

   public void setBackgroundTintMode(PorterDuff.Mode var1) {
      this.setSupportBackgroundTintMode(var1);
   }

   public void setCheckable(boolean var1) {
      if (this.isUsingOriginalBackground()) {
         this.materialButtonHelper.setCheckable(var1);
      }

   }

   public void setChecked(boolean var1) {
      if (this.isCheckable() && this.isEnabled() && this.checked != var1) {
         this.checked = var1;
         this.refreshDrawableState();
         if (this.broadcasting) {
            return;
         }

         this.broadcasting = true;
         Iterator var2 = this.onCheckedChangeListeners.iterator();

         while(var2.hasNext()) {
            ((OnCheckedChangeListener)var2.next()).onCheckedChanged(this, this.checked);
         }

         this.broadcasting = false;
      }

   }

   public void setCornerRadius(int var1) {
      if (this.isUsingOriginalBackground()) {
         this.materialButtonHelper.setCornerRadius(var1);
      }

   }

   public void setCornerRadiusResource(int var1) {
      if (this.isUsingOriginalBackground()) {
         this.setCornerRadius(this.getResources().getDimensionPixelSize(var1));
      }

   }

   public void setElevation(float var1) {
      super.setElevation(var1);
      if (this.isUsingOriginalBackground()) {
         this.materialButtonHelper.getMaterialShapeDrawable().setElevation(var1);
      }

   }

   public void setIcon(Drawable var1) {
      if (this.icon != var1) {
         this.icon = var1;
         this.updateIcon(true);
         this.updateIconPosition(this.getMeasuredWidth(), this.getMeasuredHeight());
      }

   }

   public void setIconGravity(int var1) {
      if (this.iconGravity != var1) {
         this.iconGravity = var1;
         this.updateIconPosition(this.getMeasuredWidth(), this.getMeasuredHeight());
      }

   }

   public void setIconPadding(int var1) {
      if (this.iconPadding != var1) {
         this.iconPadding = var1;
         this.setCompoundDrawablePadding(var1);
      }

   }

   public void setIconResource(int var1) {
      Drawable var2;
      if (var1 != 0) {
         var2 = AppCompatResources.getDrawable(this.getContext(), var1);
      } else {
         var2 = null;
      }

      this.setIcon(var2);
   }

   public void setIconSize(int var1) {
      if (var1 >= 0) {
         if (this.iconSize != var1) {
            this.iconSize = var1;
            this.updateIcon(true);
         }

      } else {
         throw new IllegalArgumentException("iconSize cannot be less than 0");
      }
   }

   public void setIconTint(ColorStateList var1) {
      if (this.iconTint != var1) {
         this.iconTint = var1;
         this.updateIcon(false);
      }

   }

   public void setIconTintMode(PorterDuff.Mode var1) {
      if (this.iconTintMode != var1) {
         this.iconTintMode = var1;
         this.updateIcon(false);
      }

   }

   public void setIconTintResource(int var1) {
      this.setIconTint(AppCompatResources.getColorStateList(this.getContext(), var1));
   }

   public void setInsetBottom(int var1) {
      this.materialButtonHelper.setInsetBottom(var1);
   }

   public void setInsetTop(int var1) {
      this.materialButtonHelper.setInsetTop(var1);
   }

   void setInternalBackground(Drawable var1) {
      super.setBackgroundDrawable(var1);
   }

   void setOnPressedChangeListenerInternal(OnPressedChangeListener var1) {
      this.onPressedChangeListenerInternal = var1;
   }

   public void setPressed(boolean var1) {
      OnPressedChangeListener var2 = this.onPressedChangeListenerInternal;
      if (var2 != null) {
         var2.onPressedChanged(this, var1);
      }

      super.setPressed(var1);
   }

   public void setRippleColor(ColorStateList var1) {
      if (this.isUsingOriginalBackground()) {
         this.materialButtonHelper.setRippleColor(var1);
      }

   }

   public void setRippleColorResource(int var1) {
      if (this.isUsingOriginalBackground()) {
         this.setRippleColor(AppCompatResources.getColorStateList(this.getContext(), var1));
      }

   }

   public void setShapeAppearanceModel(ShapeAppearanceModel var1) {
      if (this.isUsingOriginalBackground()) {
         this.materialButtonHelper.setShapeAppearanceModel(var1);
      } else {
         throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
      }
   }

   void setShouldDrawSurfaceColorStroke(boolean var1) {
      if (this.isUsingOriginalBackground()) {
         this.materialButtonHelper.setShouldDrawSurfaceColorStroke(var1);
      }

   }

   public void setStrokeColor(ColorStateList var1) {
      if (this.isUsingOriginalBackground()) {
         this.materialButtonHelper.setStrokeColor(var1);
      }

   }

   public void setStrokeColorResource(int var1) {
      if (this.isUsingOriginalBackground()) {
         this.setStrokeColor(AppCompatResources.getColorStateList(this.getContext(), var1));
      }

   }

   public void setStrokeWidth(int var1) {
      if (this.isUsingOriginalBackground()) {
         this.materialButtonHelper.setStrokeWidth(var1);
      }

   }

   public void setStrokeWidthResource(int var1) {
      if (this.isUsingOriginalBackground()) {
         this.setStrokeWidth(this.getResources().getDimensionPixelSize(var1));
      }

   }

   public void setSupportBackgroundTintList(ColorStateList var1) {
      if (this.isUsingOriginalBackground()) {
         this.materialButtonHelper.setSupportBackgroundTintList(var1);
      } else {
         super.setSupportBackgroundTintList(var1);
      }

   }

   public void setSupportBackgroundTintMode(PorterDuff.Mode var1) {
      if (this.isUsingOriginalBackground()) {
         this.materialButtonHelper.setSupportBackgroundTintMode(var1);
      } else {
         super.setSupportBackgroundTintMode(var1);
      }

   }

   public void toggle() {
      this.setChecked(this.checked ^ true);
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface IconGravity {
   }

   public interface OnCheckedChangeListener {
      void onCheckedChanged(MaterialButton var1, boolean var2);
   }

   interface OnPressedChangeListener {
      void onPressedChanged(MaterialButton var1, boolean var2);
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
      boolean checked;

      public SavedState(Parcel var1, ClassLoader var2) {
         super(var1, var2);
         if (var2 == null) {
            this.getClass().getClassLoader();
         }

         this.readFromParcel(var1);
      }

      public SavedState(Parcelable var1) {
         super(var1);
      }

      private void readFromParcel(Parcel var1) {
         int var2 = var1.readInt();
         boolean var3 = true;
         if (var2 != 1) {
            var3 = false;
         }

         this.checked = var3;
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeInt(this.checked);
      }
   }
}
