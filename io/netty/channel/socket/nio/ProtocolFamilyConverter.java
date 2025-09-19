package io.netty.channel.socket.nio;

import io.netty.channel.socket.InternetProtocolFamily;
import java.net.ProtocolFamily;
import java.net.StandardProtocolFamily;

final class ProtocolFamilyConverter {
   private ProtocolFamilyConverter() {
   }

   public static ProtocolFamily convert(InternetProtocolFamily var0) {
      int var1 = null.$SwitchMap$io$netty$channel$socket$InternetProtocolFamily[var0.ordinal()];
      if (var1 != 1) {
         if (var1 == 2) {
            return StandardProtocolFamily.INET6;
         } else {
            throw new IllegalArgumentException();
         }
      } else {
         return StandardProtocolFamily.INET;
      }
   }
}
