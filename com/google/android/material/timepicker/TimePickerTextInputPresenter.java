package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import com.google.android.material.R;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.TextWatcherAdapter;
import java.lang.reflect.Field;
import java.util.Locale;

class TimePickerTextInputPresenter implements TimePickerView.OnSelectionChange, TimePickerPresenter {
   private final TimePickerTextInputKeyController controller;
   private final EditText hourEditText;
   private final ChipTextInputComboView hourTextInput;
   private final TextWatcher hourTextWatcher = new TextWatcherAdapter(this) {
      final TimePickerTextInputPresenter this$0;

      {
         this.this$0 = var1;
      }

      public void afterTextChanged(Editable var1) {
         try {
            if (TextUtils.isEmpty(var1)) {
               this.this$0.time.setHour(0);
               return;
            }

            int var2 = Integer.parseInt(var1.toString());
            this.this$0.time.setHour(var2);
         } catch (NumberFormatException var3) {
         }

      }
   };
   private final EditText minuteEditText;
   private final ChipTextInputComboView minuteTextInput;
   private final TextWatcher minuteTextWatcher = new TextWatcherAdapter(this) {
      final TimePickerTextInputPresenter this$0;

      {
         this.this$0 = var1;
      }

      public void afterTextChanged(Editable var1) {
         try {
            if (TextUtils.isEmpty(var1)) {
               this.this$0.time.setMinute(0);
               return;
            }

            int var2 = Integer.parseInt(var1.toString());
            this.this$0.time.setMinute(var2);
         } catch (NumberFormatException var3) {
         }

      }
   };
   private final TimeModel time;
   private final LinearLayout timePickerView;
   private MaterialButtonToggleGroup toggle;

   public TimePickerTextInputPresenter(LinearLayout var1, TimeModel var2) {
      this.timePickerView = var1;
      this.time = var2;
      Resources var8 = var1.getResources();
      ChipTextInputComboView var4 = (ChipTextInputComboView)var1.findViewById(R.id.material_minute_text_input);
      this.minuteTextInput = var4;
      ChipTextInputComboView var5 = (ChipTextInputComboView)var1.findViewById(R.id.material_hour_text_input);
      this.hourTextInput = var5;
      TextView var7 = (TextView)var4.findViewById(R.id.material_label);
      TextView var6 = (TextView)var5.findViewById(R.id.material_label);
      var7.setText(var8.getString(R.string.material_timepicker_minute));
      var6.setText(var8.getString(R.string.material_timepicker_hour));
      var4.setTag(R.id.selection_type, 12);
      var5.setTag(R.id.selection_type, 10);
      if (var2.format == 0) {
         this.setupPeriodToggle();
      }

      View.OnClickListener var9 = new View.OnClickListener(this) {
         final TimePickerTextInputPresenter this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            this.this$0.onSelectionChanged((Integer)var1.getTag(R.id.selection_type));
         }
      };
      var5.setOnClickListener(var9);
      var4.setOnClickListener(var9);
      var5.addInputFilter(var2.getHourInputValidator());
      var4.addInputFilter(var2.getMinuteInputValidator());
      EditText var11 = var5.getTextInput().getEditText();
      this.hourEditText = var11;
      EditText var10 = var4.getTextInput().getEditText();
      this.minuteEditText = var10;
      if (VERSION.SDK_INT < 21) {
         int var3 = MaterialColors.getColor(var1, R.attr.colorPrimary);
         setCursorDrawableColor(var11, var3);
         setCursorDrawableColor(var10, var3);
      }

      this.controller = new TimePickerTextInputKeyController(var5, var4, var2);
      var5.setChipDelegate(new ClickActionDelegate(var1.getContext(), R.string.material_hour_selection));
      var4.setChipDelegate(new ClickActionDelegate(var1.getContext(), R.string.material_minute_selection));
      this.initialize();
   }

   private void addTextWatchers() {
      this.hourEditText.addTextChangedListener(this.hourTextWatcher);
      this.minuteEditText.addTextChangedListener(this.minuteTextWatcher);
   }

   private void removeTextWatchers() {
      this.hourEditText.removeTextChangedListener(this.hourTextWatcher);
      this.minuteEditText.removeTextChangedListener(this.minuteTextWatcher);
   }

   private static void setCursorDrawableColor(EditText var0, int var1) {
      try {
         Context var3 = var0.getContext();
         Field var4 = TextView.class.getDeclaredField("mCursorDrawableRes");
         var4.setAccessible(true);
         int var2 = var4.getInt(var0);
         var4 = TextView.class.getDeclaredField("mEditor");
         var4.setAccessible(true);
         Object var7 = var4.get(var0);
         var4 = var7.getClass().getDeclaredField("mCursorDrawable");
         var4.setAccessible(true);
         Drawable var8 = AppCompatResources.getDrawable(var3, var2);
         var8.setColorFilter(var1, Mode.SRC_IN);
         var4.set(var7, new Drawable[]{var8, var8});
      } finally {
         return;
      }

   }

   private void setTime(TimeModel var1) {
      this.removeTextWatchers();
      Locale var3 = this.timePickerView.getResources().getConfiguration().locale;
      String var2 = String.format(var3, "%02d", var1.minute);
      String var4 = String.format(var3, "%02d", var1.getHourForDisplay());
      this.minuteTextInput.setText(var2);
      this.hourTextInput.setText(var4);
      this.addTextWatchers();
      this.updateSelection();
   }

   private void setupPeriodToggle() {
      MaterialButtonToggleGroup var1 = (MaterialButtonToggleGroup)this.timePickerView.findViewById(R.id.material_clock_period_toggle);
      this.toggle = var1;
      var1.addOnButtonCheckedListener(new MaterialButtonToggleGroup.OnButtonCheckedListener(this) {
         final TimePickerTextInputPresenter this$0;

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

            this.this$0.time.setPeriod(var4);
         }
      });
      this.toggle.setVisibility(0);
      this.updateSelection();
   }

   private void updateSelection() {
      MaterialButtonToggleGroup var2 = this.toggle;
      if (var2 != null) {
         int var1;
         if (this.time.period == 0) {
            var1 = R.id.material_clock_period_am_button;
         } else {
            var1 = R.id.material_clock_period_pm_button;
         }

         var2.check(var1);
      }
   }

   public void clearCheck() {
      this.minuteTextInput.setChecked(false);
      this.hourTextInput.setChecked(false);
   }

   public void hide() {
      View var2 = this.timePickerView.getFocusedChild();
      if (var2 == null) {
         this.timePickerView.setVisibility(8);
      } else {
         InputMethodManager var1 = (InputMethodManager)ContextCompat.getSystemService(this.timePickerView.getContext(), InputMethodManager.class);
         if (var1 != null) {
            var1.hideSoftInputFromWindow(var2.getWindowToken(), 0);
         }

         this.timePickerView.setVisibility(8);
      }
   }

   public void initialize() {
      this.addTextWatchers();
      this.setTime(this.time);
      this.controller.bind();
   }

   public void invalidate() {
      this.setTime(this.time);
   }

   public void onSelectionChanged(int var1) {
      this.time.selection = var1;
      ChipTextInputComboView var4 = this.minuteTextInput;
      boolean var3 = true;
      boolean var2;
      if (var1 == 12) {
         var2 = true;
      } else {
         var2 = false;
      }

      var4.setChecked(var2);
      var4 = this.hourTextInput;
      if (var1 == 10) {
         var2 = var3;
      } else {
         var2 = false;
      }

      var4.setChecked(var2);
      this.updateSelection();
   }

   public void resetChecked() {
      ChipTextInputComboView var4 = this.minuteTextInput;
      int var1 = this.time.selection;
      boolean var3 = true;
      boolean var2;
      if (var1 == 12) {
         var2 = true;
      } else {
         var2 = false;
      }

      var4.setChecked(var2);
      var4 = this.hourTextInput;
      if (this.time.selection == 10) {
         var2 = var3;
      } else {
         var2 = false;
      }

      var4.setChecked(var2);
   }

   public void show() {
      this.timePickerView.setVisibility(0);
   }
}
