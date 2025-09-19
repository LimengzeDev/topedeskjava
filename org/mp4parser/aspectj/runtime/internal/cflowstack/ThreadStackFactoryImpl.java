package org.mp4parser.aspectj.runtime.internal.cflowstack;

import java.util.Stack;

public class ThreadStackFactoryImpl implements ThreadStackFactory {
   public ThreadCounter getNewThreadCounter() {
      return new ThreadCounterImpl((ThreadStackFactoryImpl$1)null);
   }

   public ThreadStack getNewThreadStack() {
      return new ThreadStackImpl((ThreadStackFactoryImpl$1)null);
   }

   private static class ThreadCounterImpl extends ThreadLocal implements ThreadCounter {
      private ThreadCounterImpl() {
      }

      // $FF: synthetic method
      ThreadCounterImpl(ThreadStackFactoryImpl$1 var1) {
         this();
      }

      public void dec() {
         Counter var1 = this.getThreadCounter();
         --var1.value;
      }

      public Counter getThreadCounter() {
         return (Counter)this.get();
      }

      public void inc() {
         Counter var1 = this.getThreadCounter();
         ++var1.value;
      }

      public Object initialValue() {
         return new Counter();
      }

      public boolean isNotZero() {
         boolean var1;
         if (this.getThreadCounter().value != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void removeThreadCounter() {
         this.remove();
      }

      static class Counter {
         protected int value = 0;
      }
   }

   private static class ThreadStackImpl extends ThreadLocal implements ThreadStack {
      private ThreadStackImpl() {
      }

      // $FF: synthetic method
      ThreadStackImpl(ThreadStackFactoryImpl$1 var1) {
         this();
      }

      public Stack getThreadStack() {
         return (Stack)this.get();
      }

      public Object initialValue() {
         return new Stack();
      }

      public void removeThreadStack() {
         this.remove();
      }
   }
}
