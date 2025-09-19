package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

public final class ULongValue extends UnsignedValueConstant<Long> {
   public ULongValue(long var1) {
      super(var1);
   }

   public KotlinType getType(ModuleDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "module");
      ClassDescriptor var2 = FindClassInModuleKt.findClassAcrossModuleDependencies(var1, StandardNames.FqNames.uLong);
      SimpleType var3;
      if (var2 != null) {
         var3 = var2.getDefaultType();
      } else {
         var3 = null;
      }

      KotlinType var4;
      if (var3 == null) {
         var4 = (KotlinType)ErrorUtils.createErrorType(ErrorTypeKind.NOT_FOUND_UNSIGNED_TYPE, "ULong");
      } else {
         var4 = (KotlinType)var3;
      }

      return var4;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(((Number)this.getValue()).longValue());
      var1.append(".toULong()");
      return var1.toString();
   }
}
