package io.netty.bootstrap;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelPromise;
import io.netty.channel.DefaultChannelPromise;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.ReflectiveChannelFactory;
import io.netty.util.AttributeKey;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.GlobalEventExecutor;
import io.netty.util.internal.SocketUtils;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public abstract class AbstractBootstrap<B extends AbstractBootstrap<B, C>, C extends Channel> implements Cloneable {
   private final Map<AttributeKey<?>, Object> attrs = new LinkedHashMap();
   private volatile ChannelFactory<? extends C> channelFactory;
   volatile EventLoopGroup group;
   private volatile ChannelHandler handler;
   private volatile SocketAddress localAddress;
   private final Map<ChannelOption<?>, Object> options = new LinkedHashMap();

   AbstractBootstrap() {
   }

   AbstractBootstrap(AbstractBootstrap<B, C> param1) {
      // $FF: Couldn't be decompiled
   }

   static <K, V> Map<K, V> copiedMap(Map<K, V> var0) {
      synchronized(var0){}

      Throwable var10000;
      boolean var10001;
      label137: {
         try {
            if (var0.isEmpty()) {
               Map var15 = Collections.emptyMap();
               return var15;
            }
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label137;
         }

         LinkedHashMap var14;
         try {
            var14 = new LinkedHashMap(var0);
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            break label137;
         }

         return Collections.unmodifiableMap(var14);
      }

      while(true) {
         Throwable var1 = var10000;

         try {
            throw var1;
         } catch (Throwable var11) {
            var10000 = var11;
            var10001 = false;
            continue;
         }
      }
   }

   private ChannelFuture doBind(SocketAddress var1) {
      ChannelFuture var3 = this.initAndRegister();
      Channel var2 = var3.channel();
      if (var3.cause() != null) {
         return var3;
      } else if (var3.isDone()) {
         ChannelPromise var5 = var2.newPromise();
         doBind0(var3, var2, var1, var5);
         return var5;
      } else {
         PendingRegistrationPromise var4 = new PendingRegistrationPromise(var2);
         var3.addListener(new ChannelFutureListener(this, var4, var3, var2, var1) {
            final AbstractBootstrap this$0;
            final Channel val$channel;
            final SocketAddress val$localAddress;
            final PendingRegistrationPromise val$promise;
            final ChannelFuture val$regFuture;

            {
               this.this$0 = var1;
               this.val$promise = var2;
               this.val$regFuture = var3;
               this.val$channel = var4;
               this.val$localAddress = var5;
            }

            public void operationComplete(ChannelFuture var1) throws Exception {
               Throwable var2 = var1.cause();
               if (var2 != null) {
                  this.val$promise.setFailure(var2);
               } else {
                  this.val$promise.registered();
                  AbstractBootstrap.doBind0(this.val$regFuture, this.val$channel, this.val$localAddress, this.val$promise);
               }

            }
         });
         return var4;
      }
   }

   private static void doBind0(ChannelFuture var0, Channel var1, SocketAddress var2, ChannelPromise var3) {
      var1.eventLoop().execute(new Runnable(var0, var1, var2, var3) {
         final Channel val$channel;
         final SocketAddress val$localAddress;
         final ChannelPromise val$promise;
         final ChannelFuture val$regFuture;

         {
            this.val$regFuture = var1;
            this.val$channel = var2;
            this.val$localAddress = var3;
            this.val$promise = var4;
         }

         public void run() {
            if (this.val$regFuture.isSuccess()) {
               this.val$channel.bind(this.val$localAddress, this.val$promise).addListener(ChannelFutureListener.CLOSE_ON_FAILURE);
            } else {
               this.val$promise.setFailure(this.val$regFuture.cause());
            }

         }
      });
   }

   private B self() {
      return this;
   }

   private static void setChannelOption(Channel var0, ChannelOption<?> var1, Object var2, InternalLogger var3) {
      try {
         if (!var0.config().setOption(var1, var2)) {
            var3.warn("Unknown channel option '{}' for channel '{}'", var1, var0);
         }
      } catch (Throwable var6) {
         var3.warn("Failed to set channel option '{}' with value '{}' for channel '{}'", var1, var2, var0, var6);
         return;
      }

   }

   static void setChannelOptions(Channel var0, Map<ChannelOption<?>, Object> var1, InternalLogger var2) {
      Iterator var3 = var1.entrySet().iterator();

      while(var3.hasNext()) {
         Map.Entry var4 = (Map.Entry)var3.next();
         setChannelOption(var0, (ChannelOption)var4.getKey(), var4.getValue(), var2);
      }

   }

   static void setChannelOptions(Channel var0, Map.Entry<ChannelOption<?>, Object>[] var1, InternalLogger var2) {
      int var4 = var1.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         Map.Entry var5 = var1[var3];
         setChannelOption(var0, (ChannelOption)var5.getKey(), var5.getValue(), var2);
      }

   }

   public <T> B attr(AttributeKey<T> param1, T param2) {
      // $FF: Couldn't be decompiled
   }

   final Map<AttributeKey<?>, Object> attrs() {
      return copiedMap(this.attrs);
   }

   final Map<AttributeKey<?>, Object> attrs0() {
      return this.attrs;
   }

   public ChannelFuture bind() {
      this.validate();
      SocketAddress var1 = this.localAddress;
      if (var1 != null) {
         return this.doBind(var1);
      } else {
         throw new IllegalStateException("localAddress not set");
      }
   }

   public ChannelFuture bind(int var1) {
      return this.bind(new InetSocketAddress(var1));
   }

   public ChannelFuture bind(String var1, int var2) {
      return this.bind(SocketUtils.socketAddress(var1, var2));
   }

   public ChannelFuture bind(InetAddress var1, int var2) {
      return this.bind(new InetSocketAddress(var1, var2));
   }

   public ChannelFuture bind(SocketAddress var1) {
      this.validate();
      Objects.requireNonNull(var1, "localAddress");
      return this.doBind(var1);
   }

   public B channel(Class<? extends C> var1) {
      Objects.requireNonNull(var1, "channelClass");
      return this.channelFactory((io.netty.channel.ChannelFactory)(new ReflectiveChannelFactory(var1)));
   }

   @Deprecated
   public B channelFactory(ChannelFactory<? extends C> var1) {
      Objects.requireNonNull(var1, "channelFactory");
      if (this.channelFactory == null) {
         this.channelFactory = var1;
         return this.self();
      } else {
         throw new IllegalStateException("channelFactory set already");
      }
   }

   public B channelFactory(io.netty.channel.ChannelFactory<? extends C> var1) {
      return this.channelFactory((ChannelFactory)var1);
   }

   final ChannelFactory<? extends C> channelFactory() {
      return this.channelFactory;
   }

   public abstract B clone();

   public abstract AbstractBootstrapConfig<B, C> config();

   public B group(EventLoopGroup var1) {
      Objects.requireNonNull(var1, "group");
      if (this.group == null) {
         this.group = var1;
         return this.self();
      } else {
         throw new IllegalStateException("group set already");
      }
   }

   @Deprecated
   public final EventLoopGroup group() {
      return this.group;
   }

   public B handler(ChannelHandler var1) {
      Objects.requireNonNull(var1, "handler");
      this.handler = var1;
      return this.self();
   }

   final ChannelHandler handler() {
      return this.handler;
   }

   abstract void init(Channel var1) throws Exception;

   final ChannelFuture initAndRegister() {
      Channel var1 = null;

      Channel var2;
      label107: {
         Throwable var10000;
         label108: {
            boolean var10001;
            try {
               var2 = this.channelFactory.newChannel();
            } catch (Throwable var8) {
               var10000 = var8;
               var10001 = false;
               break label108;
            }

            var1 = var2;

            label98:
            try {
               this.init(var2);
               break label107;
            } catch (Throwable var7) {
               var10000 = var7;
               var10001 = false;
               break label98;
            }
         }

         Throwable var10 = var10000;
         if (var1 != null) {
            var1.unsafe().closeForcibly();
            return (new DefaultChannelPromise(var1, GlobalEventExecutor.INSTANCE)).setFailure(var10);
         }

         return (new DefaultChannelPromise(new FailedChannel(), GlobalEventExecutor.INSTANCE)).setFailure(var10);
      }

      ChannelFuture var9 = this.config().group().register(var2);
      if (var9.cause() != null) {
         if (var2.isRegistered()) {
            var2.close();
         } else {
            var2.unsafe().closeForcibly();
         }
      }

      return var9;
   }

   public B localAddress(int var1) {
      return this.localAddress(new InetSocketAddress(var1));
   }

   public B localAddress(String var1, int var2) {
      return this.localAddress(SocketUtils.socketAddress(var1, var2));
   }

   public B localAddress(InetAddress var1, int var2) {
      return this.localAddress(new InetSocketAddress(var1, var2));
   }

   public B localAddress(SocketAddress var1) {
      this.localAddress = var1;
      return this.self();
   }

   final SocketAddress localAddress() {
      return this.localAddress;
   }

   public <T> B option(ChannelOption<T> param1, T param2) {
      // $FF: Couldn't be decompiled
   }

   final Map<ChannelOption<?>, Object> options() {
      return copiedMap(this.options);
   }

   final Map<ChannelOption<?>, Object> options0() {
      return this.options;
   }

   public ChannelFuture register() {
      this.validate();
      return this.initAndRegister();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append('(');
      var1.append(this.config());
      var1.append(')');
      return var1.toString();
   }

   public B validate() {
      if (this.group != null) {
         if (this.channelFactory != null) {
            return this.self();
         } else {
            throw new IllegalStateException("channel or channelFactory not set");
         }
      } else {
         throw new IllegalStateException("group not set");
      }
   }

   static final class PendingRegistrationPromise extends DefaultChannelPromise {
      private volatile boolean registered;

      PendingRegistrationPromise(Channel var1) {
         super(var1);
      }

      protected EventExecutor executor() {
         return (EventExecutor)(this.registered ? super.executor() : GlobalEventExecutor.INSTANCE);
      }

      void registered() {
         this.registered = true;
      }
   }
}
