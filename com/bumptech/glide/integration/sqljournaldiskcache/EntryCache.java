package com.bumptech.glide.integration.sqljournaldiskcache;

import androidx.collection.ArrayMap;
import com.bumptech.glide.util.LruCache;
import java.io.File;
import java.util.concurrent.locks.ReentrantReadWriteLock;

final class EntryCache {
   private final ArrayMap<String, Entry> activeEntries = new ArrayMap();
   private final LruCache<String, Entry> inactiveEntries = new LruCache(6000L);

   private void addToActive(Entry var1) {
      synchronized(this){}

      try {
         this.inactiveEntries.remove(var1.key);
         this.activeEntries.put(var1.key, var1);
      } finally {
         ;
      }

   }

   private void removeFromActive(Entry var1) {
      synchronized(this){}

      try {
         this.activeEntries.remove(var1.key);
         this.inactiveEntries.put(var1.key, var1);
      } finally {
         ;
      }

   }

   void clear() {
      synchronized(this){}

      try {
         this.activeEntries.clear();
         this.inactiveEntries.clearMemory();
      } finally {
         ;
      }

   }

   Entry get(String var1) {
      synchronized(this){}

      Throwable var10000;
      label132: {
         boolean var10001;
         Entry var3;
         try {
            var3 = (Entry)this.activeEntries.get(var1);
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label132;
         }

         Entry var2 = var3;
         if (var3 != null) {
            return var2;
         }

         try {
            var3 = (Entry)this.inactiveEntries.get(var1);
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label132;
         }

         var2 = var3;
         if (var3 != null) {
            return var2;
         }

         label119:
         try {
            var2 = new Entry(var1, this);
            this.activeEntries.put(var1, var2);
            return var2;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label119;
         }
      }

      Throwable var16 = var10000;
      throw var16;
   }

   static final class Entry {
      private final EntryCache cache;
      private File file;
      private final String key;
      private int lockCount;
      private ReentrantReadWriteLock readWriteLock = new ReentrantReadWriteLock();
      private State state;

      Entry(String var1, EntryCache var2) {
         this.state = EntryCache.Entry.State.UNKNOWN;
         this.key = var1;
         this.cache = var2;
      }

      private void maybeSetActive() {
         synchronized(this){}

         Throwable var10000;
         label75: {
            int var1;
            boolean var10001;
            try {
               var1 = this.lockCount + 1;
               this.lockCount = var1;
            } catch (Throwable var8) {
               var10000 = var8;
               var10001 = false;
               break label75;
            }

            if (var1 != 1) {
               return;
            }

            label66:
            try {
               this.cache.addToActive(this);
               ReentrantReadWriteLock var9 = new ReentrantReadWriteLock();
               this.readWriteLock = var9;
               return;
            } catch (Throwable var7) {
               var10000 = var7;
               var10001 = false;
               break label66;
            }
         }

         Throwable var2 = var10000;
         throw var2;
      }

      private void maybeSetInactive() {
         synchronized(this){}

         Throwable var10000;
         label75: {
            int var1;
            boolean var10001;
            try {
               var1 = this.lockCount - 1;
               this.lockCount = var1;
            } catch (Throwable var8) {
               var10000 = var8;
               var10001 = false;
               break label75;
            }

            if (var1 != 0) {
               return;
            }

            label66:
            try {
               this.cache.removeFromActive(this);
               this.readWriteLock = null;
               return;
            } catch (Throwable var7) {
               var10000 = var7;
               var10001 = false;
               break label66;
            }
         }

         Throwable var2 = var10000;
         throw var2;
      }

      void acquireReadLock() {
         this.maybeSetActive();
         this.readWriteLock.readLock().lock();
      }

      void acquireWriteLock() {
         this.maybeSetActive();
         this.readWriteLock.writeLock().lock();
      }

      File getFile() {
         return this.file;
      }

      boolean isPresent() {
         boolean var1;
         if (this.state == EntryCache.Entry.State.PRESENT) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      boolean isStateKnown() {
         boolean var1;
         if (this.state != EntryCache.Entry.State.UNKNOWN) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      void releaseReadLock() {
         ReentrantReadWriteLock var1 = this.readWriteLock;
         this.maybeSetInactive();
         var1.readLock().unlock();
      }

      void releaseWriteLock() {
         ReentrantReadWriteLock var1 = this.readWriteLock;
         this.maybeSetInactive();
         var1.writeLock().unlock();
      }

      void setNotPresent() {
         this.state = EntryCache.Entry.State.NOT_PRESENT;
      }

      void setPresent(File var1) {
         this.file = var1;
         this.state = EntryCache.Entry.State.PRESENT;
      }

      void setUnknown() {
         this.state = EntryCache.Entry.State.UNKNOWN;
      }

      private static enum State {
         private static final State[] $VALUES;
         NOT_PRESENT,
         PRESENT,
         UNKNOWN;

         static {
            State var0 = new State("UNKNOWN", 0);
            UNKNOWN = var0;
            State var1 = new State("PRESENT", 1);
            PRESENT = var1;
            State var2 = new State("NOT_PRESENT", 2);
            NOT_PRESENT = var2;
            $VALUES = new State[]{var0, var1, var2};
         }
      }
   }
}
