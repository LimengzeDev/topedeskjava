package io.netty.channel.unix;

import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;

public final class NativeInetAddress {
   private static final byte[] IPV4_MAPPED_IPV6_PREFIX = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1};
   final byte[] address;
   final int scopeId;

   public NativeInetAddress(byte[] var1) {
      this(var1, 0);
   }

   public NativeInetAddress(byte[] var1, int var2) {
      this.address = var1;
      this.scopeId = var2;
   }

   public static InetSocketAddress address(byte[] var0, int var1, int var2) {
      UnknownHostException var10000;
      label33: {
         int var3 = var1 + var2;
         int var4 = decodeInt(var0, var3 - 4);
         byte[] var5;
         Object var10;
         boolean var10001;
         if (var2 != 8) {
            if (var2 != 24) {
               try {
                  Error var11 = new Error();
                  throw var11;
               } catch (UnknownHostException var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label33;
               }
            }

            try {
               var5 = new byte[16];
               System.arraycopy(var0, var1, var5, 0, 16);
               var10 = Inet6Address.getByAddress((String)null, var5, decodeInt(var0, var3 - 8));
            } catch (UnknownHostException var9) {
               var10000 = var9;
               var10001 = false;
               break label33;
            }
         } else {
            try {
               var5 = new byte[4];
               System.arraycopy(var0, var1, var5, 0, 4);
               var10 = InetAddress.getByAddress(var5);
            } catch (UnknownHostException var8) {
               var10000 = var8;
               var10001 = false;
               break label33;
            }
         }

         try {
            InetSocketAddress var13 = new InetSocketAddress((InetAddress)var10, var4);
            return var13;
         } catch (UnknownHostException var7) {
            var10000 = var7;
            var10001 = false;
         }
      }

      UnknownHostException var12 = var10000;
      throw new Error("Should never happen", var12);
   }

   static int decodeInt(byte[] var0, int var1) {
      byte var3 = var0[var1];
      byte var2 = var0[var1 + 1];
      byte var4 = var0[var1 + 2];
      return var0[var1 + 3] & 255 | (var3 & 255) << 24 | (var2 & 255) << 16 | (var4 & 255) << 8;
   }

   public static byte[] ipv4MappedIpv6Address(byte[] var0) {
      byte[] var1 = new byte[16];
      byte[] var2 = IPV4_MAPPED_IPV6_PREFIX;
      System.arraycopy(var2, 0, var1, 0, var2.length);
      System.arraycopy(var0, 0, var1, 12, var0.length);
      return var1;
   }

   public static NativeInetAddress newInstance(InetAddress var0) {
      byte[] var1 = var0.getAddress();
      return var0 instanceof Inet6Address ? new NativeInetAddress(var1, ((Inet6Address)var0).getScopeId()) : new NativeInetAddress(ipv4MappedIpv6Address(var1));
   }

   public byte[] address() {
      return this.address;
   }

   public int scopeId() {
      return this.scopeId;
   }
}
