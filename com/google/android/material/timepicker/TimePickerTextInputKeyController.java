package com.google.android.material.timepicker;

import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;

class TimePickerTextInputKeyController implements TextView.OnEditorActionListener, View.OnKeyListener {
   private final ChipTextInputComboView hourLayoutComboView;
   private boolean keyListenerRunning = false;
   private final ChipTextInputComboView minuteLayoutComboView;
   private final TimeModel time;

   TimePickerTextInputKeyController(ChipTextInputComboView var1, ChipTextInputComboView var2, TimeModel var3) {
      this.hourLayoutComboView = var1;
      this.minuteLayoutComboView = var2;
      this.time = var3;
   }

   private void moveSelection(int var1) {
      ChipTextInputComboView var4 = this.minuteLayoutComboView;
      boolean var3 = true;
      boolean var2;
      if (var1 == 12) {
         var2 = true;
      } else {
         var2 = false;
      }

      var4.setChecked(var2);
      var4 = this.hourLayoutComboView;
      if (var1 == 10) {
         var2 = var3;
      } else {
         var2 = false;
      }

      var4.setChecked(var2);
      this.time.selection = var1;
   }

   private boolean onHourKeyPress(int var1, KeyEvent var2, EditText var3) {
      Editable var4 = var3.getText();
      if (var4 == null) {
         return false;
      } else {
         boolean var5;
         if (var1 >= 7 && var1 <= 16 && var2.getAction() == 1 && var3.getSelectionStart() == 2 && var4.length() == 2) {
            var5 = true;
         } else {
            var5 = false;
         }

         if (var5) {
            this.moveSelection(12);
            return true;
         } else {
            return false;
         }
      }
   }

   private boolean onMinuteKeyPress(int var1, KeyEvent var2, EditText var3) {
      boolean var4;
      if (var1 == 67 && var2.getAction() == 0 && TextUtils.isEmpty(var3.getText())) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         this.moveSelection(10);
         return true;
      } else {
         return false;
      }
   }

   public void bind() {
      TextInputLayout var2 = this.hourLayoutComboView.getTextInput();
      TextInputLayout var1 = this.minuteLayoutComboView.getTextInput();
      EditText var4 = var2.getEditText();
      EditText var3 = var1.getEditText();
      var4.setImeOptions(268435461);
      var3.setImeOptions(268435462);
      var4.setOnEditorActionListener(this);
      var4.setOnKeyListener(this);
      var3.setOnKeyListener(this);
   }

   public boolean onEditorAction(TextView var1, int var2, KeyEvent var3) {
      boolean var4;
      if (var2 == 5) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         this.moveSelection(12);
      }

      return var4;
   }

   public boolean onKey(View var1, int var2, KeyEvent var3) {
      if (this.keyListenerRunning) {
         return false;
      } else {
         this.keyListenerRunning = true;
         EditText var5 = (EditText)var1;
         boolean var4;
         if (this.time.selection == 12) {
            var4 = this.onMinuteKeyPress(var2, var3, var5);
         } else {
            var4 = this.onHourKeyPress(var2, var3, var5);
         }

         this.keyListenerRunning = false;
         return var4;
      }
   }
}
