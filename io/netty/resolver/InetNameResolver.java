package io.netty.resolver;

import io.netty.util.concurrent.EventExecutor;
import java.net.InetAddress;
import java.net.InetSocketAddress;

public abstract class InetNameResolver extends SimpleNameResolver<InetAddress> {
   private volatile AddressResolver<InetSocketAddress> addressResolver;

   protected InetNameResolver(EventExecutor var1) {
      super(var1);
   }

   public AddressResolver<InetSocketAddress> asAddressResolver() {
      AddressResolver var2 = this.addressResolver;
      Object var1 = var2;
      if (var2 == null) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label206: {
            try {
               var2 = this.addressResolver;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label206;
            }

            var1 = var2;
            if (var2 == null) {
               try {
                  var1 = new InetSocketAddressResolver(this.executor(), this);
                  this.addressResolver = (AddressResolver)var1;
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label206;
               }
            }

            label193:
            try {
               return (AddressResolver)var1;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               break label193;
            }
         }

         while(true) {
            Throwable var23 = var10000;

            try {
               throw var23;
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               continue;
            }
         }
      } else {
         return (AddressResolver)var1;
      }
   }
}
