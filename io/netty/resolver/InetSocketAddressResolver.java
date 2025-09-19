package io.netty.resolver;

import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class InetSocketAddressResolver extends AbstractAddressResolver<InetSocketAddress> {
   final NameResolver<InetAddress> nameResolver;

   public InetSocketAddressResolver(EventExecutor var1, NameResolver<InetAddress> var2) {
      super(var1, InetSocketAddress.class);
      this.nameResolver = var2;
   }

   public void close() {
      this.nameResolver.close();
   }

   protected boolean doIsResolved(InetSocketAddress var1) {
      return var1.isUnresolved() ^ true;
   }

   protected void doResolve(InetSocketAddress var1, Promise<InetSocketAddress> var2) throws Exception {
      this.nameResolver.resolve(var1.getHostName()).addListener(new FutureListener<InetAddress>(this, var2, var1) {
         final InetSocketAddressResolver this$0;
         final Promise val$promise;
         final InetSocketAddress val$unresolvedAddress;

         {
            this.this$0 = var1;
            this.val$promise = var2;
            this.val$unresolvedAddress = var3;
         }

         public void operationComplete(Future<InetAddress> var1) throws Exception {
            if (var1.isSuccess()) {
               this.val$promise.setSuccess(new InetSocketAddress((InetAddress)var1.getNow(), this.val$unresolvedAddress.getPort()));
            } else {
               this.val$promise.setFailure(var1.cause());
            }

         }
      });
   }

   protected void doResolveAll(InetSocketAddress var1, Promise<List<InetSocketAddress>> var2) throws Exception {
      this.nameResolver.resolveAll(var1.getHostName()).addListener(new FutureListener<List<InetAddress>>(this, var1, var2) {
         final InetSocketAddressResolver this$0;
         final Promise val$promise;
         final InetSocketAddress val$unresolvedAddress;

         {
            this.this$0 = var1;
            this.val$unresolvedAddress = var2;
            this.val$promise = var3;
         }

         public void operationComplete(Future<List<InetAddress>> var1) throws Exception {
            if (var1.isSuccess()) {
               List var2 = (List)var1.getNow();
               ArrayList var3 = new ArrayList(var2.size());
               Iterator var4 = var2.iterator();

               while(var4.hasNext()) {
                  var3.add(new InetSocketAddress((InetAddress)var4.next(), this.val$unresolvedAddress.getPort()));
               }

               this.val$promise.setSuccess(var3);
            } else {
               this.val$promise.setFailure(var1.cause());
            }

         }
      });
   }
}
