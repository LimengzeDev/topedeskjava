package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.AbstractNullabilityChecker;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;

public final class NullabilityChecker {
   public static final NullabilityChecker INSTANCE = new NullabilityChecker();

   private NullabilityChecker() {
   }

   public final boolean isSubtypeOfAny(UnwrappedType var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      return AbstractNullabilityChecker.INSTANCE.hasNotNullSupertype(SimpleClassicTypeSystemContext.INSTANCE.newTypeCheckerState(false, true), (SimpleTypeMarker)FlexibleTypesKt.lowerIfFlexible((KotlinType)var1), (TypeCheckerState.SupertypesPolicy)TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE);
   }
}
