package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

public interface TypeAttributeTranslator {
   TypeAttributes toAttributes(Annotations var1, TypeConstructor var2, DeclarationDescriptor var3);

   public static final class DefaultImpls {
      // $FF: synthetic method
      public static TypeAttributes toAttributes$default(TypeAttributeTranslator var0, Annotations var1, TypeConstructor var2, DeclarationDescriptor var3, int var4, Object var5) {
         if (var5 == null) {
            if ((var4 & 2) != 0) {
               var2 = null;
            }

            if ((var4 & 4) != 0) {
               var3 = null;
            }

            return var0.toAttributes(var1, var2, var3);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toAttributes");
         }
      }
   }
}
