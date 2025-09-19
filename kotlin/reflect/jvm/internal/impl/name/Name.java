package kotlin.reflect.jvm.internal.impl.name;

public final class Name implements Comparable<Name> {
   private final String name;
   private final boolean special;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 1 && var0 != 2 && var0 != 3 && var0 != 4) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 1 && var0 != 2 && var0 != 3 && var0 != 4) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      if (var0 != 1 && var0 != 2 && var0 != 3 && var0 != 4) {
         var3[0] = "name";
      } else {
         var3[0] = "kotlin/reflect/jvm/internal/impl/name/Name";
      }

      if (var0 != 1) {
         if (var0 != 2) {
            if (var0 != 3 && var0 != 4) {
               var3[1] = "kotlin/reflect/jvm/internal/impl/name/Name";
            } else {
               var3[1] = "asStringStripSpecialMarkers";
            }
         } else {
            var3[1] = "getIdentifier";
         }
      } else {
         var3[1] = "asString";
      }

      switch (var0) {
         case 1:
         case 2:
         case 3:
         case 4:
            break;
         case 5:
            var3[2] = "identifier";
            break;
         case 6:
            var3[2] = "isValidIdentifier";
            break;
         case 7:
            var3[2] = "special";
            break;
         case 8:
            var3[2] = "guessByFirstCharacter";
            break;
         default:
            var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 1 && var0 != 2 && var0 != 3 && var0 != 4) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   private Name(String var1, boolean var2) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      super();
      this.name = var1;
      this.special = var2;
   }

   public static Name guessByFirstCharacter(String var0) {
      if (var0 == null) {
         $$$reportNull$$$0(8);
      }

      return var0.startsWith("<") ? special(var0) : identifier(var0);
   }

   public static Name identifier(String var0) {
      if (var0 == null) {
         $$$reportNull$$$0(5);
      }

      return new Name(var0, false);
   }

   public static boolean isValidIdentifier(String var0) {
      if (var0 == null) {
         $$$reportNull$$$0(6);
      }

      if (!var0.isEmpty() && !var0.startsWith("<")) {
         for(int var1 = 0; var1 < var0.length(); ++var1) {
            char var2 = var0.charAt(var1);
            if (var2 == '.' || var2 == '/' || var2 == '\\') {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static Name special(String var0) {
      if (var0 == null) {
         $$$reportNull$$$0(7);
      }

      if (var0.startsWith("<")) {
         return new Name(var0, true);
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("special name must start with '<': ");
         var1.append(var0);
         throw new IllegalArgumentException(var1.toString());
      }
   }

   public String asString() {
      String var1 = this.name;
      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      return var1;
   }

   public int compareTo(Name var1) {
      return this.name.compareTo(var1.name);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Name)) {
         return false;
      } else {
         Name var2 = (Name)var1;
         if (this.special != var2.special) {
            return false;
         } else {
            return this.name.equals(var2.name);
         }
      }
   }

   public String getIdentifier() {
      if (!this.special) {
         String var2 = this.asString();
         if (var2 == null) {
            $$$reportNull$$$0(2);
         }

         return var2;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("not identifier: ");
         var1.append(this);
         throw new IllegalStateException(var1.toString());
      }
   }

   public int hashCode() {
      return this.name.hashCode() * 31 + this.special;
   }

   public boolean isSpecial() {
      return this.special;
   }

   public String toString() {
      return this.name;
   }
}
