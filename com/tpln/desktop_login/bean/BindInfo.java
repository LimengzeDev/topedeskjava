package com.tpln.desktop_login.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J+\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\t\"\u0004\b\u0010\u0010\u000b¨\u0006\u001a"},
   d2 = {"Lcom/tpln/desktop_login/bean/BindInfo;", "", "mac", "", "bindSchoolName", "isBind", "", "(Ljava/lang/String;Ljava/lang/String;I)V", "getBindSchoolName", "()Ljava/lang/String;", "setBindSchoolName", "(Ljava/lang/String;)V", "()I", "setBind", "(I)V", "getMac", "setMac", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class BindInfo {
   private String bindSchoolName;
   private int isBind;
   private String mac;

   public BindInfo(String var1, String var2, int var3) {
      this.mac = var1;
      this.bindSchoolName = var2;
      this.isBind = var3;
   }

   // $FF: synthetic method
   public static BindInfo copy$default(BindInfo var0, String var1, String var2, int var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.mac;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.bindSchoolName;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.isBind;
      }

      return var0.copy(var1, var2, var3);
   }

   public final String component1() {
      return this.mac;
   }

   public final String component2() {
      return this.bindSchoolName;
   }

   public final int component3() {
      return this.isBind;
   }

   public final BindInfo copy(String var1, String var2, int var3) {
      return new BindInfo(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof BindInfo)) {
         return false;
      } else {
         BindInfo var2 = (BindInfo)var1;
         if (!Intrinsics.areEqual(this.mac, var2.mac)) {
            return false;
         } else if (!Intrinsics.areEqual(this.bindSchoolName, var2.bindSchoolName)) {
            return false;
         } else {
            return this.isBind == var2.isBind;
         }
      }
   }

   public final String getBindSchoolName() {
      return this.bindSchoolName;
   }

   public final String getMac() {
      return this.mac;
   }

   public int hashCode() {
      String var3 = this.mac;
      int var2 = 0;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      var3 = this.bindSchoolName;
      if (var3 != null) {
         var2 = var3.hashCode();
      }

      return (var1 * 31 + var2) * 31 + this.isBind;
   }

   public final int isBind() {
      return this.isBind;
   }

   public final void setBind(int var1) {
      this.isBind = var1;
   }

   public final void setBindSchoolName(String var1) {
      this.bindSchoolName = var1;
   }

   public final void setMac(String var1) {
      this.mac = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("BindInfo(mac=");
      var1.append(this.mac);
      var1.append(", bindSchoolName=");
      var1.append(this.bindSchoolName);
      var1.append(", isBind=");
      var1.append(this.isBind);
      var1.append(')');
      return var1.toString();
   }
}
