package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;

public final class TypeCapabilitiesKt {
   public static final CustomTypeParameter getCustomTypeParameter(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      UnwrappedType var4 = var0.unwrap();
      boolean var1 = var4 instanceof CustomTypeParameter;
      Object var3 = null;
      CustomTypeParameter var5;
      if (var1) {
         var5 = (CustomTypeParameter)var4;
      } else {
         var5 = null;
      }

      CustomTypeParameter var2 = (CustomTypeParameter)var3;
      if (var5 != null) {
         var2 = (CustomTypeParameter)var3;
         if (var5.isTypeParameter()) {
            var2 = var5;
         }
      }

      return var2;
   }

   public static final boolean isCustomTypeParameter(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      UnwrappedType var2 = var0.unwrap();
      CustomTypeParameter var3;
      if (var2 instanceof CustomTypeParameter) {
         var3 = (CustomTypeParameter)var2;
      } else {
         var3 = null;
      }

      boolean var1;
      if (var3 != null) {
         var1 = var3.isTypeParameter();
      } else {
         var1 = false;
      }

      return var1;
   }
}
