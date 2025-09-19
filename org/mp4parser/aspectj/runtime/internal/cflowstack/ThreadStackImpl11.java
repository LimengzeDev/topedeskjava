package org.mp4parser.aspectj.runtime.internal.cflowstack;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Stack;

public class ThreadStackImpl11 implements ThreadStack {
   private static final int COLLECT_AT = 20000;
   private static final int MIN_COLLECT_AT = 100;
   private Stack cached_stack;
   private Thread cached_thread;
   private int change_count = 0;
   private Hashtable stacks = new Hashtable();

   public Stack getThreadStack() {
      synchronized(this){}

      Throwable var10000;
      label660: {
         Stack var77;
         boolean var10001;
         label665: {
            Thread var2;
            try {
               if (Thread.currentThread() == this.cached_thread) {
                  break label665;
               }

               var2 = Thread.currentThread();
               this.cached_thread = var2;
               var77 = (Stack)this.stacks.get(var2);
               this.cached_stack = var77;
            } catch (Throwable var76) {
               var10000 = var76;
               var10001 = false;
               break label660;
            }

            if (var77 == null) {
               try {
                  var77 = new Stack();
                  this.cached_stack = var77;
                  this.stacks.put(this.cached_thread, var77);
               } catch (Throwable var72) {
                  var10000 = var72;
                  var10001 = false;
                  break label660;
               }
            }

            Stack var3;
            Enumeration var4;
            try {
               ++this.change_count;
               int var1 = Math.max(1, this.stacks.size());
               if (this.change_count <= Math.max(100, 20000 / var1)) {
                  break label665;
               }

               var3 = new Stack();
               var4 = this.stacks.keys();
            } catch (Throwable var73) {
               var10000 = var73;
               var10001 = false;
               break label660;
            }

            while(true) {
               try {
                  if (!var4.hasMoreElements()) {
                     break;
                  }

                  var2 = (Thread)var4.nextElement();
                  if (!var2.isAlive()) {
                     var3.push(var2);
                  }
               } catch (Throwable var75) {
                  var10000 = var75;
                  var10001 = false;
                  break label660;
               }
            }

            Enumeration var78;
            try {
               var78 = var3.elements();
            } catch (Throwable var71) {
               var10000 = var71;
               var10001 = false;
               break label660;
            }

            while(true) {
               try {
                  if (!var78.hasMoreElements()) {
                     break;
                  }

                  Thread var79 = (Thread)var78.nextElement();
                  this.stacks.remove(var79);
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
            var77 = this.cached_stack;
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

   public void removeThreadStack() {
   }
}
