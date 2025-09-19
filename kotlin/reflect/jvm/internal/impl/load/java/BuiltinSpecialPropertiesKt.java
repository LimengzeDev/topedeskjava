package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class BuiltinSpecialPropertiesKt {
   // $FF: synthetic method
   public static final FqName access$child(FqName var0, String var1) {
      return child(var0, var1);
   }

   // $FF: synthetic method
   public static final FqName access$childSafe(FqNameUnsafe var0, String var1) {
      return childSafe(var0, var1);
   }

   private static final FqName child(FqName var0, String var1) {
      var0 = var0.child(Name.identifier(var1));
      Intrinsics.checkNotNullExpressionValue(var0, "child(Name.identifier(name))");
      return var0;
   }

   private static final FqName childSafe(FqNameUnsafe var0, String var1) {
      FqName var2 = var0.child(Name.identifier(var1)).toSafe();
      Intrinsics.checkNotNullExpressionValue(var2, "child(Name.identifier(name)).toSafe()");
      return var2;
   }
}
