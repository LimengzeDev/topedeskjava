package okhttp3.internal.connection;

import java.lang.ref.Reference;
import java.net.Socket;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Address;
import okhttp3.ConnectionPool;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.platform.Platform;

@Metadata(
   d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u000e\u0018\u0000 (2\u00020\u0001:\u0001(B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ.\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u0015J\u000e\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007J\u000e\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0012J\u0006\u0010\"\u001a\u00020\u0005J\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020\u0005J\u0018\u0010&\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0007H\u0002J\u000e\u0010'\u001a\u00020$2\u0006\u0010!\u001a\u00020\u0012R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"},
   d2 = {"Lokhttp3/internal/connection/RealConnectionPool;", "", "taskRunner", "Lokhttp3/internal/concurrent/TaskRunner;", "maxIdleConnections", "", "keepAliveDuration", "", "timeUnit", "Ljava/util/concurrent/TimeUnit;", "(Lokhttp3/internal/concurrent/TaskRunner;IJLjava/util/concurrent/TimeUnit;)V", "cleanupQueue", "Lokhttp3/internal/concurrent/TaskQueue;", "cleanupTask", "okhttp3/internal/connection/RealConnectionPool$cleanupTask$1", "Lokhttp3/internal/connection/RealConnectionPool$cleanupTask$1;", "connections", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lokhttp3/internal/connection/RealConnection;", "keepAliveDurationNs", "callAcquirePooledConnection", "", "address", "Lokhttp3/Address;", "call", "Lokhttp3/internal/connection/RealCall;", "routes", "", "Lokhttp3/Route;", "requireMultiplexed", "cleanup", "now", "connectionBecameIdle", "connection", "connectionCount", "evictAll", "", "idleConnectionCount", "pruneAndGetAllocationCount", "put", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class RealConnectionPool {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final TaskQueue cleanupQueue;
   private final <undefinedtype> cleanupTask;
   private final ConcurrentLinkedQueue<RealConnection> connections;
   private final long keepAliveDurationNs;
   private final int maxIdleConnections;

   public RealConnectionPool(TaskRunner var1, int var2, long var3, TimeUnit var5) {
      Intrinsics.checkNotNullParameter(var1, "taskRunner");
      Intrinsics.checkNotNullParameter(var5, "timeUnit");
      super();
      this.maxIdleConnections = var2;
      this.keepAliveDurationNs = var5.toNanos(var3);
      this.cleanupQueue = var1.newQueue();
      this.cleanupTask = new Task(this, Intrinsics.stringPlus(Util.okHttpName, " ConnectionPool")) {
         final RealConnectionPool this$0;

         {
            this.this$0 = var1;
         }

         public long runOnce() {
            return this.this$0.cleanup(System.nanoTime());
         }
      };
      this.connections = new ConcurrentLinkedQueue();
      boolean var6;
      if (var3 > 0L) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (!var6) {
         throw new IllegalArgumentException(Intrinsics.stringPlus("keepAliveDuration <= 0: ", var3).toString());
      }
   }

   private final int pruneAndGetAllocationCount(RealConnection var1, long var2) {
      if (Util.assertionsEnabled && !Thread.holdsLock(var1)) {
         StringBuilder var8 = new StringBuilder();
         var8.append("Thread ");
         var8.append(Thread.currentThread().getName());
         var8.append(" MUST hold lock on ");
         var8.append(var1);
         throw new AssertionError(var8.toString());
      } else {
         List var5 = var1.getCalls();
         int var4 = 0;

         while(var4 < var5.size()) {
            Reference var6 = (Reference)var5.get(var4);
            if (var6.get() != null) {
               ++var4;
            } else {
               RealCall.CallReference var9 = (RealCall.CallReference)var6;
               StringBuilder var7 = new StringBuilder();
               var7.append("A connection to ");
               var7.append(var1.route().address().url());
               var7.append(" was leaked. Did you forget to close a response body?");
               String var10 = var7.toString();
               Platform.Companion.get().logCloseableLeak(var10, var9.getCallStackTrace());
               var5.remove(var4);
               var1.setNoNewExchanges(true);
               if (var5.isEmpty()) {
                  var1.setIdleAtNs$okhttp(var2 - this.keepAliveDurationNs);
                  return 0;
               }
            }
         }

         return var5.size();
      }
   }

   public final boolean callAcquirePooledConnection(Address var1, RealCall var2, List<Route> var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var1, "address");
      Intrinsics.checkNotNullParameter(var2, "call");
      Iterator var7 = this.connections.iterator();

      while(var7.hasNext()) {
         Throwable var10000;
         label246: {
            boolean var10001;
            label247: {
               RealConnection var5 = (RealConnection)var7.next();
               Intrinsics.checkNotNullExpressionValue(var5, "connection");
               synchronized(var5){}
               if (var4) {
                  label234:
                  try {
                     if (var5.isMultiplexed$okhttp()) {
                        break label234;
                     }
                     break label247;
                  } catch (Throwable var27) {
                     var10000 = var27;
                     var10001 = false;
                     break label246;
                  }
               }

               try {
                  if (!var5.isEligible$okhttp(var1, var3)) {
                     break label247;
                  }
               } catch (Throwable var26) {
                  var10000 = var26;
                  var10001 = false;
                  break label246;
               }

               try {
                  var2.acquireConnectionNoEvents(var5);
                  return true;
               } catch (Throwable var25) {
                  var10000 = var25;
                  var10001 = false;
                  break label246;
               }
            }

            label223:
            try {
               Unit var6 = Unit.INSTANCE;
               continue;
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label223;
            }
         }

         Throwable var28 = var10000;
         throw var28;
      }

      return false;
   }

   public final long cleanup(long var1) {
      Iterator var14 = this.connections.iterator();
      int var4 = 0;
      long var5 = Long.MIN_VALUE;
      RealConnection var12 = null;
      int var3 = 0;

      long var7;
      Throwable var10000;
      boolean var10001;
      while(var14.hasNext()) {
         RealConnection var13 = (RealConnection)var14.next();
         Intrinsics.checkNotNullExpressionValue(var13, "connection");
         synchronized(var13){}

         label695: {
            label681: {
               try {
                  if (this.pruneAndGetAllocationCount(var13, var1) <= 0) {
                     break label681;
                  }
               } catch (Throwable var57) {
                  var10000 = var57;
                  var10001 = false;
                  break label695;
               }

               ++var3;
               continue;
            }

            ++var4;

            long var9;
            try {
               var9 = var1 - var13.getIdleAtNs$okhttp();
            } catch (Throwable var56) {
               var10000 = var56;
               var10001 = false;
               break label695;
            }

            var7 = var5;
            if (var9 > var5) {
               var12 = var13;
               var7 = var9;
            }

            try {
               Unit var15 = Unit.INSTANCE;
            } catch (Throwable var55) {
               var10000 = var55;
               var10001 = false;
               break label695;
            }

            var5 = var7;
            continue;
         }

         Throwable var58 = var10000;
         throw var58;
      }

      var7 = this.keepAliveDurationNs;
      if (var5 < var7 && var4 <= this.maxIdleConnections) {
         if (var4 > 0) {
            return var7 - var5;
         } else {
            return var3 > 0 ? var7 : -1L;
         }
      } else {
         Intrinsics.checkNotNull(var12);
         synchronized(var12){}

         label694: {
            boolean var11;
            try {
               var11 = ((Collection)var12.getCalls()).isEmpty();
            } catch (Throwable var54) {
               var10000 = var54;
               var10001 = false;
               break label694;
            }

            if (var11 ^ true) {
               return 0L;
            }

            try {
               var7 = var12.getIdleAtNs$okhttp();
            } catch (Throwable var53) {
               var10000 = var53;
               var10001 = false;
               break label694;
            }

            if (var7 + var5 != var1) {
               return 0L;
            }

            try {
               var12.setNoNewExchanges(true);
               this.connections.remove(var12);
            } catch (Throwable var52) {
               var10000 = var52;
               var10001 = false;
               break label694;
            }

            Util.closeQuietly(var12.socket());
            if (this.connections.isEmpty()) {
               this.cleanupQueue.cancelAll();
            }

            return 0L;
         }

         Throwable var59 = var10000;
         throw var59;
      }
   }

   public final boolean connectionBecameIdle(RealConnection var1) {
      Intrinsics.checkNotNullParameter(var1, "connection");
      if (Util.assertionsEnabled && !Thread.holdsLock(var1)) {
         StringBuilder var4 = new StringBuilder();
         var4.append("Thread ");
         var4.append(Thread.currentThread().getName());
         var4.append(" MUST hold lock on ");
         var4.append(var1);
         throw new AssertionError(var4.toString());
      } else {
         boolean var2 = var1.getNoNewExchanges();
         boolean var3 = true;
         if (!var2 && this.maxIdleConnections != 0) {
            TaskQueue.schedule$default(this.cleanupQueue, (Task)this.cleanupTask, 0L, 2, (Object)null);
            var2 = false;
         } else {
            var1.setNoNewExchanges(true);
            this.connections.remove(var1);
            var2 = var3;
            if (this.connections.isEmpty()) {
               this.cleanupQueue.cancelAll();
               var2 = var3;
            }
         }

         return var2;
      }
   }

   public final int connectionCount() {
      return this.connections.size();
   }

   public final void evictAll() {
      Iterator var3 = this.connections.iterator();
      Intrinsics.checkNotNullExpressionValue(var3, "connections.iterator()");

      while(var3.hasNext()) {
         RealConnection var2 = (RealConnection)var3.next();
         Intrinsics.checkNotNullExpressionValue(var2, "connection");
         synchronized(var2){}
         boolean var5 = false;

         Socket var1;
         label67: {
            try {
               var5 = true;
               if (var2.getCalls().isEmpty()) {
                  var3.remove();
                  var2.setNoNewExchanges(true);
                  var1 = var2.socket();
                  var5 = false;
                  break label67;
               }

               var5 = false;
            } finally {
               if (var5) {
                  ;
               }
            }

            var1 = null;
         }

         if (var1 != null) {
            Util.closeQuietly(var1);
         }
      }

      if (this.connections.isEmpty()) {
         this.cleanupQueue.cancelAll();
      }

   }

   public final int idleConnectionCount() {
      Iterable var4 = (Iterable)this.connections;
      boolean var3 = var4 instanceof Collection;
      int var2 = 0;
      int var1 = 0;
      if (!var3 || !((Collection)var4).isEmpty()) {
         Iterator var5 = var4.iterator();

         while(true) {
            var2 = var1;
            if (!var5.hasNext()) {
               break;
            }

            RealConnection var8 = (RealConnection)var5.next();
            Intrinsics.checkNotNullExpressionValue(var8, "it");
            synchronized(var8){}

            try {
               var3 = var8.getCalls().isEmpty();
            } finally {
               ;
            }

            if (var3) {
               var2 = var1 + 1;
               var1 = var2;
               if (var2 < 0) {
                  CollectionsKt.throwCountOverflow();
                  var1 = var2;
               }
            }
         }
      }

      return var2;
   }

   public final void put(RealConnection var1) {
      Intrinsics.checkNotNullParameter(var1, "connection");
      if (Util.assertionsEnabled && !Thread.holdsLock(var1)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Thread ");
         var2.append(Thread.currentThread().getName());
         var2.append(" MUST hold lock on ");
         var2.append(var1);
         throw new AssertionError(var2.toString());
      } else {
         this.connections.add(var1);
         TaskQueue.schedule$default(this.cleanupQueue, (Task)this.cleanupTask, 0L, 2, (Object)null);
      }
   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"},
      d2 = {"Lokhttp3/internal/connection/RealConnectionPool$Companion;", "", "()V", "get", "Lokhttp3/internal/connection/RealConnectionPool;", "connectionPool", "Lokhttp3/ConnectionPool;", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final RealConnectionPool get(ConnectionPool var1) {
         Intrinsics.checkNotNullParameter(var1, "connectionPool");
         return var1.getDelegate$okhttp();
      }
   }
}
