package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.base64.Base64;
import io.netty.handler.codec.base64.Base64Dialect;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLHandshakeException;

final class SslUtils {
   static final String[] DEFAULT_CIPHER_SUITES = new String[]{"TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", "TLS_RSA_WITH_AES_128_GCM_SHA256", "TLS_RSA_WITH_AES_128_CBC_SHA", "TLS_RSA_WITH_AES_256_CBC_SHA"};
   static final int NOT_ENCRYPTED = -2;
   static final int NOT_ENOUGH_DATA = -1;
   static final String PROTOCOL_SSL_V2 = "SSLv2";
   static final String PROTOCOL_SSL_V2_HELLO = "SSLv2Hello";
   static final String PROTOCOL_SSL_V3 = "SSLv3";
   static final String PROTOCOL_TLS_V1 = "TLSv1";
   static final String PROTOCOL_TLS_V1_1 = "TLSv1.1";
   static final String PROTOCOL_TLS_V1_2 = "TLSv1.2";
   static final int SSL_CONTENT_TYPE_ALERT = 21;
   static final int SSL_CONTENT_TYPE_APPLICATION_DATA = 23;
   static final int SSL_CONTENT_TYPE_CHANGE_CIPHER_SPEC = 20;
   static final int SSL_CONTENT_TYPE_EXTENSION_HEARTBEAT = 24;
   static final int SSL_CONTENT_TYPE_HANDSHAKE = 22;
   static final int SSL_RECORD_HEADER_LENGTH = 5;

   private SslUtils() {
   }

   static void addIfSupported(Set<String> var0, List<String> var1, String... var2) {
      int var4 = var2.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         String var5 = var2[var3];
         if (var0.contains(var5)) {
            var1.add(var5);
         }
      }

   }

   static int getEncryptedPacketLength(ByteBuf var0, int var1) {
      int var2 = var0.getUnsignedByte(var1);
      boolean var4 = false;
      boolean var3 = false;
      boolean var6;
      switch (var2) {
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
            var6 = true;
            break;
         default:
            var6 = false;
      }

      label43: {
         if (var6) {
            if (var0.getUnsignedByte(var1 + 1) == 3) {
               int var5 = unsignedShortBE(var0, var1 + 3) + 5;
               if (var5 <= 5) {
                  var3 = var4;
                  var2 = var5;
               } else {
                  var3 = var6;
                  var2 = var5;
               }
               break label43;
            }
         } else {
            var3 = var6;
         }

         var2 = 0;
      }

      int var7 = var2;
      if (!var3) {
         byte var8;
         if ((var0.getUnsignedByte(var1) & 128) != 0) {
            var8 = 2;
         } else {
            var8 = 3;
         }

         short var9 = var0.getUnsignedByte(var1 + var8 + 1);
         if (var9 != 2 && var9 != 3) {
            return -2;
         }

         if (var8 == 2) {
            var1 = (shortBE(var0, var1) & 32767) + 2;
         } else {
            var1 = (shortBE(var0, var1) & 16383) + 3;
         }

         var7 = var1;
         if (var1 <= var8) {
            return -1;
         }
      }

      return var7;
   }

   private static int getEncryptedPacketLength(ByteBuffer var0) {
      int var5 = var0.position();
      int var1 = unsignedByte(var0.get(var5));
      boolean var3 = false;
      boolean var2 = false;
      boolean var6;
      switch (var1) {
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
            var6 = true;
            break;
         default:
            var6 = false;
      }

      label43: {
         if (var6) {
            if (unsignedByte(var0.get(var5 + 1)) == 3) {
               int var4 = unsignedShortBE(var0, var5 + 3) + 5;
               if (var4 <= 5) {
                  var2 = var3;
                  var1 = var4;
               } else {
                  var2 = var6;
                  var1 = var4;
               }
               break label43;
            }
         } else {
            var2 = var6;
         }

         var1 = 0;
      }

      if (!var2) {
         byte var9;
         if ((unsignedByte(var0.get(var5)) & 128) != 0) {
            var9 = 2;
         } else {
            var9 = 3;
         }

         short var7 = unsignedByte(var0.get(var5 + var9 + 1));
         if (var7 != 2 && var7 != 3) {
            return -2;
         }

         if (var9 == 2) {
            var1 = (shortBE(var0, var5) & 32767) + 2;
         } else {
            var1 = (shortBE(var0, var5) & 16383) + 3;
         }

         int var8 = var1;
         var1 = var1;
         if (var8 <= var9) {
            return -1;
         }
      }

      return var1;
   }

   static int getEncryptedPacketLength(ByteBuffer[] var0, int var1) {
      ByteBuffer var2 = var0[var1];
      if (var2.remaining() >= 5) {
         return getEncryptedPacketLength(var2);
      } else {
         var2 = ByteBuffer.allocate(5);

         while(true) {
            ByteBuffer var3 = var0[var1].duplicate();
            if (var3.remaining() > var2.remaining()) {
               var3.limit(var3.position() + var2.remaining());
            }

            var2.put(var3);
            if (!var2.hasRemaining()) {
               var2.flip();
               return getEncryptedPacketLength(var2);
            }

            ++var1;
         }
      }
   }

   static void handleHandshakeFailure(ChannelHandlerContext var0, Throwable var1, boolean var2) {
      var0.flush();
      if (var2) {
         var0.fireUserEventTriggered(new SslHandshakeCompletionEvent(var1));
      }

      var0.close();
   }

   private static short shortBE(ByteBuf var0, int var1) {
      short var2;
      if (var0.order() == ByteOrder.BIG_ENDIAN) {
         var2 = var0.getShort(var1);
      } else {
         var2 = var0.getShortLE(var1);
      }

      return var2;
   }

   private static short shortBE(ByteBuffer var0, int var1) {
      short var2;
      if (var0.order() == ByteOrder.BIG_ENDIAN) {
         var2 = var0.getShort(var1);
      } else {
         var2 = ByteBufUtil.swapShort(var0.getShort(var1));
      }

      return var2;
   }

   static ByteBuf toBase64(ByteBufAllocator var0, ByteBuf var1) {
      ByteBuf var2 = Base64.encode(var1, var1.readerIndex(), var1.readableBytes(), true, Base64Dialect.STANDARD, var0);
      var1.readerIndex(var1.writerIndex());
      return var2;
   }

   static SSLHandshakeException toSSLHandshakeException(Throwable var0) {
      return var0 instanceof SSLHandshakeException ? (SSLHandshakeException)var0 : (SSLHandshakeException)(new SSLHandshakeException(var0.getMessage())).initCause(var0);
   }

   private static short unsignedByte(byte var0) {
      return (short)(var0 & 255);
   }

   private static int unsignedShortBE(ByteBuf var0, int var1) {
      if (var0.order() == ByteOrder.BIG_ENDIAN) {
         var1 = var0.getUnsignedShort(var1);
      } else {
         var1 = var0.getUnsignedShortLE(var1);
      }

      return var1;
   }

   private static int unsignedShortBE(ByteBuffer var0, int var1) {
      return shortBE(var0, var1) & '\uffff';
   }

   static void useFallbackCiphersIfDefaultIsEmpty(List<String> var0, Iterable<String> var1) {
      if (var0.isEmpty()) {
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            String var2 = (String)var3.next();
            if (!var2.startsWith("SSL_") && !var2.contains("_RC4_")) {
               var0.add(var2);
            }
         }
      }

   }

   static void useFallbackCiphersIfDefaultIsEmpty(List<String> var0, String... var1) {
      useFallbackCiphersIfDefaultIsEmpty(var0, (Iterable)Arrays.asList(var1));
   }

   static void zeroout(ByteBuf var0) {
      if (!var0.isReadOnly()) {
         var0.setZero(0, var0.capacity());
      }

   }

   static void zerooutAndRelease(ByteBuf var0) {
      zeroout(var0);
      var0.release();
   }
}
