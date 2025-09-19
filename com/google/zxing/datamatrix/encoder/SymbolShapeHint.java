package com.google.zxing.datamatrix.encoder;

public enum SymbolShapeHint {
   private static final SymbolShapeHint[] $VALUES;
   FORCE_NONE,
   FORCE_RECTANGLE,
   FORCE_SQUARE;

   static {
      SymbolShapeHint var0 = new SymbolShapeHint("FORCE_NONE", 0);
      FORCE_NONE = var0;
      SymbolShapeHint var2 = new SymbolShapeHint("FORCE_SQUARE", 1);
      FORCE_SQUARE = var2;
      SymbolShapeHint var1 = new SymbolShapeHint("FORCE_RECTANGLE", 2);
      FORCE_RECTANGLE = var1;
      $VALUES = new SymbolShapeHint[]{var0, var2, var1};
   }
}
