package io.netty.resolver;

import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.ObjectUtil;
import java.util.Arrays;
import java.util.List;

public final class CompositeNameResolver<T> extends SimpleNameResolver<T> {
   private final NameResolver<T>[] resolvers;

   public CompositeNameResolver(EventExecutor var1, NameResolver<T>... var2) {
      super(var1);
      ObjectUtil.checkNotNull(var2, "resolvers");

      StringBuilder var4;
      for(int var3 = 0; var3 < var2.length; ++var3) {
         if (var2[var3] == null) {
            var4 = new StringBuilder();
            var4.append("resolvers[");
            var4.append(var3);
            var4.append(']');
            throw new NullPointerException(var4.toString());
         }
      }

      if (var2.length >= 2) {
         this.resolvers = (NameResolver[])var2.clone();
      } else {
         var4 = new StringBuilder();
         var4.append("resolvers: ");
         var4.append(Arrays.asList(var2));
         var4.append(" (expected: at least 2 resolvers)");
         throw new IllegalArgumentException(var4.toString());
      }
   }

   private void doResolveAllRec(String var1, Promise<List<T>> var2, int var3, Throwable var4) throws Exception {
      NameResolver[] var5 = this.resolvers;
      if (var3 >= var5.length) {
         var2.setFailure(var4);
      } else {
         var5[var3].resolveAll(var1).addListener(new FutureListener<List<T>>(this, var2, var1, var3) {
            final CompositeNameResolver this$0;
            final String val$inetHost;
            final Promise val$promise;
            final int val$resolverIndex;

            {
               this.this$0 = var1;
               this.val$promise = var2;
               this.val$inetHost = var3;
               this.val$resolverIndex = var4;
            }

            public void operationComplete(Future<List<T>> var1) throws Exception {
               if (var1.isSuccess()) {
                  this.val$promise.setSuccess(var1.getNow());
               } else {
                  this.this$0.doResolveAllRec(this.val$inetHost, this.val$promise, this.val$resolverIndex + 1, var1.cause());
               }

            }
         });
      }

   }

   private void doResolveRec(String var1, Promise<T> var2, int var3, Throwable var4) throws Exception {
      NameResolver[] var5 = this.resolvers;
      if (var3 >= var5.length) {
         var2.setFailure(var4);
      } else {
         var5[var3].resolve(var1).addListener(new FutureListener<T>(this, var2, var1, var3) {
            final CompositeNameResolver this$0;
            final String val$inetHost;
            final Promise val$promise;
            final int val$resolverIndex;

            {
               this.this$0 = var1;
               this.val$promise = var2;
               this.val$inetHost = var3;
               this.val$resolverIndex = var4;
            }

            public void operationComplete(Future<T> var1) throws Exception {
               if (var1.isSuccess()) {
                  this.val$promise.setSuccess(var1.getNow());
               } else {
                  this.this$0.doResolveRec(this.val$inetHost, this.val$promise, this.val$resolverIndex + 1, var1.cause());
               }

            }
         });
      }

   }

   protected void doResolve(String var1, Promise<T> var2) throws Exception {
      this.doResolveRec(var1, var2, 0, (Throwable)null);
   }

   protected void doResolveAll(String var1, Promise<List<T>> var2) throws Exception {
      this.doResolveAllRec(var1, var2, 0, (Throwable)null);
   }
}
