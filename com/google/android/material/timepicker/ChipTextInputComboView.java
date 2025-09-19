package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.os.LocaleList;
import android.os.Build.VERSION;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.TextWatcherAdapter;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Arrays;

class ChipTextInputComboView extends FrameLayout implements Checkable {
   private final Chip chip;
   private final EditText editText;
   private TextView label;
   private final TextInputLayout textInputLayout;
   private TextWatcher watcher;

   public ChipTextInputComboView(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public ChipTextInputComboView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public ChipTextInputComboView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      LayoutInflater var7 = LayoutInflater.from(var1);
      Chip var6 = (Chip)var7.inflate(R.layout.material_time_chip, this, false);
      this.chip = var6;
      TextInputLayout var5 = (TextInputLayout)var7.inflate(R.layout.material_time_input, this, false);
      this.textInputLayout = var5;
      EditText var8 = var5.getEditText();
      this.editText = var8;
      var8.setVisibility(4);
      TextFormatter var4 = new TextFormatter(this);
      this.watcher = var4;
      var8.addTextChangedListener(var4);
      this.updateHintLocales();
      this.addView(var6);
      this.addView(var5);
      this.label = (TextView)this.findViewById(R.id.material_label);
      var8.setSaveEnabled(false);
   }

   private String formatText(CharSequence var1) {
      return TimeModel.formatText(this.getResources(), var1);
   }

   private void updateHintLocales() {
      if (VERSION.SDK_INT >= 24) {
         LocaleList var1 = this.getContext().getResources().getConfiguration().getLocales();
         this.editText.setImeHintLocales(var1);
      }

   }

   public void addInputFilter(InputFilter var1) {
      InputFilter[] var3 = this.editText.getFilters();
      InputFilter[] var2 = (InputFilter[])Arrays.copyOf(var3, var3.length + 1);
      var2[var3.length] = var1;
      this.editText.setFilters(var2);
   }

   public TextInputLayout getTextInput() {
      return this.textInputLayout;
   }

   public boolean isChecked() {
      return this.chip.isChecked();
   }

   protected void onConfigurationChanged(Configuration var1) {
      super.onConfigurationChanged(var1);
      this.updateHintLocales();
   }

   public void setChecked(boolean var1) {
      this.chip.setChecked(var1);
      EditText var4 = this.editText;
      byte var3 = 0;
      byte var2;
      if (var1) {
         var2 = 0;
      } else {
         var2 = 4;
      }

      var4.setVisibility(var2);
      Chip var5 = this.chip;
      var2 = var3;
      if (var1) {
         var2 = 8;
      }

      var5.setVisibility(var2);
      if (this.isChecked()) {
         this.editText.requestFocus();
         if (!TextUtils.isEmpty(this.editText.getText())) {
            var4 = this.editText;
            var4.setSelection(var4.getText().length());
         }
      }

   }

   public void setChipDelegate(AccessibilityDelegateCompat var1) {
      ViewCompat.setAccessibilityDelegate(this.chip, var1);
   }

   public void setCursorVisible(boolean var1) {
      this.editText.setCursorVisible(var1);
   }

   public void setHelperText(CharSequence var1) {
      this.label.setText(var1);
   }

   public void setOnClickListener(View.OnClickListener var1) {
      this.chip.setOnClickListener(var1);
   }

   public void setTag(int var1, Object var2) {
      this.chip.setTag(var1, var2);
   }

   public void setText(CharSequence var1) {
      this.chip.setText(this.formatText(var1));
      if (!TextUtils.isEmpty(this.editText.getText())) {
         this.editText.removeTextChangedListener(this.watcher);
         this.editText.setText((CharSequence)null);
         this.editText.addTextChangedListener(this.watcher);
      }

   }

   public void toggle() {
      this.chip.toggle();
   }

   private class TextFormatter extends TextWatcherAdapter {
      private static final String DEFAULT_TEXT = "00";
      final ChipTextInputComboView this$0;

      private TextFormatter(ChipTextInputComboView var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      TextFormatter(ChipTextInputComboView var1, Object var2) {
         this(var1);
      }

      public void afterTextChanged(Editable var1) {
         if (TextUtils.isEmpty(var1)) {
            this.this$0.chip.setText(this.this$0.formatText("00"));
         } else {
            this.this$0.chip.setText(this.this$0.formatText(var1));
         }
      }
   }
}
