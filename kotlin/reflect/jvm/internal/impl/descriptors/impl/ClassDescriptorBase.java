package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public abstract class ClassDescriptorBase extends AbstractClassDescriptor {
   private final DeclarationDescriptor containingDeclaration;
   private final boolean isExternal;
   private final SourceElement source;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 4 && var0 != 5) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 4 && var0 != 5) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      if (var0 != 1) {
         if (var0 != 2) {
            if (var0 != 3) {
               if (var0 != 4 && var0 != 5) {
                  var3[0] = "storageManager";
               } else {
                  var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
               }
            } else {
               var3[0] = "source";
            }
         } else {
            var3[0] = "name";
         }
      } else {
         var3[0] = "containingDeclaration";
      }

      if (var0 != 4) {
         if (var0 != 5) {
            var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
         } else {
            var3[1] = "getSource";
         }
      } else {
         var3[1] = "getContainingDeclaration";
      }

      if (var0 != 4 && var0 != 5) {
         var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 4 && var0 != 5) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   protected ClassDescriptorBase(StorageManager var1, DeclarationDescriptor var2, Name var3, SourceElement var4, boolean var5) {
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

      super(var1, var3);
      this.containingDeclaration = var2;
      this.source = var4;
      this.isExternal = var5;
   }

   public DeclarationDescriptor getContainingDeclaration() {
      DeclarationDescriptor var1 = this.containingDeclaration;
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   public SourceElement getSource() {
      SourceElement var1 = this.source;
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }

   public boolean isExternal() {
      return this.isExternal;
   }
}
