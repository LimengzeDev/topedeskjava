package com.tpln.desktop_login.bean;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B-\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\b\u0010\u0019\u001a\u00020\u0006H\u0016J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001f\u001a\u00020\bHÖ\u0001J\u0018\u0010 \u001a\u00020!2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0006H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006$"},
   d2 = {"Lcom/tpln/desktop_login/bean/ProductPowerVOSBean;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "productPower", "", "productPowerName", "", "productPowerIcon", "productType", "(ILjava/lang/String;Ljava/lang/String;I)V", "getProductPower", "()I", "setProductPower", "(I)V", "getProductPowerIcon", "()Ljava/lang/String;", "getProductPowerName", "getProductType", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "flags", "CREATOR", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ProductPowerVOSBean implements Parcelable {
   public static final CREATOR CREATOR = new CREATOR((DefaultConstructorMarker)null);
   private int productPower;
   private final String productPowerIcon;
   private final String productPowerName;
   private final int productType;

   public ProductPowerVOSBean(int var1, String var2, String var3, int var4) {
      this.productPower = var1;
      this.productPowerName = var2;
      this.productPowerIcon = var3;
      this.productType = var4;
   }

   // $FF: synthetic method
   public ProductPowerVOSBean(int var1, String var2, String var3, int var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = null;
      }

      this(var1, var2, var3, var4);
   }

   public ProductPowerVOSBean(Parcel var1) {
      Intrinsics.checkNotNullParameter(var1, "parcel");
      this(var1.readInt(), var1.readString(), var1.readString(), var1.readInt());
   }

   // $FF: synthetic method
   public static ProductPowerVOSBean copy$default(ProductPowerVOSBean var0, int var1, String var2, String var3, int var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.productPower;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.productPowerName;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.productPowerIcon;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.productType;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   public final int component1() {
      return this.productPower;
   }

   public final String component2() {
      return this.productPowerName;
   }

   public final String component3() {
      return this.productPowerIcon;
   }

   public final int component4() {
      return this.productType;
   }

   public final ProductPowerVOSBean copy(int var1, String var2, String var3, int var4) {
      return new ProductPowerVOSBean(var1, var2, var3, var4);
   }

   public int describeContents() {
      return 0;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ProductPowerVOSBean)) {
         return false;
      } else {
         ProductPowerVOSBean var2 = (ProductPowerVOSBean)var1;
         if (this.productPower != var2.productPower) {
            return false;
         } else if (!Intrinsics.areEqual(this.productPowerName, var2.productPowerName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.productPowerIcon, var2.productPowerIcon)) {
            return false;
         } else {
            return this.productType == var2.productType;
         }
      }
   }

   public final int getProductPower() {
      return this.productPower;
   }

   public final String getProductPowerIcon() {
      return this.productPowerIcon;
   }

   public final String getProductPowerName() {
      return this.productPowerName;
   }

   public final int getProductType() {
      return this.productType;
   }

   public int hashCode() {
      int var3 = this.productPower;
      String var4 = this.productPowerName;
      int var2 = 0;
      int var1;
      if (var4 == null) {
         var1 = 0;
      } else {
         var1 = var4.hashCode();
      }

      var4 = this.productPowerIcon;
      if (var4 != null) {
         var2 = var4.hashCode();
      }

      return ((var3 * 31 + var1) * 31 + var2) * 31 + this.productType;
   }

   public final void setProductPower(int var1) {
      this.productPower = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ProductPowerVOSBean(productPower=");
      var1.append(this.productPower);
      var1.append(", productPowerName=");
      var1.append(this.productPowerName);
      var1.append(", productPowerIcon=");
      var1.append(this.productPowerIcon);
      var1.append(", productType=");
      var1.append(this.productType);
      var1.append(')');
      return var1.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parcel");
      var1.writeInt(this.productPower);
      var1.writeString(this.productPowerName);
      var1.writeString(this.productPowerIcon);
      var1.writeInt(this.productType);
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"},
      d2 = {"Lcom/tpln/desktop_login/bean/ProductPowerVOSBean$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/tpln/desktop_login/bean/ProductPowerVOSBean;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/tpln/desktop_login/bean/ProductPowerVOSBean;", "desktop_login_release"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class CREATOR implements Parcelable.Creator<ProductPowerVOSBean> {
      private CREATOR() {
      }

      // $FF: synthetic method
      public CREATOR(DefaultConstructorMarker var1) {
         this();
      }

      public ProductPowerVOSBean createFromParcel(Parcel var1) {
         Intrinsics.checkNotNullParameter(var1, "parcel");
         return new ProductPowerVOSBean(var1);
      }

      public ProductPowerVOSBean[] newArray(int var1) {
         return new ProductPowerVOSBean[var1];
      }
   }
}
