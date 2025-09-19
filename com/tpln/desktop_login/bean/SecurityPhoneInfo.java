package com.tpln.desktop_login.bean;

import com.tope.db.tables.ApplicationEntity..ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J?\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006$"},
   d2 = {"Lcom/tpln/desktop_login/bean/SecurityPhoneInfo;", "", "studentID", "", "phoneMd5", "", "phoneNumber", "email", "emailMd5", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "setEmail", "(Ljava/lang/String;)V", "getEmailMd5", "setEmailMd5", "getPhoneMd5", "setPhoneMd5", "getPhoneNumber", "setPhoneNumber", "getStudentID", "()J", "setStudentID", "(J)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SecurityPhoneInfo {
   private String email;
   private String emailMd5;
   private String phoneMd5;
   private String phoneNumber;
   private long studentID;

   public SecurityPhoneInfo() {
      this(0L, (String)null, (String)null, (String)null, (String)null, 31, (DefaultConstructorMarker)null);
   }

   public SecurityPhoneInfo(long var1, String var3, String var4, String var5, String var6) {
      Intrinsics.checkNotNullParameter(var3, "phoneMd5");
      Intrinsics.checkNotNullParameter(var4, "phoneNumber");
      super();
      this.studentID = var1;
      this.phoneMd5 = var3;
      this.phoneNumber = var4;
      this.email = var5;
      this.emailMd5 = var6;
   }

   // $FF: synthetic method
   public SecurityPhoneInfo(long var1, String var3, String var4, String var5, String var6, int var7, DefaultConstructorMarker var8) {
      if ((var7 & 1) != 0) {
         var1 = 0L;
      }

      if ((var7 & 2) != 0) {
         var3 = "";
      }

      if ((var7 & 4) != 0) {
         var4 = "";
      }

      if ((var7 & 8) != 0) {
         var5 = null;
      }

      if ((var7 & 16) != 0) {
         var6 = null;
      }

      this(var1, var3, var4, var5, var6);
   }

   // $FF: synthetic method
   public static SecurityPhoneInfo copy$default(SecurityPhoneInfo var0, long var1, String var3, String var4, String var5, String var6, int var7, Object var8) {
      if ((var7 & 1) != 0) {
         var1 = var0.studentID;
      }

      if ((var7 & 2) != 0) {
         var3 = var0.phoneMd5;
      }

      if ((var7 & 4) != 0) {
         var4 = var0.phoneNumber;
      }

      if ((var7 & 8) != 0) {
         var5 = var0.email;
      }

      if ((var7 & 16) != 0) {
         var6 = var0.emailMd5;
      }

      return var0.copy(var1, var3, var4, var5, var6);
   }

   public final long component1() {
      return this.studentID;
   }

   public final String component2() {
      return this.phoneMd5;
   }

   public final String component3() {
      return this.phoneNumber;
   }

   public final String component4() {
      return this.email;
   }

   public final String component5() {
      return this.emailMd5;
   }

   public final SecurityPhoneInfo copy(long var1, String var3, String var4, String var5, String var6) {
      Intrinsics.checkNotNullParameter(var3, "phoneMd5");
      Intrinsics.checkNotNullParameter(var4, "phoneNumber");
      return new SecurityPhoneInfo(var1, var3, var4, var5, var6);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof SecurityPhoneInfo)) {
         return false;
      } else {
         SecurityPhoneInfo var2 = (SecurityPhoneInfo)var1;
         if (this.studentID != var2.studentID) {
            return false;
         } else if (!Intrinsics.areEqual(this.phoneMd5, var2.phoneMd5)) {
            return false;
         } else if (!Intrinsics.areEqual(this.phoneNumber, var2.phoneNumber)) {
            return false;
         } else if (!Intrinsics.areEqual(this.email, var2.email)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.emailMd5, var2.emailMd5);
         }
      }
   }

   public final String getEmail() {
      return this.email;
   }

   public final String getEmailMd5() {
      return this.emailMd5;
   }

   public final String getPhoneMd5() {
      return this.phoneMd5;
   }

   public final String getPhoneNumber() {
      return this.phoneNumber;
   }

   public final long getStudentID() {
      return this.studentID;
   }

   public int hashCode() {
      int var3 = ExternalSyntheticBackport0.m(this.studentID);
      int var4 = this.phoneMd5.hashCode();
      int var5 = this.phoneNumber.hashCode();
      String var6 = this.email;
      int var2 = 0;
      int var1;
      if (var6 == null) {
         var1 = 0;
      } else {
         var1 = var6.hashCode();
      }

      var6 = this.emailMd5;
      if (var6 != null) {
         var2 = var6.hashCode();
      }

      return (((var3 * 31 + var4) * 31 + var5) * 31 + var1) * 31 + var2;
   }

   public final void setEmail(String var1) {
      this.email = var1;
   }

   public final void setEmailMd5(String var1) {
      this.emailMd5 = var1;
   }

   public final void setPhoneMd5(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.phoneMd5 = var1;
   }

   public final void setPhoneNumber(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.phoneNumber = var1;
   }

   public final void setStudentID(long var1) {
      this.studentID = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("SecurityPhoneInfo(studentID=");
      var1.append(this.studentID);
      var1.append(", phoneMd5=");
      var1.append(this.phoneMd5);
      var1.append(", phoneNumber=");
      var1.append(this.phoneNumber);
      var1.append(", email=");
      var1.append(this.email);
      var1.append(", emailMd5=");
      var1.append(this.emailMd5);
      var1.append(')');
      return var1.toString();
   }
}
