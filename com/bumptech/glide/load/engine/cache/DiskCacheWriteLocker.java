package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.util.Preconditions;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

final class DiskCacheWriteLocker {
   private final Map<String, WriteLock> locks = new HashMap();
   private final WriteLockPool writeLockPool = new WriteLockPool();

   void acquire(String var1) {
      synchronized(this){}

      WriteLock var2;
      label189: {
         Throwable var10000;
         boolean var10001;
         label190: {
            WriteLock var3;
            try {
               var3 = (WriteLock)this.locks.get(var1);
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label190;
            }

            var2 = var3;
            if (var3 == null) {
               try {
                  var2 = this.writeLockPool.obtain();
                  this.locks.put(var1, var2);
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label190;
               }
            }

            label177:
            try {
               ++var2.interestedThreads;
               break label189;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label177;
            }
         }

         while(true) {
            Throwable var24 = var10000;

            try {
               throw var24;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               continue;
            }
         }
      }

      var2.lock.lock();
   }

   void release(String var1) {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label325: {
         WriteLock var2;
         WriteLock var5;
         label329: {
            label332: {
               try {
                  var2 = (WriteLock)Preconditions.checkNotNull((WriteLock)this.locks.get(var1));
                  if (var2.interestedThreads >= 1) {
                     --var2.interestedThreads;
                     if (var2.interestedThreads == 0) {
                        var5 = (WriteLock)this.locks.remove(var1);
                        if (!var5.equals(var2)) {
                           break label329;
                        }

                        this.writeLockPool.offer(var5);
                     }
                     break label332;
                  }
               } catch (Throwable var35) {
                  var10000 = var35;
                  var10001 = false;
                  break label325;
               }

               try {
                  StringBuilder var38 = new StringBuilder();
                  var38.append("Cannot release a lock that is not held, safeKey: ");
                  var38.append(var1);
                  var38.append(", interestedThreads: ");
                  var38.append(var2.interestedThreads);
                  IllegalStateException var37 = new IllegalStateException(var38.toString());
                  throw var37;
               } catch (Throwable var34) {
                  var10000 = var34;
                  var10001 = false;
                  break label325;
               }
            }

            try {
               ;
            } catch (Throwable var33) {
               var10000 = var33;
               var10001 = false;
               break label325;
            }

            var2.lock.unlock();
            return;
         }

         label305:
         try {
            StringBuilder var3 = new StringBuilder();
            var3.append("Removed the wrong lock, expected to remove: ");
            var3.append(var2);
            var3.append(", but actually removed: ");
            var3.append(var5);
            var3.append(", safeKey: ");
            var3.append(var1);
            IllegalStateException var4 = new IllegalStateException(var3.toString());
            throw var4;
         } catch (Throwable var32) {
            var10000 = var32;
            var10001 = false;
            break label305;
         }
      }

      while(true) {
         Throwable var36 = var10000;

         try {
            throw var36;
         } catch (Throwable var31) {
            var10000 = var31;
            var10001 = false;
            continue;
         }
      }
   }

   private static class WriteLock {
      int interestedThreads;
      final Lock lock = new ReentrantLock();

      WriteLock() {
      }
   }

   private static class WriteLockPool {
      private static final int MAX_POOL_SIZE = 10;
      private final Queue<WriteLock> pool = new ArrayDeque();

      WriteLockPool() {
      }

      WriteLock obtain() {
         // $FF: Couldn't be decompiled
      }

      void offer(WriteLock var1) {
         Queue var2 = this.pool;
         synchronized(var2){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (this.pool.size() < 10) {
                  this.pool.offer(var1);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }

            label119:
            try {
               return;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label119;
            }
         }

         while(true) {
            Throwable var15 = var10000;

            try {
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }
   }
}
