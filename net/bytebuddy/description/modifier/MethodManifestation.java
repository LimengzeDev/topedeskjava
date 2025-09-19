package net.bytebuddy.description.modifier;

public enum MethodManifestation implements ModifierContributor.ForMethod {
   private static final MethodManifestation[] $VALUES;
   ABSTRACT,
   BRIDGE,
   FINAL,
   FINAL_BRIDGE,
   FINAL_NATIVE,
   NATIVE,
   PLAIN;

   private final int mask;

   static {
      MethodManifestation var5 = new MethodManifestation("PLAIN", 0, 0);
      PLAIN = var5;
      MethodManifestation var0 = new MethodManifestation("NATIVE", 1, 256);
      NATIVE = var0;
      MethodManifestation var3 = new MethodManifestation("ABSTRACT", 2, 1024);
      ABSTRACT = var3;
      MethodManifestation var2 = new MethodManifestation("FINAL", 3, 16);
      FINAL = var2;
      MethodManifestation var1 = new MethodManifestation("FINAL_NATIVE", 4, 272);
      FINAL_NATIVE = var1;
      MethodManifestation var4 = new MethodManifestation("BRIDGE", 5, 64);
      BRIDGE = var4;
      MethodManifestation var6 = new MethodManifestation("FINAL_BRIDGE", 6, 80);
      FINAL_BRIDGE = var6;
      $VALUES = new MethodManifestation[]{var5, var0, var3, var2, var1, var4, var6};
   }

   private MethodManifestation(int var3) {
      this.mask = var3;
   }

   public int getMask() {
      return this.mask;
   }

   public int getRange() {
      return 1360;
   }

   public boolean isAbstract() {
      boolean var1;
      if ((this.mask & 1024) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isBridge() {
      boolean var1;
      if ((this.mask & 64) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isDefault() {
      boolean var1;
      if (this == PLAIN) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isFinal() {
      boolean var1;
      if ((this.mask & 16) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isNative() {
      boolean var1;
      if ((this.mask & 256) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
