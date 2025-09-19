package com.tpln.clauncher.bean;

import com.tope.db.tables.ApplicationEntity$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006$"},
   d2 = {"Lcom/tpln/clauncher/bean/ControllItem;", "", "startTimeStamp", "", "endTimeStamp", "startTime", "", "endTime", "hasNotify", "", "hasKillChinese", "(JJLjava/lang/String;Ljava/lang/String;ZZ)V", "getEndTime", "()Ljava/lang/String;", "getEndTimeStamp", "()J", "getHasKillChinese", "()Z", "setHasKillChinese", "(Z)V", "getHasNotify", "setHasNotify", "getStartTime", "getStartTimeStamp", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ControllItem {
   private final String endTime;
   private final long endTimeStamp;
   private boolean hasKillChinese;
   private boolean hasNotify;
   private final String startTime;
   private final long startTimeStamp;

   public ControllItem(long var1, long var3, String var5, String var6, boolean var7, boolean var8) {
      Intrinsics.checkNotNullParameter(var5, "startTime");
      Intrinsics.checkNotNullParameter(var6, "endTime");
      super();
      this.startTimeStamp = var1;
      this.endTimeStamp = var3;
      this.startTime = var5;
      this.endTime = var6;
      this.hasNotify = var7;
      this.hasKillChinese = var8;
   }

   // $FF: synthetic method
   public ControllItem(long var1, long var3, String var5, String var6, boolean var7, boolean var8, int var9, DefaultConstructorMarker var10) {
      if ((var9 & 16) != 0) {
         var7 = false;
      }

      if ((var9 & 32) != 0) {
         var8 = false;
      }

      this(var1, var3, var5, var6, var7, var8);
   }

   // $FF: synthetic method
   public static ControllItem copy$default(ControllItem var0, long var1, long var3, String var5, String var6, boolean var7, boolean var8, int var9, Object var10) {
      if ((var9 & 1) != 0) {
         var1 = var0.startTimeStamp;
      }

      if ((var9 & 2) != 0) {
         var3 = var0.endTimeStamp;
      }

      if ((var9 & 4) != 0) {
         var5 = var0.startTime;
      }

      if ((var9 & 8) != 0) {
         var6 = var0.endTime;
      }

      if ((var9 & 16) != 0) {
         var7 = var0.hasNotify;
      }

      if ((var9 & 32) != 0) {
         var8 = var0.hasKillChinese;
      }

      return var0.copy(var1, var3, var5, var6, var7, var8);
   }

   public final long component1() {
      return this.startTimeStamp;
   }

   public final long component2() {
      return this.endTimeStamp;
   }

   public final String component3() {
      return this.startTime;
   }

   public final String component4() {
      return this.endTime;
   }

   public final boolean component5() {
      return this.hasNotify;
   }

   public final boolean component6() {
      return this.hasKillChinese;
   }

   public final ControllItem copy(long var1, long var3, String var5, String var6, boolean var7, boolean var8) {
      Intrinsics.checkNotNullParameter(var5, "startTime");
      Intrinsics.checkNotNullParameter(var6, "endTime");
      return new ControllItem(var1, var3, var5, var6, var7, var8);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ControllItem)) {
         return false;
      } else {
         ControllItem var2 = (ControllItem)var1;
         if (this.startTimeStamp != var2.startTimeStamp) {
            return false;
         } else if (this.endTimeStamp != var2.endTimeStamp) {
            return false;
         } else if (!Intrinsics.areEqual(this.startTime, var2.startTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.endTime, var2.endTime)) {
            return false;
         } else if (this.hasNotify != var2.hasNotify) {
            return false;
         } else {
            return this.hasKillChinese == var2.hasKillChinese;
         }
      }
   }

   public final String getEndTime() {
      return this.endTime;
   }

   public final long getEndTimeStamp() {
      return this.endTimeStamp;
   }

   public final boolean getHasKillChinese() {
      return this.hasKillChinese;
   }

   public final boolean getHasNotify() {
      return this.hasNotify;
   }

   public final String getStartTime() {
      return this.startTime;
   }

   public final long getStartTimeStamp() {
      return this.startTimeStamp;
   }

   public int hashCode() {
      int var7 = ApplicationEntity$$ExternalSyntheticBackport0.m(this.startTimeStamp);
      int var4 = ApplicationEntity$$ExternalSyntheticBackport0.m(this.endTimeStamp);
      int var5 = this.startTime.hashCode();
      int var6 = this.endTime.hashCode();
      byte var3 = this.hasNotify;
      byte var2 = 1;
      byte var1 = var3;
      if (var3 != 0) {
         var1 = 1;
      }

      var3 = this.hasKillChinese;
      if (var3 == 0) {
         var2 = var3;
      }

      return ((((var7 * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var1) * 31 + var2;
   }

   public final void setHasKillChinese(boolean var1) {
      this.hasKillChinese = var1;
   }

   public final void setHasNotify(boolean var1) {
      this.hasNotify = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ControllItem(startTimeStamp=");
      var1.append(this.startTimeStamp);
      var1.append(", endTimeStamp=");
      var1.append(this.endTimeStamp);
      var1.append(", startTime=");
      var1.append(this.startTime);
      var1.append(", endTime=");
      var1.append(this.endTime);
      var1.append(", hasNotify=");
      var1.append(this.hasNotify);
      var1.append(", hasKillChinese=");
      var1.append(this.hasKillChinese);
      var1.append(')');
      return var1.toString();
   }
}
