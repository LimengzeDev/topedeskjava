package io.netty.bootstrap;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelPromise;
import io.netty.channel.EventLoop;
import io.netty.channel.EventLoopGroup;
import io.netty.resolver.AddressResolver;
import io.netty.resolver.AddressResolverGroup;
import io.netty.resolver.DefaultAddressResolverGroup;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Objects;

public class Bootstrap extends AbstractBootstrap<Bootstrap, Channel> {
   private static final AddressResolverGroup<?> DEFAULT_RESOLVER;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(Bootstrap.class);
   private final BootstrapConfig config = new BootstrapConfig(this);
   private volatile SocketAddress remoteAddress;
   private volatile AddressResolverGroup<SocketAddress> resolver;

   static {
      DEFAULT_RESOLVER = DefaultAddressResolverGroup.INSTANCE;
   }

   public Bootstrap() {
      this.resolver = DEFAULT_RESOLVER;
   }

   private Bootstrap(Bootstrap var1) {
      super(var1);
      this.resolver = DEFAULT_RESOLVER;
      this.resolver = var1.resolver;
      this.remoteAddress = var1.remoteAddress;
   }

   private static void doConnect(SocketAddress var0, SocketAddress var1, ChannelPromise var2) {
      Channel var3 = var2.channel();
      var3.eventLoop().execute(new Runnable(var1, var3, var0, var2) {
         final Channel val$channel;
         final ChannelPromise val$connectPromise;
         final SocketAddress val$localAddress;
         final SocketAddress val$remoteAddress;

         {
            this.val$localAddress = var1;
            this.val$channel = var2;
            this.val$remoteAddress = var3;
            this.val$connectPromise = var4;
         }

         public void run() {
            SocketAddress var1 = this.val$localAddress;
            if (var1 == null) {
               this.val$channel.connect(this.val$remoteAddress, this.val$connectPromise);
            } else {
               this.val$channel.connect(this.val$remoteAddress, var1, this.val$connectPromise);
            }

            this.val$connectPromise.addListener(ChannelFutureListener.CLOSE_ON_FAILURE);
         }
      });
   }

   private ChannelFuture doResolveAndConnect(SocketAddress var1, SocketAddress var2) {
      ChannelFuture var5 = this.initAndRegister();
      Channel var3 = var5.channel();
      if (var5.isDone()) {
         return !var5.isSuccess() ? var5 : this.doResolveAndConnect0(var3, var1, var2, var3.newPromise());
      } else {
         AbstractBootstrap.PendingRegistrationPromise var4 = new AbstractBootstrap.PendingRegistrationPromise(var3);
         var5.addListener(new ChannelFutureListener(this, var4, var3, var1, var2) {
            final Bootstrap this$0;
            final Channel val$channel;
            final SocketAddress val$localAddress;
            final AbstractBootstrap.PendingRegistrationPromise val$promise;
            final SocketAddress val$remoteAddress;

            {
               this.this$0 = var1;
               this.val$promise = var2;
               this.val$channel = var3;
               this.val$remoteAddress = var4;
               this.val$localAddress = var5;
            }

            public void operationComplete(ChannelFuture var1) throws Exception {
               Throwable var2 = var1.cause();
               if (var2 != null) {
                  this.val$promise.setFailure(var2);
               } else {
                  this.val$promise.registered();
                  this.this$0.doResolveAndConnect0(this.val$channel, this.val$remoteAddress, this.val$localAddress, this.val$promise);
               }

            }
         });
         return var4;
      }
   }

   private ChannelFuture doResolveAndConnect0(Channel var1, SocketAddress var2, SocketAddress var3, ChannelPromise var4) {
      Throwable var10000;
      label458: {
         AddressResolver var64;
         boolean var10001;
         label459: {
            try {
               EventLoop var5 = var1.eventLoop();
               var64 = this.resolver.getResolver(var5);
               if (var64.isSupported(var2) && !var64.isResolved(var2)) {
                  break label459;
               }
            } catch (Throwable var61) {
               var10000 = var61;
               var10001 = false;
               break label458;
            }

            try {
               doConnect(var2, var3, var4);
               return var4;
            } catch (Throwable var56) {
               var10000 = var56;
               var10001 = false;
               break label458;
            }
         }

         Throwable var66;
         Future var63;
         label444: {
            try {
               var63 = var64.resolve(var2);
               if (var63.isDone()) {
                  var66 = var63.cause();
                  break label444;
               }
            } catch (Throwable var60) {
               var10000 = var60;
               var10001 = false;
               break label458;
            }

            try {
               FutureListener var65 = new FutureListener<SocketAddress>(this, var1, var4, var3) {
                  final Bootstrap this$0;
                  final Channel val$channel;
                  final SocketAddress val$localAddress;
                  final ChannelPromise val$promise;

                  {
                     this.this$0 = var1;
                     this.val$channel = var2;
                     this.val$promise = var3;
                     this.val$localAddress = var4;
                  }

                  public void operationComplete(Future<SocketAddress> var1) throws Exception {
                     if (var1.cause() != null) {
                        this.val$channel.close();
                        this.val$promise.setFailure(var1.cause());
                     } else {
                        Bootstrap.doConnect((SocketAddress)var1.getNow(), this.val$localAddress, this.val$promise);
                     }

                  }
               };
               var63.addListener(var65);
               return var4;
            } catch (Throwable var59) {
               var10000 = var59;
               var10001 = false;
               break label458;
            }
         }

         if (var66 != null) {
            try {
               var1.close();
               var4.setFailure(var66);
            } catch (Throwable var58) {
               var10000 = var58;
               var10001 = false;
               break label458;
            }
         } else {
            try {
               doConnect((SocketAddress)var63.getNow(), var3, var4);
            } catch (Throwable var57) {
               var10000 = var57;
               var10001 = false;
               break label458;
            }
         }

         label427:
         try {
            return var4;
         } catch (Throwable var55) {
            var10000 = var55;
            var10001 = false;
            break label427;
         }
      }

      Throwable var62 = var10000;
      var4.tryFailure(var62);
      return var4;
   }

   public Bootstrap clone() {
      return new Bootstrap(this);
   }

   public Bootstrap clone(EventLoopGroup var1) {
      Bootstrap var2 = new Bootstrap(this);
      var2.group = var1;
      return var2;
   }

   public final BootstrapConfig config() {
      return this.config;
   }

   public ChannelFuture connect() {
      this.validate();
      SocketAddress var1 = this.remoteAddress;
      if (var1 != null) {
         return this.doResolveAndConnect(var1, this.config.localAddress());
      } else {
         throw new IllegalStateException("remoteAddress not set");
      }
   }

   public ChannelFuture connect(String var1, int var2) {
      return this.connect(InetSocketAddress.createUnresolved(var1, var2));
   }

   public ChannelFuture connect(InetAddress var1, int var2) {
      return this.connect(new InetSocketAddress(var1, var2));
   }

   public ChannelFuture connect(SocketAddress var1) {
      Objects.requireNonNull(var1, "remoteAddress");
      this.validate();
      return this.doResolveAndConnect(var1, this.config.localAddress());
   }

   public ChannelFuture connect(SocketAddress var1, SocketAddress var2) {
      Objects.requireNonNull(var1, "remoteAddress");
      this.validate();
      return this.doResolveAndConnect(var1, var2);
   }

   void init(Channel param1) throws Exception {
      // $FF: Couldn't be decompiled
   }

   public Bootstrap remoteAddress(String var1, int var2) {
      this.remoteAddress = InetSocketAddress.createUnresolved(var1, var2);
      return this;
   }

   public Bootstrap remoteAddress(InetAddress var1, int var2) {
      this.remoteAddress = new InetSocketAddress(var1, var2);
      return this;
   }

   public Bootstrap remoteAddress(SocketAddress var1) {
      this.remoteAddress = var1;
      return this;
   }

   final SocketAddress remoteAddress() {
      return this.remoteAddress;
   }

   public Bootstrap resolver(AddressResolverGroup<?> var1) {
      AddressResolverGroup var2 = var1;
      if (var1 == null) {
         var2 = DEFAULT_RESOLVER;
      }

      this.resolver = var2;
      return this;
   }

   final AddressResolverGroup<?> resolver() {
      return this.resolver;
   }

   public Bootstrap validate() {
      super.validate();
      if (this.config.handler() != null) {
         return this;
      } else {
         throw new IllegalStateException("handler not set");
      }
   }
}
