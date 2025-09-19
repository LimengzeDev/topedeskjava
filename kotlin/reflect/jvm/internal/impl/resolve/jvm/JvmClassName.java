package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public class JvmClassName {
   private FqName fqName;
   private final String internalName;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 3 && var0 != 6 && var0 != 7 && var0 != 8) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 3 && var0 != 6 && var0 != 7 && var0 != 8) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
            var3[0] = "classId";
            break;
         case 2:
         case 4:
            var3[0] = "fqName";
            break;
         case 3:
         case 6:
         case 7:
         case 8:
            var3[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
            break;
         case 5:
         default:
            var3[0] = "internalName";
      }

      if (var0 != 3) {
         if (var0 != 6) {
            if (var0 != 7) {
               if (var0 != 8) {
                  var3[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
               } else {
                  var3[1] = "getInternalName";
               }
            } else {
               var3[1] = "getPackageFqName";
            }
         } else {
            var3[1] = "getFqNameForClassNameWithoutDollars";
         }
      } else {
         var3[1] = "byFqNameWithoutInnerClasses";
      }

      switch (var0) {
         case 1:
            var3[2] = "byClassId";
            break;
         case 2:
         case 4:
            var3[2] = "byFqNameWithoutInnerClasses";
         case 3:
         case 6:
         case 7:
         case 8:
            break;
         case 5:
            var3[2] = "<init>";
            break;
         default:
            var3[2] = "byInternalName";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 3 && var0 != 6 && var0 != 7 && var0 != 8) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   private JvmClassName(String var1) {
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      super();
      this.internalName = var1;
   }

   public static JvmClassName byClassId(ClassId var0) {
      if (var0 == null) {
         $$$reportNull$$$0(1);
      }

      FqName var1 = var0.getPackageFqName();
      String var3 = var0.getRelativeClassName().asString().replace('.', '$');
      JvmClassName var4;
      if (var1.isRoot()) {
         var4 = new JvmClassName(var3);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1.asString().replace('.', '/'));
         var2.append("/");
         var2.append(var3);
         var4 = new JvmClassName(var2.toString());
      }

      return var4;
   }

   public static JvmClassName byFqNameWithoutInnerClasses(FqName var0) {
      if (var0 == null) {
         $$$reportNull$$$0(2);
      }

      JvmClassName var1 = new JvmClassName(var0.asString().replace('.', '/'));
      var1.fqName = var0;
      return var1;
   }

   public static JvmClassName byInternalName(String var0) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      return new JvmClassName(var0);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return var1 != null && this.getClass() == var1.getClass() ? this.internalName.equals(((JvmClassName)var1).internalName) : false;
      }
   }

   public FqName getFqNameForTopLevelClassMaybeWithDollars() {
      return new FqName(this.internalName.replace('/', '.'));
   }

   public String getInternalName() {
      String var1 = this.internalName;
      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      return var1;
   }

   public FqName getPackageFqName() {
      int var1 = this.internalName.lastIndexOf("/");
      if (var1 == -1) {
         FqName var2 = FqName.ROOT;
         if (var2 == null) {
            $$$reportNull$$$0(7);
         }

         return var2;
      } else {
         return new FqName(this.internalName.substring(0, var1).replace('/', '.'));
      }
   }

   public int hashCode() {
      return this.internalName.hashCode();
   }

   public String toString() {
      return this.internalName;
   }
}
