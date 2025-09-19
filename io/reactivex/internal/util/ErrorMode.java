package io.reactivex.internal.util;

public enum ErrorMode {
   private static final ErrorMode[] $VALUES;
   BOUNDARY,
   END,
   IMMEDIATE;

   static {
      ErrorMode var2 = new ErrorMode("IMMEDIATE", 0);
      IMMEDIATE = var2;
      ErrorMode var1 = new ErrorMode("BOUNDARY", 1);
      BOUNDARY = var1;
      ErrorMode var0 = new ErrorMode("END", 2);
      END = var0;
      $VALUES = new ErrorMode[]{var2, var1, var0};
   }
}
