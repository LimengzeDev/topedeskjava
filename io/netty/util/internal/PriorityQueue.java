package io.netty.util.internal;

import java.util.Queue;

public interface PriorityQueue<T> extends Queue<T> {
   void clearIgnoringIndexes();

   boolean containsTyped(T var1);

   void priorityChanged(T var1);

   boolean removeTyped(T var1);
}
