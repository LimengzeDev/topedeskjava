package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class NameResolverUtilKt {
   public static final ClassId getClassId(NameResolver var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ClassId var2 = ClassId.fromString(var0.getQualifiedClassName(var1), var0.isLocalClassName(var1));
      Intrinsics.checkNotNullExpressionValue(var2, "fromString(getQualifiedC… isLocalClassName(index))");
      return var2;
   }

   public static final Name getName(NameResolver var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Name var2 = Name.guessByFirstCharacter(var0.getString(var1));
      Intrinsics.checkNotNullExpressionValue(var2, "guessByFirstCharacter(getString(index))");
      return var2;
   }
}
