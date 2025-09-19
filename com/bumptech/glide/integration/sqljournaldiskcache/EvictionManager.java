package com.bumptech.glide.integration.sqljournaldiskcache;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.io.File;
import java.util.List;

final class EvictionManager {
   private static final boolean LOG_DEBUG = Log.isLoggable("Evictor", 3);
   private static final boolean LOG_VERBOSE = Log.isLoggable("Evictor", 2);
   private static final long MAXIMUM_EVICTION_SLOP = 26214400L;
   private static final String TAG = "Evictor";
   private final File cacheDirectory;
   private final Clock clock;
   private final JournaledLruDiskCache diskCache;
   private final Handler evictionHandler;
   private final long evictionSlopBytes;
   private final FileSystem fileSystem;
   private final Journal journal;
   private long maximumSizeBytes;
   private final long staleEvictionThresholdMs;
   private final Looper workLooper;

   EvictionManager(JournaledLruDiskCache var1, File var2, FileSystem var3, Journal var4, Looper var5, long var6, float var8, long var9, Clock var11) {
      this.diskCache = var1;
      this.cacheDirectory = var2;
      this.fileSystem = var3;
      this.journal = var4;
      this.workLooper = var5;
      this.maximumSizeBytes = var6;
      this.clock = var11;
      this.staleEvictionThresholdMs = var9;
      this.evictionSlopBytes = Math.min((long)Math.round((float)var6 * var8), 26214400L);
      this.evictionHandler = new Handler(var5, new EvictionCallback(this));
   }

   private void evictOnWorkThread() {
      StringBuilder var12;
      if (Looper.myLooper().equals(this.workLooper)) {
         long var5 = this.getMaximumSizeBytes();
         long var9 = this.clock.currentTimeMillis();
         long var7 = this.staleEvictionThresholdMs;
         List var13 = this.journal.getStaleEntries(var9 - var7);
         if (!this.isEvictionRequired(var5) && var13.isEmpty()) {
            if (LOG_VERBOSE) {
               Log.v("Evictor", "Ignoring eviction, not needed");
            }

         } else {
            boolean var11 = LOG_DEBUG;
            if (var11) {
               Log.d("Evictor", "Starting eviction on work thread");
            }

            int var1 = 0;
            int var4 = var13.size();
            if (!var13.isEmpty()) {
               var1 = 0 + this.diskCache.delete(var13).size();
            }

            var7 = var5 - this.evictionSlopBytes;
            int var3 = var1;
            int var2 = var4;
            if (this.isEvictionRequired(var5)) {
               var5 = this.journal.getCurrentSizeBytes();
               var13 = this.journal.getLeastRecentlyUsed(var5 - var7);
               var2 = var4 + var13.size();
               var3 = var1 + this.diskCache.delete(var13).size();
            }

            if (var2 != 0) {
               if (var11) {
                  var12 = new StringBuilder();
                  var12.append("Ran eviction, tried to delete: ");
                  var12.append(var2);
                  var12.append(" entries, actually deleted: ");
                  var12.append(var3);
                  var12.append(" entries, target journal : ");
                  var12.append(var7);
                  var12.append(", journal size: ");
                  var12.append(this.journal.getCurrentSizeBytes());
                  var12.append(", file size: ");
                  var12.append(this.fileSystem.getDirectorySize(this.cacheDirectory));
                  Log.d("Evictor", var12.toString());
               }

            } else {
               throw new IllegalStateException("Failed to find entries to evict.");
            }
         }
      } else {
         var12 = new StringBuilder();
         var12.append("Cannot call evictOnWorkThread on thread: ");
         var12.append(Thread.currentThread().getName());
         throw new IllegalStateException(var12.toString());
      }
   }

   private long getMaximumSizeBytes() {
      synchronized(this){}

      long var1;
      try {
         var1 = this.maximumSizeBytes;
      } finally {
         ;
      }

      return var1;
   }

   private boolean isEvictionRequired(long var1) {
      boolean var3;
      if (this.journal.getCurrentSizeBytes() > this.evictionSlopBytes + var1) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private void maybeScheduleEviction(long var1) {
      if (this.isEvictionRequired(var1)) {
         this.evictionHandler.obtainMessage(2).sendToTarget();
      }

   }

   void maybeScheduleEviction() {
      this.maybeScheduleEviction(this.getMaximumSizeBytes());
   }

   void setMaximumSizeBytes(long var1) {
      synchronized(this){}

      Throwable var10000;
      label75: {
         boolean var10001;
         long var3;
         try {
            var3 = this.maximumSizeBytes;
            this.maximumSizeBytes = var1;
         } catch (Throwable var11) {
            var10000 = var11;
            var10001 = false;
            break label75;
         }

         if (var1 >= var3) {
            return;
         }

         label66:
         try {
            this.maybeScheduleEviction(var1);
            return;
         } catch (Throwable var10) {
            var10000 = var10;
            var10001 = false;
            break label66;
         }
      }

      Throwable var5 = var10000;
      throw var5;
   }

   private class EvictionCallback implements Handler.Callback {
      final EvictionManager this$0;

      private EvictionCallback(EvictionManager var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      EvictionCallback(EvictionManager var1, Object var2) {
         this(var1);
      }

      public boolean handleMessage(Message var1) {
         if (var1.what != 2) {
            return false;
         } else {
            this.this$0.evictOnWorkThread();
            return true;
         }
      }
   }
}
