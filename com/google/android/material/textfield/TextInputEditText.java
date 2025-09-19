package com.google.android.material.textfield;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.appcompat.widget.AppCompatEditText;
import com.google.android.material.R;
import com.google.android.material.internal.ManufacturerUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

public class TextInputEditText extends AppCompatEditText {
   private final Rect parentRect;
   private boolean textInputLayoutFocusedRectEnabled;

   public TextInputEditText(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public TextInputEditText(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.editTextStyle);
   }

   public TextInputEditText(Context var1, AttributeSet var2, int var3) {
      super(MaterialThemeOverlay.wrap(var1, var2, var3, 0), var2, var3);
      this.parentRect = new Rect();
      TypedArray var4 = ThemeEnforcement.obtainStyledAttributes(var1, var2, R.styleable.TextInputEditText, var3, R.style.Widget_Design_TextInputEditText);
      this.setTextInputLayoutFocusedRectEnabled(var4.getBoolean(R.styleable.TextInputEditText_textInputLayoutFocusedRectEnabled, false));
      var4.recycle();
   }

   private String getAccessibilityNodeInfoText(TextInputLayout var1) {
      Editable var5 = this.getText();
      CharSequence var7 = var1.getHint();
      boolean var3 = TextUtils.isEmpty(var5);
      boolean var2 = TextUtils.isEmpty(var7);
      if (VERSION.SDK_INT >= 17) {
         this.setLabelFor(R.id.textinput_helper_text);
      }

      String var4 = "";
      String var8;
      if (var2 ^ true) {
         var8 = var7.toString();
      } else {
         var8 = "";
      }

      if (var3 ^ true) {
         StringBuilder var6 = new StringBuilder();
         var6.append(var5);
         if (!TextUtils.isEmpty(var8)) {
            StringBuilder var9 = new StringBuilder();
            var9.append(", ");
            var9.append(var8);
            var4 = var9.toString();
         }

         var6.append(var4);
         return var6.toString();
      } else {
         return !TextUtils.isEmpty(var8) ? var8 : "";
      }
   }

   private CharSequence getHintFromLayout() {
      TextInputLayout var1 = this.getTextInputLayout();
      CharSequence var2;
      if (var1 != null) {
         var2 = var1.getHint();
      } else {
         var2 = null;
      }

      return var2;
   }

   private TextInputLayout getTextInputLayout() {
      for(ViewParent var1 = this.getParent(); var1 instanceof View; var1 = var1.getParent()) {
         if (var1 instanceof TextInputLayout) {
            return (TextInputLayout)var1;
         }
      }

      return null;
   }

   public void getFocusedRect(Rect var1) {
      super.getFocusedRect(var1);
      TextInputLayout var2 = this.getTextInputLayout();
      if (var2 != null && this.textInputLayoutFocusedRectEnabled && var1 != null) {
         var2.getFocusedRect(this.parentRect);
         var1.bottom = this.parentRect.bottom;
      }

   }

   public boolean getGlobalVisibleRect(Rect var1, Point var2) {
      boolean var3 = super.getGlobalVisibleRect(var1, var2);
      TextInputLayout var4 = this.getTextInputLayout();
      if (var4 != null && this.textInputLayoutFocusedRectEnabled && var1 != null) {
         var4.getGlobalVisibleRect(this.parentRect, var2);
         var1.bottom = this.parentRect.bottom;
      }

      return var3;
   }

   public CharSequence getHint() {
      TextInputLayout var1 = this.getTextInputLayout();
      return var1 != null && var1.isProvidingHint() ? var1.getHint() : super.getHint();
   }

   public boolean isTextInputLayoutFocusedRectEnabled() {
      return this.textInputLayoutFocusedRectEnabled;
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      TextInputLayout var1 = this.getTextInputLayout();
      if (var1 != null && var1.isProvidingHint() && super.getHint() == null && ManufacturerUtils.isMeizuDevice()) {
         this.setHint("");
      }

   }

   public InputConnection onCreateInputConnection(EditorInfo var1) {
      InputConnection var2 = super.onCreateInputConnection(var1);
      if (var2 != null && var1.hintText == null) {
         var1.hintText = this.getHintFromLayout();
      }

      return var2;
   }

   public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo var1) {
      super.onInitializeAccessibilityNodeInfo(var1);
      TextInputLayout var2 = this.getTextInputLayout();
      if (VERSION.SDK_INT < 23 && var2 != null) {
         var1.setText(this.getAccessibilityNodeInfoText(var2));
      }

   }

   public boolean requestRectangleOnScreen(Rect var1) {
      boolean var2 = super.requestRectangleOnScreen(var1);
      TextInputLayout var3 = this.getTextInputLayout();
      if (var3 != null && this.textInputLayoutFocusedRectEnabled) {
         this.parentRect.set(0, var3.getHeight() - this.getResources().getDimensionPixelOffset(R.dimen.mtrl_edittext_rectangle_top_offset), var3.getWidth(), var3.getHeight());
         var3.requestRectangleOnScreen(this.parentRect, true);
      }

      return var2;
   }

   public void setTextInputLayoutFocusedRectEnabled(boolean var1) {
      this.textInputLayoutFocusedRectEnabled = var1;
   }
}
