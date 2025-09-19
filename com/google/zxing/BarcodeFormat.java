package com.google.zxing;

public enum BarcodeFormat {
   private static final BarcodeFormat[] $VALUES;
   AZTEC,
   CODABAR,
   CODE_128,
   CODE_39,
   CODE_93,
   DATA_MATRIX,
   EAN_13,
   EAN_8,
   ITF,
   MAXICODE,
   PDF_417,
   QR_CODE,
   RSS_14,
   RSS_EXPANDED,
   UPC_A,
   UPC_E,
   UPC_EAN_EXTENSION;

   static {
      BarcodeFormat var6 = new BarcodeFormat("AZTEC", 0);
      AZTEC = var6;
      BarcodeFormat var7 = new BarcodeFormat("CODABAR", 1);
      CODABAR = var7;
      BarcodeFormat var1 = new BarcodeFormat("CODE_39", 2);
      CODE_39 = var1;
      BarcodeFormat var0 = new BarcodeFormat("CODE_93", 3);
      CODE_93 = var0;
      BarcodeFormat var8 = new BarcodeFormat("CODE_128", 4);
      CODE_128 = var8;
      BarcodeFormat var15 = new BarcodeFormat("DATA_MATRIX", 5);
      DATA_MATRIX = var15;
      BarcodeFormat var2 = new BarcodeFormat("EAN_8", 6);
      EAN_8 = var2;
      BarcodeFormat var12 = new BarcodeFormat("EAN_13", 7);
      EAN_13 = var12;
      BarcodeFormat var14 = new BarcodeFormat("ITF", 8);
      ITF = var14;
      BarcodeFormat var16 = new BarcodeFormat("MAXICODE", 9);
      MAXICODE = var16;
      BarcodeFormat var9 = new BarcodeFormat("PDF_417", 10);
      PDF_417 = var9;
      BarcodeFormat var10 = new BarcodeFormat("QR_CODE", 11);
      QR_CODE = var10;
      BarcodeFormat var5 = new BarcodeFormat("RSS_14", 12);
      RSS_14 = var5;
      BarcodeFormat var11 = new BarcodeFormat("RSS_EXPANDED", 13);
      RSS_EXPANDED = var11;
      BarcodeFormat var3 = new BarcodeFormat("UPC_A", 14);
      UPC_A = var3;
      BarcodeFormat var13 = new BarcodeFormat("UPC_E", 15);
      UPC_E = var13;
      BarcodeFormat var4 = new BarcodeFormat("UPC_EAN_EXTENSION", 16);
      UPC_EAN_EXTENSION = var4;
      $VALUES = new BarcodeFormat[]{var6, var7, var1, var0, var8, var15, var2, var12, var14, var16, var9, var10, var5, var11, var3, var13, var4};
   }
}
