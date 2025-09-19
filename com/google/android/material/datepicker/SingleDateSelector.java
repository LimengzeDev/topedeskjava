package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.core.util.Pair;
import com.google.android.material.R;
import com.google.android.material.internal.ManufacturerUtils;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

public class SingleDateSelector implements DateSelector<Long> {
   public static final Parcelable.Creator<SingleDateSelector> CREATOR = new Parcelable.Creator<SingleDateSelector>() {
      public SingleDateSelector createFromParcel(Parcel var1) {
         SingleDateSelector var2 = new SingleDateSelector();
         var2.selectedItem = (Long)var1.readValue(Long.class.getClassLoader());
         return var2;
      }

      public SingleDateSelector[] newArray(int var1) {
         return new SingleDateSelector[var1];
      }
   };
   private Long selectedItem;

   private void clearSelection() {
      this.selectedItem = null;
   }

   public int describeContents() {
      return 0;
   }

   public int getDefaultThemeResId(Context var1) {
      return MaterialAttributes.resolveOrThrow(var1, R.attr.materialCalendarTheme, MaterialDatePicker.class.getCanonicalName());
   }

   public int getDefaultTitleResId() {
      return R.string.mtrl_picker_date_header_title;
   }

   public Collection<Long> getSelectedDays() {
      ArrayList var1 = new ArrayList();
      Long var2 = this.selectedItem;
      if (var2 != null) {
         var1.add(var2);
      }

      return var1;
   }

   public Collection<Pair<Long, Long>> getSelectedRanges() {
      return new ArrayList();
   }

   public Long getSelection() {
      return this.selectedItem;
   }

   public String getSelectionDisplayString(Context var1) {
      Resources var3 = var1.getResources();
      Long var2 = this.selectedItem;
      if (var2 == null) {
         return var3.getString(R.string.mtrl_picker_date_header_unselected);
      } else {
         String var4 = DateStrings.getYearMonthDay(var2);
         return var3.getString(R.string.mtrl_picker_date_header_selected, new Object[]{var4});
      }
   }

   public boolean isSelectionComplete() {
      boolean var1;
      if (this.selectedItem != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public View onCreateTextInputView(LayoutInflater var1, ViewGroup var2, Bundle var3, CalendarConstraints var4, OnSelectionChangedListener<Long> var5) {
      View var11 = var1.inflate(R.layout.mtrl_picker_text_input_date, var2, false);
      TextInputLayout var9 = (TextInputLayout)var11.findViewById(R.id.mtrl_picker_text_input_date);
      EditText var8 = var9.getEditText();
      if (ManufacturerUtils.isDateInputKeyboardMissingSeparatorCharacters()) {
         var8.setInputType(17);
      }

      SimpleDateFormat var10 = UtcDates.getTextInputFormat();
      String var6 = UtcDates.getTextInputHint(var11.getResources(), var10);
      var9.setPlaceholderText(var6);
      Long var7 = this.selectedItem;
      if (var7 != null) {
         var8.setText(var10.format(var7));
      }

      var8.addTextChangedListener(new DateFormatTextWatcher(this, var6, var10, var9, var4, var5) {
         final SingleDateSelector this$0;
         final OnSelectionChangedListener val$listener;

         {
            this.this$0 = var1;
            this.val$listener = var6;
         }

         void onInvalidDate() {
            this.val$listener.onIncompleteSelectionChanged();
         }

         void onValidDate(Long var1) {
            if (var1 == null) {
               this.this$0.clearSelection();
            } else {
               this.this$0.select(var1);
            }

            this.val$listener.onSelectionChanged(this.this$0.getSelection());
         }
      });
      ViewUtils.requestFocusAndShowKeyboard(var8);
      return var11;
   }

   public void select(long var1) {
      this.selectedItem = var1;
   }

   public void setSelection(Long var1) {
      if (var1 == null) {
         var1 = null;
      } else {
         var1 = UtcDates.canonicalYearMonthDay(var1);
      }

      this.selectedItem = var1;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeValue(this.selectedItem);
   }
}
