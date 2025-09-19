package com.google.errorprone.annotations;

public enum Modifier {
   private static final Modifier[] $VALUES;
   ABSTRACT,
   DEFAULT,
   FINAL,
   NATIVE,
   PRIVATE,
   PROTECTED,
   PUBLIC,
   STATIC,
   STRICTFP,
   SYNCHRONIZED,
   TRANSIENT,
   VOLATILE;

   static {
      Modifier var3 = new Modifier("PUBLIC", 0);
      PUBLIC = var3;
      Modifier var1 = new Modifier("PROTECTED", 1);
      PROTECTED = var1;
      Modifier var10 = new Modifier("PRIVATE", 2);
      PRIVATE = var10;
      Modifier var2 = new Modifier("ABSTRACT", 3);
      ABSTRACT = var2;
      Modifier var6 = new Modifier("DEFAULT", 4);
      DEFAULT = var6;
      Modifier var4 = new Modifier("STATIC", 5);
      STATIC = var4;
      Modifier var9 = new Modifier("FINAL", 6);
      FINAL = var9;
      Modifier var11 = new Modifier("TRANSIENT", 7);
      TRANSIENT = var11;
      Modifier var5 = new Modifier("VOLATILE", 8);
      VOLATILE = var5;
      Modifier var0 = new Modifier("SYNCHRONIZED", 9);
      SYNCHRONIZED = var0;
      Modifier var7 = new Modifier("NATIVE", 10);
      NATIVE = var7;
      Modifier var8 = new Modifier("STRICTFP", 11);
      STRICTFP = var8;
      $VALUES = new Modifier[]{var3, var1, var10, var2, var6, var4, var9, var11, var5, var0, var7, var8};
   }
}
