package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

final class IsKPropertyCheck implements Check {
   public static final IsKPropertyCheck INSTANCE = new IsKPropertyCheck();
   private static final String description = "second parameter must be of type KProperty<*> or its supertype";

   private IsKPropertyCheck() {
   }

   public boolean check(FunctionDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "functionDescriptor");
      ValueParameterDescriptor var4 = (ValueParameterDescriptor)var1.getValueParameters().get(1);
      ReflectionTypes.Companion var3 = ReflectionTypes.Companion;
      Intrinsics.checkNotNullExpressionValue(var4, "secondParameter");
      KotlinType var6 = var3.createKPropertyStarType(DescriptorUtilsKt.getModule((DeclarationDescriptor)var4));
      boolean var2;
      if (var6 != null) {
         KotlinType var5 = var4.getType();
         Intrinsics.checkNotNullExpressionValue(var5, "secondParameter.type");
         var2 = TypeUtilsKt.isSubtypeOf(var6, TypeUtilsKt.makeNotNullable(var5));
      } else {
         var2 = false;
      }

      return var2;
   }

   public String getDescription() {
      return description;
   }

   public String invoke(FunctionDescriptor var1) {
      return Check.DefaultImpls.invoke(this, var1);
   }
}
