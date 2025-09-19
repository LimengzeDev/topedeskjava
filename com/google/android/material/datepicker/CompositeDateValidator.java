package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class CompositeDateValidator implements CalendarConstraints.DateValidator {
   private static final Operator ALL_OPERATOR = new Operator() {
      public int getId() {
         return 2;
      }

      public boolean isValid(List<CalendarConstraints.DateValidator> var1, long var2) {
         Iterator var4 = var1.iterator();

         CalendarConstraints.DateValidator var5;
         do {
            if (!var4.hasNext()) {
               return true;
            }

            var5 = (CalendarConstraints.DateValidator)var4.next();
         } while(var5 == null || var5.isValid(var2));

         return false;
      }
   };
   private static final Operator ANY_OPERATOR = new Operator() {
      public int getId() {
         return 1;
      }

      public boolean isValid(List<CalendarConstraints.DateValidator> var1, long var2) {
         Iterator var5 = var1.iterator();

         CalendarConstraints.DateValidator var4;
         do {
            if (!var5.hasNext()) {
               return false;
            }

            var4 = (CalendarConstraints.DateValidator)var5.next();
         } while(var4 == null || !var4.isValid(var2));

         return true;
      }
   };
   private static final int COMPARATOR_ALL_ID = 2;
   private static final int COMPARATOR_ANY_ID = 1;
   public static final Parcelable.Creator<CompositeDateValidator> CREATOR = new Parcelable.Creator<CompositeDateValidator>() {
      public CompositeDateValidator createFromParcel(Parcel var1) {
         ArrayList var3 = var1.readArrayList(CalendarConstraints.DateValidator.class.getClassLoader());
         int var2 = var1.readInt();
         Operator var4;
         if (var2 == 2) {
            var4 = CompositeDateValidator.ALL_OPERATOR;
         } else if (var2 == 1) {
            var4 = CompositeDateValidator.ANY_OPERATOR;
         } else {
            var4 = CompositeDateValidator.ALL_OPERATOR;
         }

         return new CompositeDateValidator((List)Preconditions.checkNotNull(var3), var4);
      }

      public CompositeDateValidator[] newArray(int var1) {
         return new CompositeDateValidator[var1];
      }
   };
   private final Operator operator;
   private final List<CalendarConstraints.DateValidator> validators;

   private CompositeDateValidator(List<CalendarConstraints.DateValidator> var1, Operator var2) {
      this.validators = var1;
      this.operator = var2;
   }

   // $FF: synthetic method
   CompositeDateValidator(List var1, Operator var2, Object var3) {
      this(var1, var2);
   }

   public static CalendarConstraints.DateValidator allOf(List<CalendarConstraints.DateValidator> var0) {
      return new CompositeDateValidator(var0, ALL_OPERATOR);
   }

   public static CalendarConstraints.DateValidator anyOf(List<CalendarConstraints.DateValidator> var0) {
      return new CompositeDateValidator(var0, ANY_OPERATOR);
   }

   public int describeContents() {
      return 0;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof CompositeDateValidator)) {
         return false;
      } else {
         CompositeDateValidator var3 = (CompositeDateValidator)var1;
         if (!this.validators.equals(var3.validators) || this.operator.getId() != var3.operator.getId()) {
            var2 = false;
         }

         return var2;
      }
   }

   public int hashCode() {
      return this.validators.hashCode();
   }

   public boolean isValid(long var1) {
      return this.operator.isValid(this.validators, var1);
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeList(this.validators);
      var1.writeInt(this.operator.getId());
   }

   private interface Operator {
      int getId();

      boolean isValid(List<CalendarConstraints.DateValidator> var1, long var2);
   }
}
