package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

public final class MaterialTextInputPicker<S> extends PickerFragment<S> {
   private static final String CALENDAR_CONSTRAINTS_KEY = "CALENDAR_CONSTRAINTS_KEY";
   private static final String DATE_SELECTOR_KEY = "DATE_SELECTOR_KEY";
   private static final String THEME_RES_ID_KEY = "THEME_RES_ID_KEY";
   private CalendarConstraints calendarConstraints;
   private DateSelector<S> dateSelector;
   private int themeResId;

   static <T> MaterialTextInputPicker<T> newInstance(DateSelector<T> var0, int var1, CalendarConstraints var2) {
      MaterialTextInputPicker var3 = new MaterialTextInputPicker();
      Bundle var4 = new Bundle();
      var4.putInt("THEME_RES_ID_KEY", var1);
      var4.putParcelable("DATE_SELECTOR_KEY", var0);
      var4.putParcelable("CALENDAR_CONSTRAINTS_KEY", var2);
      var3.setArguments(var4);
      return var3;
   }

   public DateSelector<S> getDateSelector() {
      DateSelector var1 = this.dateSelector;
      if (var1 != null) {
         return var1;
      } else {
         throw new IllegalStateException("dateSelector should not be null. Use MaterialTextInputPicker#newInstance() to create this fragment with a DateSelector, and call this method after the fragment has been created.");
      }
   }

   public void onCreate(Bundle var1) {
      super.onCreate(var1);
      Bundle var2 = var1;
      if (var1 == null) {
         var2 = this.getArguments();
      }

      this.themeResId = var2.getInt("THEME_RES_ID_KEY");
      this.dateSelector = (DateSelector)var2.getParcelable("DATE_SELECTOR_KEY");
      this.calendarConstraints = (CalendarConstraints)var2.getParcelable("CALENDAR_CONSTRAINTS_KEY");
   }

   public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
      var1 = var1.cloneInContext(new ContextThemeWrapper(this.getContext(), this.themeResId));
      return this.dateSelector.onCreateTextInputView(var1, var2, var3, this.calendarConstraints, new OnSelectionChangedListener<S>(this) {
         final MaterialTextInputPicker this$0;

         {
            this.this$0 = var1;
         }

         public void onIncompleteSelectionChanged() {
            Iterator var1 = this.this$0.onSelectionChangedListeners.iterator();

            while(var1.hasNext()) {
               ((OnSelectionChangedListener)var1.next()).onIncompleteSelectionChanged();
            }

         }

         public void onSelectionChanged(S var1) {
            Iterator var2 = this.this$0.onSelectionChangedListeners.iterator();

            while(var2.hasNext()) {
               ((OnSelectionChangedListener)var2.next()).onSelectionChanged(var1);
            }

         }
      });
   }

   public void onSaveInstanceState(Bundle var1) {
      super.onSaveInstanceState(var1);
      var1.putInt("THEME_RES_ID_KEY", this.themeResId);
      var1.putParcelable("DATE_SELECTOR_KEY", this.dateSelector);
      var1.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.calendarConstraints);
   }
}
