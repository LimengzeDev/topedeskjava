package kotlin.reflect.jvm.internal.impl.name;

import java.util.List;

public final class FqName {
   public static final FqName ROOT = new FqName("");
   private final FqNameUnsafe fqName;
   private transient FqName parent;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      switch (var0) {
         case 4:
         case 5:
         case 6:
         case 7:
         case 9:
         case 10:
         case 11:
            var2 = "@NotNull method %s.%s must not return null";
            break;
         case 8:
         default:
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      }

      byte var1;
      switch (var0) {
         case 4:
         case 5:
         case 6:
         case 7:
         case 9:
         case 10:
         case 11:
            var1 = 2;
            break;
         case 8:
         default:
            var1 = 3;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
         case 2:
         case 3:
            var3[0] = "fqName";
            break;
         case 4:
         case 5:
         case 6:
         case 7:
         case 9:
         case 10:
         case 11:
            var3[0] = "kotlin/reflect/jvm/internal/impl/name/FqName";
            break;
         case 8:
            var3[0] = "name";
            break;
         case 12:
            var3[0] = "segment";
            break;
         case 13:
            var3[0] = "shortName";
            break;
         default:
            var3[0] = "names";
      }

      switch (var0) {
         case 4:
            var3[1] = "asString";
            break;
         case 5:
            var3[1] = "toUnsafe";
            break;
         case 6:
         case 7:
            var3[1] = "parent";
            break;
         case 8:
         default:
            var3[1] = "kotlin/reflect/jvm/internal/impl/name/FqName";
            break;
         case 9:
            var3[1] = "shortName";
            break;
         case 10:
            var3[1] = "shortNameOrSpecial";
            break;
         case 11:
            var3[1] = "pathSegments";
      }

      switch (var0) {
         case 1:
         case 2:
         case 3:
            var3[2] = "<init>";
         case 4:
         case 5:
         case 6:
         case 7:
         case 9:
         case 10:
         case 11:
            break;
         case 8:
            var3[2] = "child";
            break;
         case 12:
            var3[2] = "startsWith";
            break;
         case 13:
            var3[2] = "topLevel";
            break;
         default:
            var3[2] = "fromSegments";
      }

      var2 = String.format(var2, var3);
      Object var4;
      switch (var0) {
         case 4:
         case 5:
         case 6:
         case 7:
         case 9:
         case 10:
         case 11:
            var4 = new IllegalStateException(var2);
            break;
         case 8:
         default:
            var4 = new IllegalArgumentException(var2);
      }

      throw var4;
   }

   public FqName(String var1) {
      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      super();
      this.fqName = new FqNameUnsafe(var1, this);
   }

   public FqName(FqNameUnsafe var1) {
      if (var1 == null) {
         $$$reportNull$$$0(2);
      }

      super();
      this.fqName = var1;
   }

   private FqName(FqNameUnsafe var1, FqName var2) {
      if (var1 == null) {
         $$$reportNull$$$0(3);
      }

      super();
      this.fqName = var1;
      this.parent = var2;
   }

   public static FqName topLevel(Name var0) {
      if (var0 == null) {
         $$$reportNull$$$0(13);
      }

      return new FqName(FqNameUnsafe.topLevel(var0));
   }

   public String asString() {
      String var1 = this.fqName.asString();
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   public FqName child(Name var1) {
      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      return new FqName(this.fqName.child(var1), this);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof FqName)) {
         return false;
      } else {
         FqName var2 = (FqName)var1;
         return this.fqName.equals(var2.fqName);
      }
   }

   public int hashCode() {
      return this.fqName.hashCode();
   }

   public boolean isRoot() {
      return this.fqName.isRoot();
   }

   public FqName parent() {
      FqName var1 = this.parent;
      if (var1 != null) {
         if (var1 == null) {
            $$$reportNull$$$0(6);
         }

         return var1;
      } else if (!this.isRoot()) {
         var1 = new FqName(this.fqName.parent());
         this.parent = var1;
         return var1;
      } else {
         throw new IllegalStateException("root");
      }
   }

   public List<Name> pathSegments() {
      List var1 = this.fqName.pathSegments();
      if (var1 == null) {
         $$$reportNull$$$0(11);
      }

      return var1;
   }

   public Name shortName() {
      Name var1 = this.fqName.shortName();
      if (var1 == null) {
         $$$reportNull$$$0(9);
      }

      return var1;
   }

   public Name shortNameOrSpecial() {
      Name var1 = this.fqName.shortNameOrSpecial();
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      return var1;
   }

   public boolean startsWith(Name var1) {
      if (var1 == null) {
         $$$reportNull$$$0(12);
      }

      return this.fqName.startsWith(var1);
   }

   public String toString() {
      return this.fqName.toString();
   }

   public FqNameUnsafe toUnsafe() {
      FqNameUnsafe var1 = this.fqName;
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }
}
