package com.tpln.clauncher.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"},
   d2 = {"Lcom/tpln/clauncher/bean/NotificationItemBean;", "", "content", "", "time", "typeCode", "Lcom/tpln/clauncher/bean/EnumWeeklyMQttTypeCode;", "actionTargetId", "(Ljava/lang/String;Ljava/lang/String;Lcom/tpln/clauncher/bean/EnumWeeklyMQttTypeCode;Ljava/lang/String;)V", "getActionTargetId", "()Ljava/lang/String;", "getContent", "getTime", "getTypeCode", "()Lcom/tpln/clauncher/bean/EnumWeeklyMQttTypeCode;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class NotificationItemBean {
   private final String actionTargetId;
   private final String content;
   private final String time;
   private final EnumWeeklyMQttTypeCode typeCode;

   public NotificationItemBean(String var1, String var2, EnumWeeklyMQttTypeCode var3, String var4) {
      Intrinsics.checkNotNullParameter(var1, "content");
      Intrinsics.checkNotNullParameter(var2, "time");
      Intrinsics.checkNotNullParameter(var4, "actionTargetId");
      super();
      this.content = var1;
      this.time = var2;
      this.typeCode = var3;
      this.actionTargetId = var4;
   }

   // $FF: synthetic method
   public NotificationItemBean(String var1, String var2, EnumWeeklyMQttTypeCode var3, String var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 4) != 0) {
         var3 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = "";
      }

      this(var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static NotificationItemBean copy$default(NotificationItemBean var0, String var1, String var2, EnumWeeklyMQttTypeCode var3, String var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.content;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.time;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.typeCode;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.actionTargetId;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   public final String component1() {
      return this.content;
   }

   public final String component2() {
      return this.time;
   }

   public final EnumWeeklyMQttTypeCode component3() {
      return this.typeCode;
   }

   public final String component4() {
      return this.actionTargetId;
   }

   public final NotificationItemBean copy(String var1, String var2, EnumWeeklyMQttTypeCode var3, String var4) {
      Intrinsics.checkNotNullParameter(var1, "content");
      Intrinsics.checkNotNullParameter(var2, "time");
      Intrinsics.checkNotNullParameter(var4, "actionTargetId");
      return new NotificationItemBean(var1, var2, var3, var4);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof NotificationItemBean)) {
         return false;
      } else {
         NotificationItemBean var2 = (NotificationItemBean)var1;
         if (!Intrinsics.areEqual(this.content, var2.content)) {
            return false;
         } else if (!Intrinsics.areEqual(this.time, var2.time)) {
            return false;
         } else if (this.typeCode != var2.typeCode) {
            return false;
         } else {
            return Intrinsics.areEqual(this.actionTargetId, var2.actionTargetId);
         }
      }
   }

   public final String getActionTargetId() {
      return this.actionTargetId;
   }

   public final String getContent() {
      return this.content;
   }

   public final String getTime() {
      return this.time;
   }

   public final EnumWeeklyMQttTypeCode getTypeCode() {
      return this.typeCode;
   }

   public int hashCode() {
      int var2 = this.content.hashCode();
      int var3 = this.time.hashCode();
      EnumWeeklyMQttTypeCode var4 = this.typeCode;
      int var1;
      if (var4 == null) {
         var1 = 0;
      } else {
         var1 = var4.hashCode();
      }

      return ((var2 * 31 + var3) * 31 + var1) * 31 + this.actionTargetId.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("NotificationItemBean(content=");
      var1.append(this.content);
      var1.append(", time=");
      var1.append(this.time);
      var1.append(", typeCode=");
      var1.append(this.typeCode);
      var1.append(", actionTargetId=");
      var1.append(this.actionTargetId);
      var1.append(')');
      return var1.toString();
   }
}
