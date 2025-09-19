package net.bytebuddy.description.modifier;

public enum FieldPersistence implements ModifierContributor.ForField {
   private static final FieldPersistence[] $VALUES;
   PLAIN,
   TRANSIENT;

   private final int mask;

   static {
      FieldPersistence var1 = new FieldPersistence("PLAIN", 0, 0);
      PLAIN = var1;
      FieldPersistence var0 = new FieldPersistence("TRANSIENT", 1, 128);
      TRANSIENT = var0;
      $VALUES = new FieldPersistence[]{var1, var0};
   }

   private FieldPersistence(int var3) {
      this.mask = var3;
   }

   public int getMask() {
      return this.mask;
   }

   public int getRange() {
      return 128;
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

   public boolean isTransient() {
      boolean var1;
      if ((this.mask & 128) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
