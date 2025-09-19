package io.netty.channel.local;

import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import java.net.SocketAddress;
import java.util.concurrent.ConcurrentMap;

final class LocalChannelRegistry {
   private static final ConcurrentMap<LocalAddress, Channel> boundChannels = PlatformDependent.newConcurrentHashMap();

   private LocalChannelRegistry() {
   }

   static Channel get(SocketAddress var0) {
      return (Channel)boundChannels.get(var0);
   }

   static LocalAddress register(Channel var0, LocalAddress var1, SocketAddress var2) {
      if (var1 == null) {
         if (var2 instanceof LocalAddress) {
            LocalAddress var4 = (LocalAddress)var2;
            var1 = var4;
            if (LocalAddress.ANY.equals(var4)) {
               var1 = new LocalAddress(var0);
            }

            var0 = (Channel)boundChannels.putIfAbsent(var1, var0);
            if (var0 == null) {
               return var1;
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append("address already in use by: ");
               var5.append(var0);
               throw new ChannelException(var5.toString());
            }
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("unsupported address type: ");
            var3.append(StringUtil.simpleClassName((Object)var2));
            throw new ChannelException(var3.toString());
         }
      } else {
         throw new ChannelException("already bound");
      }
   }

   static void unregister(LocalAddress var0) {
      boundChannels.remove(var0);
   }
}
