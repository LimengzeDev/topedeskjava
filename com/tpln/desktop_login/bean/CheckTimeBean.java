package com.tpln.desktop_login.bean;

import com.tope.db.tables.ApplicationEntity..ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"},
   d2 = {"Lcom/tpln/desktop_login/bean/CheckTimeBean;", "", "serverCurrentTime", "", "timeIsRight", "", "(JI)V", "getServerCurrentTime", "()J", "getTimeIsRight", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class CheckTimeBean {
   private final long serverCurrentTime;
   private final int timeIsRight;

   public CheckTimeBean() {
      this(0L, 0, 3, (DefaultConstructorMarker)null);
   }

   public CheckTimeBean(long var1, int var3) {
      this.serverCurrentTime = var1;
      this.timeIsRight = var3;
   }

   // $FF: synthetic method
   public CheckTimeBean(long var1, int var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 1) != 0) {
         var1 = 0L;
      }

      if ((var4 & 2) != 0) {
         var3 = 0;
      }

      this(var1, var3);
   }

   // $FF: synthetic method
   public static CheckTimeBean copy$default(CheckTimeBean var0, long var1, int var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.serverCurrentTime;
      }

      if ((var4 & 2) != 0) {
         var3 = var0.timeIsRight;
      }

      return var0.copy(var1, var3);
   }

   public final long component1() {
      return this.serverCurrentTime;
   }

   public final int component2() {
      return this.timeIsRight;
   }

   public final CheckTimeBean copy(long var1, int var3) {
      return new CheckTimeBean(var1, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof CheckTimeBean)) {
         return false;
      } else {
         CheckTimeBean var2 = (CheckTimeBean)var1;
         if (this.serverCurrentTime != var2.serverCurrentTime) {
            return false;
         } else {
            return this.timeIsRight == var2.timeIsRight;
         }
      }
   }

   public final long getServerCurrentTime() {
      return this.serverCurrentTime;
   }

   public final int getTimeIsRight() {
      return this.timeIsRight;
   }

   public int hashCode() {
      return ExternalSyntheticBackport0.m(this.serverCurrentTime) * 31 + this.timeIsRight;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("CheckTimeBean(serverCurrentTime=");
      var1.append(this.serverCurrentTime);
      var1.append(", timeIsRight=");
      var1.append(this.timeIsRight);
      var1.append(')');
      return var1.toString();
   }
}
