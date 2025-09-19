package com.android.deskclock.provider;

import android.content.Context;
import com.tpln.crossprocess.R.string;
import java.text.DateFormatSymbols;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001f B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u000e\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\u000e\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0003J\u0016\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\nJ\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\b\u0010\u001d\u001a\u00020\u0018H\u0016J\u0016\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ \u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\nH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\t\u0010\u000b¨\u0006!"},
   d2 = {"Lcom/android/deskclock/provider/Weekdays;", "", "bits", "", "(I)V", "getBits", "()I", "count", "getCount", "isRepeating", "", "()Z", "equals", "other", "getDistanceToNextDay", "time", "Ljava/util/Calendar;", "getDistanceToPreviousDay", "hashCode", "isBitOn", "calendarDay", "setBit", "on", "toAccessibilityString", "", "context", "Landroid/content/Context;", "order", "Lcom/android/deskclock/provider/Weekdays$Order;", "toString", "forceLongNames", "Companion", "Order", "crossprocess_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class Weekdays {
   public static final Weekdays ALL;
   private static final int ALL_DAYS = 127;
   public static final Companion Companion;
   public static final Weekdays MON_TO_FRI;
   private static final int MON_TO_FRI_DAYS = 31;
   public static final Weekdays NONE;
   public static final Weekdays SAT_TO_SUN;
   private static final int SAT_TO_SUN_DAYS = 96;
   private static final Map<Integer, Integer> sCalendarDayToBit;
   private final int bits;

   static {
      Companion var0 = new Companion((DefaultConstructorMarker)null);
      Companion = var0;
      MON_TO_FRI = var0.fromBits(31);
      SAT_TO_SUN = var0.fromBits(96);
      ALL = var0.fromBits(127);
      NONE = var0.fromBits(0);
      Map var1 = (Map)(new LinkedHashMap());
      Integer var2 = 2;
      Integer var3 = 1;
      var1.put(var2, var3);
      var1.put(3, var2);
      var2 = 4;
      var1.put(var2, var2);
      var1.put(5, 8);
      var1.put(6, 16);
      var1.put(7, 32);
      var1.put(var3, 64);
      sCalendarDayToBit = var1;
   }

   private Weekdays(int var1) {
      this.bits = var1 & 127;
   }

   // $FF: synthetic method
   public Weekdays(int var1, DefaultConstructorMarker var2) {
      this(var1);
   }

   @JvmStatic
   public static final Weekdays fromBits(int var0) {
      return Companion.fromBits(var0);
   }

   @JvmStatic
   public static final Weekdays fromCalendarDays(int... var0) {
      return Companion.fromCalendarDays(var0);
   }

   private final String toString(Context var1, Order var2, boolean var3) {
      if (!this.isRepeating()) {
         return "";
      } else {
         String var9;
         if (this.bits == 127) {
            var9 = var1.getString(string.every_day);
            Intrinsics.checkNotNullExpressionValue(var9, "context.getString(R.string.every_day)");
            return var9;
         } else {
            boolean var4;
            if (!var3 && this.getCount() > 1) {
               var4 = false;
            } else {
               var4 = true;
            }

            DateFormatSymbols var6 = new DateFormatSymbols();
            String[] var11;
            if (var4) {
               var11 = var6.getWeekdays();
            } else {
               var11 = var6.getShortWeekdays();
            }

            String var7 = var1.getString(string.day_concat);
            Intrinsics.checkNotNullExpressionValue(var7, "context.getString(R.string.day_concat)");
            StringBuilder var8 = new StringBuilder(40);
            Iterator var10 = var2.getCalendarDays().iterator();

            while(var10.hasNext()) {
               int var5 = ((Number)var10.next()).intValue();
               if (this.isBitOn(var5)) {
                  if (((CharSequence)var8).length() > 0) {
                     var4 = true;
                  } else {
                     var4 = false;
                  }

                  if (var4) {
                     var8.append(var7);
                  }

                  var8.append(var11[var5]);
               }
            }

            var9 = var8.toString();
            Intrinsics.checkNotNullExpressionValue(var9, "builder.toString()");
            return var9;
         }
      }
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && Intrinsics.areEqual(this.getClass(), var1.getClass())) {
         Weekdays var3 = (Weekdays)var1;
         if (this.bits != var3.bits) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public final int getBits() {
      return this.bits;
   }

   public final int getCount() {
      int var2 = 1;

      int var1;
      int var3;
      for(var3 = 0; var2 < 8; var3 = var1) {
         var1 = var3;
         if (this.isBitOn(var2)) {
            var1 = var3 + 1;
         }

         ++var2;
      }

      return var3;
   }

   public final int getDistanceToNextDay(Calendar var1) {
      Intrinsics.checkNotNullParameter(var1, "time");
      int var2 = var1.get(7);

      for(int var3 = 0; var3 < 7; ++var3) {
         if (this.isBitOn(var2)) {
            return var3;
         }

         int var4 = var2 + 1;
         var2 = var4;
         if (var4 > 7) {
            var2 = 1;
         }
      }

      return -1;
   }

   public final int getDistanceToPreviousDay(Calendar var1) {
      Intrinsics.checkNotNullParameter(var1, "time");
      int var2 = var1.get(7);

      for(int var3 = 1; var3 < 8; ++var3) {
         int var4 = var2 - 1;
         var2 = var4;
         if (var4 < 1) {
            var2 = 7;
         }

         if (this.isBitOn(var2)) {
            return var3;
         }
      }

      return -1;
   }

   public int hashCode() {
      return this.bits;
   }

   public final boolean isBitOn(int var1) {
      Integer var3 = (Integer)sCalendarDayToBit.get(var1);
      if (var3 != null) {
         boolean var2;
         if ((var3 & this.bits) > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append(var1);
         var4.append(" is not a valid weekday");
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public final boolean isRepeating() {
      boolean var1;
      if (this.bits != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final Weekdays setBit(int var1, boolean var2) {
      Integer var3 = (Integer)sCalendarDayToBit.get(var1);
      if (var3 != null) {
         var1 = var3;
         if (var2) {
            var1 |= this.bits;
         } else {
            var1 = ~var1 & this.bits;
         }

         return new Weekdays(var1);
      } else {
         return this;
      }
   }

   public final String toAccessibilityString(Context var1, Order var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "order");
      return this.toString(var1, var2, true);
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder(19);
      var2.append("[");
      String var1;
      if (this.isBitOn(2)) {
         if (var2.length() > 1) {
            var1 = " M";
         } else {
            var1 = "M";
         }

         var2.append(var1);
      }

      if (this.isBitOn(3)) {
         if (var2.length() > 1) {
            var1 = " T";
         } else {
            var1 = "T";
         }

         var2.append(var1);
      }

      if (this.isBitOn(4)) {
         if (var2.length() > 1) {
            var1 = " W";
         } else {
            var1 = "W";
         }

         var2.append(var1);
      }

      if (this.isBitOn(5)) {
         if (var2.length() > 1) {
            var1 = " Th";
         } else {
            var1 = "Th";
         }

         var2.append(var1);
      }

      if (this.isBitOn(6)) {
         if (var2.length() > 1) {
            var1 = " F";
         } else {
            var1 = "F";
         }

         var2.append(var1);
      }

      if (this.isBitOn(7)) {
         if (var2.length() > 1) {
            var1 = " Sa";
         } else {
            var1 = "Sa";
         }

         var2.append(var1);
      }

      if (this.isBitOn(1)) {
         if (var2.length() > 1) {
            var1 = " Su";
         } else {
            var1 = "Su";
         }

         var2.append(var1);
      }

      var2.append("]");
      var1 = var2.toString();
      Intrinsics.checkNotNullExpressionValue(var1, "builder.toString()");
      return var1;
   }

   public final String toString(Context var1, Order var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "order");
      return this.toString(var1, var2, false);
   }

   @Metadata(
      d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006H\u0007J\u0014\u0010\u0010\u001a\u00020\u00042\n\u0010\u0011\u001a\u00020\u0012\"\u00020\u0006H\u0007R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"},
      d2 = {"Lcom/android/deskclock/provider/Weekdays$Companion;", "", "()V", "ALL", "Lcom/android/deskclock/provider/Weekdays;", "ALL_DAYS", "", "MON_TO_FRI", "MON_TO_FRI_DAYS", "NONE", "SAT_TO_SUN", "SAT_TO_SUN_DAYS", "sCalendarDayToBit", "", "fromBits", "bits", "fromCalendarDays", "calendarDays", "", "crossprocess_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      @JvmStatic
      public final Weekdays fromBits(int var1) {
         return new Weekdays(var1, (DefaultConstructorMarker)null);
      }

      @JvmStatic
      public final Weekdays fromCalendarDays(int... var1) {
         Intrinsics.checkNotNullParameter(var1, "calendarDays");
         int var5 = var1.length;
         int var3 = 0;

         int var2;
         int var4;
         for(var2 = 0; var3 < var5; var2 = var4) {
            var4 = var1[var3];
            Integer var6 = (Integer)Weekdays.sCalendarDayToBit.get(var4);
            var4 = var2;
            if (var6 != null) {
               var4 = var2 | var6;
            }

            ++var3;
         }

         return new Weekdays(var2, (DefaultConstructorMarker)null);
      }
   }

   @Metadata(
      d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\n\u0010\u0002\u001a\u00020\u0003\"\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"},
      d2 = {"Lcom/android/deskclock/provider/Weekdays$Order;", "", "calendarDays", "", "", "(Ljava/lang/String;I[I)V", "", "getCalendarDays", "()Ljava/util/List;", "SAT_TO_FRI", "SUN_TO_SAT", "MON_TO_SUN", "crossprocess_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static enum Order {
      private static final Order[] $VALUES = $values();
      MON_TO_SUN(new int[]{2, 3, 4, 5, 6, 7, 1}),
      SAT_TO_FRI(new int[]{7, 1, 2, 3, 4, 5, 6}),
      SUN_TO_SAT(new int[]{1, 2, 3, 4, 5, 6, 7});

      private final List<Integer> calendarDays;

      // $FF: synthetic method
      private static final Order[] $values() {
         return new Order[]{SAT_TO_FRI, SUN_TO_SAT, MON_TO_SUN};
      }

      private Order(int... var3) {
         this.calendarDays = ArraysKt.asList(var3);
      }

      public final List<Integer> getCalendarDays() {
         return this.calendarDays;
      }
   }
}
