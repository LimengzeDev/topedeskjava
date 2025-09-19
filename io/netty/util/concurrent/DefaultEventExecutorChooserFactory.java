package io.netty.util.concurrent;

import java.util.concurrent.atomic.AtomicInteger;

public final class DefaultEventExecutorChooserFactory implements EventExecutorChooserFactory {
   public static final DefaultEventExecutorChooserFactory INSTANCE = new DefaultEventExecutorChooserFactory();

   private DefaultEventExecutorChooserFactory() {
   }

   private static boolean isPowerOfTwo(int var0) {
      boolean var1;
      if ((-var0 & var0) == var0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public EventExecutorChooserFactory.EventExecutorChooser newChooser(EventExecutor[] var1) {
      return (EventExecutorChooserFactory.EventExecutorChooser)(isPowerOfTwo(var1.length) ? new PowerOfTwoEventExecutorChooser(var1) : new GenericEventExecutorChooser(var1));
   }

   private static final class GenericEventExecutorChooser implements EventExecutorChooserFactory.EventExecutorChooser {
      private final EventExecutor[] executors;
      private final AtomicInteger idx = new AtomicInteger();

      GenericEventExecutorChooser(EventExecutor[] var1) {
         this.executors = var1;
      }

      public EventExecutor next() {
         return this.executors[Math.abs(this.idx.getAndIncrement() % this.executors.length)];
      }
   }

   private static final class PowerOfTwoEventExecutorChooser implements EventExecutorChooserFactory.EventExecutorChooser {
      private final EventExecutor[] executors;
      private final AtomicInteger idx = new AtomicInteger();

      PowerOfTwoEventExecutorChooser(EventExecutor[] var1) {
         this.executors = var1;
      }

      public EventExecutor next() {
         return this.executors[this.idx.getAndIncrement() & this.executors.length - 1];
      }
   }
}
