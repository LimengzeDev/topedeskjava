package kotlin.reflect.jvm.internal.impl.name;

public final class ClassId {
   static final boolean $assertionsDisabled = false;
   private final boolean local;
   private final FqName packageFqName;
   private final FqName relativeClassName;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      label93: {
         if (var0 != 5 && var0 != 6 && var0 != 7 && var0 != 9) {
            switch (var0) {
               case 13:
               case 14:
               case 15:
               case 16:
                  break;
               default:
                  var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                  break label93;
            }
         }

         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      label83: {
         if (var0 != 5 && var0 != 6 && var0 != 7 && var0 != 9) {
            switch (var0) {
               case 13:
               case 14:
               case 15:
               case 16:
                  break;
               default:
                  var1 = 3;
                  break label83;
            }
         }

         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
         case 3:
            var3[0] = "packageFqName";
            break;
         case 2:
            var3[0] = "relativeClassName";
            break;
         case 4:
            var3[0] = "topLevelName";
            break;
         case 5:
         case 6:
         case 7:
         case 9:
         case 13:
         case 14:
         case 15:
         case 16:
            var3[0] = "kotlin/reflect/jvm/internal/impl/name/ClassId";
            break;
         case 8:
            var3[0] = "name";
            break;
         case 10:
            var3[0] = "segment";
            break;
         case 11:
         case 12:
            var3[0] = "string";
            break;
         default:
            var3[0] = "topLevelFqName";
      }

      if (var0 != 5) {
         if (var0 != 6) {
            if (var0 != 7) {
               if (var0 != 9) {
                  switch (var0) {
                     case 13:
                     case 14:
                        var3[1] = "asString";
                        break;
                     case 15:
                     case 16:
                        var3[1] = "asFqNameString";
                        break;
                     default:
                        var3[1] = "kotlin/reflect/jvm/internal/impl/name/ClassId";
                  }
               } else {
                  var3[1] = "asSingleFqName";
               }
            } else {
               var3[1] = "getShortClassName";
            }
         } else {
            var3[1] = "getRelativeClassName";
         }
      } else {
         var3[1] = "getPackageFqName";
      }

      switch (var0) {
         case 1:
         case 2:
         case 3:
         case 4:
            var3[2] = "<init>";
         case 5:
         case 6:
         case 7:
         case 9:
         case 13:
         case 14:
         case 15:
         case 16:
            break;
         case 8:
            var3[2] = "createNestedClassId";
            break;
         case 10:
            var3[2] = "startsWith";
            break;
         case 11:
         case 12:
            var3[2] = "fromString";
            break;
         default:
            var3[2] = "topLevel";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 5 && var0 != 6 && var0 != 7 && var0 != 9) {
         switch (var0) {
            case 13:
            case 14:
            case 15:
            case 16:
               break;
            default:
               var4 = new IllegalArgumentException(var2);
               throw var4;
         }
      }

      var4 = new IllegalStateException(var2);
      throw var4;
   }

   public ClassId(FqName var1, FqName var2, boolean var3) {
      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      if (var2 == null) {
         $$$reportNull$$$0(2);
      }

      super();
      this.packageFqName = var1;
      this.relativeClassName = var2;
      this.local = var3;
   }

   public ClassId(FqName var1, Name var2) {
      if (var1 == null) {
         $$$reportNull$$$0(3);
      }

      if (var2 == null) {
         $$$reportNull$$$0(4);
      }

      this(var1, FqName.topLevel(var2), false);
   }

   public static ClassId fromString(String var0) {
      if (var0 == null) {
         $$$reportNull$$$0(11);
      }

      return fromString(var0, false);
   }

   public static ClassId fromString(String var0, boolean var1) {
      if (var0 == null) {
         $$$reportNull$$$0(12);
      }

      int var2 = var0.lastIndexOf("/");
      String var3;
      if (var2 == -1) {
         var3 = "";
      } else {
         var3 = var0.substring(0, var2).replace('/', '.');
         var0 = var0.substring(var2 + 1);
      }

      return new ClassId(new FqName(var3), new FqName(var0), var1);
   }

   public static ClassId topLevel(FqName var0) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      return new ClassId(var0.parent(), var0.shortName());
   }

   public FqName asSingleFqName() {
      if (this.packageFqName.isRoot()) {
         FqName var2 = this.relativeClassName;
         if (var2 == null) {
            $$$reportNull$$$0(9);
         }

         return var2;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.packageFqName.asString());
         var1.append(".");
         var1.append(this.relativeClassName.asString());
         return new FqName(var1.toString());
      }
   }

   public String asString() {
      String var2;
      if (this.packageFqName.isRoot()) {
         var2 = this.relativeClassName.asString();
         if (var2 == null) {
            $$$reportNull$$$0(13);
         }

         return var2;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.packageFqName.asString().replace('.', '/'));
         var1.append("/");
         var1.append(this.relativeClassName.asString());
         var2 = var1.toString();
         if (var2 == null) {
            $$$reportNull$$$0(14);
         }

         return var2;
      }
   }

   public ClassId createNestedClassId(Name var1) {
      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      return new ClassId(this.getPackageFqName(), this.relativeClassName.child(var1), this.local);
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ClassId var3 = (ClassId)var1;
         if (!this.packageFqName.equals(var3.packageFqName) || !this.relativeClassName.equals(var3.relativeClassName) || this.local != var3.local) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public ClassId getOuterClassId() {
      FqName var1 = this.relativeClassName.parent();
      ClassId var2;
      if (var1.isRoot()) {
         var2 = null;
      } else {
         var2 = new ClassId(this.getPackageFqName(), var1, this.local);
      }

      return var2;
   }

   public FqName getPackageFqName() {
      FqName var1 = this.packageFqName;
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }

   public FqName getRelativeClassName() {
      FqName var1 = this.relativeClassName;
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      return var1;
   }

   public Name getShortClassName() {
      Name var1 = this.relativeClassName.shortName();
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      return var1;
   }

   public int hashCode() {
      return (this.packageFqName.hashCode() * 31 + this.relativeClassName.hashCode()) * 31 + Boolean.valueOf(this.local).hashCode();
   }

   public boolean isLocal() {
      return this.local;
   }

   public boolean isNestedClass() {
      return this.relativeClassName.parent().isRoot() ^ true;
   }

   public String toString() {
      String var2;
      if (this.packageFqName.isRoot()) {
         StringBuilder var1 = new StringBuilder();
         var1.append("/");
         var1.append(this.asString());
         var2 = var1.toString();
      } else {
         var2 = this.asString();
      }

      return var2;
   }
}
