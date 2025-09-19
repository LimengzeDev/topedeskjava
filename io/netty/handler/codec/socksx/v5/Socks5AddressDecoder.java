package io.netty.handler.codec.socksx.v5;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.DecoderException;
import io.netty.util.CharsetUtil;
import io.netty.util.NetUtil;

public interface Socks5AddressDecoder {
   Socks5AddressDecoder DEFAULT = new Socks5AddressDecoder() {
      private static final int IPv6_LEN = 16;

      public String decodeAddress(Socks5AddressType var1, ByteBuf var2) throws Exception {
         if (var1 == Socks5AddressType.IPv4) {
            return NetUtil.intToIpAddress(var2.readInt());
         } else if (var1 == Socks5AddressType.DOMAIN) {
            short var7 = var2.readUnsignedByte();
            String var5 = var2.toString(var2.readerIndex(), var7, CharsetUtil.US_ASCII);
            var2.skipBytes(var7);
            return var5;
         } else if (var1 == Socks5AddressType.IPv6) {
            if (var2.hasArray()) {
               int var3 = var2.readerIndex();
               var2.readerIndex(var3 + 16);
               return NetUtil.bytesToIpAddress(var2.array(), var2.arrayOffset() + var3, 16);
            } else {
               byte[] var4 = new byte[16];
               var2.readBytes(var4);
               return NetUtil.bytesToIpAddress(var4);
            }
         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append("unsupported address type: ");
            var6.append(var1.byteValue() & 255);
            throw new DecoderException(var6.toString());
         }
      }
   };

   String decodeAddress(Socks5AddressType var1, ByteBuf var2) throws Exception;
}
