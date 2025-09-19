package net.bytebuddy.description.modifier;

public enum EnumerationState implements ModifierContributor.ForType, ModifierContributor.ForField {
   private static final EnumerationState[] $VALUES;
   ENUMERATION,
   PLAIN;

   private final int mask;

   static {
      EnumerationState var0 = new EnumerationState("PLAIN", 0, 0);
      PLAIN = var0;
      EnumerationState var1 = new EnumerationState("ENUMERATION", 1, 16384);
      ENUMERATION = var1;
      $VALUES = new EnumerationState[]{var0, var1};
   }

   private EnumerationState(int var3) {
      this.mask = var3;
   }

   public int getMask() {
      return this.mask;
   }

   public int getRange() {
      return 16384;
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

   public boolean isEnumeration() {
      boolean var1;
      if (this == ENUMERATION) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
