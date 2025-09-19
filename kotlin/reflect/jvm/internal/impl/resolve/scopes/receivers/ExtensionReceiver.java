package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class ExtensionReceiver extends AbstractReceiverValue implements ImplicitReceiver {
   private final CallableDescriptor descriptor;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 2) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 2) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      if (var0 != 1) {
         if (var0 != 2) {
            if (var0 != 3) {
               var3[0] = "callableDescriptor";
            } else {
               var3[0] = "newType";
            }
         } else {
            var3[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver";
         }
      } else {
         var3[0] = "receiverType";
      }

      if (var0 != 2) {
         var3[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver";
      } else {
         var3[1] = "getDeclarationDescriptor";
      }

      if (var0 != 2) {
         if (var0 != 3) {
            var3[2] = "<init>";
         } else {
            var3[2] = "replaceType";
         }
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 2) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   public ExtensionReceiver(CallableDescriptor var1, KotlinType var2, ReceiverValue var3) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      super(var2, var3);
      this.descriptor = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getType());
      var1.append(": Ext {");
      var1.append(this.descriptor);
      var1.append("}");
      return var1.toString();
   }
}
