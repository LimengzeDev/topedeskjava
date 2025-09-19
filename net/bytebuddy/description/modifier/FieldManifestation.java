package net.bytebuddy.description.modifier;

public enum FieldManifestation implements ModifierContributor.ForField {
   private static final FieldManifestation[] $VALUES;
   FINAL,
   PLAIN,
   VOLATILE;

   private final int mask;

   static {
      FieldManifestation var1 = new FieldManifestation("PLAIN", 0, 0);
      PLAIN = var1;
      FieldManifestation var0 = new FieldManifestation("FINAL", 1, 16);
      FINAL = var0;
      FieldManifestation var2 = new FieldManifestation("VOLATILE", 2, 64);
      VOLATILE = var2;
      $VALUES = new FieldManifestation[]{var1, var0, var2};
   }

   private FieldManifestation(int var3) {
      this.mask = var3;
   }

   public int getMask() {
      return this.mask;
   }

   public int getRange() {
      return 80;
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

   public boolean isPlain() {
      boolean var1;
      if (!this.isFinal() && !this.isVolatile()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isVolatile() {
      boolean var1;
      if ((this.mask & 64) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
