package org.objenesis.instantiator.annotations;

public enum Typology {
   private static final Typology[] $VALUES;
   NOT_COMPLIANT,
   SERIALIZATION,
   STANDARD,
   UNKNOWN;

   static {
      Typology var0 = new Typology("STANDARD", 0);
      STANDARD = var0;
      Typology var2 = new Typology("SERIALIZATION", 1);
      SERIALIZATION = var2;
      Typology var1 = new Typology("NOT_COMPLIANT", 2);
      NOT_COMPLIANT = var1;
      Typology var3 = new Typology("UNKNOWN", 3);
      UNKNOWN = var3;
      $VALUES = new Typology[]{var0, var2, var1, var3};
   }
}
