package net.bytebuddy.description.modifier;

public enum TypeManifestation implements ModifierContributor.ForType {
   private static final TypeManifestation[] $VALUES;
   ABSTRACT,
   ANNOTATION,
   FINAL,
   INTERFACE,
   PLAIN;

   private final int mask;

   static {
      TypeManifestation var3 = new TypeManifestation("PLAIN", 0, 0);
      PLAIN = var3;
      TypeManifestation var2 = new TypeManifestation("FINAL", 1, 16);
      FINAL = var2;
      TypeManifestation var4 = new TypeManifestation("ABSTRACT", 2, 1024);
      ABSTRACT = var4;
      TypeManifestation var0 = new TypeManifestation("INTERFACE", 3, 1536);
      INTERFACE = var0;
      TypeManifestation var1 = new TypeManifestation("ANNOTATION", 4, 9728);
      ANNOTATION = var1;
      $VALUES = new TypeManifestation[]{var3, var2, var4, var0, var1};
   }

   private TypeManifestation(int var3) {
      this.mask = var3;
   }

   public int getMask() {
      return this.mask;
   }

   public int getRange() {
      return 9744;
   }

   public boolean isAbstract() {
      boolean var1;
      if ((this.mask & 1024) != 0 && !this.isInterface()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isAnnotation() {
      boolean var1;
      if ((this.mask & 8192) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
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

   public boolean isInterface() {
      boolean var1;
      if ((this.mask & 512) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
