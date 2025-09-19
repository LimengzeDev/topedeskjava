package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotatedImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;

public abstract class DeclarationDescriptorImpl extends AnnotatedImpl implements DeclarationDescriptor {
   private final Name name;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 2 && var0 != 3 && var0 != 5 && var0 != 6) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 2 && var0 != 3 && var0 != 5 && var0 != 6) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
            var3[0] = "name";
            break;
         case 2:
         case 3:
         case 5:
         case 6:
            var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
            break;
         case 4:
            var3[0] = "descriptor";
            break;
         default:
            var3[0] = "annotations";
      }

      if (var0 != 2) {
         if (var0 != 3) {
            if (var0 != 5 && var0 != 6) {
               var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
            } else {
               var3[1] = "toString";
            }
         } else {
            var3[1] = "getOriginal";
         }
      } else {
         var3[1] = "getName";
      }

      if (var0 != 2 && var0 != 3) {
         if (var0 != 4) {
            if (var0 != 5 && var0 != 6) {
               var3[2] = "<init>";
            }
         } else {
            var3[2] = "toString";
         }
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 2 && var0 != 3 && var0 != 5 && var0 != 6) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   public DeclarationDescriptorImpl(Annotations var1, Name var2) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      super(var1);
      this.name = var2;
   }

   public static String toString(DeclarationDescriptor param0) {
      // $FF: Couldn't be decompiled
   }

   public Name getName() {
      Name var1 = this.name;
      if (var1 == null) {
         $$$reportNull$$$0(2);
      }

      return var1;
   }

   public DeclarationDescriptor getOriginal() {
      return this;
   }

   public String toString() {
      return toString(this);
   }
}
