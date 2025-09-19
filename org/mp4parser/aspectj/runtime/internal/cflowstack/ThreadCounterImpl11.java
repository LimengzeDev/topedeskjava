package org.mp4parser.aspectj.runtime.internal.cflowstack;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;

public class ThreadCounterImpl11 implements ThreadCounter {
   private static final int COLLECT_AT = 20000;
   private static final int MIN_COLLECT_AT = 100;
   private Counter cached_counter;
   private Thread cached_thread;
   private int change_count = 0;
   private Hashtable counters = new Hashtable();

   private Counter getThreadCounter() {
      synchronized(this){}

      Throwable var10000;
      label660: {
         Counter var77;
         boolean var10001;
         label665: {
            Thread var2;
            try {
               if (Thread.currentThread() == this.cached_thread) {
                  break label665;
               }

               var2 = Thread.currentThread();
               this.cached_thread = var2;
               var77 = (Counter)this.counters.get(var2);
               this.cached_counter = var77;
            } catch (Throwable var76) {
               var10000 = var76;
               var10001 = false;
               break label660;
            }

            if (var77 == null) {
               try {
                  var77 = new Counter();
                  this.cached_counter = var77;
                  this.counters.put(this.cached_thread, var77);
               } catch (Throwable var72) {
                  var10000 = var72;
                  var10001 = false;
                  break label660;
               }
            }

            ArrayList var4;
            Enumeration var78;
            try {
               ++this.change_count;
               int var1 = Math.max(1, this.counters.size());
               if (this.change_count <= Math.max(100, 20000 / var1)) {
                  break label665;
               }

               var4 = new ArrayList();
               var78 = this.counters.keys();
            } catch (Throwable var73) {
               var10000 = var73;
               var10001 = false;
               break label660;
            }

            while(true) {
               try {
                  if (!var78.hasMoreElements()) {
                     break;
                  }

                  Thread var3 = (Thread)var78.nextElement();
                  if (!var3.isAlive()) {
                     var4.add(var3);
                  }
               } catch (Throwable var75) {
                  var10000 = var75;
                  var10001 = false;
                  break label660;
               }
            }

            Iterator var79;
            try {
               var79 = var4.iterator();
            } catch (Throwable var71) {
               var10000 = var71;
               var10001 = false;
               break label660;
            }

            while(true) {
               try {
                  if (!var79.hasNext()) {
                     break;
                  }

                  var2 = (Thread)var79.next();
                  this.counters.remove(var2);
               } catch (Throwable var74) {
                  var10000 = var74;
                  var10001 = false;
                  break label660;
               }
            }

            try {
               this.change_count = 0;
            } catch (Throwable var70) {
               var10000 = var70;
               var10001 = false;
               break label660;
            }
         }

         label626:
         try {
            var77 = this.cached_counter;
            return var77;
         } catch (Throwable var69) {
            var10000 = var69;
            var10001 = false;
            break label626;
         }
      }

      Throwable var80 = var10000;
      throw var80;
   }

   public void dec() {
      Counter var1 = this.getThreadCounter();
      --var1.value;
   }

   public void inc() {
      Counter var1 = this.getThreadCounter();
      ++var1.value;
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
   }

   static class Counter {
      protected int value = 0;
   }
}
