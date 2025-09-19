package io.netty.resolver.dns;

import io.netty.resolver.NameResolver;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.util.List;
import java.util.concurrent.ConcurrentMap;

final class InflightNameResolver<T> implements NameResolver<T> {
   private final NameResolver<T> delegate;
   private final EventExecutor executor;
   private final ConcurrentMap<String, Promise<List<T>>> resolveAllsInProgress;
   private final ConcurrentMap<String, Promise<T>> resolvesInProgress;

   InflightNameResolver(EventExecutor var1, NameResolver<T> var2, ConcurrentMap<String, Promise<T>> var3, ConcurrentMap<String, Promise<List<T>>> var4) {
      this.executor = (EventExecutor)ObjectUtil.checkNotNull(var1, "executor");
      this.delegate = (NameResolver)ObjectUtil.checkNotNull(var2, "delegate");
      this.resolvesInProgress = (ConcurrentMap)ObjectUtil.checkNotNull(var3, "resolvesInProgress");
      this.resolveAllsInProgress = (ConcurrentMap)ObjectUtil.checkNotNull(var4, "resolveAllsInProgress");
   }

   private <U> Promise<U> resolve(ConcurrentMap<String, Promise<U>> var1, String var2, Promise<U> var3, boolean var4) {
      Promise var5 = (Promise)var1.putIfAbsent(var2, var3);
      if (var5 != null) {
         if (var5.isDone()) {
            transferResult(var5, var3);
         } else {
            var5.addListener(new FutureListener<U>(this, var3) {
               final InflightNameResolver this$0;
               final Promise val$promise;

               {
                  this.this$0 = var1;
                  this.val$promise = var2;
               }

               public void operationComplete(Future<U> var1) throws Exception {
                  InflightNameResolver.transferResult(var1, this.val$promise);
               }
            });
         }
      } else {
         label121: {
            Throwable var10000;
            boolean var10001;
            if (var4) {
               label112:
               try {
                  this.delegate.resolveAll(var2, var3);
                  break label121;
               } catch (Throwable var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label112;
               }
            } else {
               label114:
               try {
                  this.delegate.resolve(var2, var3);
                  break label121;
               } catch (Throwable var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label114;
               }
            }

            Throwable var12 = var10000;
            if (var3.isDone()) {
               var1.remove(var2);
            } else {
               var3.addListener(new FutureListener<U>(this, var1, var2) {
                  final InflightNameResolver this$0;
                  final String val$inetHost;
                  final ConcurrentMap val$resolveMap;

                  {
                     this.this$0 = var1;
                     this.val$resolveMap = var2;
                     this.val$inetHost = var3;
                  }

                  public void operationComplete(Future<U> var1) throws Exception {
                     this.val$resolveMap.remove(this.val$inetHost);
                  }
               });
            }

            throw var12;
         }

         if (var3.isDone()) {
            var1.remove(var2);
         } else {
            var3.addListener(new FutureListener<U>(this, var1, var2) {
               final InflightNameResolver this$0;
               final String val$inetHost;
               final ConcurrentMap val$resolveMap;

               {
                  this.this$0 = var1;
                  this.val$resolveMap = var2;
                  this.val$inetHost = var3;
               }

               public void operationComplete(Future<U> var1) throws Exception {
                  this.val$resolveMap.remove(this.val$inetHost);
               }
            });
         }
      }

      return var3;
   }

   private static <T> void transferResult(Future<T> var0, Promise<T> var1) {
      if (var0.isSuccess()) {
         var1.trySuccess(var0.getNow());
      } else {
         var1.tryFailure(var0.cause());
      }

   }

   public void close() {
      this.delegate.close();
   }

   public Future<T> resolve(String var1) {
      return this.resolve(var1, this.executor.newPromise());
   }

   public Promise<T> resolve(String var1, Promise<T> var2) {
      return this.resolve(this.resolvesInProgress, var1, var2, false);
   }

   public Future<List<T>> resolveAll(String var1) {
      return this.resolveAll(var1, this.executor.newPromise());
   }

   public Promise<List<T>> resolveAll(String var1, Promise<List<T>> var2) {
      return this.resolve(this.resolveAllsInProgress, var1, var2, true);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append('(');
      var1.append(this.delegate);
      var1.append(')');
      return var1.toString();
   }
}
