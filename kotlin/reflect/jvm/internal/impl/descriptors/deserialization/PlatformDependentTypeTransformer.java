package kotlin.reflect.jvm.internal.impl.descriptors.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public interface PlatformDependentTypeTransformer {
   SimpleType transformPlatformType(ClassId var1, SimpleType var2);

   public static final class None implements PlatformDependentTypeTransformer {
      public static final None INSTANCE = new None();

      private None() {
      }

      public SimpleType transformPlatformType(ClassId var1, SimpleType var2) {
         Intrinsics.checkNotNullParameter(var1, "classId");
         Intrinsics.checkNotNullParameter(var2, "computedType");
         return var2;
      }
   }
}
