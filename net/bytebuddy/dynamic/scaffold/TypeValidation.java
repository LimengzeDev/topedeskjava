package net.bytebuddy.dynamic.scaffold;

public enum TypeValidation {
   private static final TypeValidation[] $VALUES;
   DISABLED,
   ENABLED;

   private final boolean enabled;

   static {
      TypeValidation var0 = new TypeValidation("ENABLED", 0, true);
      ENABLED = var0;
      TypeValidation var1 = new TypeValidation("DISABLED", 1, false);
      DISABLED = var1;
      $VALUES = new TypeValidation[]{var0, var1};
   }

   private TypeValidation(boolean var3) {
      this.enabled = var3;
   }

   public static TypeValidation of(boolean var0) {
      TypeValidation var1;
      if (var0) {
         var1 = ENABLED;
      } else {
         var1 = DISABLED;
      }

      return var1;
   }

   public boolean isEnabled() {
      return this.enabled;
   }
}
