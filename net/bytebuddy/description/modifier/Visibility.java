package net.bytebuddy.description.modifier;

public enum Visibility implements ModifierContributor.ForType, ModifierContributor.ForMethod, ModifierContributor.ForField {
   private static final Visibility[] $VALUES;
   PACKAGE_PRIVATE,
   PRIVATE,
   PROTECTED,
   PUBLIC;

   private final int mask;

   static {
      Visibility var0 = new Visibility("PUBLIC", 0, 1);
      PUBLIC = var0;
      Visibility var2 = new Visibility("PACKAGE_PRIVATE", 1, 0);
      PACKAGE_PRIVATE = var2;
      Visibility var3 = new Visibility("PROTECTED", 2, 4);
      PROTECTED = var3;
      Visibility var1 = new Visibility("PRIVATE", 3, 2);
      PRIVATE = var1;
      $VALUES = new Visibility[]{var0, var2, var3, var1};
   }

   private Visibility(int var3) {
      this.mask = var3;
   }

   public Visibility expandTo(Visibility var1) {
      int var2 = null.$SwitchMap$net$bytebuddy$description$modifier$Visibility[var1.ordinal()];
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               if (var2 == 4) {
                  return this;
               } else {
                  StringBuilder var4 = new StringBuilder();
                  var4.append("Unexpected visibility: ");
                  var4.append(var1);
                  throw new IllegalStateException(var4.toString());
               }
            } else {
               if (this == PRIVATE) {
                  var1 = PACKAGE_PRIVATE;
               } else {
                  var1 = this;
               }

               return var1;
            }
         } else {
            Visibility var3 = PUBLIC;
            if (this == var3) {
               var1 = var3;
            }

            return var1;
         }
      } else {
         return PUBLIC;
      }
   }

   public int getMask() {
      return this.mask;
   }

   public int getRange() {
      return 7;
   }

   public boolean isDefault() {
      boolean var1;
      if (this == PACKAGE_PRIVATE) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isPackagePrivate() {
      boolean var1;
      if (!this.isPublic() && !this.isPrivate() && !this.isProtected()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isPrivate() {
      boolean var1;
      if ((this.mask & 2) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isProtected() {
      boolean var1;
      if ((this.mask & 4) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isPublic() {
      int var1 = this.mask;
      boolean var2 = true;
      if ((var1 & 1) == 0) {
         var2 = false;
      }

      return var2;
   }
}
