package io.netty.util;

public interface Attribute<T> {
   boolean compareAndSet(T var1, T var2);

   T get();

   @Deprecated
   T getAndRemove();

   T getAndSet(T var1);

   AttributeKey<T> key();

   @Deprecated
   void remove();

   void set(T var1);

   T setIfAbsent(T var1);
}
