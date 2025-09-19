package com.tpln.clauncher.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001b"},
   d2 = {"Lcom/tpln/clauncher/bean/ProductAccountModel;", "", "isTestAccount", "", "picture", "", "ruleExplainUrl", "productTypePowerList", "", "Lcom/tpln/clauncher/bean/ProductTypePower;", "(ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "()Z", "getPicture", "()Ljava/lang/String;", "getProductTypePowerList", "()Ljava/util/List;", "getRuleExplainUrl", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ProductAccountModel {
   private final boolean isTestAccount;
   private final String picture;
   private final List<ProductTypePower> productTypePowerList;
   private final String ruleExplainUrl;

   public ProductAccountModel(boolean var1, String var2, String var3, List<ProductTypePower> var4) {
      Intrinsics.checkNotNullParameter(var2, "picture");
      super();
      this.isTestAccount = var1;
      this.picture = var2;
      this.ruleExplainUrl = var3;
      this.productTypePowerList = var4;
   }

   // $FF: synthetic method
   public static ProductAccountModel copy$default(ProductAccountModel var0, boolean var1, String var2, String var3, List var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.isTestAccount;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.picture;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.ruleExplainUrl;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.productTypePowerList;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   public final boolean component1() {
      return this.isTestAccount;
   }

   public final String component2() {
      return this.picture;
   }

   public final String component3() {
      return this.ruleExplainUrl;
   }

   public final List<ProductTypePower> component4() {
      return this.productTypePowerList;
   }

   public final ProductAccountModel copy(boolean var1, String var2, String var3, List<ProductTypePower> var4) {
      Intrinsics.checkNotNullParameter(var2, "picture");
      return new ProductAccountModel(var1, var2, var3, var4);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ProductAccountModel)) {
         return false;
      } else {
         ProductAccountModel var2 = (ProductAccountModel)var1;
         if (this.isTestAccount != var2.isTestAccount) {
            return false;
         } else if (!Intrinsics.areEqual(this.picture, var2.picture)) {
            return false;
         } else if (!Intrinsics.areEqual(this.ruleExplainUrl, var2.ruleExplainUrl)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.productTypePowerList, var2.productTypePowerList);
         }
      }
   }

   public final String getPicture() {
      return this.picture;
   }

   public final List<ProductTypePower> getProductTypePowerList() {
      return this.productTypePowerList;
   }

   public final String getRuleExplainUrl() {
      return this.ruleExplainUrl;
   }

   public int hashCode() {
      int var2 = this.isTestAccount;
      byte var1 = (byte)var2;
      if (var2 != 0) {
         var1 = 1;
      }

      int var4 = this.picture.hashCode();
      String var5 = this.ruleExplainUrl;
      int var3 = 0;
      if (var5 == null) {
         var2 = 0;
      } else {
         var2 = var5.hashCode();
      }

      List var6 = this.productTypePowerList;
      if (var6 != null) {
         var3 = var6.hashCode();
      }

      return ((var1 * 31 + var4) * 31 + var2) * 31 + var3;
   }

   public final boolean isTestAccount() {
      return this.isTestAccount;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ProductAccountModel(isTestAccount=");
      var1.append(this.isTestAccount);
      var1.append(", picture=");
      var1.append(this.picture);
      var1.append(", ruleExplainUrl=");
      var1.append(this.ruleExplainUrl);
      var1.append(", productTypePowerList=");
      var1.append(this.productTypePowerList);
      var1.append(')');
      return var1.toString();
   }
}
