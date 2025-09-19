package io.netty.util.internal.shaded.org.jctools.queues;

public interface MessagePassingQueue<T> {
   int UNBOUNDED_CAPACITY = -1;

   int capacity();

   void clear();

   int drain(Consumer<T> var1);

   int drain(Consumer<T> var1, int var2);

   void drain(Consumer<T> var1, WaitStrategy var2, ExitCondition var3);

   int fill(Supplier<T> var1);

   int fill(Supplier<T> var1, int var2);

   void fill(Supplier<T> var1, WaitStrategy var2, ExitCondition var3);

   boolean isEmpty();

   boolean offer(T var1);

   T peek();

   T poll();

   boolean relaxedOffer(T var1);

   T relaxedPeek();

   T relaxedPoll();

   int size();

   public interface Consumer<T> {
      void accept(T var1);
   }

   public interface ExitCondition {
      boolean keepRunning();
   }

   public interface Supplier<T> {
      T get();
   }

   public interface WaitStrategy {
      int idle(int var1);
   }
}
