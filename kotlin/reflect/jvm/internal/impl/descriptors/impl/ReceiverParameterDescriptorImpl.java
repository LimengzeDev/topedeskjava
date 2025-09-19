package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;

public class ReceiverParameterDescriptorImpl extends AbstractReceiverParameterDescriptor {
   static final boolean $assertionsDisabled = false;
   private final DeclarationDescriptor containingDeclaration;
   private ReceiverValue value;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 3 && var0 != 4) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 3 && var0 != 4) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
            var3[0] = "value";
            break;
         case 2:
            var3[0] = "annotations";
            break;
         case 3:
         case 4:
            var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
            break;
         case 5:
            var3[0] = "newOwner";
            break;
         case 6:
            var3[0] = "outType";
            break;
         default:
            var3[0] = "containingDeclaration";
      }

      if (var0 != 3) {
         if (var0 != 4) {
            var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
         } else {
            var3[1] = "getContainingDeclaration";
         }
      } else {
         var3[1] = "getValue";
      }

      if (var0 != 3 && var0 != 4) {
         if (var0 != 5) {
            if (var0 != 6) {
               var3[2] = "<init>";
            } else {
               var3[2] = "setOutType";
            }
         } else {
            var3[2] = "copy";
         }
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 3 && var0 != 4) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   public ReceiverParameterDescriptorImpl(DeclarationDescriptor var1, ReceiverValue var2, Annotations var3) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      if (var3 == null) {
         $$$reportNull$$$0(2);
      }

      super(var3);
      this.containingDeclaration = var1;
      this.value = var2;
   }

   public DeclarationDescriptor getContainingDeclaration() {
      DeclarationDescriptor var1 = this.containingDeclaration;
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   public ReceiverValue getValue() {
      ReceiverValue var1 = this.value;
      if (var1 == null) {
         $$$reportNull$$$0(3);
      }

      return var1;
   }
}
