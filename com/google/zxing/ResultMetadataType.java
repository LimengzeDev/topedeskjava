package com.google.zxing;

public enum ResultMetadataType {
   private static final ResultMetadataType[] $VALUES;
   BYTE_SEGMENTS,
   ERROR_CORRECTION_LEVEL,
   ISSUE_NUMBER,
   ORIENTATION,
   OTHER,
   PDF417_EXTRA_METADATA,
   POSSIBLE_COUNTRY,
   STRUCTURED_APPEND_PARITY,
   STRUCTURED_APPEND_SEQUENCE,
   SUGGESTED_PRICE,
   UPC_EAN_EXTENSION;

   static {
      ResultMetadataType var6 = new ResultMetadataType("OTHER", 0);
      OTHER = var6;
      ResultMetadataType var1 = new ResultMetadataType("ORIENTATION", 1);
      ORIENTATION = var1;
      ResultMetadataType var2 = new ResultMetadataType("BYTE_SEGMENTS", 2);
      BYTE_SEGMENTS = var2;
      ResultMetadataType var5 = new ResultMetadataType("ERROR_CORRECTION_LEVEL", 3);
      ERROR_CORRECTION_LEVEL = var5;
      ResultMetadataType var3 = new ResultMetadataType("ISSUE_NUMBER", 4);
      ISSUE_NUMBER = var3;
      ResultMetadataType var9 = new ResultMetadataType("SUGGESTED_PRICE", 5);
      SUGGESTED_PRICE = var9;
      ResultMetadataType var7 = new ResultMetadataType("POSSIBLE_COUNTRY", 6);
      POSSIBLE_COUNTRY = var7;
      ResultMetadataType var0 = new ResultMetadataType("UPC_EAN_EXTENSION", 7);
      UPC_EAN_EXTENSION = var0;
      ResultMetadataType var4 = new ResultMetadataType("PDF417_EXTRA_METADATA", 8);
      PDF417_EXTRA_METADATA = var4;
      ResultMetadataType var10 = new ResultMetadataType("STRUCTURED_APPEND_SEQUENCE", 9);
      STRUCTURED_APPEND_SEQUENCE = var10;
      ResultMetadataType var8 = new ResultMetadataType("STRUCTURED_APPEND_PARITY", 10);
      STRUCTURED_APPEND_PARITY = var8;
      $VALUES = new ResultMetadataType[]{var6, var1, var2, var5, var3, var9, var7, var0, var4, var10, var8};
   }
}
