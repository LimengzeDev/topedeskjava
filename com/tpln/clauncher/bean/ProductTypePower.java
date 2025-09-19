package com.tpln.clauncher.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\tHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"},
   d2 = {"Lcom/tpln/clauncher/bean/ProductTypePower;", "", "invalidTime", "", "productType", "description", "subTypePowerVOList", "", "isInvalid", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;I)V", "getDescription", "()Ljava/lang/String;", "getInvalidTime", "()I", "getProductType", "getSubTypePowerVOList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ProductTypePower {
   private final String description;
   private final String invalidTime;
   private final int isInvalid;
   private final String productType;
   private final List<ProductTypePower> subTypePowerVOList;

   public ProductTypePower(String var1, String var2, String var3, List<ProductTypePower> var4, int var5) {
      Intrinsics.checkNotNullParameter(var1, "invalidTime");
      Intrinsics.checkNotNullParameter(var2, "productType");
      Intrinsics.checkNotNullParameter(var3, "description");
      super();
      this.invalidTime = var1;
      this.productType = var2;
      this.description = var3;
      this.subTypePowerVOList = var4;
      this.isInvalid = var5;
   }

   // $FF: synthetic method
   public ProductTypePower(String var1, String var2, String var3, List var4, int var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 16) != 0) {
         var5 = 0;
      }

      this(var1, var2, var3, var4, var5);
   }

   // $FF: synthetic method
   public static ProductTypePower copy$default(ProductTypePower var0, String var1, String var2, String var3, List var4, int var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = var0.invalidTime;
      }

      if ((var6 & 2) != 0) {
         var2 = var0.productType;
      }

      if ((var6 & 4) != 0) {
         var3 = var0.description;
      }

      if ((var6 & 8) != 0) {
         var4 = var0.subTypePowerVOList;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.isInvalid;
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   public final String component1() {
      return this.invalidTime;
   }

   public final String component2() {
      return this.productType;
   }

   public final String component3() {
      return this.description;
   }

   public final List<ProductTypePower> component4() {
      return this.subTypePowerVOList;
   }

   public final int component5() {
      return this.isInvalid;
   }

   public final ProductTypePower copy(String var1, String var2, String var3, List<ProductTypePower> var4, int var5) {
      Intrinsics.checkNotNullParameter(var1, "invalidTime");
      Intrinsics.checkNotNullParameter(var2, "productType");
      Intrinsics.checkNotNullParameter(var3, "description");
      return new ProductTypePower(var1, var2, var3, var4, var5);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ProductTypePower)) {
         return false;
      } else {
         ProductTypePower var2 = (ProductTypePower)var1;
         if (!Intrinsics.areEqual(this.invalidTime, var2.invalidTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.productType, var2.productType)) {
            return false;
         } else if (!Intrinsics.areEqual(this.description, var2.description)) {
            return false;
         } else if (!Intrinsics.areEqual(this.subTypePowerVOList, var2.subTypePowerVOList)) {
            return false;
         } else {
            return this.isInvalid == var2.isInvalid;
         }
      }
   }

   public final String getDescription() {
      return this.description;
   }

   public final String getInvalidTime() {
      return this.invalidTime;
   }

   public final String getProductType() {
      return this.productType;
   }

   public final List<ProductTypePower> getSubTypePowerVOList() {
      return this.subTypePowerVOList;
   }

   public int hashCode() {
      int var3 = this.invalidTime.hashCode();
      int var2 = this.productType.hashCode();
      int var4 = this.description.hashCode();
      List var5 = this.subTypePowerVOList;
      int var1;
      if (var5 == null) {
         var1 = 0;
      } else {
         var1 = var5.hashCode();
      }

      return (((var3 * 31 + var2) * 31 + var4) * 31 + var1) * 31 + this.isInvalid;
   }

   public final int isInvalid() {
      return this.isInvalid;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ProductTypePower(invalidTime=");
      var1.append(this.invalidTime);
      var1.append(", productType=");
      var1.append(this.productType);
      var1.append(", description=");
      var1.append(this.description);
      var1.append(", subTypePowerVOList=");
      var1.append(this.subTypePowerVOList);
      var1.append(", isInvalid=");
      var1.append(this.isInvalid);
      var1.append(')');
      return var1.toString();
   }
}
