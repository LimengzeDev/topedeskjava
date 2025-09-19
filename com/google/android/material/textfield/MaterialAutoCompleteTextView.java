package com.google.android.material.textfield;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.View.MeasureSpec;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.Filterable;
import android.widget.ListAdapter;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.ListPopupWindow;
import com.google.android.material.R;
import com.google.android.material.internal.ManufacturerUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

public class MaterialAutoCompleteTextView extends AppCompatAutoCompleteTextView {
   private static final int MAX_ITEMS_MEASURED = 15;
   private final AccessibilityManager accessibilityManager;
   private final ListPopupWindow modalListPopup;
   private final Rect tempRect;

   public MaterialAutoCompleteTextView(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public MaterialAutoCompleteTextView(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.autoCompleteTextViewStyle);
   }

   public MaterialAutoCompleteTextView(Context var1, AttributeSet var2, int var3) {
      super(MaterialThemeOverlay.wrap(var1, var2, var3, 0), var2, var3);
      this.tempRect = new Rect();
      Context var4 = this.getContext();
      TypedArray var5 = ThemeEnforcement.obtainStyledAttributes(var4, var2, R.styleable.MaterialAutoCompleteTextView, var3, R.style.Widget_AppCompat_AutoCompleteTextView);
      if (var5.hasValue(R.styleable.MaterialAutoCompleteTextView_android_inputType) && var5.getInt(R.styleable.MaterialAutoCompleteTextView_android_inputType, 0) == 0) {
         this.setKeyListener((KeyListener)null);
      }

      this.accessibilityManager = (AccessibilityManager)var4.getSystemService("accessibility");
      ListPopupWindow var6 = new ListPopupWindow(var4);
      this.modalListPopup = var6;
      var6.setModal(true);
      var6.setAnchorView(this);
      var6.setInputMethodMode(2);
      var6.setAdapter(this.getAdapter());
      var6.setOnItemClickListener(new AdapterView.OnItemClickListener(this) {
         final MaterialAutoCompleteTextView this$0;

         {
            this.this$0 = var1;
         }

         public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
            Object var7;
            if (var3 < 0) {
               var7 = this.this$0.modalListPopup.getSelectedItem();
            } else {
               var7 = this.this$0.getAdapter().getItem(var3);
            }

            this.this$0.updateText(var7);
            AdapterView.OnItemClickListener var8 = this.this$0.getOnItemClickListener();
            if (var8 != null) {
               int var6;
               label17: {
                  if (var2 != null) {
                     var6 = var3;
                     if (var3 >= 0) {
                        break label17;
                     }
                  }

                  var2 = this.this$0.modalListPopup.getSelectedView();
                  var6 = this.this$0.modalListPopup.getSelectedItemPosition();
                  var4 = this.this$0.modalListPopup.getSelectedItemId();
               }

               var8.onItemClick(this.this$0.modalListPopup.getListView(), var2, var6, var4);
            }

            this.this$0.modalListPopup.dismiss();
         }
      });
      var5.recycle();
   }

   private TextInputLayout findTextInputLayoutAncestor() {
      for(ViewParent var1 = this.getParent(); var1 != null; var1 = var1.getParent()) {
         if (var1 instanceof TextInputLayout) {
            return (TextInputLayout)var1;
         }
      }

      return null;
   }

   private int measureContentWidth() {
      ListAdapter var11 = this.getAdapter();
      TextInputLayout var10 = this.findTextInputLayoutAncestor();
      int var3 = 0;
      if (var11 != null && var10 != null) {
         int var6 = MeasureSpec.makeMeasureSpec(this.getMeasuredWidth(), 0);
         int var7 = MeasureSpec.makeMeasureSpec(this.getMeasuredHeight(), 0);
         int var1 = Math.max(0, this.modalListPopup.getSelectedItemPosition());
         int var8 = Math.min(var11.getCount(), var1 + 15);
         int var2 = Math.max(0, var8 - 15);
         View var9 = null;

         int var4;
         for(var1 = 0; var2 < var8; var3 = var4) {
            int var5 = var11.getItemViewType(var2);
            var4 = var3;
            if (var5 != var3) {
               var9 = null;
               var4 = var5;
            }

            var9 = var11.getView(var2, var9, var10);
            if (var9.getLayoutParams() == null) {
               var9.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }

            var9.measure(var6, var7);
            var1 = Math.max(var1, var9.getMeasuredWidth());
            ++var2;
         }

         Drawable var12 = this.modalListPopup.getBackground();
         var2 = var1;
         if (var12 != null) {
            var12.getPadding(this.tempRect);
            var2 = var1 + this.tempRect.left + this.tempRect.right;
         }

         return var2 + var10.getEndIconView().getMeasuredWidth();
      } else {
         return 0;
      }
   }

   private <T extends ListAdapter & Filterable> void updateText(Object var1) {
      if (VERSION.SDK_INT >= 17) {
         this.setText(this.convertSelectionToString(var1), false);
      } else {
         ListAdapter var2 = this.getAdapter();
         this.setAdapter((ListAdapter)null);
         this.setText(this.convertSelectionToString(var1));
         this.setAdapter(var2);
      }

   }

   public CharSequence getHint() {
      TextInputLayout var1 = this.findTextInputLayoutAncestor();
      return var1 != null && var1.isProvidingHint() ? var1.getHint() : super.getHint();
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      TextInputLayout var1 = this.findTextInputLayoutAncestor();
      if (var1 != null && var1.isProvidingHint() && super.getHint() == null && ManufacturerUtils.isMeizuDevice()) {
         this.setHint("");
      }

   }

   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, var2);
      if (MeasureSpec.getMode(var1) == Integer.MIN_VALUE) {
         this.setMeasuredDimension(Math.min(Math.max(this.getMeasuredWidth(), this.measureContentWidth()), MeasureSpec.getSize(var1)), this.getMeasuredHeight());
      }

   }

   public <T extends ListAdapter & Filterable> void setAdapter(T var1) {
      super.setAdapter(var1);
      this.modalListPopup.setAdapter(this.getAdapter());
   }

   public void showDropDown() {
      AccessibilityManager var1 = this.accessibilityManager;
      if (var1 != null && var1.isTouchExplorationEnabled()) {
         this.modalListPopup.show();
      } else {
         super.showDropDown();
      }

   }
}
