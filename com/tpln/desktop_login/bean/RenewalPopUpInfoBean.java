package com.tpln.desktop_login.bean;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001!B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B)\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0017HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0017H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\r¨\u0006\""},
   d2 = {"Lcom/tpln/desktop_login/bean/RenewalPopUpInfoBean;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "expireTime", "", "productPower", "subjectName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getExpireTime", "()Ljava/lang/String;", "setExpireTime", "(Ljava/lang/String;)V", "getProductPower", "setProductPower", "getSubjectName", "setSubjectName", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "flags", "CREATOR", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class RenewalPopUpInfoBean implements Parcelable {
   public static final CREATOR CREATOR = new CREATOR((DefaultConstructorMarker)null);
   private String expireTime;
   private String productPower;
   private String subjectName;

   public RenewalPopUpInfoBean() {
      this((String)null, (String)null, (String)null, 7, (DefaultConstructorMarker)null);
   }

   public RenewalPopUpInfoBean(Parcel var1) {
      Intrinsics.checkNotNullParameter(var1, "parcel");
      this(var1.readString(), var1.readString(), var1.readString());
   }

   public RenewalPopUpInfoBean(String var1, String var2, String var3) {
      this.expireTime = var1;
      this.productPower = var2;
      this.subjectName = var3;
   }

   // $FF: synthetic method
   public RenewalPopUpInfoBean(String var1, String var2, String var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 1) != 0) {
         var1 = null;
      }

      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = null;
      }

      this(var1, var2, var3);
   }

   // $FF: synthetic method
   public static RenewalPopUpInfoBean copy$default(RenewalPopUpInfoBean var0, String var1, String var2, String var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.expireTime;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.productPower;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.subjectName;
      }

      return var0.copy(var1, var2, var3);
   }

   public final String component1() {
      return this.expireTime;
   }

   public final String component2() {
      return this.productPower;
   }

   public final String component3() {
      return this.subjectName;
   }

   public final RenewalPopUpInfoBean copy(String var1, String var2, String var3) {
      return new RenewalPopUpInfoBean(var1, var2, var3);
   }

   public int describeContents() {
      return 0;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof RenewalPopUpInfoBean)) {
         return false;
      } else {
         RenewalPopUpInfoBean var2 = (RenewalPopUpInfoBean)var1;
         if (!Intrinsics.areEqual(this.expireTime, var2.expireTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.productPower, var2.productPower)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.subjectName, var2.subjectName);
         }
      }
   }

   public final String getExpireTime() {
      return this.expireTime;
   }

   public final String getProductPower() {
      return this.productPower;
   }

   public final String getSubjectName() {
      return this.subjectName;
   }

   public int hashCode() {
      String var4 = this.expireTime;
      int var3 = 0;
      int var1;
      if (var4 == null) {
         var1 = 0;
      } else {
         var1 = var4.hashCode();
      }

      var4 = this.productPower;
      int var2;
      if (var4 == null) {
         var2 = 0;
      } else {
         var2 = var4.hashCode();
      }

      var4 = this.subjectName;
      if (var4 != null) {
         var3 = var4.hashCode();
      }

      return (var1 * 31 + var2) * 31 + var3;
   }

   public final void setExpireTime(String var1) {
      this.expireTime = var1;
   }

   public final void setProductPower(String var1) {
      this.productPower = var1;
   }

   public final void setSubjectName(String var1) {
      this.subjectName = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("RenewalPopUpInfoBean(expireTime=");
      var1.append(this.expireTime);
      var1.append(", productPower=");
      var1.append(this.productPower);
      var1.append(", subjectName=");
      var1.append(this.subjectName);
      var1.append(')');
      return var1.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parcel");
      var1.writeString(this.expireTime);
      var1.writeString(this.productPower);
      var1.writeString(this.subjectName);
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"},
      d2 = {"Lcom/tpln/desktop_login/bean/RenewalPopUpInfoBean$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/tpln/desktop_login/bean/RenewalPopUpInfoBean;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/tpln/desktop_login/bean/RenewalPopUpInfoBean;", "desktop_login_release"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class CREATOR implements Parcelable.Creator<RenewalPopUpInfoBean> {
      private CREATOR() {
      }

      // $FF: synthetic method
      public CREATOR(DefaultConstructorMarker var1) {
         this();
      }

      public RenewalPopUpInfoBean createFromParcel(Parcel var1) {
         Intrinsics.checkNotNullParameter(var1, "parcel");
         return new RenewalPopUpInfoBean(var1);
      }

      public RenewalPopUpInfoBean[] newArray(int var1) {
         return new RenewalPopUpInfoBean[var1];
      }
   }
}
