package io.netty.resolver.dns;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.handler.codec.dns.DnsRawRecord;
import io.netty.handler.codec.dns.DnsRecord;
import java.net.IDN;
import java.net.InetAddress;
import java.net.UnknownHostException;

final class DnsAddressDecoder {
   private static final int INADDRSZ4 = 4;
   private static final int INADDRSZ6 = 16;

   private DnsAddressDecoder() {
   }

   static InetAddress decodeAddress(DnsRecord var0, String var1, boolean var2) {
      if (!(var0 instanceof DnsRawRecord)) {
         return null;
      } else {
         ByteBuf var7 = ((ByteBufHolder)var0).content();
         int var3 = var7.readableBytes();
         if (var3 != 4 && var3 != 16) {
            return null;
         } else {
            UnknownHostException var10000;
            label30: {
               byte[] var4 = new byte[var3];
               var7.getBytes(var7.readerIndex(), var4);
               String var8 = var1;
               boolean var10001;
               if (var2) {
                  try {
                     var8 = IDN.toUnicode(var1);
                  } catch (UnknownHostException var6) {
                     var10000 = var6;
                     var10001 = false;
                     break label30;
                  }
               }

               try {
                  InetAddress var10 = InetAddress.getByAddress(var8, var4);
                  return var10;
               } catch (UnknownHostException var5) {
                  var10000 = var5;
                  var10001 = false;
               }
            }

            UnknownHostException var9 = var10000;
            throw new Error(var9);
         }
      }
   }
}
