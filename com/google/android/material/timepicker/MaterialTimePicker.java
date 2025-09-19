package com.google.android.material.timepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.google.android.material.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public final class MaterialTimePicker extends DialogFragment {
   public static final int INPUT_MODE_CLOCK = 0;
   static final String INPUT_MODE_EXTRA = "TIME_PICKER_INPUT_MODE";
   public static final int INPUT_MODE_KEYBOARD = 1;
   static final String TIME_MODEL_EXTRA = "TIME_PICKER_TIME_MODEL";
   static final String TITLE_RES_EXTRA = "TIME_PICKER_TITLE_RES";
   static final String TITLE_TEXT_EXTRA = "TIME_PICKER_TITLE_TEXT";
   private TimePickerPresenter activePresenter;
   private final Set<DialogInterface.OnCancelListener> cancelListeners = new LinkedHashSet();
   private int clockIcon;
   private final Set<DialogInterface.OnDismissListener> dismissListeners = new LinkedHashSet();
   private int inputMode = 0;
   private int keyboardIcon;
   private MaterialButton modeButton;
   private final Set<View.OnClickListener> negativeButtonListeners = new LinkedHashSet();
   private final Set<View.OnClickListener> positiveButtonListeners = new LinkedHashSet();
   private ViewStub textInputStub;
   private LinearLayout textInputView;
   private TimeModel time;
   private TimePickerClockPresenter timePickerClockPresenter;
   private TimePickerTextInputPresenter timePickerTextInputPresenter;
   private TimePickerView timePickerView;
   private int titleResId = 0;
   private String titleText;

   private Pair<Integer, Integer> dataForMode(int var1) {
      if (var1 != 0) {
         if (var1 == 1) {
            return new Pair(this.clockIcon, R.string.material_timepicker_clock_mode_description);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("no icon for mode: ");
            var2.append(var1);
            throw new IllegalArgumentException(var2.toString());
         }
      } else {
         return new Pair(this.keyboardIcon, R.string.material_timepicker_text_input_mode_description);
      }
   }

   private TimePickerPresenter initializeOrRetrieveActivePresenterForMode(int var1) {
      if (var1 == 0) {
         TimePickerClockPresenter var3 = this.timePickerClockPresenter;
         TimePickerClockPresenter var4 = var3;
         if (var3 == null) {
            var4 = new TimePickerClockPresenter(this.timePickerView, this.time);
         }

         this.timePickerClockPresenter = var4;
         return var4;
      } else {
         if (this.timePickerTextInputPresenter == null) {
            LinearLayout var2 = (LinearLayout)this.textInputStub.inflate();
            this.textInputView = var2;
            this.timePickerTextInputPresenter = new TimePickerTextInputPresenter(var2, this.time);
         }

         this.timePickerTextInputPresenter.clearCheck();
         return this.timePickerTextInputPresenter;
      }
   }

   private static MaterialTimePicker newInstance(Builder var0) {
      MaterialTimePicker var1 = new MaterialTimePicker();
      Bundle var2 = new Bundle();
      var2.putParcelable("TIME_PICKER_TIME_MODEL", var0.time);
      var2.putInt("TIME_PICKER_INPUT_MODE", var0.inputMode);
      var2.putInt("TIME_PICKER_TITLE_RES", var0.titleTextResId);
      if (var0.titleText != null) {
         var2.putString("TIME_PICKER_TITLE_TEXT", var0.titleText.toString());
      }

      var1.setArguments(var2);
      return var1;
   }

   private void restoreState(Bundle var1) {
      if (var1 != null) {
         TimeModel var2 = (TimeModel)var1.getParcelable("TIME_PICKER_TIME_MODEL");
         this.time = var2;
         if (var2 == null) {
            this.time = new TimeModel();
         }

         this.inputMode = var1.getInt("TIME_PICKER_INPUT_MODE", 0);
         this.titleResId = var1.getInt("TIME_PICKER_TITLE_RES", 0);
         this.titleText = var1.getString("TIME_PICKER_TITLE_TEXT");
      }
   }

   private void updateInputMode(MaterialButton var1) {
      TimePickerPresenter var2 = this.activePresenter;
      if (var2 != null) {
         var2.hide();
      }

      var2 = this.initializeOrRetrieveActivePresenterForMode(this.inputMode);
      this.activePresenter = var2;
      var2.show();
      this.activePresenter.invalidate();
      Pair var3 = this.dataForMode(this.inputMode);
      var1.setIconResource((Integer)var3.first);
      var1.setContentDescription(this.getResources().getString((Integer)var3.second));
   }

   public boolean addOnCancelListener(DialogInterface.OnCancelListener var1) {
      return this.cancelListeners.add(var1);
   }

   public boolean addOnDismissListener(DialogInterface.OnDismissListener var1) {
      return this.dismissListeners.add(var1);
   }

   public boolean addOnNegativeButtonClickListener(View.OnClickListener var1) {
      return this.negativeButtonListeners.add(var1);
   }

   public boolean addOnPositiveButtonClickListener(View.OnClickListener var1) {
      return this.positiveButtonListeners.add(var1);
   }

   public void clearOnCancelListeners() {
      this.cancelListeners.clear();
   }

   public void clearOnDismissListeners() {
      this.dismissListeners.clear();
   }

   public void clearOnNegativeButtonClickListeners() {
      this.negativeButtonListeners.clear();
   }

   public void clearOnPositiveButtonClickListeners() {
      this.positiveButtonListeners.clear();
   }

   public int getHour() {
      return this.time.hour % 24;
   }

   public int getInputMode() {
      return this.inputMode;
   }

   public int getMinute() {
      return this.time.minute;
   }

   TimePickerClockPresenter getTimePickerClockPresenter() {
      return this.timePickerClockPresenter;
   }

   public final void onCancel(DialogInterface var1) {
      Iterator var2 = this.cancelListeners.iterator();

      while(var2.hasNext()) {
         ((DialogInterface.OnCancelListener)var2.next()).onCancel(var1);
      }

      super.onCancel(var1);
   }

   public void onCreate(Bundle var1) {
      super.onCreate(var1);
      Bundle var2 = var1;
      if (var1 == null) {
         var2 = this.getArguments();
      }

      this.restoreState(var2);
   }

   public final Dialog onCreateDialog(Bundle var1) {
      TypedValue var3 = MaterialAttributes.resolve(this.requireContext(), R.attr.materialTimePickerTheme);
      Context var6 = this.requireContext();
      int var2;
      if (var3 == null) {
         var2 = 0;
      } else {
         var2 = var3.data;
      }

      Dialog var8 = new Dialog(var6, var2);
      Context var4 = var8.getContext();
      var2 = MaterialAttributes.resolveOrThrow(var4, R.attr.colorSurface, MaterialTimePicker.class.getCanonicalName());
      MaterialShapeDrawable var7 = new MaterialShapeDrawable(var4, (AttributeSet)null, R.attr.materialTimePickerStyle, R.style.Widget_MaterialComponents_TimePicker);
      TypedArray var5 = var4.obtainStyledAttributes((AttributeSet)null, R.styleable.MaterialTimePicker, R.attr.materialTimePickerStyle, R.style.Widget_MaterialComponents_TimePicker);
      this.clockIcon = var5.getResourceId(R.styleable.MaterialTimePicker_clockIcon, 0);
      this.keyboardIcon = var5.getResourceId(R.styleable.MaterialTimePicker_keyboardIcon, 0);
      var5.recycle();
      var7.initializeElevationOverlay(var4);
      var7.setFillColor(ColorStateList.valueOf(var2));
      Window var9 = var8.getWindow();
      var9.setBackgroundDrawable(var7);
      var9.requestFeature(1);
      var9.setLayout(-2, -2);
      return var8;
   }

   public final View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
      ViewGroup var5 = (ViewGroup)var1.inflate(R.layout.material_timepicker_dialog, var2);
      TimePickerView var6 = (TimePickerView)var5.findViewById(R.id.material_timepicker_view);
      this.timePickerView = var6;
      var6.setOnDoubleTapListener(new TimePickerView.OnDoubleTapListener(this) {
         final MaterialTimePicker this$0;

         {
            this.this$0 = var1;
         }

         public void onDoubleTap() {
            this.this$0.inputMode = 1;
            MaterialTimePicker var1 = this.this$0;
            var1.updateInputMode(var1.modeButton);
            this.this$0.timePickerTextInputPresenter.resetChecked();
         }
      });
      this.textInputStub = (ViewStub)var5.findViewById(R.id.material_textinput_timepicker);
      this.modeButton = (MaterialButton)var5.findViewById(R.id.material_timepicker_mode_button);
      TextView var7 = (TextView)var5.findViewById(R.id.header_title);
      if (!TextUtils.isEmpty(this.titleText)) {
         var7.setText(this.titleText);
      }

      int var4 = this.titleResId;
      if (var4 != 0) {
         var7.setText(var4);
      }

      this.updateInputMode(this.modeButton);
      ((Button)var5.findViewById(R.id.material_timepicker_ok_button)).setOnClickListener(new View.OnClickListener(this) {
         final MaterialTimePicker this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            Iterator var2 = this.this$0.positiveButtonListeners.iterator();

            while(var2.hasNext()) {
               ((View.OnClickListener)var2.next()).onClick(var1);
            }

            this.this$0.dismiss();
         }
      });
      ((Button)var5.findViewById(R.id.material_timepicker_cancel_button)).setOnClickListener(new View.OnClickListener(this) {
         final MaterialTimePicker this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            Iterator var2 = this.this$0.negativeButtonListeners.iterator();

            while(var2.hasNext()) {
               ((View.OnClickListener)var2.next()).onClick(var1);
            }

            this.this$0.dismiss();
         }
      });
      this.modeButton.setOnClickListener(new View.OnClickListener(this) {
         final MaterialTimePicker this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            MaterialTimePicker var3 = this.this$0;
            byte var2;
            if (var3.inputMode == 0) {
               var2 = 1;
            } else {
               var2 = 0;
            }

            var3.inputMode = var2;
            var3 = this.this$0;
            var3.updateInputMode(var3.modeButton);
         }
      });
      return var5;
   }

   public final void onDismiss(DialogInterface var1) {
      Iterator var2 = this.dismissListeners.iterator();

      while(var2.hasNext()) {
         ((DialogInterface.OnDismissListener)var2.next()).onDismiss(var1);
      }

      ViewGroup var3 = (ViewGroup)this.getView();
      if (var3 != null) {
         var3.removeAllViews();
      }

      super.onDismiss(var1);
   }

   public void onSaveInstanceState(Bundle var1) {
      super.onSaveInstanceState(var1);
      var1.putParcelable("TIME_PICKER_TIME_MODEL", this.time);
      var1.putInt("TIME_PICKER_INPUT_MODE", this.inputMode);
      var1.putInt("TIME_PICKER_TITLE_RES", this.titleResId);
      var1.putString("TIME_PICKER_TITLE_TEXT", this.titleText);
   }

   public boolean removeOnCancelListener(DialogInterface.OnCancelListener var1) {
      return this.cancelListeners.remove(var1);
   }

   public boolean removeOnDismissListener(DialogInterface.OnDismissListener var1) {
      return this.dismissListeners.remove(var1);
   }

   public boolean removeOnNegativeButtonClickListener(View.OnClickListener var1) {
      return this.negativeButtonListeners.remove(var1);
   }

   public boolean removeOnPositiveButtonClickListener(View.OnClickListener var1) {
      return this.positiveButtonListeners.remove(var1);
   }

   public static final class Builder {
      private int inputMode;
      private TimeModel time = new TimeModel();
      private CharSequence titleText;
      private int titleTextResId = 0;

      public MaterialTimePicker build() {
         return MaterialTimePicker.newInstance(this);
      }

      public Builder setHour(int var1) {
         this.time.setHourOfDay(var1);
         return this;
      }

      public Builder setInputMode(int var1) {
         this.inputMode = var1;
         return this;
      }

      public Builder setMinute(int var1) {
         this.time.setMinute(var1);
         return this;
      }

      public Builder setTimeFormat(int var1) {
         int var3 = this.time.hour;
         int var2 = this.time.minute;
         TimeModel var4 = new TimeModel(var1);
         this.time = var4;
         var4.setMinute(var2);
         this.time.setHourOfDay(var3);
         return this;
      }

      public Builder setTitleText(int var1) {
         this.titleTextResId = var1;
         return this;
      }

      public Builder setTitleText(CharSequence var1) {
         this.titleText = var1;
         return this;
      }
   }
}
