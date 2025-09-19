package io.netty.util.internal;

public interface LongCounter {
   void add(long var1);

   void decrement();

   void increment();

   long value();
}
