package net.bytebuddy.description.modifier;

public enum ParameterManifestation implements ModifierContributor.ForParameter {
   private static final ParameterManifestation[] $VALUES;
   FINAL,
   PLAIN;

   private final int mask;

   static {
      ParameterManifestation var0 = new ParameterManifestation("PLAIN", 0, 0);
      PLAIN = var0;
      ParameterManifestation var1 = new ParameterManifestation("FINAL", 1, 16);
      FINAL = var1;
      $VALUES = new ParameterManifestation[]{var0, var1};
   }

   private ParameterManifestation(int var3) {
      this.mask = var3;
   }

   public int getMask() {
      return this.mask;
   }

   public int getRange() {
      return 16;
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
      if (this == FINAL) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
