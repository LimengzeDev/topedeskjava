package kotlin.reflect.jvm.internal.impl.name;

import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;

public final class FqNameUnsafe {
   private static final Name ROOT_NAME = Name.special("<root>");
   private static final Pattern SPLIT_BY_DOTS = Pattern.compile("\\.");
   private static final Function1<String, Name> STRING_TO_NAME = new Function1<String, Name>() {
      public Name invoke(String var1) {
         return Name.guessByFirstCharacter(var1);
      }
   };
   private final String fqName;
   private transient FqNameUnsafe parent;
   private transient FqName safe;
   private transient Name shortName;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      switch (var0) {
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 17:
            var2 = "@NotNull method %s.%s must not return null";
            break;
         case 9:
         case 15:
         case 16:
         default:
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      }

      byte var1;
      switch (var0) {
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 17:
            var1 = 2;
            break;
         case 9:
         case 15:
         case 16:
         default:
            var1 = 3;
      }

      Object[] var3 = new Object[var1];
      if (var0 != 1) {
         switch (var0) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
               var3[0] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
               break;
            case 9:
               var3[0] = "name";
               break;
            case 15:
               var3[0] = "segment";
               break;
            case 16:
               var3[0] = "shortName";
               break;
            default:
               var3[0] = "fqName";
         }
      } else {
         var3[0] = "safe";
      }

      switch (var0) {
         case 4:
            var3[1] = "asString";
            break;
         case 5:
         case 6:
            var3[1] = "toSafe";
            break;
         case 7:
         case 8:
            var3[1] = "parent";
            break;
         case 9:
         case 15:
         case 16:
         default:
            var3[1] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
            break;
         case 10:
         case 11:
            var3[1] = "shortName";
            break;
         case 12:
         case 13:
            var3[1] = "shortNameOrSpecial";
            break;
         case 14:
            var3[1] = "pathSegments";
            break;
         case 17:
            var3[1] = "toString";
      }

      switch (var0) {
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 17:
            break;
         case 9:
            var3[2] = "child";
            break;
         case 15:
            var3[2] = "startsWith";
            break;
         case 16:
            var3[2] = "topLevel";
            break;
         default:
            var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      switch (var0) {
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 17:
            var4 = new IllegalStateException(var2);
            break;
         case 9:
         case 15:
         case 16:
         default:
            var4 = new IllegalArgumentException(var2);
      }

      throw var4;
   }

   public FqNameUnsafe(String var1) {
      if (var1 == null) {
         $$$reportNull$$$0(2);
      }

      super();
      this.fqName = var1;
   }

   FqNameUnsafe(String var1, FqName var2) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      super();
      this.fqName = var1;
      this.safe = var2;
   }

   private FqNameUnsafe(String var1, FqNameUnsafe var2, Name var3) {
      if (var1 == null) {
         $$$reportNull$$$0(3);
      }

      super();
      this.fqName = var1;
      this.parent = var2;
      this.shortName = var3;
   }

   private void compute() {
      int var1 = this.fqName.lastIndexOf(46);
      if (var1 >= 0) {
         this.shortName = Name.guessByFirstCharacter(this.fqName.substring(var1 + 1));
         this.parent = new FqNameUnsafe(this.fqName.substring(0, var1));
      } else {
         this.shortName = Name.guessByFirstCharacter(this.fqName);
         this.parent = FqName.ROOT.toUnsafe();
      }

   }

   public static FqNameUnsafe topLevel(Name var0) {
      if (var0 == null) {
         $$$reportNull$$$0(16);
      }

      return new FqNameUnsafe(var0.asString(), FqName.ROOT.toUnsafe(), var0);
   }

   public String asString() {
      String var1 = this.fqName;
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   public FqNameUnsafe child(Name var1) {
      if (var1 == null) {
         $$$reportNull$$$0(9);
      }

      String var2;
      if (this.isRoot()) {
         var2 = var1.asString();
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(this.fqName);
         var3.append(".");
         var3.append(var1.asString());
         var2 = var3.toString();
      }

      return new FqNameUnsafe(var2, this, var1);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof FqNameUnsafe)) {
         return false;
      } else {
         FqNameUnsafe var2 = (FqNameUnsafe)var1;
         return this.fqName.equals(var2.fqName);
      }
   }

   public int hashCode() {
      return this.fqName.hashCode();
   }

   public boolean isRoot() {
      return this.fqName.isEmpty();
   }

   public boolean isSafe() {
      boolean var1;
      if (this.safe == null && this.asString().indexOf(60) >= 0) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public FqNameUnsafe parent() {
      FqNameUnsafe var1 = this.parent;
      if (var1 != null) {
         if (var1 == null) {
            $$$reportNull$$$0(7);
         }

         return var1;
      } else if (!this.isRoot()) {
         this.compute();
         var1 = this.parent;
         if (var1 == null) {
            $$$reportNull$$$0(8);
         }

         return var1;
      } else {
         throw new IllegalStateException("root");
      }
   }

   public List<Name> pathSegments() {
      List var1;
      if (this.isRoot()) {
         var1 = Collections.emptyList();
      } else {
         var1 = ArraysKt.map(SPLIT_BY_DOTS.split(this.fqName), STRING_TO_NAME);
      }

      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

      return var1;
   }

   public Name shortName() {
      Name var1 = this.shortName;
      if (var1 != null) {
         if (var1 == null) {
            $$$reportNull$$$0(10);
         }

         return var1;
      } else if (!this.isRoot()) {
         this.compute();
         var1 = this.shortName;
         if (var1 == null) {
            $$$reportNull$$$0(11);
         }

         return var1;
      } else {
         throw new IllegalStateException("root");
      }
   }

   public Name shortNameOrSpecial() {
      Name var1;
      if (this.isRoot()) {
         var1 = ROOT_NAME;
         if (var1 == null) {
            $$$reportNull$$$0(12);
         }

         return var1;
      } else {
         var1 = this.shortName();
         if (var1 == null) {
            $$$reportNull$$$0(13);
         }

         return var1;
      }
   }

   public boolean startsWith(Name var1) {
      if (var1 == null) {
         $$$reportNull$$$0(15);
      }

      if (this.isRoot()) {
         return false;
      } else {
         int var3 = this.fqName.indexOf(46);
         String var4 = this.fqName;
         String var5 = var1.asString();
         int var2 = var3;
         if (var3 == -1) {
            var2 = this.fqName.length();
         }

         return var4.regionMatches(0, var5, 0, var2);
      }
   }

   public FqName toSafe() {
      FqName var1 = this.safe;
      if (var1 != null) {
         if (var1 == null) {
            $$$reportNull$$$0(5);
         }

         return var1;
      } else {
         var1 = new FqName(this);
         this.safe = var1;
         return var1;
      }
   }

   public String toString() {
      String var1;
      if (this.isRoot()) {
         var1 = ROOT_NAME.asString();
      } else {
         var1 = this.fqName;
      }

      if (var1 == null) {
         $$$reportNull$$$0(17);
      }

      return var1;
   }
}
