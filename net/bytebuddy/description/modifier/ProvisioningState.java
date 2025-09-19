package net.bytebuddy.description.modifier;

public enum ProvisioningState implements ModifierContributor.ForParameter {
   private static final ProvisioningState[] $VALUES;
   MANDATED,
   PLAIN;

   private final int mask;

   static {
      ProvisioningState var1 = new ProvisioningState("PLAIN", 0, 0);
      PLAIN = var1;
      ProvisioningState var0 = new ProvisioningState("MANDATED", 1, 32768);
      MANDATED = var0;
      $VALUES = new ProvisioningState[]{var1, var0};
   }

   private ProvisioningState(int var3) {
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
