package com.tpln.clauncher.bean;

import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001b\u001a\u00020\nHÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"},
   d2 = {"Lcom/tpln/clauncher/bean/PlanType;", "", "isDot", "", "currentDate", "Ljava/util/Date;", "duration", "", "times", "", "", "(ZLjava/util/Date;ILjava/util/List;)V", "getCurrentDate", "()Ljava/util/Date;", "getDuration", "()I", "()Z", "getTimes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PlanType {
   private final Date currentDate;
   private final int duration;
   private final boolean isDot;
   private final List<String> times;

   public PlanType(boolean var1, Date var2, int var3, List<String> var4) {
      Intrinsics.checkNotNullParameter(var4, "times");
      super();
      this.isDot = var1;
      this.currentDate = var2;
      this.duration = var3;
      this.times = var4;
   }

   // $FF: synthetic method
   public PlanType(boolean var1, Date var2, int var3, List var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = 0;
      }

      this(var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static PlanType copy$default(PlanType var0, boolean var1, Date var2, int var3, List var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.isDot;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.currentDate;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.duration;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.times;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   public final boolean component1() {
      return this.isDot;
   }

   public final Date component2() {
      return this.currentDate;
   }

   public final int component3() {
      return this.duration;
   }

   public final List<String> component4() {
      return this.times;
   }

   public final PlanType copy(boolean var1, Date var2, int var3, List<String> var4) {
      Intrinsics.checkNotNullParameter(var4, "times");
      return new PlanType(var1, var2, var3, var4);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof PlanType)) {
         return false;
      } else {
         PlanType var2 = (PlanType)var1;
         if (this.isDot != var2.isDot) {
            return false;
         } else if (!Intrinsics.areEqual(this.currentDate, var2.currentDate)) {
            return false;
         } else if (this.duration != var2.duration) {
            return false;
         } else {
            return Intrinsics.areEqual(this.times, var2.times);
         }
      }
   }

   public final Date getCurrentDate() {
      return this.currentDate;
   }

   public final int getDuration() {
      return this.duration;
   }

   public final List<String> getTimes() {
      return this.times;
   }

   public int hashCode() {
      int var2 = this.isDot;
      byte var1 = (byte)var2;
      if (var2 != 0) {
         var1 = 1;
      }

      Date var3 = this.currentDate;
      if (var3 == null) {
         var2 = 0;
      } else {
         var2 = var3.hashCode();
      }

      return ((var1 * 31 + var2) * 31 + this.duration) * 31 + this.times.hashCode();
   }

   public final boolean isDot() {
      return this.isDot;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("PlanType(isDot=");
      var1.append(this.isDot);
      var1.append(", currentDate=");
      var1.append(this.currentDate);
      var1.append(", duration=");
      var1.append(this.duration);
      var1.append(", times=");
      var1.append(this.times);
      var1.append(')');
      return var1.toString();
   }
}
