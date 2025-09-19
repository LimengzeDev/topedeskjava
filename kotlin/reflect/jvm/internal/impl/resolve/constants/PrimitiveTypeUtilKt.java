package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public final class PrimitiveTypeUtilKt {
   public static final Collection<KotlinType> getAllSignedLiteralTypes(ModuleDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return (Collection)CollectionsKt.listOf(new SimpleType[]{var0.getBuiltIns().getIntType(), var0.getBuiltIns().getLongType(), var0.getBuiltIns().getByteType(), var0.getBuiltIns().getShortType()});
   }
}
