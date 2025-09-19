package com.tpln.msgpush.entity;

import com.tope.db.tables.ApplicationEntity..ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0002\u0010\fJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003JO\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010&\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0013R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000e\"\u0004\b\u001d\u0010\u0010¨\u0006+"},
   d2 = {"Lcom/tpln/msgpush/entity/DisturbTimeEntity;", "", "id", "", "startTime", "endTime", "repeatDays", "", "repeatDaysStr", "isEnabled", "", "isCommon", "(JJJLjava/lang/String;Ljava/lang/String;ZZ)V", "getEndTime", "()J", "setEndTime", "(J)V", "getId", "setId", "()Z", "setEnabled", "(Z)V", "getRepeatDays", "()Ljava/lang/String;", "setRepeatDays", "(Ljava/lang/String;)V", "getRepeatDaysStr", "setRepeatDaysStr", "getStartTime", "setStartTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DisturbTimeEntity {
   private long endTime;
   private long id;
   private final boolean isCommon;
   private boolean isEnabled;
   private String repeatDays;
   private String repeatDaysStr;
   private long startTime;

   public DisturbTimeEntity(long var1, long var3, long var5, String var7, String var8, boolean var9, boolean var10) {
      Intrinsics.checkNotNullParameter(var7, "repeatDays");
      Intrinsics.checkNotNullParameter(var8, "repeatDaysStr");
      super();
      this.id = var1;
      this.startTime = var3;
      this.endTime = var5;
      this.repeatDays = var7;
      this.repeatDaysStr = var8;
      this.isEnabled = var9;
      this.isCommon = var10;
   }

   // $FF: synthetic method
   public DisturbTimeEntity(long var1, long var3, long var5, String var7, String var8, boolean var9, boolean var10, int var11, DefaultConstructorMarker var12) {
      if ((var11 & 1) != 0) {
         var1 = 0L;
      }

      if ((var11 & 32) != 0) {
         var9 = true;
      }

      if ((var11 & 64) != 0) {
         var10 = false;
      }

      this(var1, var3, var5, var7, var8, var9, var10);
   }

   // $FF: synthetic method
   public static DisturbTimeEntity copy$default(DisturbTimeEntity var0, long var1, long var3, long var5, String var7, String var8, boolean var9, boolean var10, int var11, Object var12) {
      if ((var11 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var11 & 2) != 0) {
         var3 = var0.startTime;
      }

      if ((var11 & 4) != 0) {
         var5 = var0.endTime;
      }

      if ((var11 & 8) != 0) {
         var7 = var0.repeatDays;
      }

      if ((var11 & 16) != 0) {
         var8 = var0.repeatDaysStr;
      }

      if ((var11 & 32) != 0) {
         var9 = var0.isEnabled;
      }

      if ((var11 & 64) != 0) {
         var10 = var0.isCommon;
      }

      return var0.copy(var1, var3, var5, var7, var8, var9, var10);
   }

   public final long component1() {
      return this.id;
   }

   public final long component2() {
      return this.startTime;
   }

   public final long component3() {
      return this.endTime;
   }

   public final String component4() {
      return this.repeatDays;
   }

   public final String component5() {
      return this.repeatDaysStr;
   }

   public final boolean component6() {
      return this.isEnabled;
   }

   public final boolean component7() {
      return this.isCommon;
   }

   public final DisturbTimeEntity copy(long var1, long var3, long var5, String var7, String var8, boolean var9, boolean var10) {
      Intrinsics.checkNotNullParameter(var7, "repeatDays");
      Intrinsics.checkNotNullParameter(var8, "repeatDaysStr");
      return new DisturbTimeEntity(var1, var3, var5, var7, var8, var9, var10);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof DisturbTimeEntity)) {
         return false;
      } else {
         DisturbTimeEntity var2 = (DisturbTimeEntity)var1;
         if (this.id != var2.id) {
            return false;
         } else if (this.startTime != var2.startTime) {
            return false;
         } else if (this.endTime != var2.endTime) {
            return false;
         } else if (!Intrinsics.areEqual(this.repeatDays, var2.repeatDays)) {
            return false;
         } else if (!Intrinsics.areEqual(this.repeatDaysStr, var2.repeatDaysStr)) {
            return false;
         } else if (this.isEnabled != var2.isEnabled) {
            return false;
         } else {
            return this.isCommon == var2.isCommon;
         }
      }
   }

   public final long getEndTime() {
      return this.endTime;
   }

   public final long getId() {
      return this.id;
   }

   public final String getRepeatDays() {
      return this.repeatDays;
   }

   public final String getRepeatDaysStr() {
      return this.repeatDaysStr;
   }

   public final long getStartTime() {
      return this.startTime;
   }

   public int hashCode() {
      int var7 = ExternalSyntheticBackport0.m(this.id);
      int var8 = ExternalSyntheticBackport0.m(this.startTime);
      int var6 = ExternalSyntheticBackport0.m(this.endTime);
      int var5 = this.repeatDays.hashCode();
      int var4 = this.repeatDaysStr.hashCode();
      byte var3 = this.isEnabled;
      byte var2 = 1;
      byte var1 = var3;
      if (var3 != 0) {
         var1 = 1;
      }

      var3 = this.isCommon;
      if (var3 == 0) {
         var2 = var3;
      }

      return (((((var7 * 31 + var8) * 31 + var6) * 31 + var5) * 31 + var4) * 31 + var1) * 31 + var2;
   }

   public final boolean isCommon() {
      return this.isCommon;
   }

   public final boolean isEnabled() {
      return this.isEnabled;
   }

   public final void setEnabled(boolean var1) {
      this.isEnabled = var1;
   }

   public final void setEndTime(long var1) {
      this.endTime = var1;
   }

   public final void setId(long var1) {
      this.id = var1;
   }

   public final void setRepeatDays(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.repeatDays = var1;
   }

   public final void setRepeatDaysStr(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.repeatDaysStr = var1;
   }

   public final void setStartTime(long var1) {
      this.startTime = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DisturbTimeEntity(id=");
      var1.append(this.id);
      var1.append(", startTime=");
      var1.append(this.startTime);
      var1.append(", endTime=");
      var1.append(this.endTime);
      var1.append(", repeatDays=");
      var1.append(this.repeatDays);
      var1.append(", repeatDaysStr=");
      var1.append(this.repeatDaysStr);
      var1.append(", isEnabled=");
      var1.append(this.isEnabled);
      var1.append(", isCommon=");
      var1.append(this.isCommon);
      var1.append(')');
      return var1.toString();
   }
}
