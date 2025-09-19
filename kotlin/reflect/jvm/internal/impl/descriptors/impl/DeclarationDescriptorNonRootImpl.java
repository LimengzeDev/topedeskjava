package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;

public abstract class DeclarationDescriptorNonRootImpl extends DeclarationDescriptorImpl implements DeclarationDescriptorNonRoot {
   private final DeclarationDescriptor containingDeclaration;
   private final SourceElement source;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 4 && var0 != 5 && var0 != 6) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 4 && var0 != 5 && var0 != 6) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
            var3[0] = "annotations";
            break;
         case 2:
            var3[0] = "name";
            break;
         case 3:
            var3[0] = "source";
            break;
         case 4:
         case 5:
         case 6:
            var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
            break;
         default:
            var3[0] = "containingDeclaration";
      }

      if (var0 != 4) {
         if (var0 != 5) {
            if (var0 != 6) {
               var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
            } else {
               var3[1] = "getSource";
            }
         } else {
            var3[1] = "getContainingDeclaration";
         }
      } else {
         var3[1] = "getOriginal";
      }

      if (var0 != 4 && var0 != 5 && var0 != 6) {
         var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 4 && var0 != 5 && var0 != 6) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   protected DeclarationDescriptorNonRootImpl(DeclarationDescriptor var1, Annotations var2, Name var3, SourceElement var4) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      if (var3 == null) {
         $$$reportNull$$$0(2);
      }

      if (var4 == null) {
         $$$reportNull$$$0(3);
      }

      super(var2, var3);
      this.containingDeclaration = var1;
      this.source = var4;
   }

   public DeclarationDescriptor getContainingDeclaration() {
      DeclarationDescriptor var1 = this.containingDeclaration;
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }

   public DeclarationDescriptorWithSource getOriginal() {
      DeclarationDescriptorWithSource var1 = (DeclarationDescriptorWithSource)super.getOriginal();
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   public SourceElement getSource() {
      SourceElement var1 = this.source;
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      return var1;
   }
}
