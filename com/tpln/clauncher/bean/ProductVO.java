package com.tpln.clauncher.bean;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR\u001e\u0010\u0019\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011¨\u0006\u001c"},
   d2 = {"Lcom/tpln/clauncher/bean/ProductVO;", "", "()V", "invalidTime", "", "getInvalidTime", "()Ljava/lang/String;", "setInvalidTime", "(Ljava/lang/String;)V", "productName", "getProductName", "setProductName", "productPower", "", "getProductPower", "()Ljava/lang/Integer;", "setProductPower", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "productType", "getProductType", "setProductType", "userId", "getUserId", "setUserId", "userType", "getUserType", "setUserType", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ProductVO {
   private String invalidTime;
   private String productName;
   private Integer productPower;
   private Integer productType;
   private String userId;
   private Integer userType;

   public final String getInvalidTime() {
      return this.invalidTime;
   }

   public final String getProductName() {
      return this.productName;
   }

   public final Integer getProductPower() {
      return this.productPower;
   }

   public final Integer getProductType() {
      return this.productType;
   }

   public final String getUserId() {
      return this.userId;
   }

   public final Integer getUserType() {
      return this.userType;
   }

   public final void setInvalidTime(String var1) {
      this.invalidTime = var1;
   }

   public final void setProductName(String var1) {
      this.productName = var1;
   }

   public final void setProductPower(Integer var1) {
      this.productPower = var1;
   }

   public final void setProductType(Integer var1) {
      this.productType = var1;
   }

   public final void setUserId(String var1) {
      this.userId = var1;
   }

   public final void setUserType(Integer var1) {
      this.userType = var1;
   }
}
