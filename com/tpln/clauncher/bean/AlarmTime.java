package com.tpln.clauncher.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J0\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001e"},
   d2 = {"Lcom/tpln/clauncher/bean/AlarmTime;", "", "str", "", "delayTime", "", "isSelected", "", "(Ljava/lang/String;Ljava/lang/Integer;Z)V", "getDelayTime", "()Ljava/lang/Integer;", "setDelayTime", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "()Z", "setSelected", "(Z)V", "getStr", "()Ljava/lang/String;", "setStr", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Z)Lcom/tpln/clauncher/bean/AlarmTime;", "equals", "other", "hashCode", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AlarmTime {
   private Integer delayTime;
   private boolean isSelected;
   private String str;

   public AlarmTime(String var1, Integer var2, boolean var3) {
      this.str = var1;
      this.delayTime = var2;
      this.isSelected = var3;
   }

   // $FF: synthetic method
   public AlarmTime(String var1, Integer var2, boolean var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = 0;
      }

      if ((var4 & 4) != 0) {
         var3 = false;
      }

      this(var1, var2, var3);
   }

   // $FF: synthetic method
   public static AlarmTime copy$default(AlarmTime var0, String var1, Integer var2, boolean var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.str;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.delayTime;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.isSelected;
      }

      return var0.copy(var1, var2, var3);
   }

   public final String component1() {
      return this.str;
   }

   public final Integer component2() {
      return this.delayTime;
   }

   public final boolean component3() {
      return this.isSelected;
   }

   public final AlarmTime copy(String var1, Integer var2, boolean var3) {
      return new AlarmTime(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof AlarmTime)) {
         return false;
      } else {
         AlarmTime var2 = (AlarmTime)var1;
         if (!Intrinsics.areEqual(this.str, var2.str)) {
            return false;
         } else if (!Intrinsics.areEqual(this.delayTime, var2.delayTime)) {
            return false;
         } else {
            return this.isSelected == var2.isSelected;
         }
      }
   }

   public final Integer getDelayTime() {
      return this.delayTime;
   }

   public final String getStr() {
      return this.str;
   }

   public int hashCode() {
      String var5 = this.str;
      int var2 = 0;
      int var1;
      if (var5 == null) {
         var1 = 0;
      } else {
         var1 = var5.hashCode();
      }

      Integer var6 = this.delayTime;
      if (var6 != null) {
         var2 = var6.hashCode();
      }

      byte var4 = this.isSelected;
      byte var3 = var4;
      if (var4 != 0) {
         var3 = 1;
      }

      return (var1 * 31 + var2) * 31 + var3;
   }

   public final boolean isSelected() {
      return this.isSelected;
   }

   public final void setDelayTime(Integer var1) {
      this.delayTime = var1;
   }

   public final void setSelected(boolean var1) {
      this.isSelected = var1;
   }

   public final void setStr(String var1) {
      this.str = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("AlarmTime(str=");
      var1.append(this.str);
      var1.append(", delayTime=");
      var1.append(this.delayTime);
      var1.append(", isSelected=");
      var1.append(this.isSelected);
      var1.append(')');
      return var1.toString();
   }
}
