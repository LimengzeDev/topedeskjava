package me.jessyan.autosize.unit;

public enum Subunits {
   private static final Subunits[] $VALUES;
   IN,
   MM,
   NONE,
   PT;

   static {
      Subunits var0 = new Subunits("NONE", 0);
      NONE = var0;
      Subunits var2 = new Subunits("PT", 1);
      PT = var2;
      Subunits var3 = new Subunits("IN", 2);
      IN = var3;
      Subunits var1 = new Subunits("MM", 3);
      MM = var1;
      $VALUES = new Subunits[]{var0, var2, var3, var1};
   }
}
