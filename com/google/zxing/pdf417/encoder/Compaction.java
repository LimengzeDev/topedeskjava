package com.google.zxing.pdf417.encoder;

public enum Compaction {
   private static final Compaction[] $VALUES;
   AUTO,
   BYTE,
   NUMERIC,
   TEXT;

   static {
      Compaction var1 = new Compaction("AUTO", 0);
      AUTO = var1;
      Compaction var0 = new Compaction("TEXT", 1);
      TEXT = var0;
      Compaction var2 = new Compaction("BYTE", 2);
      BYTE = var2;
      Compaction var3 = new Compaction("NUMERIC", 3);
      NUMERIC = var3;
      $VALUES = new Compaction[]{var1, var0, var2, var3};
   }
}
