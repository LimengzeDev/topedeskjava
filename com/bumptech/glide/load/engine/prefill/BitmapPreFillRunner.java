package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.util.Util;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

final class BitmapPreFillRunner implements Runnable {
   static final int BACKOFF_RATIO = 4;
   private static final Clock DEFAULT_CLOCK = new Clock();
   static final long INITIAL_BACKOFF_MS = 40L;
   static final long MAX_BACKOFF_MS;
   static final long MAX_DURATION_MS = 32L;
   static final String TAG = "PreFillRunner";
   private final BitmapPool bitmapPool;
   private final Clock clock;
   private long currentDelay;
   private final Handler handler;
   private boolean isCancelled;
   private final MemoryCache memoryCache;
   private final Set<PreFillType> seenTypes;
   private final PreFillQueue toPrefill;

   static {
      MAX_BACKOFF_MS = TimeUnit.SECONDS.toMillis(1L);
   }

   public BitmapPreFillRunner(BitmapPool var1, MemoryCache var2, PreFillQueue var3) {
      this(var1, var2, var3, DEFAULT_CLOCK, new Handler(Looper.getMainLooper()));
   }

   BitmapPreFillRunner(BitmapPool var1, MemoryCache var2, PreFillQueue var3, Clock var4, Handler var5) {
      this.seenTypes = new HashSet();
      this.currentDelay = 40L;
      this.bitmapPool = var1;
      this.memoryCache = var2;
      this.toPrefill = var3;
      this.clock = var4;
      this.handler = var5;
   }

   private long getFreeMemoryCacheBytes() {
      return this.memoryCache.getMaxSize() - this.memoryCache.getCurrentSize();
   }

   private long getNextDelay() {
      long var1 = this.currentDelay;
      this.currentDelay = Math.min(4L * var1, MAX_BACKOFF_MS);
      return var1;
   }

   private boolean isGcDetected(long var1) {
      boolean var3;
      if (this.clock.now() - var1 >= 32L) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   boolean allocate() {
      long var3 = this.clock.now();

      while(!this.toPrefill.isEmpty() && !this.isGcDetected(var3)) {
         PreFillType var6 = this.toPrefill.remove();
         Bitmap var5;
         if (!this.seenTypes.contains(var6)) {
            this.seenTypes.add(var6);
            var5 = this.bitmapPool.getDirty(var6.getWidth(), var6.getHeight(), var6.getConfig());
         } else {
            var5 = Bitmap.createBitmap(var6.getWidth(), var6.getHeight(), var6.getConfig());
         }

         int var1 = Util.getBitmapByteSize(var5);
         if (this.getFreeMemoryCacheBytes() >= (long)var1) {
            UniqueKey var7 = new UniqueKey();
            this.memoryCache.put(var7, BitmapResource.obtain(var5, this.bitmapPool));
         } else {
            this.bitmapPool.put(var5);
         }

         if (Log.isLoggable("PreFillRunner", 3)) {
            StringBuilder var8 = new StringBuilder();
            var8.append("allocated [");
            var8.append(var6.getWidth());
            var8.append("x");
            var8.append(var6.getHeight());
            var8.append("] ");
            var8.append(var6.getConfig());
            var8.append(" size: ");
            var8.append(var1);
            Log.d("PreFillRunner", var8.toString());
         }
      }

      boolean var2;
      if (!this.isCancelled && !this.toPrefill.isEmpty()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void cancel() {
      this.isCancelled = true;
   }

   public void run() {
      if (this.allocate()) {
         this.handler.postDelayed(this, this.getNextDelay());
      }

   }

   static class Clock {
      long now() {
         return SystemClock.currentThreadTimeMillis();
      }
   }

   private static final class UniqueKey implements Key {
      UniqueKey() {
      }

      public void updateDiskCacheKey(MessageDigest var1) {
         throw new UnsupportedOperationException();
      }
   }
}
