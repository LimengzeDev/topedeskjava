package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

public interface KotlinTypeChecker {
   KotlinTypeChecker DEFAULT = NewKotlinTypeChecker.Companion.getDefault();

   boolean equalTypes(KotlinType var1, KotlinType var2);

   boolean isSubtypeOf(KotlinType var1, KotlinType var2);

   public interface TypeConstructorEquality {
      boolean equals(TypeConstructor var1, TypeConstructor var2);
   }
}
