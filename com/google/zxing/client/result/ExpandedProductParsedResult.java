package com.google.zxing.client.result;

import java.util.Map;
import java.util.Objects;

public final class ExpandedProductParsedResult extends ParsedResult {
   public static final String KILOGRAM = "KG";
   public static final String POUND = "LB";
   private final String bestBeforeDate;
   private final String expirationDate;
   private final String lotNumber;
   private final String packagingDate;
   private final String price;
   private final String priceCurrency;
   private final String priceIncrement;
   private final String productID;
   private final String productionDate;
   private final String rawText;
   private final String sscc;
   private final Map<String, String> uncommonAIs;
   private final String weight;
   private final String weightIncrement;
   private final String weightType;

   public ExpandedProductParsedResult(String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, String var11, String var12, String var13, String var14, Map<String, String> var15) {
      super(ParsedResultType.PRODUCT);
      this.rawText = var1;
      this.productID = var2;
      this.sscc = var3;
      this.lotNumber = var4;
      this.productionDate = var5;
      this.packagingDate = var6;
      this.bestBeforeDate = var7;
      this.expirationDate = var8;
      this.weight = var9;
      this.weightType = var10;
      this.weightIncrement = var11;
      this.price = var12;
      this.priceIncrement = var13;
      this.priceCurrency = var14;
      this.uncommonAIs = var15;
   }

   public boolean equals(Object var1) {
      if (!(var1 instanceof ExpandedProductParsedResult)) {
         return false;
      } else {
         ExpandedProductParsedResult var2 = (ExpandedProductParsedResult)var1;
         return Objects.equals(this.productID, var2.productID) && Objects.equals(this.sscc, var2.sscc) && Objects.equals(this.lotNumber, var2.lotNumber) && Objects.equals(this.productionDate, var2.productionDate) && Objects.equals(this.bestBeforeDate, var2.bestBeforeDate) && Objects.equals(this.expirationDate, var2.expirationDate) && Objects.equals(this.weight, var2.weight) && Objects.equals(this.weightType, var2.weightType) && Objects.equals(this.weightIncrement, var2.weightIncrement) && Objects.equals(this.price, var2.price) && Objects.equals(this.priceIncrement, var2.priceIncrement) && Objects.equals(this.priceCurrency, var2.priceCurrency) && Objects.equals(this.uncommonAIs, var2.uncommonAIs);
      }
   }

   public String getBestBeforeDate() {
      return this.bestBeforeDate;
   }

   public String getDisplayResult() {
      return String.valueOf(this.rawText);
   }

   public String getExpirationDate() {
      return this.expirationDate;
   }

   public String getLotNumber() {
      return this.lotNumber;
   }

   public String getPackagingDate() {
      return this.packagingDate;
   }

   public String getPrice() {
      return this.price;
   }

   public String getPriceCurrency() {
      return this.priceCurrency;
   }

   public String getPriceIncrement() {
      return this.priceIncrement;
   }

   public String getProductID() {
      return this.productID;
   }

   public String getProductionDate() {
      return this.productionDate;
   }

   public String getRawText() {
      return this.rawText;
   }

   public String getSscc() {
      return this.sscc;
   }

   public Map<String, String> getUncommonAIs() {
      return this.uncommonAIs;
   }

   public String getWeight() {
      return this.weight;
   }

   public String getWeightIncrement() {
      return this.weightIncrement;
   }

   public String getWeightType() {
      return this.weightType;
   }

   public int hashCode() {
      return Objects.hashCode(this.productID) ^ Objects.hashCode(this.sscc) ^ Objects.hashCode(this.lotNumber) ^ Objects.hashCode(this.productionDate) ^ Objects.hashCode(this.bestBeforeDate) ^ Objects.hashCode(this.expirationDate) ^ Objects.hashCode(this.weight) ^ Objects.hashCode(this.weightType) ^ Objects.hashCode(this.weightIncrement) ^ Objects.hashCode(this.price) ^ Objects.hashCode(this.priceIncrement) ^ Objects.hashCode(this.priceCurrency) ^ Objects.hashCode(this.uncommonAIs);
   }
}
