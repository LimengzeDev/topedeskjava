package kotlin.reflect;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0002\u0010\u0005\u001a-\u0010\u0006\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0002\u0010\u0005¨\u0006\u0007"},
   d2 = {"cast", "T", "", "Lkotlin/reflect/KClass;", "value", "(Lkotlin/reflect/KClass;Ljava/lang/Object;)Ljava/lang/Object;", "safeCast", "kotlin-stdlib"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class KClasses {
   public static final <T> T cast(KClass<T> var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0.isInstance(var1)) {
         Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Value cannot be cast to ");
         var2.append(var0.getQualifiedName());
         throw new ClassCastException(var2.toString());
      }
   }

   public static final <T> T safeCast(KClass<T> var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0.isInstance(var1)) {
         Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.safeCast");
      } else {
         var1 = null;
      }

      return var1;
   }
}
