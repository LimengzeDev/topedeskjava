package net.bytebuddy.description.modifier;

public enum MethodStrictness implements ModifierContributor.ForMethod {
   private static final MethodStrictness[] $VALUES;
   PLAIN,
   STRICT;

   private final int mask;

   static {
      MethodStrictness var1 = new MethodStrictness("PLAIN", 0, 0);
      PLAIN = var1;
      MethodStrictness var0 = new MethodStrictness("STRICT", 1, 2048);
      STRICT = var0;
      $VALUES = new MethodStrictness[]{var1, var0};
   }

   private MethodStrictness(int var3) {
      this.mask = var3;
   }

   public int getMask() {
      return this.mask;
   }

   public int getRange() {
      return 2048;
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

   public boolean isStrict() {
      boolean var1;
      if (this == STRICT) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
