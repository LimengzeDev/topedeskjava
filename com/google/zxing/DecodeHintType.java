package com.google.zxing;

import java.util.List;

public enum DecodeHintType {
   private static final DecodeHintType[] $VALUES;
   ALLOWED_EAN_EXTENSIONS,
   ALLOWED_LENGTHS,
   ASSUME_CODE_39_CHECK_DIGIT,
   ASSUME_GS1,
   CHARACTER_SET,
   NEED_RESULT_POINT_CALLBACK,
   OTHER,
   POSSIBLE_FORMATS,
   PURE_BARCODE,
   RETURN_CODABAR_START_END,
   TRY_HARDER;

   private final Class<?> valueType;

   static {
      Class var10 = int[].class;
      DecodeHintType var1 = new DecodeHintType("OTHER", 0, Object.class);
      OTHER = var1;
      DecodeHintType var2 = new DecodeHintType("PURE_BARCODE", 1, Void.class);
      PURE_BARCODE = var2;
      DecodeHintType var7 = new DecodeHintType("POSSIBLE_FORMATS", 2, List.class);
      POSSIBLE_FORMATS = var7;
      DecodeHintType var3 = new DecodeHintType("TRY_HARDER", 3, Void.class);
      TRY_HARDER = var3;
      DecodeHintType var4 = new DecodeHintType("CHARACTER_SET", 4, String.class);
      CHARACTER_SET = var4;
      DecodeHintType var6 = new DecodeHintType("ALLOWED_LENGTHS", 5, var10);
      ALLOWED_LENGTHS = var6;
      DecodeHintType var5 = new DecodeHintType("ASSUME_CODE_39_CHECK_DIGIT", 6, Void.class);
      ASSUME_CODE_39_CHECK_DIGIT = var5;
      DecodeHintType var0 = new DecodeHintType("ASSUME_GS1", 7, Void.class);
      ASSUME_GS1 = var0;
      DecodeHintType var8 = new DecodeHintType("RETURN_CODABAR_START_END", 8, Void.class);
      RETURN_CODABAR_START_END = var8;
      DecodeHintType var9 = new DecodeHintType("NEED_RESULT_POINT_CALLBACK", 9, ResultPointCallback.class);
      NEED_RESULT_POINT_CALLBACK = var9;
      DecodeHintType var11 = new DecodeHintType("ALLOWED_EAN_EXTENSIONS", 10, var10);
      ALLOWED_EAN_EXTENSIONS = var11;
      $VALUES = new DecodeHintType[]{var1, var2, var7, var3, var4, var6, var5, var0, var8, var9, var11};
   }

   private DecodeHintType(Class var3) {
      this.valueType = var3;
   }

   public Class<?> getValueType() {
      return this.valueType;
   }
}
