package com.google.common.util.concurrent;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

abstract class InterruptibleTask<T> extends AtomicReference<Runnable> implements Runnable {
   private static final Runnable DONE = new DoNothingRunnable();
   private static final Runnable INTERRUPTING = new DoNothingRunnable();
   private static final int MAX_BUSY_WAIT_SPINS = 1000;
   private static final Runnable PARKED = new DoNothingRunnable();

   abstract void afterRanInterruptibly(@NullableDecl T var1, @NullableDecl Throwable var2);

   final void interruptTask() {
      Runnable var1 = (Runnable)this.get();
      if (var1 instanceof Thread && this.compareAndSet(var1, INTERRUPTING)) {
         try {
            ((Thread)var1).interrupt();
         } finally {
            if ((Runnable)this.getAndSet(DONE) == PARKED) {
               LockSupport.unpark((Thread)var1);
            }

         }
      }

   }

   abstract boolean isDone();

   public final void run() {
      Thread var7 = Thread.currentThread();
      if (this.compareAndSet((Object)null, var7)) {
         boolean var4 = this.isDone() ^ true;
         boolean var1;
         int var2;
         int var3;
         Runnable var8;
         Runnable var9;
         boolean var12;
         Object var13;
         if (var4) {
            try {
               var13 = this.runInterruptibly();
            } catch (Throwable var11) {
               if (!this.compareAndSet(var7, DONE)) {
                  Runnable var5 = (Runnable)this.get();
                  var1 = false;
                  var2 = 0;

                  while(true) {
                     var9 = INTERRUPTING;
                     if (var5 != var9 && var5 != PARKED) {
                        if (var1) {
                           var7.interrupt();
                        }
                        break;
                     }

                     var3 = var2 + 1;
                     if (var3 > 1000) {
                        label227: {
                           var8 = PARKED;
                           if (var5 != var8) {
                              var12 = var1;
                              if (!this.compareAndSet(var9, var8)) {
                                 break label227;
                              }
                           }

                           if (!Thread.interrupted() && !var1) {
                              var1 = false;
                           } else {
                              var1 = true;
                           }

                           LockSupport.park(this);
                           var12 = var1;
                        }
                     } else {
                        Thread.yield();
                        var12 = var1;
                     }

                     var5 = (Runnable)this.get();
                     var1 = var12;
                     var2 = var3;
                  }
               }

               if (var4) {
                  this.afterRanInterruptibly((Object)null, var11);
               }

               return;
            }
         } else {
            var13 = null;
         }

         if (!this.compareAndSet(var7, DONE)) {
            Runnable var6 = (Runnable)this.get();
            var1 = false;
            var2 = 0;

            while(true) {
               var9 = INTERRUPTING;
               if (var6 != var9 && var6 != PARKED) {
                  if (var1) {
                     var7.interrupt();
                  }
                  break;
               }

               var3 = var2 + 1;
               if (var3 > 1000) {
                  label228: {
                     var8 = PARKED;
                     if (var6 != var8) {
                        var12 = var1;
                        if (!this.compareAndSet(var9, var8)) {
                           break label228;
                        }
                     }

                     if (!Thread.interrupted() && !var1) {
                        var1 = false;
                     } else {
                        var1 = true;
                     }

                     LockSupport.park(this);
                     var12 = var1;
                  }
               } else {
                  Thread.yield();
                  var12 = var1;
               }

               var6 = (Runnable)this.get();
               var1 = var12;
               var2 = var3;
            }
         }

         if (var4) {
            this.afterRanInterruptibly(var13, (Throwable)null);
         }

      }
   }

   abstract T runInterruptibly() throws Exception;

   abstract String toPendingString();

   public final String toString() {
      Runnable var1 = (Runnable)this.get();
      StringBuilder var2;
      String var3;
      if (var1 == DONE) {
         var3 = "running=[DONE]";
      } else if (var1 == INTERRUPTING) {
         var3 = "running=[INTERRUPTED]";
      } else if (var1 instanceof Thread) {
         var2 = new StringBuilder();
         var2.append("running=[RUNNING ON ");
         var2.append(((Thread)var1).getName());
         var2.append("]");
         var3 = var2.toString();
      } else {
         var3 = "running=[NOT STARTED YET]";
      }

      var2 = new StringBuilder();
      var2.append(var3);
      var2.append(", ");
      var2.append(this.toPendingString());
      return var2.toString();
   }

   private static final class DoNothingRunnable implements Runnable {
      private DoNothingRunnable() {
      }

      // $FF: synthetic method
      DoNothingRunnable(Object var1) {
         this();
      }

      public void run() {
      }
   }
}
