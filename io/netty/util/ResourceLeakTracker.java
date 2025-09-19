package io.netty.util;

public interface ResourceLeakTracker<T> {
   boolean close(T var1);

   void record();

   void record(Object var1);
}
