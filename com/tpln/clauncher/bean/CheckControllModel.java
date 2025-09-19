package com.tpln.clauncher.bean;

import com.tpln.core.utils.L;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u001d\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eJ\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J%\u0010\u0015\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"},
   d2 = {"Lcom/tpln/clauncher/bean/CheckControllModel;", "", "timeSlot", "", "Lcom/tpln/clauncher/bean/ControllItem;", "show", "", "(Ljava/util/List;Z)V", "getShow", "()Z", "getTimeSlot", "()Ljava/util/List;", "checkComingSoon", "current", "", "checkInControll", "date", "Ljava/util/Date;", "checkKillApp", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class CheckControllModel {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final long FIVE_MINUTE = 5L;
   private final boolean show;
   private final List<ControllItem> timeSlot;

   public CheckControllModel(List<ControllItem> var1, boolean var2) {
      this.timeSlot = var1;
      this.show = var2;
   }

   // $FF: synthetic method
   public static CheckControllModel copy$default(CheckControllModel var0, List var1, boolean var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.timeSlot;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.show;
      }

      return var0.copy(var1, var2);
   }

   public final boolean checkComingSoon(long var1) {
      List var9 = this.timeSlot;
      if (var9 != null) {
         Iterator var10 = ((Iterable)var9).iterator();

         while(var10.hasNext()) {
            ControllItem var12 = (ControllItem)var10.next();
            long var5 = var12.getStartTimeStamp();
            long var3 = (long)1000;
            long var7 = var5 / var3;
            var5 = (long)60;
            var3 = var7 / var5 - var1 / var3 / var5;
            StringBuilder var11 = new StringBuilder();
            var11.append(var12.getHasNotify());
            var11.append("---");
            var11.append(var3);
            L.dl("checkTime", var11.toString());
            if (!var12.getHasNotify() && var3 > 0L && var3 <= 5L) {
               var12.setHasNotify(true);
               return true;
            }
         }
      }

      return false;
   }

   public final boolean checkInControll(Date var1) {
      Intrinsics.checkNotNullParameter(var1, "date");
      long var2 = var1.getTime();
      List var6 = this.timeSlot;
      if (var6 != null) {
         Iterator var4 = ((Iterable)var6).iterator();

         while(var4.hasNext()) {
            ControllItem var5 = (ControllItem)var4.next();
            StringBuilder var7 = new StringBuilder();
            var7.append("checkInControll---");
            var7.append(var5.getHasNotify());
            L.dl("checkTime", var7.toString());
            if (var5.getEndTimeStamp() - var2 >= 0L && var5.getStartTimeStamp() - var2 <= 0L) {
               return true;
            }
         }
      }

      return false;
   }

   public final boolean checkKillApp(long var1) {
      List var9 = this.timeSlot;
      if (var9 != null) {
         Iterator var11 = ((Iterable)var9).iterator();

         while(var11.hasNext()) {
            ControllItem var10 = (ControllItem)var11.next();
            if (!var10.getHasKillChinese()) {
               long var5 = var10.getStartTimeStamp();
               long var3 = (long)1000;
               var5 /= var3;
               long var7 = (long)60;
               if (var5 / var7 - var1 / var3 / var7 == 0L) {
                  var10.setHasKillChinese(true);
                  return true;
               }
            }
         }
      }

      return false;
   }

   public final List<ControllItem> component1() {
      return this.timeSlot;
   }

   public final boolean component2() {
      return this.show;
   }

   public final CheckControllModel copy(List<ControllItem> var1, boolean var2) {
      return new CheckControllModel(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof CheckControllModel)) {
         return false;
      } else {
         CheckControllModel var2 = (CheckControllModel)var1;
         if (!Intrinsics.areEqual(this.timeSlot, var2.timeSlot)) {
            return false;
         } else {
            return this.show == var2.show;
         }
      }
   }

   public final boolean getShow() {
      return this.show;
   }

   public final List<ControllItem> getTimeSlot() {
      return this.timeSlot;
   }

   public int hashCode() {
      List var4 = this.timeSlot;
      int var1;
      if (var4 == null) {
         var1 = 0;
      } else {
         var1 = var4.hashCode();
      }

      byte var3 = this.show;
      byte var2 = var3;
      if (var3 != 0) {
         var2 = 1;
      }

      return var1 * 31 + var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("CheckControllModel(timeSlot=");
      var1.append(this.timeSlot);
      var1.append(", show=");
      var1.append(this.show);
      var1.append(')');
      return var1.toString();
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"},
      d2 = {"Lcom/tpln/clauncher/bean/CheckControllModel$Companion;", "", "()V", "FIVE_MINUTE", "", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
