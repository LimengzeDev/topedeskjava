package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader.TileMode;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R;
import com.google.android.material.resources.MaterialResources;
import java.util.Arrays;

class ClockFaceView extends RadialViewGroup implements ClockHandView.OnRotateListener {
   private static final float EPSILON = 0.001F;
   private static final int INITIAL_CAPACITY = 12;
   private static final String VALUE_PLACEHOLDER = "";
   private final int clockHandPadding;
   private final ClockHandView clockHandView;
   private float currentHandRotation;
   private final int[] gradientColors;
   private final float[] gradientPositions;
   private final RectF scratch;
   private final ColorStateList textColor;
   private final SparseArray<TextView> textViewPool;
   private final Rect textViewRect;
   private final AccessibilityDelegateCompat valueAccessibilityDelegate;
   private String[] values;

   public ClockFaceView(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public ClockFaceView(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.materialClockStyle);
   }

   public ClockFaceView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.textViewRect = new Rect();
      this.scratch = new RectF();
      this.textViewPool = new SparseArray();
      this.gradientPositions = new float[]{0.0F, 0.9F, 1.0F};
      TypedArray var9 = var1.obtainStyledAttributes(var2, R.styleable.ClockFaceView, var3, R.style.Widget_MaterialComponents_TimePicker_Clock);
      Resources var4 = this.getResources();
      ColorStateList var5 = MaterialResources.getColorStateList(var1, var9, R.styleable.ClockFaceView_clockNumberTextColor);
      this.textColor = var5;
      LayoutInflater.from(var1).inflate(R.layout.material_clockface_view, this, true);
      ClockHandView var6 = (ClockHandView)this.findViewById(R.id.material_clock_hand);
      this.clockHandView = var6;
      this.clockHandPadding = var4.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
      var3 = var5.getDefaultColor();
      var3 = var5.getColorForState(new int[]{16842913}, var3);
      this.gradientColors = new int[]{var3, var3, var5.getDefaultColor()};
      var6.addOnRotateListener(this);
      var3 = AppCompatResources.getColorStateList(var1, R.color.material_timepicker_clockface).getDefaultColor();
      ColorStateList var7 = MaterialResources.getColorStateList(var1, var9, R.styleable.ClockFaceView_clockFaceBackgroundColor);
      if (var7 != null) {
         var3 = var7.getDefaultColor();
      }

      this.setBackgroundColor(var3);
      this.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener(this) {
         final ClockFaceView this$0;

         {
            this.this$0 = var1;
         }

         public boolean onPreDraw() {
            if (!this.this$0.isShown()) {
               return true;
            } else {
               this.this$0.getViewTreeObserver().removeOnPreDrawListener(this);
               int var1 = this.this$0.getHeight() / 2;
               int var3 = this.this$0.clockHandView.getSelectorRadius();
               int var2 = this.this$0.clockHandPadding;
               this.this$0.setRadius(var1 - var3 - var2);
               return true;
            }
         }
      });
      this.setFocusable(true);
      var9.recycle();
      this.valueAccessibilityDelegate = new AccessibilityDelegateCompat(this) {
         final ClockFaceView this$0;

         {
            this.this$0 = var1;
         }

         public void onInitializeAccessibilityNodeInfo(View var1, AccessibilityNodeInfoCompat var2) {
            super.onInitializeAccessibilityNodeInfo(var1, var2);
            int var3 = (Integer)var1.getTag(R.id.material_value_index);
            if (var3 > 0) {
               var2.setTraversalAfter((View)this.this$0.textViewPool.get(var3 - 1));
            }

            var2.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(0, 1, var3, 1, false, var1.isSelected()));
         }
      };
      String[] var8 = new String[12];
      Arrays.fill(var8, "");
      this.setValues(var8, 0);
   }

   private void findIntersectingTextView() {
      RectF var2 = this.clockHandView.getCurrentSelectorBox();

      for(int var1 = 0; var1 < this.textViewPool.size(); ++var1) {
         TextView var3 = (TextView)this.textViewPool.get(var1);
         if (var3 != null) {
            var3.getDrawingRect(this.textViewRect);
            this.textViewRect.offset(var3.getPaddingLeft(), var3.getPaddingTop());
            this.offsetDescendantRectToMyCoords(var3, this.textViewRect);
            this.scratch.set(this.textViewRect);
            RadialGradient var4 = this.getGradientForTextView(var2, this.scratch);
            var3.getPaint().setShader(var4);
            var3.invalidate();
         }
      }

   }

   private RadialGradient getGradientForTextView(RectF var1, RectF var2) {
      return !RectF.intersects(var1, var2) ? null : new RadialGradient(var1.centerX() - this.scratch.left, var1.centerY() - this.scratch.top, var1.width() * 0.5F, this.gradientColors, this.gradientPositions, TileMode.CLAMP);
   }

   private void updateTextViews(int var1) {
      LayoutInflater var6 = LayoutInflater.from(this.getContext());
      int var3 = this.textViewPool.size();

      for(int var2 = 0; var2 < Math.max(this.values.length, var3); ++var2) {
         TextView var5 = (TextView)this.textViewPool.get(var2);
         if (var2 >= this.values.length) {
            this.removeView(var5);
            this.textViewPool.remove(var2);
         } else {
            TextView var4 = var5;
            if (var5 == null) {
               var4 = (TextView)var6.inflate(R.layout.material_clockface_textview, this, false);
               this.textViewPool.put(var2, var4);
               this.addView(var4);
            }

            var4.setVisibility(0);
            var4.setText(this.values[var2]);
            var4.setTag(R.id.material_value_index, var2);
            ViewCompat.setAccessibilityDelegate(var4, this.valueAccessibilityDelegate);
            var4.setTextColor(this.textColor);
            if (var1 != 0) {
               var4.setContentDescription(this.getResources().getString(var1, new Object[]{this.values[var2]}));
            }
         }
      }

   }

   public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo var1) {
      super.onInitializeAccessibilityNodeInfo(var1);
      AccessibilityNodeInfoCompat.wrap(var1).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(1, this.values.length, false, 1));
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
      this.findIntersectingTextView();
   }

   public void onRotate(float var1, boolean var2) {
      if (Math.abs(this.currentHandRotation - var1) > 0.001F) {
         this.currentHandRotation = var1;
         this.findIntersectingTextView();
      }

   }

   public void setHandRotation(float var1) {
      this.clockHandView.setHandRotation(var1);
      this.findIntersectingTextView();
   }

   public void setRadius(int var1) {
      if (var1 != this.getRadius()) {
         super.setRadius(var1);
         this.clockHandView.setCircleRadius(this.getRadius());
      }

   }

   public void setValues(String[] var1, int var2) {
      this.values = var1;
      this.updateTextViews(var2);
   }
}
