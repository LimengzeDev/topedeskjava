package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import java.util.Locale;

class TimePickerView extends ConstraintLayout implements TimePickerControls {
   private final ClockFaceView clockFace;
   private final ClockHandView clockHandView;
   private final Chip hourView;
   private final Chip minuteView;
   private OnDoubleTapListener onDoubleTapListener;
   private OnPeriodChangeListener onPeriodChangeListener;
   private OnSelectionChange onSelectionChangeListener;
   private final View.OnClickListener selectionListener;
   private final MaterialButtonToggleGroup toggle;

   public TimePickerView(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public TimePickerView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public TimePickerView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.selectionListener = new View.OnClickListener(this) {
         final TimePickerView this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            if (this.this$0.onSelectionChangeListener != null) {
               this.this$0.onSelectionChangeListener.onSelectionChanged((Integer)var1.getTag(R.id.selection_type));
            }

         }
      };
      LayoutInflater.from(var1).inflate(R.layout.material_timepicker, this);
      this.clockFace = (ClockFaceView)this.findViewById(R.id.material_clock_face);
      MaterialButtonToggleGroup var4 = (MaterialButtonToggleGroup)this.findViewById(R.id.material_clock_period_toggle);
      this.toggle = var4;
      var4.addOnButtonCheckedListener(new MaterialButtonToggleGroup.OnButtonCheckedListener(this) {
         final TimePickerView this$0;

         {
            this.this$0 = var1;
         }

         public void onButtonChecked(MaterialButtonToggleGroup var1, int var2, boolean var3) {
            byte var4;
            if (var2 == R.id.material_clock_period_pm_button) {
               var4 = 1;
            } else {
               var4 = 0;
            }

            if (this.this$0.onPeriodChangeListener != null && var3) {
               this.this$0.onPeriodChangeListener.onPeriodChange(var4);
            }

         }
      });
      this.minuteView = (Chip)this.findViewById(R.id.material_minute_tv);
      this.hourView = (Chip)this.findViewById(R.id.material_hour_tv);
      this.clockHandView = (ClockHandView)this.findViewById(R.id.material_clock_hand);
      this.setupDoubleTap();
      this.setUpDisplay();
   }

   private void setUpDisplay() {
      this.minuteView.setTag(R.id.selection_type, 12);
      this.hourView.setTag(R.id.selection_type, 10);
      this.minuteView.setOnClickListener(this.selectionListener);
      this.hourView.setOnClickListener(this.selectionListener);
   }

   private void setupDoubleTap() {
      View.OnTouchListener var1 = new View.OnTouchListener(this, new GestureDetector(this.getContext(), new GestureDetector.SimpleOnGestureListener(this) {
         final TimePickerView this$0;

         {
            this.this$0 = var1;
         }

         public boolean onDoubleTap(MotionEvent var1) {
            boolean var2 = super.onDoubleTap(var1);
            if (this.this$0.onDoubleTapListener != null) {
               this.this$0.onDoubleTapListener.onDoubleTap();
            }

            return var2;
         }
      })) {
         final TimePickerView this$0;
         final GestureDetector val$gestureDetector;

         {
            this.this$0 = var1;
            this.val$gestureDetector = var2;
         }

         public boolean onTouch(View var1, MotionEvent var2) {
            return ((Checkable)var1).isChecked() ? this.val$gestureDetector.onTouchEvent(var2) : false;
         }
      };
      this.minuteView.setOnTouchListener(var1);
      this.hourView.setOnTouchListener(var1);
   }

   private void updateToggleConstraints() {
      if (this.toggle.getVisibility() == 0) {
         ConstraintSet var3 = new ConstraintSet();
         var3.clone((ConstraintLayout)this);
         int var1 = ViewCompat.getLayoutDirection(this);
         byte var2 = 1;
         boolean var4;
         if (var1 == 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4) {
            var2 = 2;
         }

         var3.clear(R.id.material_clock_display, var2);
         var3.applyTo(this);
      }

   }

   public void addOnRotateListener(ClockHandView.OnRotateListener var1) {
      this.clockHandView.addOnRotateListener(var1);
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      this.updateToggleConstraints();
   }

   protected void onVisibilityChanged(View var1, int var2) {
      super.onVisibilityChanged(var1, var2);
      if (var1 == this && var2 == 0) {
         this.updateToggleConstraints();
      }

   }

   public void setActiveSelection(int var1) {
      Chip var4 = this.minuteView;
      boolean var3 = true;
      boolean var2;
      if (var1 == 12) {
         var2 = true;
      } else {
         var2 = false;
      }

      var4.setChecked(var2);
      var4 = this.hourView;
      if (var1 == 10) {
         var2 = var3;
      } else {
         var2 = false;
      }

      var4.setChecked(var2);
   }

   public void setAnimateOnTouchUp(boolean var1) {
      this.clockHandView.setAnimateOnTouchUp(var1);
   }

   public void setHandRotation(float var1) {
      this.clockHandView.setHandRotation(var1);
   }

   public void setHandRotation(float var1, boolean var2) {
      this.clockHandView.setHandRotation(var1, var2);
   }

   public void setHourClickDelegate(AccessibilityDelegateCompat var1) {
      ViewCompat.setAccessibilityDelegate(this.minuteView, var1);
   }

   public void setMinuteHourDelegate(AccessibilityDelegateCompat var1) {
      ViewCompat.setAccessibilityDelegate(this.hourView, var1);
   }

   public void setOnActionUpListener(ClockHandView.OnActionUpListener var1) {
      this.clockHandView.setOnActionUpListener(var1);
   }

   void setOnDoubleTapListener(OnDoubleTapListener var1) {
      this.onDoubleTapListener = var1;
   }

   void setOnPeriodChangeListener(OnPeriodChangeListener var1) {
      this.onPeriodChangeListener = var1;
   }

   void setOnSelectionChangeListener(OnSelectionChange var1) {
      this.onSelectionChangeListener = var1;
   }

   public void setValues(String[] var1, int var2) {
      this.clockFace.setValues(var1, var2);
   }

   public void showToggle() {
      this.toggle.setVisibility(0);
   }

   public void updateTime(int var1, int var2, int var3) {
      if (var1 == 1) {
         var1 = R.id.material_clock_period_pm_button;
      } else {
         var1 = R.id.material_clock_period_am_button;
      }

      this.toggle.check(var1);
      Locale var5 = this.getResources().getConfiguration().locale;
      String var4 = String.format(var5, "%02d", var3);
      String var6 = String.format(var5, "%02d", var2);
      this.minuteView.setText(var4);
      this.hourView.setText(var6);
   }

   interface OnDoubleTapListener {
      void onDoubleTap();
   }

   interface OnPeriodChangeListener {
      void onPeriodChange(int var1);
   }

   interface OnSelectionChange {
      void onSelectionChanged(int var1);
   }
}
