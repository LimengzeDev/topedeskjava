package com.google.zxing;

public enum EncodeHintType {
   private static final EncodeHintType[] $VALUES;
   AZTEC_LAYERS,
   CHARACTER_SET,
   DATA_MATRIX_SHAPE,
   ERROR_CORRECTION,
   GS1_FORMAT,
   MARGIN,
   @Deprecated
   MAX_SIZE,
   @Deprecated
   MIN_SIZE,
   PDF417_COMPACT,
   PDF417_COMPACTION,
   PDF417_DIMENSIONS,
   QR_VERSION;

   static {
      EncodeHintType var4 = new EncodeHintType("ERROR_CORRECTION", 0);
      ERROR_CORRECTION = var4;
      EncodeHintType var3 = new EncodeHintType("CHARACTER_SET", 1);
      CHARACTER_SET = var3;
      EncodeHintType var1 = new EncodeHintType("DATA_MATRIX_SHAPE", 2);
      DATA_MATRIX_SHAPE = var1;
      EncodeHintType var0 = new EncodeHintType("MIN_SIZE", 3);
      MIN_SIZE = var0;
      EncodeHintType var11 = new EncodeHintType("MAX_SIZE", 4);
      MAX_SIZE = var11;
      EncodeHintType var6 = new EncodeHintType("MARGIN", 5);
      MARGIN = var6;
      EncodeHintType var9 = new EncodeHintType("PDF417_COMPACT", 6);
      PDF417_COMPACT = var9;
      EncodeHintType var5 = new EncodeHintType("PDF417_COMPACTION", 7);
      PDF417_COMPACTION = var5;
      EncodeHintType var10 = new EncodeHintType("PDF417_DIMENSIONS", 8);
      PDF417_DIMENSIONS = var10;
      EncodeHintType var8 = new EncodeHintType("AZTEC_LAYERS", 9);
      AZTEC_LAYERS = var8;
      EncodeHintType var7 = new EncodeHintType("QR_VERSION", 10);
      QR_VERSION = var7;
      EncodeHintType var2 = new EncodeHintType("GS1_FORMAT", 11);
      GS1_FORMAT = var2;
      $VALUES = new EncodeHintType[]{var4, var3, var1, var0, var11, var6, var9, var5, var10, var8, var7, var2};
   }
}
