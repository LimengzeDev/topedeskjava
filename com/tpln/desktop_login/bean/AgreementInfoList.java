package com.tpln.desktop_login.bean;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 62\u00020\u0001:\u00016B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004BW\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\u000b\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001eJ`\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010,J\b\u0010-\u001a\u00020\u000eH\u0016J\u0013\u0010.\u001a\u00020\t2\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0003J\t\u00101\u001a\u00020\u000eHÖ\u0001J\t\u00102\u001a\u00020\u0006HÖ\u0001J\u0018\u00103\u001a\u0002042\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u000eH\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013¨\u00067"},
   d2 = {"Lcom/tpln/desktop_login/bean/AgreementInfoList;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "agreementCode", "", "agreementName", "isSign", "", "invalidTime", "tenantId", "agreementUrl", "productPower", "", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getAgreementCode", "()Ljava/lang/String;", "setAgreementCode", "(Ljava/lang/String;)V", "getAgreementName", "setAgreementName", "getAgreementUrl", "setAgreementUrl", "getInvalidTime", "setInvalidTime", "()Z", "setSign", "(Z)V", "getProductPower", "()Ljava/lang/Integer;", "setProductPower", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTenantId", "setTenantId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tpln/desktop_login/bean/AgreementInfoList;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "flags", "CREATOR", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AgreementInfoList implements Parcelable {
   public static final CREATOR CREATOR = new CREATOR((DefaultConstructorMarker)null);
   private String agreementCode;
   private String agreementName;
   private String agreementUrl;
   private String invalidTime;
   private boolean isSign;
   private Integer productPower;
   private String tenantId;

   public AgreementInfoList() {
      this((String)null, (String)null, false, (String)null, (String)null, (String)null, (Integer)null, 127, (DefaultConstructorMarker)null);
   }

   public AgreementInfoList(Parcel var1) {
      Intrinsics.checkNotNullParameter(var1, "parcel");
      String var3 = var1.readString();
      String var4 = var1.readString();
      boolean var2;
      if (var1.readByte() != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      this(var3, var4, var2, var1.readString(), var1.readString(), var1.readString(), var1.readInt());
   }

   public AgreementInfoList(String var1, String var2, boolean var3, String var4, String var5, String var6, Integer var7) {
      this.agreementCode = var1;
      this.agreementName = var2;
      this.isSign = var3;
      this.invalidTime = var4;
      this.tenantId = var5;
      this.agreementUrl = var6;
      this.productPower = var7;
   }

   // $FF: synthetic method
   public AgreementInfoList(String var1, String var2, boolean var3, String var4, String var5, String var6, Integer var7, int var8, DefaultConstructorMarker var9) {
      if ((var8 & 1) != 0) {
         var1 = null;
      }

      if ((var8 & 2) != 0) {
         var2 = null;
      }

      if ((var8 & 4) != 0) {
         var3 = false;
      }

      if ((var8 & 8) != 0) {
         var4 = null;
      }

      if ((var8 & 16) != 0) {
         var5 = null;
      }

      if ((var8 & 32) != 0) {
         var6 = null;
      }

      if ((var8 & 64) != 0) {
         var7 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7);
   }

   // $FF: synthetic method
   public static AgreementInfoList copy$default(AgreementInfoList var0, String var1, String var2, boolean var3, String var4, String var5, String var6, Integer var7, int var8, Object var9) {
      if ((var8 & 1) != 0) {
         var1 = var0.agreementCode;
      }

      if ((var8 & 2) != 0) {
         var2 = var0.agreementName;
      }

      if ((var8 & 4) != 0) {
         var3 = var0.isSign;
      }

      if ((var8 & 8) != 0) {
         var4 = var0.invalidTime;
      }

      if ((var8 & 16) != 0) {
         var5 = var0.tenantId;
      }

      if ((var8 & 32) != 0) {
         var6 = var0.agreementUrl;
      }

      if ((var8 & 64) != 0) {
         var7 = var0.productPower;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7);
   }

   public final String component1() {
      return this.agreementCode;
   }

   public final String component2() {
      return this.agreementName;
   }

   public final boolean component3() {
      return this.isSign;
   }

   public final String component4() {
      return this.invalidTime;
   }

   public final String component5() {
      return this.tenantId;
   }

   public final String component6() {
      return this.agreementUrl;
   }

   public final Integer component7() {
      return this.productPower;
   }

   public final AgreementInfoList copy(String var1, String var2, boolean var3, String var4, String var5, String var6, Integer var7) {
      return new AgreementInfoList(var1, var2, var3, var4, var5, var6, var7);
   }

   public int describeContents() {
      return 0;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof AgreementInfoList)) {
         return false;
      } else {
         AgreementInfoList var2 = (AgreementInfoList)var1;
         if (!Intrinsics.areEqual(this.agreementCode, var2.agreementCode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.agreementName, var2.agreementName)) {
            return false;
         } else if (this.isSign != var2.isSign) {
            return false;
         } else if (!Intrinsics.areEqual(this.invalidTime, var2.invalidTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.tenantId, var2.tenantId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.agreementUrl, var2.agreementUrl)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.productPower, var2.productPower);
         }
      }
   }

   public final String getAgreementCode() {
      return this.agreementCode;
   }

   public final String getAgreementName() {
      return this.agreementName;
   }

   public final String getAgreementUrl() {
      return this.agreementUrl;
   }

   public final String getInvalidTime() {
      return this.invalidTime;
   }

   public final Integer getProductPower() {
      return this.productPower;
   }

   public final String getTenantId() {
      return this.tenantId;
   }

   public int hashCode() {
      String var8 = this.agreementCode;
      int var7 = 0;
      int var1;
      if (var8 == null) {
         var1 = 0;
      } else {
         var1 = var8.hashCode();
      }

      var8 = this.agreementName;
      int var2;
      if (var8 == null) {
         var2 = 0;
      } else {
         var2 = var8.hashCode();
      }

      int var4 = this.isSign;
      byte var3 = (byte)var4;
      if (var4 != 0) {
         var3 = 1;
      }

      var8 = this.invalidTime;
      if (var8 == null) {
         var4 = 0;
      } else {
         var4 = var8.hashCode();
      }

      var8 = this.tenantId;
      int var5;
      if (var8 == null) {
         var5 = 0;
      } else {
         var5 = var8.hashCode();
      }

      var8 = this.agreementUrl;
      int var6;
      if (var8 == null) {
         var6 = 0;
      } else {
         var6 = var8.hashCode();
      }

      Integer var9 = this.productPower;
      if (var9 != null) {
         var7 = var9.hashCode();
      }

      return (((((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7;
   }

   public final boolean isSign() {
      return this.isSign;
   }

   public final void setAgreementCode(String var1) {
      this.agreementCode = var1;
   }

   public final void setAgreementName(String var1) {
      this.agreementName = var1;
   }

   public final void setAgreementUrl(String var1) {
      this.agreementUrl = var1;
   }

   public final void setInvalidTime(String var1) {
      this.invalidTime = var1;
   }

   public final void setProductPower(Integer var1) {
      this.productPower = var1;
   }

   public final void setSign(boolean var1) {
      this.isSign = var1;
   }

   public final void setTenantId(String var1) {
      this.tenantId = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("AgreementInfoList(agreementCode=");
      var1.append(this.agreementCode);
      var1.append(", agreementName=");
      var1.append(this.agreementName);
      var1.append(", isSign=");
      var1.append(this.isSign);
      var1.append(", invalidTime=");
      var1.append(this.invalidTime);
      var1.append(", tenantId=");
      var1.append(this.tenantId);
      var1.append(", agreementUrl=");
      var1.append(this.agreementUrl);
      var1.append(", productPower=");
      var1.append(this.productPower);
      var1.append(')');
      return var1.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parcel");
      var1.writeString(this.agreementCode);
      var1.writeString(this.agreementName);
      var1.writeByte(this.isSign);
      var1.writeString(this.invalidTime);
      var1.writeString(this.tenantId);
      var1.writeString(this.agreementUrl);
      Integer var3 = this.productPower;
      if (var3 != null) {
         var2 = var3;
      } else {
         var2 = 0;
      }

      var1.writeInt(var2);
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"},
      d2 = {"Lcom/tpln/desktop_login/bean/AgreementInfoList$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/tpln/desktop_login/bean/AgreementInfoList;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/tpln/desktop_login/bean/AgreementInfoList;", "desktop_login_release"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class CREATOR implements Parcelable.Creator<AgreementInfoList> {
      private CREATOR() {
      }

      // $FF: synthetic method
      public CREATOR(DefaultConstructorMarker var1) {
         this();
      }

      public AgreementInfoList createFromParcel(Parcel var1) {
         Intrinsics.checkNotNullParameter(var1, "parcel");
         return new AgreementInfoList(var1);
      }

      public AgreementInfoList[] newArray(int var1) {
         return new AgreementInfoList[var1];
      }
   }
}
