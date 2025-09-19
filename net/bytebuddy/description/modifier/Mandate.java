package net.bytebuddy.description.modifier;

public enum Mandate implements ModifierContributor.ForField, ModifierContributor.ForMethod, ModifierContributor.ForParameter {
   private static final Mandate[] $VALUES;
   MANDATED,
   PLAIN;

   private final int mask;

   static {
      Mandate var1 = new Mandate("PLAIN", 0, 0);
      PLAIN = var1;
      Mandate var0 = new Mandate("MANDATED", 1, 32768);
      MANDATED = var0;
      $VALUES = new Mandate[]{var1, var0};
   }

   private Mandate(int var3) {
      this.mask = var3;
   }

   public int getMask() {
      return this.mask;
   }

   public int getRange() {
      return 32768;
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

   public boolean isMandated() {
      boolean var1;
      if (this == MANDATED) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
