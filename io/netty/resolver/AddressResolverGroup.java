package io.netty.resolver;

import io.netty.util.concurrent.EventExecutor;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.Closeable;
import java.net.SocketAddress;
import java.util.IdentityHashMap;
import java.util.Map;

public abstract class AddressResolverGroup<T extends SocketAddress> implements Closeable {
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(AddressResolverGroup.class);
   private final Map<EventExecutor, AddressResolver<T>> resolvers = new IdentityHashMap();

   protected AddressResolverGroup() {
   }

   // $FF: synthetic method
   static Map access$000(AddressResolverGroup var0) {
      return var0.resolvers;
   }

   public void close() {
      // $FF: Couldn't be decompiled
   }

   public AddressResolver<T> getResolver(EventExecutor param1) {
      // $FF: Couldn't be decompiled
   }

   protected abstract AddressResolver<T> newResolver(EventExecutor var1) throws Exception;
}
