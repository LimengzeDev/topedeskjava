package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class TransientReceiver extends AbstractReceiverValue {
   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      Object[] var1 = new Object[3];
      if (var0 != 2) {
         var1[0] = "type";
      } else {
         var1[0] = "newType";
      }

      var1[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/TransientReceiver";
      if (var0 != 2) {
         var1[2] = "<init>";
      } else {
         var1[2] = "replaceType";
      }

      throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
   }

   public TransientReceiver(KotlinType var1) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      this(var1, (ReceiverValue)null);
   }

   private TransientReceiver(KotlinType var1, ReceiverValue var2) {
      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      super(var1, var2);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("{Transient} : ");
      var1.append(this.getType());
      return var1.toString();
   }
}
