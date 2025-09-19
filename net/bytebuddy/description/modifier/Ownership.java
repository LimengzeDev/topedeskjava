package net.bytebuddy.description.modifier;

public enum Ownership implements ModifierContributor.ForField, ModifierContributor.ForMethod, ModifierContributor.ForType {
   private static final Ownership[] $VALUES;
   MEMBER,
   STATIC;

   private final int mask;

   static {
      Ownership var0 = new Ownership("MEMBER", 0, 0);
      MEMBER = var0;
      Ownership var1 = new Ownership("STATIC", 1, 8);
      STATIC = var1;
      $VALUES = new Ownership[]{var0, var1};
   }

   private Ownership(int var3) {
      this.mask = var3;
   }

   public int getMask() {
      return this.mask;
   }

   public int getRange() {
      return 8;
   }

   public boolean isDefault() {
      boolean var1;
      if (this == MEMBER) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isStatic() {
      boolean var1;
      if (this == STATIC) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
