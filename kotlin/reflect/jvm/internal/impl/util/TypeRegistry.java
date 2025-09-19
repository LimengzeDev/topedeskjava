package kotlin.reflect.jvm.internal.impl.util;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

public abstract class TypeRegistry<K, V> {
   private final AtomicInteger idCounter = new AtomicInteger(0);
   private final ConcurrentHashMap<KClass<? extends K>, Integer> idPerType = new ConcurrentHashMap();

   public abstract <T extends K> int customComputeIfAbsent(ConcurrentHashMap<KClass<? extends K>, Integer> var1, KClass<T> var2, Function1<? super KClass<? extends K>, Integer> var3);

   public final <T extends V, KK extends K> NullableArrayMapAccessor<K, V, T> generateNullableAccessor(KClass<KK> var1) {
      Intrinsics.checkNotNullParameter(var1, "kClass");
      return new NullableArrayMapAccessor(var1, this.getId(var1));
   }

   public final <T extends K> int getId(KClass<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "kClass");
      return this.customComputeIfAbsent(this.idPerType, var1, (Function1)(new Function1<KClass<? extends K>, Integer>(this) {
         final TypeRegistry<K, V> this$0;

         {
            this.this$0 = var1;
         }

         public final Integer invoke(KClass<? extends K> var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            return this.this$0.idCounter.getAndIncrement();
         }
      }));
   }

   protected final Collection<Integer> getIndices() {
      Collection var1 = this.idPerType.values();
      Intrinsics.checkNotNullExpressionValue(var1, "idPerType.values");
      return var1;
   }
}
