package io.netty.channel.epoll;

import io.netty.util.internal.ObjectUtil;
import java.io.IOException;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

final class TcpMd5Util {
   private TcpMd5Util() {
   }

   static Collection<InetAddress> newTcpMd5Sigs(AbstractEpollChannel var0, Collection<InetAddress> var1, Map<InetAddress, byte[]> var2) throws IOException {
      ObjectUtil.checkNotNull(var0, "channel");
      ObjectUtil.checkNotNull(var1, "current");
      ObjectUtil.checkNotNull(var2, "newKeys");
      Iterator var4 = var2.entrySet().iterator();

      Map.Entry var3;
      while(var4.hasNext()) {
         var3 = (Map.Entry)var4.next();
         byte[] var5 = (byte[])var3.getValue();
         StringBuilder var6;
         if (var3.getKey() == null) {
            var6 = new StringBuilder();
            var6.append("newKeys contains an entry with null address: ");
            var6.append(var2);
            throw new IllegalArgumentException(var6.toString());
         }

         if (var5 == null) {
            var6 = new StringBuilder();
            var6.append("newKeys[");
            var6.append(var3.getKey());
            var6.append(']');
            throw new NullPointerException(var6.toString());
         }

         if (var5.length == 0) {
            var6 = new StringBuilder();
            var6.append("newKeys[");
            var6.append(var3.getKey());
            var6.append("] has an empty key.");
            throw new IllegalArgumentException(var6.toString());
         }

         if (var5.length > Native.TCP_MD5SIG_MAXKEYLEN) {
            var6 = new StringBuilder();
            var6.append("newKeys[");
            var6.append(var3.getKey());
            var6.append("] has a key with invalid length; should not exceed the maximum length (");
            var6.append(Native.TCP_MD5SIG_MAXKEYLEN);
            var6.append(')');
            throw new IllegalArgumentException(var6.toString());
         }
      }

      Iterator var7 = var1.iterator();

      while(var7.hasNext()) {
         InetAddress var10 = (InetAddress)var7.next();
         if (!var2.containsKey(var10)) {
            var0.socket.setTcpMd5Sig(var10, (byte[])null);
         }
      }

      if (var2.isEmpty()) {
         return Collections.emptySet();
      } else {
         ArrayList var8 = new ArrayList(var2.size());
         Iterator var9 = var2.entrySet().iterator();

         while(var9.hasNext()) {
            var3 = (Map.Entry)var9.next();
            var0.socket.setTcpMd5Sig((InetAddress)var3.getKey(), (byte[])var3.getValue());
            var8.add(var3.getKey());
         }

         return var8;
      }
   }
}
