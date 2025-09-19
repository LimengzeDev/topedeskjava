package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

public interface SupertypeLoopChecker {
   Collection<KotlinType> findLoopsInSupertypesAndDisconnect(TypeConstructor var1, Collection<? extends KotlinType> var2, Function1<? super TypeConstructor, ? extends Iterable<? extends KotlinType>> var3, Function1<? super KotlinType, Unit> var4);

   public static final class EMPTY implements SupertypeLoopChecker {
      public static final EMPTY INSTANCE = new EMPTY();

      private EMPTY() {
      }

      public Collection<KotlinType> findLoopsInSupertypesAndDisconnect(TypeConstructor var1, Collection<? extends KotlinType> var2, Function1<? super TypeConstructor, ? extends Iterable<? extends KotlinType>> var3, Function1<? super KotlinType, Unit> var4) {
         Intrinsics.checkNotNullParameter(var1, "currentTypeConstructor");
         Intrinsics.checkNotNullParameter(var2, "superTypes");
         Intrinsics.checkNotNullParameter(var3, "neighbors");
         Intrinsics.checkNotNullParameter(var4, "reportLoop");
         return var2;
      }
   }
}
