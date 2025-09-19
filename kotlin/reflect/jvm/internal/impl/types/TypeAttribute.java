package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.KClass;

public abstract class TypeAttribute<T extends TypeAttribute<T>> {
   public abstract T add(T var1);

   public abstract KClass<? extends T> getKey();

   public abstract T intersect(T var1);
}
