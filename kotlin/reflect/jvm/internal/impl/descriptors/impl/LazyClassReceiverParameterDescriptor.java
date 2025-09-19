package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitClassReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;

public class LazyClassReceiverParameterDescriptor extends AbstractReceiverParameterDescriptor {
   private final ClassDescriptor descriptor;
   private final ImplicitClassReceiver receiverValue;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 1 && var0 != 2) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 1 && var0 != 2) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      if (var0 != 1 && var0 != 2) {
         if (var0 != 3) {
            var3[0] = "descriptor";
         } else {
            var3[0] = "newOwner";
         }
      } else {
         var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
      }

      if (var0 != 1) {
         if (var0 != 2) {
            var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
         } else {
            var3[1] = "getContainingDeclaration";
         }
      } else {
         var3[1] = "getValue";
      }

      if (var0 != 1 && var0 != 2) {
         if (var0 != 3) {
            var3[2] = "<init>";
         } else {
            var3[2] = "copy";
         }
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 1 && var0 != 2) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   public LazyClassReceiverParameterDescriptor(ClassDescriptor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      super(Annotations.Companion.getEMPTY());
      this.descriptor = var1;
      this.receiverValue = new ImplicitClassReceiver(var1, (ImplicitClassReceiver)null);
   }

   public DeclarationDescriptor getContainingDeclaration() {
      ClassDescriptor var1 = this.descriptor;
      if (var1 == null) {
         $$$reportNull$$$0(2);
      }

      return var1;
   }

   public ReceiverValue getValue() {
      ImplicitClassReceiver var1 = this.receiverValue;
      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      return var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("class ");
      var1.append(this.descriptor.getName());
      var1.append("::this");
      return var1.toString();
   }
}
