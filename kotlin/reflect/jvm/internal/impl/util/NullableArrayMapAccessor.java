package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;

public final class NullableArrayMapAccessor<K, V, T extends V> extends AbstractArrayMapOwner.AbstractArrayMapAccessor<K, V, T> implements ReadOnlyProperty<AbstractArrayMapOwner<K, V>, V> {
   public NullableArrayMapAccessor(KClass<? extends K> var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "key");
      super(var1, var2);
   }

   public T getValue(AbstractArrayMapOwner<K, V> var1, KProperty<?> var2) {
      Intrinsics.checkNotNullParameter(var1, "thisRef");
      Intrinsics.checkNotNullParameter(var2, "property");
      return this.extractValue(var1);
   }
}
