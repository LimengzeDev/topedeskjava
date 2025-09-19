package net.bytebuddy.description.modifier;

public enum SyntheticState implements ModifierContributor.ForType, ModifierContributor.ForMethod, ModifierContributor.ForField, ModifierContributor.ForParameter {
   private static final SyntheticState[] $VALUES;
   PLAIN,
   SYNTHETIC;

   private final int mask;

   static {
      SyntheticState var1 = new SyntheticState("PLAIN", 0, 0);
      PLAIN = var1;
      SyntheticState var0 = new SyntheticState("SYNTHETIC", 1, 4096);
      SYNTHETIC = var0;
      $VALUES = new SyntheticState[]{var1, var0};
   }

   private SyntheticState(int var3) {
      this.mask = var3;
   }

   public int getMask() {
      return this.mask;
   }

   public int getRange() {
      return 4096;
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

   public boolean isSynthetic() {
      boolean var1;
      if (this == SYNTHETIC) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
