package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.reflect.KClass;

public abstract class AbstractArrayMapOwner<K, V> implements Iterable<V>, KMappedMarker {
   protected abstract ArrayMap<V> getArrayMap();

   protected abstract TypeRegistry<K, V> getTypeRegistry();

   public final boolean isEmpty() {
      boolean var1;
      if (this.getArrayMap().getSize() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final Iterator<V> iterator() {
      return this.getArrayMap().iterator();
   }

   protected abstract void registerComponent(KClass<? extends K> var1, V var2);

   public abstract static class AbstractArrayMapAccessor<K, V, T extends V> {
      private final int id;
      private final KClass<? extends K> key;

      public AbstractArrayMapAccessor(KClass<? extends K> var1, int var2) {
         Intrinsics.checkNotNullParameter(var1, "key");
         super();
         this.key = var1;
         this.id = var2;
      }

      protected final T extractValue(AbstractArrayMapOwner<K, V> var1) {
         Intrinsics.checkNotNullParameter(var1, "thisRef");
         return var1.getArrayMap().get(this.id);
      }
   }
}
