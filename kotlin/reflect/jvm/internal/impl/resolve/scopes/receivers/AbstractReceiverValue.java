package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public abstract class AbstractReceiverValue implements ReceiverValue {
   private final ReceiverValue original;
   protected final KotlinType receiverType;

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
         var3[0] = "receiverType";
      } else {
         var3[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
      }

      if (var0 != 1) {
         if (var0 != 2) {
            var3[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
         } else {
            var3[1] = "getOriginal";
         }
      } else {
         var3[1] = "getType";
      }

      if (var0 != 1 && var0 != 2) {
         var3[2] = "<init>";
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

   public AbstractReceiverValue(KotlinType var1, ReceiverValue var2) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      super();
      this.receiverType = var1;
      if (var2 == null) {
         var2 = this;
      }

      this.original = (ReceiverValue)var2;
   }

   public KotlinType getType() {
      KotlinType var1 = this.receiverType;
      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      return var1;
   }
}
