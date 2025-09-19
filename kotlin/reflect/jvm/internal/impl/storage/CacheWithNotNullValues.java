package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.jvm.functions.Function0;

public interface CacheWithNotNullValues<K, V> {
   V computeIfAbsent(K var1, Function0<? extends V> var2);
}
