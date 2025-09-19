package com.tpln.clauncher.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"},
   d2 = {"Lcom/tpln/clauncher/bean/LockedDatesBean;", "", "currentDate", "", "lockedDates", "", "Lcom/tpln/clauncher/bean/LockedDate;", "(Ljava/lang/String;Ljava/util/List;)V", "getCurrentDate", "()Ljava/lang/String;", "getLockedDates", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class LockedDatesBean {
   private final String currentDate;
   private final List<LockedDate> lockedDates;

   public LockedDatesBean() {
      this((String)null, (List)null, 3, (DefaultConstructorMarker)null);
   }

   public LockedDatesBean(String var1, List<LockedDate> var2) {
      this.currentDate = var1;
      this.lockedDates = var2;
   }

   // $FF: synthetic method
   public LockedDatesBean(String var1, List var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = null;
      }

      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   // $FF: synthetic method
   public static LockedDatesBean copy$default(LockedDatesBean var0, String var1, List var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.currentDate;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.lockedDates;
      }

      return var0.copy(var1, var2);
   }

   public final String component1() {
      return this.currentDate;
   }

   public final List<LockedDate> component2() {
      return this.lockedDates;
   }

   public final LockedDatesBean copy(String var1, List<LockedDate> var2) {
      return new LockedDatesBean(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof LockedDatesBean)) {
         return false;
      } else {
         LockedDatesBean var2 = (LockedDatesBean)var1;
         if (!Intrinsics.areEqual(this.currentDate, var2.currentDate)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.lockedDates, var2.lockedDates);
         }
      }
   }

   public final String getCurrentDate() {
      return this.currentDate;
   }

   public final List<LockedDate> getLockedDates() {
      return this.lockedDates;
   }

   public int hashCode() {
      String var3 = this.currentDate;
      int var2 = 0;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      List var4 = this.lockedDates;
      if (var4 != null) {
         var2 = var4.hashCode();
      }

      return var1 * 31 + var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("LockedDatesBean(currentDate=");
      var1.append(this.currentDate);
      var1.append(", lockedDates=");
      var1.append(this.lockedDates);
      var1.append(')');
      return var1.toString();
   }
}
