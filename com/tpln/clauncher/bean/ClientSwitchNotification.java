package com.tpln.clauncher.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"},
   d2 = {"Lcom/tpln/clauncher/bean/ClientSwitchNotification;", "", "studentId", "", "typeCode", "", "isPush", "(Ljava/lang/String;ILjava/lang/String;)V", "()Ljava/lang/String;", "getStudentId", "getTypeCode", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ClientSwitchNotification {
   private final String isPush;
   private final String studentId;
   private final int typeCode;

   public ClientSwitchNotification(String var1, int var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "studentId");
      Intrinsics.checkNotNullParameter(var3, "isPush");
      super();
      this.studentId = var1;
      this.typeCode = var2;
      this.isPush = var3;
   }

   // $FF: synthetic method
   public static ClientSwitchNotification copy$default(ClientSwitchNotification var0, String var1, int var2, String var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.studentId;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.typeCode;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.isPush;
      }

      return var0.copy(var1, var2, var3);
   }

   public final String component1() {
      return this.studentId;
   }

   public final int component2() {
      return this.typeCode;
   }

   public final String component3() {
      return this.isPush;
   }

   public final ClientSwitchNotification copy(String var1, int var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "studentId");
      Intrinsics.checkNotNullParameter(var3, "isPush");
      return new ClientSwitchNotification(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ClientSwitchNotification)) {
         return false;
      } else {
         ClientSwitchNotification var2 = (ClientSwitchNotification)var1;
         if (!Intrinsics.areEqual(this.studentId, var2.studentId)) {
            return false;
         } else if (this.typeCode != var2.typeCode) {
            return false;
         } else {
            return Intrinsics.areEqual(this.isPush, var2.isPush);
         }
      }
   }

   public final String getStudentId() {
      return this.studentId;
   }

   public final int getTypeCode() {
      return this.typeCode;
   }

   public int hashCode() {
      return (this.studentId.hashCode() * 31 + this.typeCode) * 31 + this.isPush.hashCode();
   }

   public final String isPush() {
      return this.isPush;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ClientSwitchNotification(studentId=");
      var1.append(this.studentId);
      var1.append(", typeCode=");
      var1.append(this.typeCode);
      var1.append(", isPush=");
      var1.append(this.isPush);
      var1.append(')');
      return var1.toString();
   }
}
