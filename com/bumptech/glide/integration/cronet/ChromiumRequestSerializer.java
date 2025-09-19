package com.bumptech.glide.integration.cronet;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.load.model.GlideUrl;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.chromium.net.CronetException;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;

final class ChromiumRequestSerializer {
   private static final Supplier<Executor> GLIDE_EXECUTOR_SUPPLIER;
   private static final Map<Priority, Integer> GLIDE_TO_CHROMIUM_PRIORITY;
   private static final String TAG = "ChromiumSerializer";
   private final DataLogger dataLogger;
   private final JobPool jobPool;
   private final Map<GlideUrl, Job> jobs = new HashMap();
   private final CronetRequestFactory requestFactory;

   static {
      EnumMap var0 = new EnumMap(Priority.class);
      GLIDE_TO_CHROMIUM_PRIORITY = var0;
      GLIDE_EXECUTOR_SUPPLIER = Suppliers.memoize(new Supplier<Executor>() {
         public GlideExecutor get() {
            return GlideExecutor.newSourceExecutor(1, "chromium-serializer", GlideExecutor.UncaughtThrowableStrategy.DEFAULT);
         }
      });
      var0.put(Priority.IMMEDIATE, 4);
      var0.put(Priority.HIGH, 3);
      var0.put(Priority.NORMAL, 2);
      var0.put(Priority.LOW, 1);
   }

   ChromiumRequestSerializer(CronetRequestFactory var1, DataLogger var2, GlideExecutor var3) {
      this.requestFactory = var1;
      this.dataLogger = var2;
      if (var3 == null) {
         this.jobPool = new JobPool(this, GLIDE_EXECUTOR_SUPPLIER);
      } else {
         this.jobPool = new JobPool(this, new Supplier<Executor>(this, var3) {
            final ChromiumRequestSerializer this$0;
            final GlideExecutor val$executor;

            {
               this.this$0 = var1;
               this.val$executor = var2;
            }

            public Executor get() {
               return this.val$executor;
            }
         });
      }

   }

   // $FF: synthetic method
   static IOException access$700(UrlResponseInfo var0, IOException var1, boolean var2) {
      return getExceptionIfFailed(var0, var1, var2);
   }

   // $FF: synthetic method
   static DataLogger access$800(ChromiumRequestSerializer var0) {
      return var0.dataLogger;
   }

   // $FF: synthetic method
   static JobPool access$900(ChromiumRequestSerializer var0) {
      return var0.jobPool;
   }

   private static IOException getExceptionIfFailed(UrlResponseInfo var0, IOException var1, boolean var2) {
      if (var2) {
         return null;
      } else if (var1 != null) {
         return var1;
      } else {
         return var0.getHttpStatusCode() != 200 ? new HttpException(var0.getHttpStatusCode()) : null;
      }
   }

   void cancelRequest(GlideUrl param1, Listener param2) {
      // $FF: Couldn't be decompiled
   }

   void startRequest(Priority var1, GlideUrl var2, Listener var3) {
      synchronized(this){}

      boolean var4;
      Job var5;
      label254: {
         Throwable var10000;
         boolean var10001;
         label255: {
            try {
               var5 = (Job)this.jobs.get(var2);
            } catch (Throwable var25) {
               var10000 = var25;
               var10001 = false;
               break label255;
            }

            if (var5 == null) {
               try {
                  var5 = this.jobPool.get(var2);
                  this.jobs.put(var2, var5);
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label255;
               }

               var4 = true;
            } else {
               var4 = false;
            }

            label241:
            try {
               var5.addListener(var3);
               break label254;
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label241;
            }
         }

         while(true) {
            Throwable var26 = var10000;

            try {
               throw var26;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               continue;
            }
         }
      }

      if (var4) {
         if (Log.isLoggable("ChromiumSerializer", 2)) {
            StringBuilder var27 = new StringBuilder();
            var27.append("Fetching image url using cronet url: ");
            var27.append(var2);
            Log.v("ChromiumSerializer", var27.toString());
         }

         var5.priority = var1;
         var5.request = this.requestFactory.newRequest(var2.toStringUrl(), (Integer)GLIDE_TO_CHROMIUM_PRIORITY.get(var1), var2.getHeaders(), var5).build();
         var5.request.start();
         if (var5.isCancelled) {
            var5.request.cancel();
         }
      }

   }

   private class Job extends UrlRequest.Callback {
      private BufferQueue.Builder builder;
      private long endTimeMs;
      private final Supplier<Executor> executorSupplier;
      private GlideUrl glideUrl;
      private volatile boolean isCancelled;
      private final List<Listener> listeners;
      private Priority priority;
      private UrlRequest request;
      private long responseStartTimeMs;
      private long startTime;
      final ChromiumRequestSerializer this$0;

      Job(ChromiumRequestSerializer var1, Supplier var2) {
         this.this$0 = var1;
         this.listeners = new ArrayList(2);
         this.executorSupplier = var2;
      }

      private void clearListeners() {
         // $FF: Couldn't be decompiled
      }

      private void maybeLogResult(boolean var1, Exception var2, boolean var3, ByteBuffer var4) {
         if (var1 && Log.isLoggable("ChromiumSerializer", 2)) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Successfully completed request, url: ");
            var5.append(this.glideUrl);
            var5.append(", duration: ");
            var5.append(System.currentTimeMillis() - this.startTime);
            var5.append(", file size: ");
            var5.append(var4.limit() / 1024);
            var5.append("kb");
            Log.v("ChromiumSerializer", var5.toString());
         } else if (!var1 && Log.isLoggable("ChromiumSerializer", 6) && !var3) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Request failed, url: ");
            var6.append(this.glideUrl);
            Log.e("ChromiumSerializer", var6.toString(), var2);
         }

      }

      private void notifyFailure(Exception var1) {
         int var3 = this.listeners.size();

         for(int var2 = 0; var2 < var3; ++var2) {
            ((Listener)this.listeners.get(var2)).onRequestFailed(var1);
         }

      }

      private void notifySuccess(ByteBuffer var1) {
         int var3 = this.listeners.size();

         for(int var2 = 0; var2 < var3; ++var2) {
            ((Listener)this.listeners.get(var2)).onRequestComplete(var1);
            var1 = (ByteBuffer)var1.asReadOnlyBuffer().position(0);
         }

      }

      private void onRequestFinished(UrlResponseInfo param1, CronetException param2, boolean param3, ByteBuffer param4) {
         // $FF: Couldn't be decompiled
      }

      void addListener(Listener param1) {
         // $FF: Couldn't be decompiled
      }

      void init(GlideUrl var1) {
         this.startTime = System.currentTimeMillis();
         this.glideUrl = var1;
      }

      public void onCanceled(UrlRequest var1, UrlResponseInfo var2) {
         ((Executor)this.executorSupplier.get()).execute(new PriorityRunnable(this, this.priority, var2) {
            final Job this$1;
            final UrlResponseInfo val$urlResponseInfo;

            {
               this.this$1 = var1;
               this.val$urlResponseInfo = var3;
            }

            public void run() {
               this.this$1.onRequestFinished(this.val$urlResponseInfo, (CronetException)null, true, (ByteBuffer)null);
            }
         });
      }

      public void onFailed(UrlRequest var1, UrlResponseInfo var2, CronetException var3) {
         ((Executor)this.executorSupplier.get()).execute(new PriorityRunnable(this, this.priority, var2, var3) {
            final Job this$1;
            final CronetException val$e;
            final UrlResponseInfo val$urlResponseInfo;

            {
               this.this$1 = var1;
               this.val$urlResponseInfo = var3;
               this.val$e = var4;
            }

            public void run() {
               this.this$1.onRequestFinished(this.val$urlResponseInfo, this.val$e, false, (ByteBuffer)null);
            }
         });
      }

      public void onReadCompleted(UrlRequest var1, UrlResponseInfo var2, ByteBuffer var3) throws Exception {
         this.request.read(this.builder.getNextBuffer(var3));
      }

      public void onRedirectReceived(UrlRequest var1, UrlResponseInfo var2, String var3) throws Exception {
         var1.followRedirect();
      }

      public void onResponseStarted(UrlRequest var1, UrlResponseInfo var2) {
         this.responseStartTimeMs = System.currentTimeMillis();
         BufferQueue.Builder var3 = BufferQueue.builder();
         this.builder = var3;
         var1.read(var3.getFirstBuffer(var2));
      }

      public void onSucceeded(UrlRequest var1, UrlResponseInfo var2) {
         ((Executor)this.executorSupplier.get()).execute(new PriorityRunnable(this, this.priority, var2) {
            final Job this$1;
            final UrlResponseInfo val$info;

            {
               this.this$1 = var1;
               this.val$info = var3;
            }

            public void run() {
               Job var1 = this.this$1;
               var1.onRequestFinished(this.val$info, (CronetException)null, false, var1.builder.build().coalesceToBuffer());
            }
         });
      }

      void removeListener(Listener var1) {
         ChromiumRequestSerializer var2 = this.this$0;
         synchronized(var2){}

         label160: {
            Throwable var10000;
            boolean var10001;
            label155: {
               try {
                  this.listeners.remove(var1);
                  if (this.listeners.isEmpty()) {
                     this.isCancelled = true;
                     this.this$0.jobs.remove(this.glideUrl);
                  }
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label155;
               }

               label152:
               try {
                  break label160;
               } catch (Throwable var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label152;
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

         if (this.isCancelled) {
            UrlRequest var16 = this.request;
            if (var16 != null) {
               var16.cancel();
            }
         }

      }
   }

   private class JobPool {
      private static final int MAX_POOL_SIZE = 50;
      private final Supplier<Executor> executorSupplier;
      private final ArrayDeque<Job> pool;
      final ChromiumRequestSerializer this$0;

      public JobPool(ChromiumRequestSerializer var1, Supplier var2) {
         this.this$0 = var1;
         this.pool = new ArrayDeque();
         this.executorSupplier = var2;
      }

      public Job get(GlideUrl var1) {
         synchronized(this){}

         Throwable var10000;
         label116: {
            boolean var10001;
            Job var3;
            try {
               var3 = (Job)this.pool.poll();
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label116;
            }

            Job var2 = var3;
            if (var3 == null) {
               try {
                  var2 = this.this$0.new Job(this.this$0, this.executorSupplier);
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label116;
               }
            }

            label104:
            try {
               var2.init(var1);
               return var2;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label104;
            }
         }

         Throwable var16 = var10000;
         throw var16;
      }

      public void put(Job var1) {
         var1.clearListeners();
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (this.pool.size() < 50) {
                  this.pool.offer(var1);
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label122;
            }

            label119:
            try {
               return;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label119;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      }
   }

   interface Listener {
      void onRequestComplete(ByteBuffer var1);

      void onRequestFailed(Exception var1);
   }

   private abstract static class PriorityRunnable implements Runnable, Comparable<PriorityRunnable> {
      private final int priority;

      private PriorityRunnable(Priority var1) {
         this.priority = var1.ordinal();
      }

      // $FF: synthetic method
      PriorityRunnable(Priority var1, Object var2) {
         this(var1);
      }

      public final int compareTo(PriorityRunnable var1) {
         int var3 = var1.priority;
         int var2 = this.priority;
         if (var3 > var2) {
            return -1;
         } else {
            return var3 < var2 ? 1 : 0;
         }
      }
   }
}
