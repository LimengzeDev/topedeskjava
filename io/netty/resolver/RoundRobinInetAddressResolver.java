package io.netty.resolver;

import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.PlatformDependent;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RoundRobinInetAddressResolver extends InetNameResolver {
   private final NameResolver<InetAddress> nameResolver;

   public RoundRobinInetAddressResolver(EventExecutor var1, NameResolver<InetAddress> var2) {
      super(var1);
      this.nameResolver = var2;
   }

   private static int randomIndex(int var0) {
      if (var0 == 1) {
         var0 = 0;
      } else {
         var0 = PlatformDependent.threadLocalRandom().nextInt(var0);
      }

      return var0;
   }

   protected void doResolve(String var1, Promise<InetAddress> var2) throws Exception {
      this.nameResolver.resolveAll(var1).addListener(new FutureListener<List<InetAddress>>(this, var2, var1) {
         final RoundRobinInetAddressResolver this$0;
         final String val$inetHost;
         final Promise val$promise;

         {
            this.this$0 = var1;
            this.val$promise = var2;
            this.val$inetHost = var3;
         }

         public void operationComplete(Future<List<InetAddress>> var1) throws Exception {
            if (var1.isSuccess()) {
               List var3 = (List)var1.getNow();
               int var2 = var3.size();
               if (var2 > 0) {
                  this.val$promise.setSuccess(var3.get(RoundRobinInetAddressResolver.randomIndex(var2)));
               } else {
                  this.val$promise.setFailure(new UnknownHostException(this.val$inetHost));
               }
            } else {
               this.val$promise.setFailure(var1.cause());
            }

         }
      });
   }

   protected void doResolveAll(String var1, Promise<List<InetAddress>> var2) throws Exception {
      this.nameResolver.resolveAll(var1).addListener(new FutureListener<List<InetAddress>>(this, var2) {
         final RoundRobinInetAddressResolver this$0;
         final Promise val$promise;

         {
            this.this$0 = var1;
            this.val$promise = var2;
         }

         public void operationComplete(Future<List<InetAddress>> var1) throws Exception {
            if (var1.isSuccess()) {
               List var3 = (List)var1.getNow();
               if (!var3.isEmpty()) {
                  ArrayList var2 = new ArrayList(var3);
                  Collections.rotate(var2, RoundRobinInetAddressResolver.randomIndex(var3.size()));
                  this.val$promise.setSuccess(var2);
               } else {
                  this.val$promise.setSuccess(var3);
               }
            } else {
               this.val$promise.setFailure(var1.cause());
            }

         }
      });
   }
}
