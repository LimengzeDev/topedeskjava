package org.mockito.quality;

public enum Strictness {
   private static final Strictness[] $VALUES;
   LENIENT,
   STRICT_STUBS,
   WARN;

   static {
      Strictness var0 = new Strictness("LENIENT", 0);
      LENIENT = var0;
      Strictness var2 = new Strictness("WARN", 1);
      WARN = var2;
      Strictness var1 = new Strictness("STRICT_STUBS", 2);
      STRICT_STUBS = var1;
      $VALUES = new Strictness[]{var0, var2, var1};
   }
}
